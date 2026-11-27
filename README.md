# 香菜體字型預覽 App

這是一個 Android 字型預覽 App，內含 `app/src/main/assets/fonts/xiangcai.ttf`。

## 建置 APK

在 GitHub Actions 選擇 **Build Xiangcai Font Preview APK**，按 **Run workflow**。完成後在該次執行頁面的 Artifacts 下載 `xiangcai-font-preview-apk`，解壓後取得 `app-debug.apk`。

也可使用 Android Studio 開啟此資料夾並執行 `assembleDebug`。

## 重要限制

本專案是 App 內字型預覽，不會安裝或套用成 Samsung One UI 的系統字型。Android/Samsung 系統字型套用方式依裝置、系統版本與官方支援機制而異；此 APK 不會修改系統設定或繞過安全機制。

字型隨附授權檔 `OFL.txt`，請依授權條款使用及再散布。
