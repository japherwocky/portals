# Portals v1.1.1 Release Notes

## Fixes

### `/portals info` from the console
Running `portals info` (or plain `portals`) from the server console threw a
`ClassCastException` and put a stack trace in the log. The command tried to
open the portal browser, which is an inventory screen, for a sender that is
not a player. The console now gets one line instead:

```
[Portals] Version 1.1.1 - the portal browser only opens for players in game.
```

Nothing changes for a player: the command still opens the portal browser.

### `plugin.yml` matches `paper-plugin.yml`
`plugin.yml` still said version 1.0.0 and API version 1.20. It now carries
the same version and `api-version` as `paper-plugin.yml`. Paper reads
`paper-plugin.yml`, so this changes nothing on a Paper server.

## Compatibility

- Listed for **Minecraft 26.2, 26.3 and 26.4.1** on Paper, with **Java 25+**.
  1.0.1 and 1.1.0 were listed for 26.2 only.
- Built against the Paper 26.2 API, which is what lets one jar load on all
  three. 1.1.0 ran on Paper 26.3 and was boot-tested on 26.4.1.
- Tested for this release: the console commands `portals info`,
  `portals worlds` and `portals help` on a test server running Paper 26.4.1.
  No player joined that server, so nothing in game was re-tested.
- Minecraft 26.4 and Spigot are untested.
- Still requires ProtocolLib
- No config changes required

## Installation

1. Download `portals-1.1.1.jar`
2. Replace the old jar in your server's `plugins/` folder
3. Restart your server

---

For full configuration documentation, see [docs/PORTALS.md](docs/PORTALS.md)
