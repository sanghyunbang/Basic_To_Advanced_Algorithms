# Review Index

Use this file as the high-level entry point for accumulated review logs.

## Location Rules

- daily review logs go under `docs/reviews/YYYY/`
- templates stay under `docs/templates/`
- stable process documents stay under `docs/guides/`

## Current Logs

- `2026`: `docs/reviews/2026/`

## Suggested Maintenance

- once per week, summarize repeated failures here
- link the hardest recurring problems here
- keep only high-signal notes, not full daily dumps

## Weekly Watchlist

- core problems currently overdue:
- repeated `review_failed` problems:
- weak advanced categories:
- next category to reinforce:

## Weekly Review Table

Fill this once per week by scanning problem `README.md` files and the daily review logs.

| Problem | Path | Importance | Stage | Status | Next Review | Confidence | Reason To Revisit |
|---|---|---|---|---|---|---|---|
|  |  | `core` / `landmark` | `r0-r4` |  |  | `low/medium/high` |  |
| Download Speed | `graph/network_flow/cses/download_speed` | `core` | `r0` | `solved_after_hint` | `2026-05-09` | `medium` | first flow model in archive, should stabilize early |

## Overdue Core Problems

Use this for the most important problems that are already past `next_review`.

| Problem | Path | Topic | Current Stage | Last Planned Review | Main Weakness | Immediate Action |
|---|---|---|---|---|---|---|
|  |  |  |  |  |  |  |
| Download Speed | `graph/network_flow/cses/download_speed` | `graph/network_flow` | `r0` | `2026-05-09` | flow modeling still not automatic | re-derive Dinic flow graph and explain edge construction without notes |

## Repeated Failed Reviews

Only list problems that failed review more than once or still feel unstable.

| Problem | Path | Failure Pattern | Last Failure | Review Flags | Fix Plan |
|---|---|---|---|---|---|
|  |  | `idea/proof/implementation` |  |  |  |
| Download Speed | `graph/network_flow/cses/download_speed` | `implementation` | `2026-05-08` | `needs_reimplementation`, `pattern_unstable` | re-code from scratch after one no-note explanation pass |

## Core But Unstable

These are not always overdue, but they still do not feel safe under pressure.

| Problem | Path | Why It Is Core | Why It Is Still Unstable | Action |
|---|---|---|---|---|
|  |  |  |  |  |
| Download Speed | `graph/network_flow/cses/download_speed` | first recurring max-flow pattern | can follow idea, but modeling and implementation are not yet automatic | schedule 1-day and 3-day re-solves |

## Category Reinforcement Plan

Use this section to decide where next week's review energy should go.

| Category | Signal | Representative Weak Problems | Plan |
|---|---|---|---|
| `graph/network_flow` | `many review_failed` |  |  |
| `dp/optimization` | `low confidence` |  |  |
| `graph/network_flow` | `pattern still fragile at r0` | `Download Speed` | review one flow problem now and one more within the week |

## Weekly Summary Template

```md
## Weekly Summary - YYYY-MM-DD

- overdue core count:
- review failures this week:
- strongest category:
- weakest category:
- most common mistake tag:
- problems promoted to `r3` or `r4`:
- problems reset to `r0`:
- next week's main reinforcement target:
```
