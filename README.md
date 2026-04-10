# TuDu — Список дел и задач 📋

<p align="center">
  <img src="art/ic_launcher.png" width="120" alt="TuDu Logo"/>
</p>

<p align="center">
  <b>Простое и удобное приложение для планирования задач и списков дел</b><br/>
  Без рекламы • Работает офлайн • Открытый исходный код
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-green.svg"/>
  <img src="https://img.shields.io/badge/Min%20SDK-26-blue.svg"/>
  <img src="https://img.shields.io/badge/Kotlin-2.1.10-purple.svg"/>
  <img src="https://img.shields.io/badge/Jetpack%20Compose-1.7.8-orange.svg"/>
  <img src="https://img.shields.io/badge/License-Apache%202.0-lightgrey.svg"/>
</p>

<p align="center">
  <a href="https://www.rustore.ru/catalog/app/com.tudu.android.mylist">
    <img src="https://img.shields.io/badge/Скачать%20в-RuStore-blue?style=for-the-badge" alt="Скачать в RuStore"/>
  </a>
</p>

---

## 📲 Демо-версия

Приложение доступно для скачивания в **RuStore**:

👉 [https://www.rustore.ru/catalog/app/com.tudu.android.mylist](https://www.rustore.ru/catalog/app/com.tudu.android.mylist)

---

## 📱 Скриншоты

<p align="center">
  <img src="art/scr1.jpg" width="180" alt="Главный экран"/>
  <img src="art/scr2.jpg" width="180" alt="Тёмная тема"/>
  <img src="art/scr3.jpg" width="180" alt="Настройки"/>
  <img src="art/scr4.jpg" width="180" alt="Календарь"/>
  <img src="art/scr5.jpg" width="180" alt="Списки"/>
</p>

---

## ✨ Возможности

- 📋 **Группы** — папки для организации списков
- 📝 **Списки** — коллекции задач с цветовой маркировкой
- ✅ **Задачи** — с датой, временем, напоминанием и шагами
- 🔔 **Напоминания** — не пропустите важное дело
- 🔁 **Повторяющиеся задачи** — ежедневно, еженедельно, ежемесячно
- 📅 **Календарь** — наглядный вид задач по дням
- 🔍 **Поиск** — быстрый поиск по всем задачам
- 🌙 **Тёмная тема** — поддержка светлой и тёмной темы
- 🌍 **Несколько языков** — русский и другие языки
- 📵 **Офлайн** — работает полностью без интернета
- 🚫 **Без рекламы** — никаких баннеров и всплывающих окон

---

## 🛠 Технологии

| Технология | Описание |
|-----------|----------|
| [Kotlin](https://kotlinlang.org/) | Основной язык разработки |
| [Jetpack Compose](https://developer.android.com/jetpack/compose) | UI фреймворк |
| [Room](https://developer.android.com/training/data-storage/room) | Локальная база данных |
| [Hilt](https://dagger.dev/hilt/) | Dependency Injection |
| [DataStore](https://developer.android.com/topic/libraries/architecture/datastore) | Хранение настроек |
| [Coroutines + Flow](https://kotlinlang.org/docs/coroutines-overview.html) | Асинхронная работа |
| [Navigation Compose](https://developer.android.com/jetpack/compose/navigation) | Навигация |
| [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel) | Архитектура MVVM |

---

## 🏗 Архитектура

Проект построен на основе **MVVM** архитектуры с чистым разделением слоёв:

```
app/
├── features/          # Экраны и бизнес-логика
│   ├── dashboard/     # Главный экран
│   ├── todo/          # Списки, задачи, шаги
│   ├── setting/       # Настройки
│   └── ...
├── foundation/        # Общие компоненты
│   ├── datasource/    # Room DB, DataStore
│   ├── uicomponent/   # Переиспользуемые UI компоненты
│   └── ...
├── model/             # Модели данных
└── runtime/           # Навигация, Application
```

---

## 🚀 Сборка проекта

### Требования
- Android Studio Hedgehog или новее
- JDK 17+
- Android SDK 26+

### Шаги

1. Клонируй репозиторий:
```bash
git clone https://gitverse.ru/danlarin/TuDu.git
```

2. Открой проект в Android Studio

3. Нажми **Run** или собери APK через:
```
Build → Generate Signed Bundle/APK
```

---

## 💜 Поддержать проект

TuDu — бесплатное приложение без рекламы. Если проект вам нравится — вы можете поддержать его развитие:

**[💜 Задонатить на YooMoney](https://yoomoney.ru/fundraise/1GV365N919A.260405)**

---

## 📄 Лицензия

```
Copyright 2024 TuDu

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0
```

---

## 🙏 Благодарности

Проект основан на [Compose-ToDo](https://github.com/wisnukurniawan/Compose-ToDo) by [@wisnukurniawan](https://github.com/wisnukurniawan)

---

<p align="center">Сделано с ❤️ для удобного планирования дел</p>