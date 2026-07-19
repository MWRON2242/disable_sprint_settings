# Disable Sprint Settings

Disable Sprint Settings is a Minecraft Forge mod for Minecraft 1.20.1 that
disables player sprinting on both the client and server.

## Features

- Blocks player sprint requests on both sides.
- Clears sprinting again during player ticks as a compatibility fallback.
- Uses strict network protocol matching so clients and servers must run the
  same mod protocol.
- Does not affect non-player entity sprinting behavior.

## Environment

- Minecraft: 1.20.1
- Forge: 47.4.10
- Java: 17
- Mod id: `disable_sprint_settings`

## Build

Install Java 17, then run:

```powershell
.\gradlew.bat build
```

The built jar is generated under:

```text
build/libs/disable_sprint_settings-1.0.0.jar
```

For multiplayer, install the same jar on both the server and every client.

## License

This project is released under the `Disable Sprint Settings Non-Commercial
Share-Alike License`.

You may download, inspect, decompile, modify, build, and redistribute this mod
for non-commercial purposes. Publicly distributed modified versions or rebuilt
binaries must provide their complete corresponding source code and use the same
license. Commercial use, commercial redistribution, paid forks, paid modpack
distribution, paid server-exclusive distribution, and selling modified builds
are not permitted without explicit written permission from the project owner.

The original Forge MDK license text is preserved in `LICENSE.txt`.
