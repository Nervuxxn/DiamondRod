# DiamondRod

A Paper plugin for Minecraft Java **26.3** that adds a special fishing rod. Everything you reel in with it turns into diamonds.

## Install
1. Download the jar from the **Actions** tab (latest run → Artifacts) or from **Releases**.
2. Drop it in your server's `plugins/` folder (Paper 26.3, Java 25).
3. Restart the server.

## Usage
| Command | Permission | Description |
|---|---|---|
| `/diamondrod give [player]` | `diamondrod.give` (op) | Gives the Diamond Rod |
| `/diamondrod reload` | `diamondrod.reload` (op) | Reloads `config.yml` |

`diamondrod.use` (default: everyone) lets a player's rod actually produce diamonds.

## Config
See `plugins/DiamondRod/config.yml`: diamonds per catch (min/max), unbreakable toggle, rod name and lore (MiniMessage).

## Build
```
mvn package
```
The jar ends up in `target/`. Requires JDK 25.

## Publish a release
```
git tag v1.0.0
git push origin v1.0.0
```
The workflow builds the jar and attaches it to a GitHub Release.
