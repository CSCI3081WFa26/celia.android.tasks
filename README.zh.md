<div align="right">
🌐
<a href="README.md">English</a>
|
<a href="README.zh.md">中文</a>
</div>

<div align="center">

<img src="assets/icon.png" alt="icon for this repo" style="width: 20%;">

<h1>
西莉亚清单
</h1>

[![GitHub Latest Release Version](https://img.shields.io/github/v/release/CSCI3081WFa26/zhan9303.android.tasks)](https://github.com/CSCI3081WFa26/zhan9303.android.tasks)
![GitHub Latest Release Date](https://img.shields.io/github/release-date/CSCI3081WFa26/zhan9303.android.tasks)
![GitHub All Releases](https://img.shields.io/github/downloads/CSCI3081WFa26/zhan9303.android.tasks/total)
![GitHub stars](https://img.shields.io/github/stars/CSCI3081WFa26/zhan9303.android.tasks?style=flat)
![GitHub forks](https://img.shields.io/github/forks/CSCI3081WFa26/zhan9303.android.tasks?style=flat)

Department of Computer Science & Engineering\
University of Minnesota

CSCI 3081W: Program Design and Development\
Professor Liia Butler

2026年12月12日

</div>

## 📋 概述

这个应用程序是一个简单高效的任务管理工具，旨在帮助用户组织日常活动。通过用户友好的界面和基本功能，它允许用户轻松创建、编辑和跟踪任务。

西莉亚用 💗 爱与魔法 🪄 创造

## ❇️ 优势

### 自适应主题
- 应用程序会根据系统设置自动调整其浅色和深色主题。

### 任务管理
- 创建、编辑和删除任务，甚至可以设置截止日期。

## 🖼️ 截图
<img src="assets/screenshot.jpeg" alt="App Screenshot" style="width: 40%;">

## ✅ 下载和安装

在 GitHub [[📦 Release]](https://github.com/CSCI3081WFa26/zhan9303.android.tasks/releases) 页面获取软件

GitHub [[🔧 Action]](https://github.com/CSCI3081WFa26/zhan9303.android.tasks/actions) 可以用来获取最新的开发版

## 📜 许可

[MIT License](LICENSE)

## 🛠️ 开发者指南

### ℹ️ 兼容性

- 目标 SDK: 36 (Android 16)
- 最低 SDK: 32 (Android 12L)

### 📂 仓库结构

```
.
├── .github
│   └── workflows
├── app
│   ├── build.gradle
│   └── src
│       ├── main
│       │   ├── AndroidManifest.xml
│       │   ├── java
│       │   │   ├── data
│       │   │   ├── ui
│       │   │   └── MainActivity.kt
│       │   └── res
├── assets
├── build.gradle
├── gradle.properties
├── README.md
├── README.zh.md
└── LICENSE

```

### 📚 技术栈

- 语言: Kotlin (用户界面) & Java (数据管理)
- 框架: Android SDK
- 用户界面: Jetpack Compose ([Material3](https://developer.android.com/jetpack/androidx/releases/compose-material3) & [MIUIX](https://compose-miuix-ui.github.io/miuix/))
- 数据库: Room
- 构建工具: Gradle
- 开发环境: IntelliJ IDEA with Android Plugin

### ▶️ 构建Apk

在 IntelliJ / Android Studio 中，点击顶部菜单栏的 Build > Generate App Bundles or APKs > Generate APK 来构建 Apk

## 🎉 鸣谢

- [MIUIX](https://compose-miuix-ui.github.io/miuix/)
- [Room](https://developer.android.com/jetpack/androidx/releases/room)
