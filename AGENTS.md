# Minecraft Mods Agent Guide

## Project Purpose

This repository is a parent-and-child learning project for making simple, fun Minecraft mods. Keep work approachable, explain choices plainly, and favor small projects that can be built, tested, and enjoyed together.

## Start Here

Before meaningful project work, read:

1. `docs/current/PROJECT_PROFILE.md`
2. `docs/current/ROADMAP.md`
3. `docs/current/TASKS.md`
4. The active GitHub issue and any linked handoff document

If these documents disagree, prefer `docs/current/` unless the user provides newer direction.

## Work Model

- `ROADMAP.md` captures ideas, dependencies, and work not yet ready to start.
- GitHub Issues are the execution record for meaningful work.
- `TASKS.md` shows what is active, next, blocked, and recently finished.
- Active handoffs under `docs/handoffs/active/` provide focused restart context when an issue needs more detail than its GitHub body.
- Durable decisions, guides, and technical knowledge belong in `docs/current/` or the appropriate future domain folder, not only in chat or an issue comment.

Keep issues small enough for one focused work session. If new work appears during implementation, create or propose a follow-up issue instead of expanding the current task without bounds.

## Parent Approval Boundaries

Ask for explicit parent approval before:

- choosing or changing the Minecraft version, mod loader, build system, or other major platform choice;
- spending money, creating or connecting external accounts or services, or accepting external terms;
- publishing a mod release or submitting content to a third-party platform;
- adding personal information, telemetry, online/social features, or material with safety or privacy implications;
- making another irreversible or high-impact choice.

For ordinary, well-scoped work with documented acceptance criteria, agents may verify, commit, push, and close the matching issue without an additional approval step.

## Development Expectations

- Prefer simple, teachable implementations over clever or complex abstractions.
- Keep public content family-friendly and never commit secrets, credentials, personal information, generated build outputs, or local IDE state.
- Read the active issue, its handoff, and relevant current docs before editing.
- Use explicit file staging. Do not revert unrelated user changes.
- Use a `codex/<feature>` branch for broad or multi-issue work; keep `main` stable.
- Record important discoveries, decisions, blockers, commit hashes, and verification results in the issue or durable docs.

## Playtesting

- The agent runs the build and launches the modded development client when requested.
- The parent and child do the in-game playtesting. Provide a short checklist and leave Minecraft ready for them. Use automated gameplay or desktop controls for playtesting only when the user explicitly requests it.
- When an issue requires a playtest, mark it `status:review` at handoff and keep it open until the human testers report their result. Record build, launch, and playtest results separately.

## Close-Out

For meaningful implementation work:

1. Update the relevant durable docs, task state, and handoff when needed.
2. Run the issue's build and other non-gameplay verification commands. Record the result and hand off any in-game checks to the human testers.
3. Check `git status --short` and stage only task-related files.
4. Commit a coherent change, referencing the issue when practical.
5. Push to the tracked branch and confirm it is not ahead of upstream.
6. Close the GitHub issue with the commit hash and verification result, or mark it blocked/review-needed with a clear explanation.

At the start of work, move the task to `Now`, mark the roadmap item in progress, and set the issue to `status:in-progress`. At completion, move it to `Done`, archive its handoff if one exists, and update the roadmap.
