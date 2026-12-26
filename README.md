# Portals

A Minecraft Paper plugin for creating custom portals that link to any world or dimension.

## Features

- Create portals with custom frame materials (obsidian, cobblestone, etc.)
- Link portals to any world
- Configurable portal sizes
- Custom ignition items
- Entity transformation support
- Exit portal generation

## Requirements

- Paper 26.2, 26.3 or 26.4.1
- Java 25 or newer
- [ProtocolLib](https://www.spigotmc.org/resources/protocollib.1997/), in a build that supports your server's Minecraft version

The jar is built against the Paper 26.2 API, which is what lets one jar load
on all three: Paper accepts a plugin built for an older API than the server
and refuses one built for a newer one. Version 1.1.0 has run on Paper 26.3.
On Paper 26.4.1 it has been boot-tested (it loads, creates its world and finds
its saved portals) but nobody has played on it there yet. Minecraft 26.4 and
Spigot have not been tried.

## Building

```bash
./apache-maven-3.9.12/bin/mvn package
```

The built JAR will be in `target/portals-*.jar`

## Installation

1. Drop `portals-*.jar` into your server's `plugins/` folder
2. Restart the server
3. Configure your custom portals in `plugins/Portals/Portals/`

## Creating Custom Portals

Portal configurations are stored as YAML files in `./plugins/Portals/Portals/` on your server.

### Example Configs

This repository includes example portal configs:

- **[example.yml](https://github.com/japherwocky/portals/blob/main/src/main/resources/Portals/example.yml)** - A comprehensive reference showing all available options with comments
- **[end_portal.yml](https://github.com/japherwocky/portals/blob/main/src/main/resources/Portals/end_portal.yml)** - A simple End Portal config linking to `world_the_end`
- **[resource_overworld.yml](https://github.com/japherwocky/portals/blob/main/src/main/resources/Portals/resource_overworld.yml)** - Cobblestone portal to a resource world

You can find these files in `src/main/resources/Portals/` in the source code.

To use these:
1. Copy the desired YAML file(s) to `./plugins/Portals/Portals/` on your server
2. Rename the file (the filename becomes the portal ID)
3. Edit the settings as needed
4. Run `/portals reload` or restart the server

### Quick Start

**1. Point a portal at a new world:**
Copy `resource_overworld.yml` to `plugins/Portals/Portals/resource_overworld.yml`
and set `World.Create: true` — Portals creates the world on the next boot or
`/portals reload`:

```yaml
World:
  Name: resource_world
  Create: true
```

**2. Build your portal:**
- Use cobblestone for the frame
- Ignite with flint and steel
- Step through to reach your resource world!

If you already manage worlds with another plugin, skip `World.Create` and
just set `World.Name` to the existing world.

### Portal Options

| Setting | Description |
|---------|-------------|
| `Portal.Frame.Material` | Material for portal frame (e.g., OBSIDIAN, COBBLESTONE) |
| `Portal.InsideMaterial` | Material inside the portal (e.g., NETHER_PORTAL, END_PORTAL) |
| `Portal.LighterMaterial` | Item to ignite the portal (e.g., FLINT_AND_STEEL, or "null" for any) |
| `World.Name` | Destination world name |
| `Options.AllowedWorlds` | Worlds where this portal can be built |

## Commands

- `/portals` - Open portal browser GUI (players) or show version info
- `/portals help` - List all commands
- `/portals info` - Show plugin version
- `/portals reload` - Reload all portal configurations (admin)
- `/portals worlds` - List world names for config (admin)
- `/portals portal [name]` - Show info about a portal (admin)
- `/portals clear <all/world/portal>` - Delete saved portals (admin)

## Configuration

Main config file: `plugins/Portals/config.yml`

Key settings:
- `searchRadius` - How far to search for portal frames
- `fallbackWorld` - Default destination for unknown portals
- `consumeItems` - Whether lighter items are consumed on use
