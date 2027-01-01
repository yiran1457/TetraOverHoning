TetraOverHoning
=======

Build with JDK 21 for Minecraft 1.21.1, NeoForge 21.1.267 and Tetra 7.0.0.

Gradle wrapper is pinned to 9.4.1 (`gradle-9.4.1-bin.zip`).

Place `TetraModifyCore-7.0.0-1.0.10.jar` in `libs/` and run `./gradlew build`.
Gradle resolves Tetra and mutil from CurseMaven.

To use local dependencies, run `./gradlew build -PlocalModsDir="/path/to/mods"`.
The directory must contain `TetraModifyCore-7.0.0-1.0.10.jar`,
`tetra-1.21.1-7.0.0.jar` and `mutil-1.21.1-7.0.1.jar`.

Mapping Names:
============
The MDK is configured to use the official mapping names from Mojang for methods and fields 
in the Minecraft codebase. These names are covered by a specific license. All modders should be aware of this
license. For the latest license text, refer to the mapping file itself, or the reference copy here:
https://github.com/NeoForged/NeoForm/blob/main/Mojang.md

Additional Resources: 
==========
Community Documentation: https://docs.neoforged.net/  
NeoForged Discord: https://discord.neoforged.net/
