# GitHub Issue Workflow

## Operating Model

- `ROADMAP.md` is the durable planning source.
- GitHub Issues are the execution record for meaningful work.
- `TASKS.md` is the local view of current priority and status.
- Handoff documents provide issue-specific restart context when needed.

## Before Starting

1. Confirm the task is ready in the roadmap and has parent approval when required.
2. Create or select a focused GitHub issue with a goal, acceptance criteria, scope, and verification steps.
3. Move it to `TASKS.md` `Now`, mark the roadmap item in progress, and label the issue `status:in-progress`.
4. Create an active handoff from the template when the issue requires more context than its body can hold.

## During Work

- Keep work within the issue scope.
- Record durable discoveries, scope changes, and blockers in the issue and relevant current docs.
- Create a follow-up issue for newly discovered work that is not needed to satisfy the current acceptance criteria.

## Completion

1. Update durable docs and task/roadmap state.
2. Run the documented build and other non-gameplay checks. Record which checks passed.
3. Check git status, stage task files explicitly, commit, and push.
4. For issues requiring in-game verification, launch the modded client when requested, provide a short checklist, and set the issue to `status:review`. The parent and child do the playtest and report the result. Use automated gameplay or desktop controls for playtesting only at the user's explicit request.
5. Move any completed handoff from `active` to `archive`.

Close the issue with its commit hash and verification results after required checks pass, including any human playtest. Keep issues needing review or blocked on a dependency open.

## Parent-Approval Work

Use the `parent-task` label for decisions that require parent approval. Keep those issues open and clearly state the decision needed before dependent work starts.
