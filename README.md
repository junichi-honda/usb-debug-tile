# USBデバッグ切り替えタイル

クイック設定タイルのタップでUSBデバッグをON/OFFします（Android 10以降）。

## 導入手順

1. 端末のUSBデバッグをONにしてPCへ接続し、インストールします。

   ```sh
   adb install -r dist/usb-debug-tile.apk
   ```

2. 権限を付与します。

   ```sh
   adb shell pm grant io.github.usbdebugtile android.permission.WRITE_SECURE_SETTINGS
   ```

3. 付与されたことを確認します。`granted=true` と出れば完了です。

   ```sh
   adb shell dumpsys package io.github.usbdebugtile | grep WRITE_SECURE_SETTINGS
   ```

4. クイック設定パネルの編集画面を開き、「USBデバッグ」タイルを追加します。

アンインストールして入れ直した場合は、手順2からやり直してください。

## ソースからのビルド

`local.properties` に `sdk.dir=<Android SDKのパス>` を書いて実行します。

```sh
./gradlew assembleRelease
cp app/build/outputs/apk/release/app-release.apk dist/usb-debug-tile.apk
```
