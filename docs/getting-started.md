# Getting Started with Smriti

Welcome! This guide will get you up and running with Smriti in about 5 minutes.

## What is Smriti?

Smriti is a memory plugin for GitHub Copilot in IntelliJ IDEA. It maintains a persistent memory of your project so that Copilot remembers important context, decisions, and patterns across sessions — without you having to explain everything repeatedly.

**Think of it as:** A notebook that travels with your code and helps Copilot understand your project better.

## Installation

1. **Download** the plugin from the [Releases page](https://github.com/chamiz/smriti/releases) or build it yourself
2. In IntelliJ IDEA: **Settings → Plugins → ⚙️ → Install Plugin from Disk**
3. Select the plugin ZIP file
4. **Restart IntelliJ IDEA**
5. You'll see **🧠 Smriti** in the right dock panel

## Your First 3 Steps

### Step 1: Set Your Current Focus (1 minute)

1. Open the Smriti tool window (right dock)
2. Click the **Focus** tab
3. Enter what you're working on right now:
   ```
   Fixing bug #123: Database connection timeout in UserService
   ```
4. Click **Save & Inject to Copilot**

✅ Done! The next time you chat with Copilot, it will remember you're working on this issue.

### Step 2: Log Your First Decision (2 minutes)

Decisions are the **why** behind your code. Log them when you make important architectural choices.

1. Click the **Decisions** tab
2. Click **+ Log New Decision**
3. Fill in:
   - **Summary**: `Use repository pattern instead of direct database calls`
   - **Detail**: `Improves testability and allows easy switching between database implementations in the future`
   - **Tags** (optional): `architecture, refactoring`
4. Click **OK**

✅ Done! This decision is now part of your project memory.

### Step 3: See It in Action

1. Open a Copilot chat within IntelliJ
2. Ask Copilot something about your code:
   ```
   "Based on our project context, should we refactor this service?"
   ```
3. Notice how Copilot references your recent decisions and current focus

✅ That's it! You're now using Smriti effectively.

## What Gets Saved?

When you save details in Smriti, they're stored in two places:

- **`.smriti/state.json`** — Machine-readable memory (JSON format)
- **`memory-bank/` folder** — Human-readable files that you can commit to Git:
  - `activeContext.md` — Your current focus
  - `decisionLog.md` — All logged decisions
  - `systemPatterns.md` — Patterns you've defined
  - `progress.md` — Your Done/Doing/Next tasks

Since these are just text files, they travel with your Git repository and your team can access them too.

**Note:** You can edit `memory-bank/` files directly in your editor to clean up old items. Smriti will read them next time you open the project.

## The Four Tabs Explained

| Tab | Purpose | When to Use | Editable? |
|---|---|---|---|
| **Focus** | What you're working on right now | Every time you switch tasks | ✅ Yes |
| **Decisions** | Why you chose certain approaches | After making architectural decisions | ✅ Yes (add only) |
| **Progress** | View done items, current work, next tasks | During standup or reviews | ✅ Yes |
| **Patterns** | Design patterns your project uses | When defining conventions | ✅ Yes (add only) |

## Keyboard Shortcuts

| Action | Shortcut |
|---|---|
| Update Focus | `Ctrl+Alt+Shift+M` |
| Log Decision | `Ctrl+Alt+Shift+D` |
| Show Memory | `Ctrl+Alt+Shift+K` |

## Next Steps

- 📖 Read **[Use Cases & Scenarios](use-cases.md)** to see how others use Smriti
- 💡 Check **[Best Practices](best-practices.md)** for tips on logging effectively
- ❓ Visit **[FAQ & Troubleshooting](faq.md)** if you hit any issues

---

**That's it!** You now have a persistent memory for your Copilot. Keep it updated as you work, and watch how much better Copilot understands your project.
