# Best Practices

How to use Smriti effectively without it becoming a burden.

---

## 1. Be Specific, Not Verbose

### ❌ Too Vague
- Focus: "Working on authentication"
- Decision: "Improved performance"

### ✅ Just Right
- Focus: "Fixing JWT token expiration issue in OAuth2 flow - maintaining backward compatibility"
- Decision: "Switched from in-memory caching to Redis to handle 10k concurrent users"

**Why:** Vague memory is useless. Specific memory helps Copilot give targeted suggestions.

---

## 2. Update Focus When You Switch Tasks

**Not:** Log focus once a week  
**But:** Update it when you truly switch contexts

```
Morning:  "Fixing payment retry logic (bug #542)"
Afternoon: "Refactoring user profile service for performance"
```

**Why:** Copilot's suggestions are wrong if it thinks you're still working on old code.

---

## 3. Log Decisions When They're Fresh

**Don't wait until the end of the week.** Log right after:
- Architecture meetings
- High-impact design choices  
- Selection of new library/framework
- Performance optimization choices

Log immediately with details still clear.

---

## 4. Focus on Decisions, Not Tasks

### ❌ As Decisions
- "Wrote unit tests for UserService"
- "Fixed typo in comment"
- "Merged PR #123"

### ✅ As Decisions  
- "Unit tests will be required for >80% coverage (why: catch regressions early)"
- "Using async/await over callbacks (why: readability + error handling)"
- "PostgreSQL instead of MongoDB (why: strong schema + ACID guarantees)"

**Why:** Copilot needs the *why*, not the *what*. Tasks are ephemeral; decisions shape code.

---

## 5. Use Tags Strategically

Tags help you (and Copilot) filter relevant decisions later.

### Good Tag Examples:
- `architecture` — Major design choices
- `performance` — Optimization decisions
- `security` — Security trade-offs
- `external-dependency` — Library/framework choices
- `refactoring` — Large structural changes
- `database` — Schema/query decisions

### Less Useful:
- `important` — Too vague
- `todo` — Tasks, not decisions
- `bug` — Tasks, not strategy

**Tip:** Use 1-3 tags per decision. More is noise.

---

## 6. Keep Pattern Descriptions Concise

### ❌ Too Long
```
Our team uses the Repository pattern because it provides an 
abstraction layer between the data access layer and the business 
logic layer, and it helps with unit testing by allowing us to mock 
the data source, and it also provides a single point of change if 
we ever need to switch databases...
```

### ✅ Concise
```
Repository Pattern: Abstracts data access layer. 
Enables easy mocking in tests and database switching.
```

**Why:** Copilot reads and summarizes these. Shorter is better.

---

## 7. Review Your Memory Quarterly

Once a quarter, open `memory-bank/decisionLog.md` directly and:

- Remove decisions no longer valid
- Add `[DEPRECATED - Q2 2025]` prefix to aging decisions you want to keep for history
- Remove patterns from `memory-bank/systemPatterns.md` if no longer in use
- Check if you're missing new decisions

**Why:** Stale memory is worse than no memory. Outdated decisions mislead Copilot. Since there's no UI archiving yet, manual edits work best.

---

## 8. Involve Your Team

### At Sprint Planning:
- Update Progress board together
- Decide what "Done" means for a sprint

### After Architecture Review:
- One person logs the decision
- Share it with the team immediately
- Let them add context in comments

### Before Onboarding New Dev:
- Walk them through `memory-bank/` together
- New dev reads, and may suggest additions

**Why:** Shared memory is way more useful than personal memory.

---

## 9. Practical Decision Format

Use this simple template:

```
**Summary:** [One line decision]

**Rationale:** [Why you chose this]

**Alternative Considered:** [What else you considered]

**Trade-offs:** [What you gave up]

**Tags:** architecture, performance (or whatever applies)
```

### Example:
```
**Summary:** Use async/await instead of callbacks for all async operations

**Rationale:** More readable, cleaner error handling with try/catch, 
easier to debug stack traces

**Alternative:** Callbacks (simpler for simple cases), Promises (more verbose)

**Trade-offs:** Requires Node 7.6+, slightly slower in some micro-benchmarks 
(negligible in practice)

**Tags:** architecture, code-style
```

---

## 10. Don't Overthink It

**Smriti is a memory aid, not a wiki.**

- ✅ Log the decision
- ❌ Don't write 500-word justifications
- ✅ Update focus when switching tasks  
- ❌ Don't update focus every 15 minutes
- ✅ Add patterns you actually use
- ❌ Don't enumerate every micro-decision

**Why:** The goal is to *help Copilot and your team*, not to write documentation.

---

## 11. Commit Memory to Git

Add `memory-bank/` to your Git repository:

```bash
git add memory-bank/
git commit -m "doc: Architecture decisions and patterns"
```

**Benefits:**
- Changes are tracked with your code
- Team can see when decisions were made
- New developers have instant context
- Easy to revert if needed

---

## 12. What NOT to Log

### ❌ Don't Log:

- Daily tasks ("Wrote tests for module X")
- Bug fixes ("Fixed crash in login")
- Personal preferences ("I like clean code")
- Temporary workarounds ("Hack to fix CI, remove ASAP")
- Meeting notes (Keep those in a wiki, not here)
- Outdated decisions (Edit `memory-bank/decisionLog.md` directly to remove them)

### ✅ Do Log:

- Strategic choices (Why MongoDB over SQL)
- Architectural patterns (Why DI before Singletons)
- Constraints (Why we can't use external APIs)
- Tech stack justification (Why React vs Vue)

---

## Quick Checklist

Before logging a decision, ask:

- [ ] Will future developers find this decision useful?
- [ ] Does it explain the *why*, not the *what*?
- [ ] Is it one sentence summary + 1-2 sentences detail?
- [ ] Could Copilot use this to write better code?
- [ ] Is it current/still valid?

If yes to all → log it!

---

## Examples of Good Decisions

**✅ Good:**
```
Repository Pattern: All data access through repositories. 
Enables testing and future database switching.
```

**✅ Good:**
```
Cache Strategy: Redis for user sessions, in-memory for config. 
Redis for shared state, in-memory for fast startup.
```

**✅ Good:**
```
Error Handling: Throw typed exceptions, never silent failures. 
Allows callers to handle specific errors, easier debugging.
```

---

## Next Steps

- 🚀 [Getting Started](getting-started.md) — Set up your first memory
- 📖 [Use Cases](use-cases.md) — See how others do it
- ❓ [FAQ](faq.md) — Troubleshooting

