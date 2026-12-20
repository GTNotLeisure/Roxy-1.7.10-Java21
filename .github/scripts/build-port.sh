#!/usr/bin/env bash
set -euo pipefail

version=${VERSION:-$(sed -n 's/^mod\.version=//p' gradle.properties | tr -d '\r')}
[[ $version =~ ^[A-Za-z0-9][A-Za-z0-9._+-]*$ ]] || { echo "Invalid version $version" >&2; exit 1; }
args=(--build-cache "-Pmod.version=$version")
run_gradle() {
  local attempt log="${RUNNER_TEMP:-/tmp}/roxy-$TARGET-gradle.log"
  for attempt in 1 2 3; do
    if bash gradlew "${args[@]}" "$@" 2>&1 | tee "$log"; then
      return 0
    fi
    if (( attempt == 3 )) || ! grep -Eq 'Received status code (429|50[0234]) from server|Connect timed out|Read timed out' "$log"; then
      return 1
    fi
    echo "Transient dependency download failure. Retrying in $((attempt * 20)) seconds." >&2
    sleep "$((attempt * 20))"
  done
}

classifiers=('' -sources)
case "$TARGET" in
  1.7.10)
    voxy="$RUNNER_TEMP/voxy-0.2.21-beta.jar"
    curl --fail --location --retry 3 -o "$voxy" \
      https://cdn.modrinth.com/data/fxxUqruK/versions/5tsTC1sY/voxy-0.2.21-beta.jar
    echo "b8c431af42cd100ada691df962ed37cb4bdfbc5a13a6159d344dff59348bbacc  $voxy" | sha256sum --check
    (cd versions/1.7.10 && run_gradle "-ProxyVoxyJar=$voxy" compileJava test assemble verifyNoBundledVoxy)
    classifiers+=(-dev)
    prefix=roxy
    ;;
  *-forge) prefix="roxy-${TARGET%-*}-Forge" ;;
  *-fabric) prefix="roxy-${TARGET%-*}-Fabric" ;;
  *-neoforge) prefix="roxy-${TARGET%-*}-NeoForge" ;;
  *) echo "Unknown target $TARGET" >&2; exit 1 ;;
esac

if [[ $TARGET != 1.7.10 ]]; then
  run_gradle ":$TARGET:compileJava" ":$TARGET:assemble"
fi

mkdir -p build/distribution
for classifier in "${classifiers[@]}"; do
  jar="versions/$TARGET/build/libs/$prefix-$version$classifier.jar"
  [[ -s $jar ]] || { echo "Missing artifact $jar" >&2; exit 1; }
  unzip -tq "$jar"
  cp "$jar" build/distribution/
done
