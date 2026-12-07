# DavGodapple changelog

## 1.1.1

- Do not apply regeneration when a consume event is canceled.
- Publish as DavGodapple; existing Bukkit plugin identifiers and data paths do not change.

## Source version 1.1.0

- Configure enchanted golden apple Regeneration level and duration.
- Configuration reload failures are reported to the caller; invalid settings leave the last valid runtime settings active.

## Verification

The exact release JAR enabled and handled console version and reload operations on isolated Paper 26.2 build 134 / Java 25, alongside PlaceholderAPI, Vault and LuckPerms. Unit regressions passed; this was a bounded check, not a production-load guarantee.
