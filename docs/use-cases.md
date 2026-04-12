# Use Cases & Scenarios

Real-world examples of how to get the most from Smriti.

---

## Scenario 1: Onboarding a New Developer

**The Problem:** Your new team member joins and spends a day asking "why is the code structured this way?" over and over.

**The Smriti Solution:**

1. **Your team has already logged decisions** in Smriti:
   - Why you chose microservices over monolith
   - Why you use PostgreSQL instead of MongoDB
   - Key architectural patterns (Repository, Dependency Injection, etc.)

2. **New dev opens the project** → Smriti memory is already there in `memory-bank/`
3. **New dev reads `decisionLog.md`** → Understands the trade-offs behind the architecture
4. **New dev chats with Copilot** → Copilot references these decisions when helping with code
5. **Result:** Dev is productive in hours instead of days

**What to have logged:**
- Key architectural decisions
- Why you chose certain libraries/frameworks
- Common patterns the team uses
- Performance constraints

---

## Scenario 2: Refactoring Old Code

**The Problem:** You're refactoring a 6-month-old service. You've forgotten why certain patterns were used. Copilot suggests changes that break assumptions made at the time.

**The Smriti Solution:**

1. **Before you refactor**, check your decision log: "Why did we use that pattern?"
2. **Set your focus:** `Refactoring UserAuthService - maintaining compatibility with OAuth2 flow`
3. **Chat with Copilot:** "Here's what I want to refactor, but we need to keep OAuth2 compatibility"
4. **Copilot remembers** this constraint from your focus and decision history
5. **Result:** Better suggestions that don't break hidden requirements

**What to have logged:**
- Constraints and trade-offs
- Why specific libraries are used
- Performance requirements
- Security considerations

---

## Scenario 3: Returning After Time Away

**The Problem:** You take a 2-week vacation, come back, and have no idea what you were working on or why.

**The Smriti Solution:**

1. **Open the Smriti window** → Right there: Progress tab showing what's Done/Doing/Next
2. **Click the Decisions tab** → Last 5 decisions are listed chronologically
3. **Check the Focus area** → Your last focus context is still there
4. **Resume work immediately** → Copilot has all the context without you re-explaining

**What to maintain:**
- Progress (edit in UI or directly in `memory-bank/progress.md`)
- Focus updates (when starting a new task)
- Decisions from recent work

---

## Scenario 4: Preventing Design Regressions

**The Problem:** Junior developer writes code that works but violates a pattern your team agreed on. You have to review and send it back.

**The Smriti Solution:**

1. **You've documented patterns** in Smriti: "Use Dependency Injection for all services"
2. **When junior dev codes**, they ask Copilot: "How should I structure this new service?"
3. **Copilot references your patterns** from memory-bank/systemPatterns.md
4. **Result:** Code follows conventions before review, less back-and-forth

**What to have logged:**
- Design patterns you use (Singleton, Factory, Repository, etc.)
- Naming conventions
- Test conventions
- Code organization rules

**Maintenance:** Remove patterns from `memory-bank/systemPatterns.md` directly if they're no longer in use

---

## Scenario 5: Cross-Team Knowledge Sharing

**The Problem:** Backend team uses one pattern, frontend team uses another. They want to align but don't know what each other is doing.

**The Smriti Solution:**

1. **Each team's memory is in Git** → Can be reviewed, compared
2. **Meeting:** "Let's look at both teams' decisions and patterns"
3. **Both sides see:** The reasoning behind each team's choices
4. **Result:** Informed decision to standardize or keep specialized approaches

**What to share:**
- Architectural decisions
- Key patterns
- Tech stack justification
- Performance / security constraints

---

## Scenario 6: Explaining Your Code to Copilot (Most Common)

**The Problem:** You describe your code to Copilot repeatedly. "We use the repository pattern, we write tests first, we cache aggressively..."

**The Smriti Solution:**

1. **Set once:** Log your patterns, decisions, architecture
2. **Every conversation:** Copilot has this context automatically
3. **Result:** Copilot suggests code that already follows your conventions

**Example:**

Without Smriti:
```
You: "Can you write a user service? We use the repository pattern, 
dependency injection, and write tests first."
```

With Smriti:
```
You: "Can you write a user service?"
Copilot: "Based on your project memory, I'll:
- Use the Repository pattern (you logged this)
- Inject dependencies (from your patterns)
- Write tests first (from your patterns)
- Use PostgreSQL (from your decisions)"
```

---

## When NOT to Use Smriti

- **Solo projects with no future maintenance** — Not worth the effort
- **Throwaway code / prototypes** — Memory only helps if you revisit
- **Very simple projects** — "Decide once at the start, never change" doesn't need memory
- **If your team never logs decisions** — Stale memory is worse than no memory

---

## Quick Wins to Start With

1. **Log 3-5 founding decisions** when you create a new project
2. **Update focus when you switch tasks** (takes 10 seconds)
3. **Log decisions after architecture meetings** (while they're fresh)
4. **Share the memory-bank folder** with your team in Git

---

## Next Steps

- 📖 [Best Practices](best-practices.md) — How to log effectively
- ❓ [FAQ](faq.md) — Troubleshooting and common questions
- 🚀 [Getting Started](getting-started.md) — Back to the basics

