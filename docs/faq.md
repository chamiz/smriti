# FAQ & Troubleshooting

**Q: How do I know if Copilot is actually using my memory?**

A: Open Copilot chat and ask something like:
```
"Based on our project memory, what patterns should I follow for new services?"
```

Copilot will reference your decisions and patterns if it's working. Also check `.github/copilot-instructions.md` — there should be a "Smriti — Active Project Memory" block showing your context.

---

**Q: I logged a decision but it's not showing up anywhere. What's wrong?**

A: Check:
1. **Did you click "Save & Inject to Copilot"?** Just typing isn't enough.
2. **Check the Progress tab** — decisions appear there immediately after saving.
3. **Wait 1-2 seconds** — there's a small debounce delay.
4. **Check `memory-bank/decisionLog.md`** — it should be updated.
5. **Restart Copilot chat** — Copilot caches context; restart the chat window.

---

**Q: Does my team need to use Smriti too?**

A: No, but they get more benefit if they do:
- **Without Smriti:** Only you have the memory in your local machine
- **With Smriti:** You commit `memory-bank/` to Git, team sees your decisions
- **All with Smriti:** Team contributes decisions, everyone benefits

Start alone, invite others when they see value.

---

**Q: Can I edit the markdown files directly?**

A: Yes! `memory-bank/*.md` are just text files. You can:
- Edit them directly in your editor
- Commit them to Git
- Share them with the team

But remember: changes you make **outside the plugin won't sync back**. The plugin reads these files but overwrites them when you save through the UI.

---

**Q: My decisions are too old / no longer relevant. What do I do?**

A: Currently, Smriti doesn't have archiving in the UI. Your options:

**Option 1: Manual cleanup (recommended)**
- Edit `memory-bank/decisionLog.md` directly in your editor
- Remove or comment out old entries
- Git commit the change
- Stale decisions confuse Copilot, so keep them current

**Option 2: Leave them with a note**
- Add a comment like `[DEPRECATED - Q2 2025]` to old decisions
- Copilot will see the note and understand to ignore it

**Future Enhancement:** UI-based archiving is planned but not yet implemented.

---

**Q: Why isn't Copilot using my memory sometimes?**

A: Possible reasons:

1. **You're not in a project with Smriti** — Smriti only works in projects with `.smriti/state.json`
2. **You haven't saved anything** — If memory-bank is empty, there's nothing to inject
3. **You switched projects** — Smriti is project-specific. Each project has its own memory.
4. **Copilot doesn't have context** — Copilot chat needs your code in view to connect memory
5. **You restarted Copilot** — Restart your Copilot chat window to reload context

---

**Q: Can I backup my memory?**

A: Yes! Three ways:

1. **Git commit** — Best option. Just `git add memory-bank/` and commit.
2. **Manual backup** — Copy the `memory-bank/` folder and `.smriti/state.json` to backup location
3. **GitHub backup** — If your repo is on GitHub, the memory travels with it automatically

Don't lose your memory by moving projects without backing up these folders!

---

**Q: Can multiple people edit the same project's memory?**

A: Yes, but with caveats:

✅ **Works well:**
- Person A logs a decision
- Commits to Git  
- Person B pulls, sees it in Smriti
- Adds another decision, commits
- Rest of team pulls and sees both

❌ **Can conflict:**
- Person A and B both log decisions at exact same time
- Git will show merge conflict  
- Manually resolve: Keep both decisions

**Best practice:** Communicate when logging major decisions. Small decisions don't conflict.

---

**Q: Does Smriti slow down my IDE?**

A: No, it's lightweight:
- Runs in background thread
- Saves are debounced (250ms)
- Doesn't parse your code
- Minimal memory footprint

However, if you have thousands of decisions logged, the JSON file gets large. Normal projects stay small.

---

**Q: Can I use Smriti without GitHub Copilot?**

A: Technically yes, but it defeats the purpose:

- You can still use Smriti to organize your thoughts
- You can still share decisions with your team  
- But Copilot won't use the memory (Copilot is the whole point)

If you're not using Copilot, consider a simpler tool like a wiki instead.

---

**Q: What if I delete a decision by accident?**

A: Recover from Git:

```powershell
# View history of decisionLog.md
git log --oneline memory-bank/decisionLog.md

# Restore to previous version
git checkout <commit-hash> -- memory-bank/decisionLog.md

# Or just use Git UI to revert the file
```

Always commit to Git before making big cleanups.

---

**Q: My .smriti folder is taking up too much space**

A: This is rare. Check `state.json` size:

```powershell
# Find the size
Get-Item (Join-Path $HOME ".smriti" "state.json") | Select-Object Length
```

If it's > 10MB, you probably have thousands of logged items. Consider:
- Archiving old patterns  
- Removing old decisions from the JSON manually
- Starting fresh if it's corrupted

---

**Q: Can I see what Copilot is actually reading from my memory?**

A: Yes! Check `.github/copilot-instructions.md`:
- Open the file  
- Look for the section between `<!-- SMRITI:START -->` and `<!-- SMRITI:END -->`
- Everything there is what Copilot sees

This is a Copilot config file. Smriti auto-updates it. Don't edit it manually; use Smriti instead.

---

**Q: The tool window keeps disappearing. How do I get it back?**

A: View → Tool Windows → Smriti

If it's not showing:
1. Restart IntelliJ IDEA
2. Go to Settings → Plugins and ensure Smriti is enabled
3. Restart again

If still missing, reinstall the plugin.

---

**Q: Can I use Smriti in multiple projects simultaneously?**

A: Yes! Each project has its own memory:
- Project A has `.smriti/` with its state
- Project B has `.smriti/` with its state  
- They don't interfere

Just remember to commit memory-bank to Git in each project so changes persist.

---

**Q: Is my memory private or shared somewhere?**

A: All private:
- Smriti stores everything locally in `.smriti/state.json`
- Memory is only shared if **you** commit to Git
- No telemetry, no cloud sync (yet)
- If your repo is private, memory stays private

---

**Q: How often should I clean up my memory?**

A: Quarterly rule of thumb:
- Delete decisions no longer relevant
- Archive patterns no longer used  
- Review and clarify existing decisions
- Ensure everything is still accurate

This prevents Copilot from getting confused by stale info.

---

**Q: Can I import decisions from another project?**

A: Manually:

1. Open `memory-bank/decisionLog.md` from Project A
2. Copy decisions you want
3. In Smriti for Project B, click "Log Decision" and paste them
4. Or edit `memory-bank/decisionLog.md` directly and paste

Smriti doesn't have an automated import, but since it's just JSON/text, you can copy by hand.

---

## Still Stuck?

- 📖 Read [Getting Started](getting-started.md) again
- 📖 Check [Best Practices](best-practices.md) for common patterns
- 📖 Review [Use Cases](use-cases.md) for examples
- 🐛 [Open an issue](https://github.com/chamiz/smriti/issues) on GitHub

