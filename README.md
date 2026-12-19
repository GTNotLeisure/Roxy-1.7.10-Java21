### This is a backport of [Roxy](https://www.curseforge.com/minecraft/mc-mods/roxy) to forge 1.7.10

## Roxy loads Voxy 0.2.21-beta for Minecraft 26.3 Fabric on Forge 1.7.10.

### Mod was created for and tested on GTNH 2.9.0 beta 3. REQUIRES JAVA 25+.

To make minecraft 1.7.10 run with Java 25+ you need PrismLauncher and [lwjgl3ify](https://www.curseforge.com/minecraft/mc-mods/lwjgl3ify) mod. Use the guide in the lwjgl3ify description.

Works with Angelica, and tested on latest versions of Complimentary, BSL, and photon. As long as a shaderpack has voxy support, it will work there too.

Voxy is a Fabric exclusive LOD rendering mod. Roxy provides a translation layer between Voxy and Forge, allowing an original Voxy jar to function not only on Forge, but also on a version that Voxy did not release for.

**This backport requires the original `voxy-0.2.21-beta.jar` for Minecraft 26.3.**

## Installation (because it's slightly unusual):

1.  Use PrismLauncher
2.  Download roxy into the mods folder
3.  Download [lwjgl3ify](https://www.curseforge.com/minecraft/mc-mods/lwjgl3ify)
4.  Set instance to use Java 25+
5.  Download [Voxy 0.2.21-beta](https://modrinth.com/mod/voxy/version/5tsTC1sY) and place it in the mods folder
6.  After joining the world for the first time type `/roxy on`
7.  Profit

### If you aren't seeing any changes type `/roxy on` command in chat to turn it on.

**OpenGL is required.** Vulkan and other SDL-GPU
backends cannot run Roxy/Voxy's OpenGL renderer. Since 0.4.3, Roxy disables its
renderer on these backends and displays a message asking you to switch to OpenGL
and restart Minecraft.
When original voxy gets vulkan support, this mod will be updated to use it too.

## AI disclosure

This backport was mostly written with AI. If that's not your thing, don't use it. Despite that, the mod works, and is maintained. If you find any bugs, or find that your hardware is not supported, please report a bug.

## License

MIT. This does not relicense Voxy; Voxy remains All Rights Reserved and is not redistributed.
