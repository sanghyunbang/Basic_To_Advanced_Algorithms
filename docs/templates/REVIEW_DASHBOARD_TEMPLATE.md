# Review Dashboard Template

Use this file as a daily or rolling review dashboard.

Recommended usage:

- create one file per day, such as `docs/reviews/2026/review_2026-05-08.md`
- or keep one rolling file named `docs/reviews/review_dashboard.md`

The purpose is to track:

- what is due today
- what is overdue
- what failed review
- what moved forward in retention

## Dashboard Template

```md
# Review Dashboard

- date: `2026-05-08`
- focus: `graph + dp`
- total_due:
- total_overdue:
- total_reviewed:
- total_failed:

## Today Queue

| Problem | Path | Importance | Stage | Confidence | Reason |
|---|---|---|---|---|---|
| Download Speed | `graph/network_flow/cses/download_speed` | `core` | `r0` | `medium` | `due today` |

## Overdue

| Problem | Path | Last Planned Review | Current Stage | Notes |
|---|---|---|---|---|
|  |  |  |  |  |

## High Priority Revisit

Use this for problems that are not merely due, but strategically important.

| Problem | Why Priority | Next Action |
|---|---|---|
|  |  |  |

## Review Results

| Problem | Result | New Stage | New Status | Next Review | Notes |
|---|---|---|---|---|---|
|  | `pass` / `fail` |  |  |  |  |

## Failed Reviews

Record failures very explicitly. These are the most valuable entries.

| Problem | Failure Type | What I Forgot | Fix |
|---|---|---|---|
|  | `idea` / `proof` / `implementation` |  |  |

## Pattern Weaknesses

- still weak at:
- repeatedly forgetting:
- implementation pattern that is unstable:

## Category Snapshot

- `graph`:
- `tree`:
- `dp`:
- `string`:
- `data_structure`:
- `math`:
- `geometry`:
- `greedy`:

## Next Actions

1. 
2. 
3. 
```

## How to score a review

Use a simple 3-level result:

- `pass`: could explain or re-implement cleanly
- `partial`: remembered the idea but not the implementation details
- `fail`: could not reconstruct the solution meaningfully

Recommended mapping:

- `pass`: increase `review_stage`
- `partial`: keep stage or increase only if the problem was easy
- `fail`: lower `review_stage` and set `review_flags: needs_reimplementation`

## Recommended daily review order

1. overdue `core` or `landmark` problems
2. due `r0` and `r1` problems
3. failed reviews from the last 7 days
4. unstable advanced categories like flow, DP optimization, HLD, suffix structures

## Weekly summary block

Add this once every 7 days if you keep a rolling dashboard.

```md
## Weekly Summary

- strongest category this week:
- weakest category this week:
- most repeated mistake:
- techniques that moved from `r1` to `r3`:
- techniques still stuck at `r0`:
- problems to re-implement next week:
```

## Strong recommendation

Do not use this dashboard as a solve log only.

Its main job is to surface:

- which important techniques are decaying
- which problems are overdue
- which problems felt solved once but are not actually internalized
