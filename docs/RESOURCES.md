# Android Resources Overview

All Android XML and drawable resources live under `app/src/main/res/`.

## Values (`res/values/`)
- **`strings.xml`**: Defines `app_name` (`MEDIGO_Project`).
- **`themes.xml`**: Defines `Theme.MEDIGO_Project` inheriting from `android:Theme.Material.Light.NoActionBar`.
- **`colors.xml`**: Holds base XML color tokens (`purple_200`, `purple_500`, `purple_700`, `teal_200`, `teal_700`, `black`, `white`).

## Icons & Drawables
- **`drawable/` & `mipmap-*/`**: Adaptive launcher icon foreground/background vectors and density-specific `ic_launcher.webp` / `ic_launcher_round.webp` assets (`mdpi` through `xxxhdpi`).

## Backup & Data Extraction (`res/xml/`)
- **`backup_rules.xml`**: Auto Backup rules placeholder for `<full-backup-content>`.
- **`data_extraction_rules.xml`**: Android 12+ cloud backup and device transfer rules (`<data-extraction-rules>`).
