# Android Manifest & App Configuration

**File**: `app/src/main/AndroidManifest.xml`

## Application Attributes
- `android:allowBackup="true"`
- `android:dataExtractionRules="@xml/data_extraction_rules"`
- `android:fullBackupContent="@xml/backup_rules"`
- `android:icon="@mipmap/ic_launcher"`
- `android:roundIcon="@mipmap/ic_launcher_round"`
- `android:label="@string/app_name"` (`MEDIGO_Project`)
- `android:supportsRtl="true"`
- `android:theme="@style/Theme.MEDIGO_Project"`

## Activities
- **`.MainActivity`**: Exported launcher activity (`MAIN` / `LAUNCHER`) configured with `android:windowSoftInputMode="adjustResize"` and edge-to-edge rendering via `enableEdgeToEdge()`.
