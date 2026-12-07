# DavGodapple

<img src="assets/dav-godapple-icon.webp" width="96" height="96" alt="DavGodapple icon">

Tune the Regeneration effect from enchanted golden apples without changing other vanilla apple effects.

| Build detail | Value |
| --- | --- |
| Release version | `1.1.1` |
| Compile target | Paper / Minecraft Java 26.2 (Paper API build 135), Java 25 |
| Bukkit plugin ID | `AbyssalDominionGodapple` |

**DavGodapple** is the public display name. The Bukkit plugin ID, data directory, commands, and permission nodes keep their existing names. The compile target is not a claim of runtime coverage on other Paper versions or Folia.

## Install or upgrade

1. Download [`DavGodapple-1.1.1.jar`](https://github.com/simpolXD/Godapple/releases/latest), or build this source with Maven on JDK 25: `mvn clean verify`. The source build outputs `target/abyssaldominion-godapple-1.1.1.jar`.
2. Stop the server, back up the previous JAR and `plugins/AbyssalDominionGodapple/`, and replace the old JAR in `plugins/`. Leave the data directory in place; do not leave two copies of the plugin JAR installed.
3. Start Paper, check that the plugin enables, and edit the generated files in `plugins/AbyssalDominionGodapple/`. Test in staging before replacing a production copy.

## Configure regeneration

Edit `config.yml`:

```yaml
regeneration:
  enabled: true
  amplifier: 2
  duration-seconds: 30
```

The amplifier is zero-based: `2` is Regeneration III. Use `/adgodapple reload` with `abyssaldominion.godapple.reload` to apply the settings; invalid YAML retains the previous valid configuration. `/adgodapple version` uses `abyssaldominion.godapple.version`. Test by eating an enchanted golden apple in a staging world.

No external plugin is required. The runtime descriptor includes soft dependencies on PlaceholderAPI and DavFoodEffects under its legacy runtime name. To avoid competing rules, configure only one plugin to control enchanted-apple Regeneration.

## Roll back

Stop Paper and restore the previous JAR and matching data-folder backup, then restart and check the console. Keep separate world and economy backups if your test changes those systems.

See [CHANGELOG.md](CHANGELOG.md) for the source-version notes.
