# Problem README Template

Copy this into a new problem folder as `README.md` and fill only what is useful.

```md
# Problem Name

- platform: `cses`
- problem_id: `download_speed`
- url: ``
- topic: `graph`, `network_flow`
- difficulty: `d3`
- importance: `core`
- status: `unsolved`
- tags: `max_flow`, `dinic`, `modeling`
- mistakes: ``
- review_stage: `r0`
- last_reviewed: `2026-05-08`
- next_review: `2026-05-09`
- implementation_confidence: `low`
- review_flags: `needs_reimplementation`, `pattern_unstable`

## Problem Summary

- one-line summary:
- constraints summary:
- why this problem matters:

## First Thoughts

- what category did it look like at first:
- what was misleading:
- what signals pointed to the actual technique:

## Key Idea

- core modeling idea:
- why naive or nearby approaches fail:
- invariant / recurrence / graph transformation:

## Solution Outline

1. 
2. 
3. 

## Complexity

- time:
- memory:

## Mistakes And Debug Notes

- 

## Review Notes

- what I should recall next time in 30 seconds:
- what I still cannot derive quickly:
- what caused the solve to slow down:

## Re-solve Checklist

- can I classify the problem correctly without hints:
- can I explain the core idea without notes:
- can I rebuild the implementation from scratch:
- can I justify the complexity:
```

## Minimal version

If the full template is too heavy, use this reduced header:

```md
# Problem Name

- platform: ``
- topic: ``, ``
- difficulty: `d3`
- importance: `core`
- status: `solved_after_hint`
- mistakes: `modeling_miss`
- review_stage: `r0`
- next_review: `2026-05-09`
- implementation_confidence: `medium`

## Key Idea

- 

## Mistakes And Debug Notes

- 

## Review Notes

- 
```

## How to use it well

- Keep metadata short and consistent.
- Update `status`, `review_stage`, `next_review`, and `implementation_confidence` after each revisit.
- Do not write long theory dumps here. Put only what helps future recall.
- If a problem has multiple approaches, keep shared notes in the problem `README.md` and implementation-specific differences inside `v1`, `v2`, or separate notes.
