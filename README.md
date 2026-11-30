# Infinite Item Duplicator (Minecraft 1.12.2)

A small Forge-compatible mod intended for Cleanroom 0.6.13-alpha.

## Features
- Adds the **Infinite Item Duplicator** block.
- Right-click opens a GUI with an input slot and a virtual output slot.
- Put an item in the input slot, then take copies from the output slot indefinitely.
- The source stack is not consumed when taking output items.
- Item NBT data is retained because output stacks are copied from the source `ItemStack`.
- The block's inventory is saved with the world.

## Recipe

```text
DDD
.D.
```

`D` = dirt (`minecraft:dirt`).

## Compatibility / build

This project uses the conventional Forge 1.12.2 API (`14.23.5.2860`) and Java 8 bytecode. Cleanroom 0.6.x aims to retain compatibility with Forge mods. It is intended for Minecraft 1.12.2 + Cleanroom 0.6.13-alpha; it has not been runtime-tested against your exact installation.

Build with a JDK 8 development environment and Gradle compatible with ForgeGradle 2.3:

```bash
gradle setupDecompWorkspace
gradle build
```

The resulting jar is in `build/libs/`. Install that jar in the instance's `mods` folder. Run the game itself with the Java version required by your Cleanroom installation (Cleanroom 0.6.13-alpha documentation lists Java 25+).

If ForgeGradle 2.3 fails under a newer JDK, run the build using JDK 8. This does not mean the resulting mod must run on Java 8; it targets Java 8 bytecode for the 1.12.2 mod API.
