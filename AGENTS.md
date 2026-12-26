# AGENTS.md - Portals Plugin

## Project Overview

**Portals** is a Minecraft Paper server plugin that allows server administrators to create custom portal types that link to any world or dimension. Players can build custom portal frames using configurable materials (obsidian, cobblestone, etc.) that activate and teleport them to configured destination worlds.

## Technology Stack

### Build System
- **Maven** (3.9.12)
- **Maven Shade Plugin** - Creates uber-jar with all dependencies bundled

### Language & Runtime
- **Java** 25 (Temurin)

### Server Platform
- **Paper** - built against `paper-api` `26.2.build.123-stable`; both descriptors declare `api-version: '26.2'`
- **Minecraft versions**: listed for 26.2, 26.3 and 26.4.1 (`game-versions` in `.github/workflows/release.yml`). 1.1.0 has run on Paper 26.3 and been boot-tested on Paper 26.4.1; 26.4 is untested
- **Why 26.2**: Paper loads a plugin that declares an older API version than the server and refuses one that declares a newer one, so building against 26.2 is what lets one jar load on all three. Do not raise it without dropping the older versions from the list
- **Spigot** - not tested. `plugin.yml` is still shipped, but Paper reads `paper-plugin.yml` when both are in the jar

### Dependencies
| Dependency | Version | Purpose |
|------------|---------|---------|
| Paper API | 26.2.build.123-stable | Minecraft server API |
| ProtocolLib | 5.4.0 | Packet manipulation for portal rendering |
| Lombok | 1.18.40 | Code generation (annotations) |
| Metrics (bStats) | Built-in | Anonymous usage statistics |

### Project Structure
```
src/main/java/me/japherwocky/portals/
├── Portals.java              # Main plugin class
├── PortalsDebbuger.java       # Debug logging utility (typo in name)
├── PortalsUtils.java          # Utility methods
├── AxisOrFace.java            # Portal axis/face enumeration
├── addons/                    # Addon system for extensibility
│   ├── PortalsAddon.java
│   ├── PortalsAddonManager.java
│   └── ...
├── builder/                   # Portal creation GUI system
├── commands/                  # Command handlers
├── completePortal/            # Runtime portal instances
├── customportal/              # Portal type configurations
├── events/                    # Custom Bukkit events
├── gui/                       # GUI components
├── listener/                  # Event listeners
└── settings/                  # Configuration management

src/main/resources/
├── plugin.yml                 # Spigot plugin metadata
├── paper-plugin.yml           # Paper plugin metadata
└── Portals/                   # Example portal configs
    ├── example.yml
    ├── end_portal.yml
    └── resource_overworld.yml
```

## Configuration

### Plugin Metadata
- **Plugin ID**: `Portals`
- **Main Class**: `me.japherwocky.portals.Portals`
- **Version**: `revision` in `pom.xml` (1.1.1), filtered into both descriptors as `${project.version}`; the release workflow overrides it from the release tag

### Dependencies (from paper-plugin.yml)
- **Required**: ProtocolLib
- **Optional**: Multiverse-Core, WorldEdit, WorldGuard, Vault, BentoBox, IridiumSkyblock, SuperiorSkyblock2, Oraxen, ItemsAdder, CustomItems, ModelEngine, LightAPI, BetterPortals

### Portal Configuration
Portal types are defined as YAML files in `./plugins/Portals/Portals/` with options for:
- Frame material, inside material, ignition item
- Destination world
- Portal dimensions (min/max height/width)
- Exit portal generation
- Entity transformations
- Entity spawning within portals

## Quirks & Irregularities

### Code Issues
1. **Typo in class name**: `PortalsDebbuger` (double 'b') - used extensively throughout 53+ locations in the codebase

### Version Mismatches
1. **Modrinth listing is manual**: the `game-versions` list in `release.yml` is not derived from anything. Nothing fails when it drifts; an owner on an unlisted Minecraft version is just told the plugin does not support it. Add a version only after the plugin has run on it

### Architectural Decisions
1. **Uber-Jar Build**: Uses Maven Shade to bundle all dependencies into a single JAR
2. **Reflection-based Config**: `PortalsSettings.java` uses Java reflection to auto-generate config fields from class fields
3. **Deferred Portal Loading**: Portals load 1 tick after plugin enable to ensure all worlds are loaded first
4. **Static Instance Pattern**: Uses classic static singleton pattern (`Portals.getInstance()`)

## Building

```bash
# Using Maven directly
mvn clean package

# The built JAR will be in target/portals-<version>.jar (currently portals-1.1.1.jar)
```

## CI/CD

- GitHub Actions workflow: `.github/workflows/build.yml`
- Runs on push to main and pull requests
- Uses Maven 3.9.12 and Java 25 (Temurin)
- Uploads built JAR as artifact on pull requests
