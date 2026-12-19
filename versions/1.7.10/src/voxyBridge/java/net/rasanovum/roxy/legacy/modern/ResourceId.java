package net.rasanovum.roxy.legacy.modern;

public record ResourceId(String namespace, String path) {

    public static ResourceId parse(String id) {
        int split = id.indexOf(':');
        return split < 0 ? new ResourceId("minecraft", id)
            : new ResourceId(id.substring(0, split), id.substring(split + 1));
    }

    public static ResourceId fromNamespaceAndPath(String namespace, String path) {
        return new ResourceId(namespace, path);
    }

    public String getNamespace() {
        return namespace;
    }

    public String getPath() {
        return path;
    }

    @Override
    public String toString() {
        return namespace + ":" + path;
    }
}
