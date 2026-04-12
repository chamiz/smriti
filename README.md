# Smriti — Copilot Memory Plugin for IntelliJ IDEA

> स्मृति (smriti) — Sanskrit / Hindi for *remembrance*

Smriti gives GitHub Copilot persistent memory across sessions by maintaining a structured **memory bank** and automatically injecting it into copilot-instructions.md on every project open and every update.

## Features

| Feature | Description |
|---|---|
| 🧠 Memory Bank | Persistent context in `memory-bank/` — survives session resets |
| 🔄 Auto-inject | Updates copilot-instructions.md on every change |
| 📋 Decision Log | Timestamped architectural decisions with rationale |
| 🔍 Pattern Tracker | Active design patterns and conventions |
| 📊 Progress Board | Done / Doing / Next for current sprint focus |
| ⌨️ Shortcuts | `Ctrl+Alt+Shift+M/D/K` for all core actions |

## Requirements

- **JDK 21** (matches the JetBrains runtime used by recent IDEA builds)
- **Target IDE:** IntelliJ IDEA **2024.3.x** Community Edition (see build.gradle.kts — `intellijIdeaCommunity(...)`)

## Quick Start

1. **Build the plugin**:
   ```powershell
   .\gradlew.bat buildPlugin
   ```

2. **Install to IntelliJ**:
   - In IntelliJ IDEA: **Settings → Plugins → ⚙ → Install Plugin from Disk**
   - Select smriti-1.0.0.zip

3. **Restart IntelliJ IDEA**

4. **Open the plugin: View → Tool Windows → Smriti**

## Documentation

- **[Getting Started Guide](docs/getting-started.md)** — Quick onboarding and first steps  
- **[Use Cases & Scenarios](docs/use-cases.md)** — Real-world examples and workflows
- **[Best Practices](docs/best-practices.md)** — Tips for effective memory management
- **[FAQ & Troubleshooting](docs/faq.md)** — Common questions and solutions

## Installation

### For End Users

1. Download the latest plugin distribution (or build it yourself with `.\gradlew.bat buildPlugin`)
2. In IntelliJ IDEA: **Settings → Plugins → ⚙ → Install Plugin from Disk**
3. Select the ZIP file and restart the IDE
4. Open **View → Tool Windows → Smriti** to get started

### Project Structure

```
memory-bank/              ← Your persistent context (files)
  activeContext.md        ← Current focus area
  decisionLog.md          ← Architectural decisions
  systemPatterns.md       ← Design patterns in use
  progress.md             ← Done / Doing / Next
  projectBrief.md         ← Project overview

.smriti/
  state.json              ← Machine state (auto-managed)

.github/
  copilot-instructions.md ← Auto-updated by plugin
```

## Usage

1. Open any project in IntelliJ IDEA
2. Open **View → Tool Windows → Smriti**
3. Use the four tabs:
   - **Focus** — Your current task (editable)
   - **Decisions** — Why you chose certain approaches (editable)
   - **Progress** — Done/Doing/Next board (editable)
   - **Patterns** — Design patterns in use (editable)

Click **Save & Inject to Copilot** to push context to your Copilot chat. 

**See the [Documentation](#documentation) section for detailed guides, workflows, and best practices.**

## Keyboard Shortcuts

| Action | Shortcut |
|---|---|
| Update Focus | `Ctrl+Alt+Shift+M` |
| Log Decision | `Ctrl+Alt+Shift+D` |
| Show Memory | `Ctrl+Alt+Shift+K` |

These shortcuts are designed to avoid conflicts with IntelliJ IDEA's default keymap. To customize them: **Settings → Keymap** → search for "Smriti"

## Development

### Setup

- **JDK 21** required (matches IntelliJ IDEA 2024.3.x runtime)
- **IntelliJ IDEA 2024.3.x Community Edition**
- The repo includes the **Gradle wrapper** (gradlew / gradlew.bat)

### Build

```powershell
# Build the plugin
.\gradlew.bat buildPlugin

# Output: build/distributions/smriti-1.0.0.zip
```

### Tests

```powershell
# Run all tests
.\gradlew.bat test
```

Unit tests cover core logic (e.g., merging the Smriti block into copilot-instructions.md). 

**Note:** Gradle attaches the **IntelliJ test classpath**, so you may see harmless log lines like `Layout component 'org.jetbrains.plugins.emojipicker'...` while the IDE distribution is resolved — this is normal and comes from the platform layout, not this plugin.

### Build Notes

- **`buildSearchableOptions`** is disabled in build.gradle.kts for fast builds. Re-enable if you add plugin Settings UI that must appear in **Settings → search**.
- **`instrumentationTools()`** was removed — it's deprecated in current IntelliJ Platform Gradle Plugin versions.
- **Compatibility:** `since-build` is set to **243** (IntelliJ IDEA 2024.3) via `patchPluginXml`. Plugin version matches the Gradle `version` property.

### Internal Development

- **Paths**: `com.testtactix.smriti.io.SmritiPaths` centralizes paths (`.smriti`, `memory-bank`, copilot-instructions.md)
- **Notifications**: `com.testtactix.smriti.util.SmritiNotifications` shows balloons for errors
- **Changelog**: Maintain CHANGELOG.md for release notes; packaged plugin.xml points to it
- **CI:** build.yml runs `test` and `buildPlugin` on push/PR

## Contributing

We welcome contributions to Smriti! To contribute:

1. Fork the repository on GitHub.
2. Create a feature branch from `main`.
3. Make your changes and ensure tests pass:
   ```powershell
   .\gradlew.bat test
   ```
4. Build the plugin:
   ```powershell
   .\gradlew.bat buildPlugin
   ```
5. Submit a pull request with a clear description of your changes.

For bug reports or feature requests, please open an issue on GitHub.

## Initialising a new project

Copy the memory-bank-templates files to `memory-bank/` in your project root and fill in `projectBrief.md`. Smriti will load it on next project open.

```bash
cp memory-bank-templates/* your-project/memory-bank/
# Then edit your-project/memory-bank/projectBrief.md
```

## Author

Developed by TestTactix Team (hello@testtactix.com).