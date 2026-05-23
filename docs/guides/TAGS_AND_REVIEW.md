# Tags And Review

This document defines how to tag problems for:

- importance
- difficulty
- solve status
- mistake pattern
- cumulative review tracking

The goal is to make the archive useful not only for storage, but for repeated recall and re-implementation.

## Core idea

Do not rely on one tag such as `hard`.

A single problem should usually have tags from several independent groups:

- topic tags
- platform tags
- difficulty tags
- importance tags
- status tags
- mistake tags
- review tags

## Recommended problem README header

At the top of each problem `README.md`, keep a small metadata block like this:

```md
# Problem Name

- platform: `cses`
- topic: `graph`, `network_flow`
- difficulty: `d4`
- importance: `core`
- status: `solved_after_hint`
- tags: `max_flow`, `modeling`, `node_splitting`
- mistakes: `modeling_miss`, `indexing`
- review_stage: `r2`
- last_reviewed: `2026-05-08`
- next_review: `2026-05-15`
- implementation_confidence: `medium`
```

This is better than trying to encode everything only in the folder name.

## Tag groups

### Topic tags

Use 1-3 tags that describe the real technique.

Examples:

- `max_flow`
- `dinic`
- `scc`
- `two_sat`
- `digit_dp`
- `rerooting`
- `hld`
- `suffix_array`
- `aho_corasick`

These tags should answer: "What technique was actually required?"

### Platform tags

Keep platform as a simple lowercase tag.

Examples:

- `boj`
- `cses`
- `programmers`
- `leetcode`
- `atcoder`
- `hackerrank`
- `algospot`

### Difficulty tags

Use a fixed 5-level internal scale.

- `d1`: straightforward once the category is known
- `d2`: one nontrivial idea, still routine
- `d3`: solid advanced standard
- `d4`: difficult modeling or implementation
- `d5`: very hard, contest-level pressure problem

This should reflect your experience, not the site rating only.

### Importance tags

These are more useful than raw difficulty.

- `core`: must be able to solve again from memory
- `important`: common pattern worth retaining
- `niche`: useful but not frequent
- `landmark`: problem that teaches a major modeling jump

Recommended rule:

- if a problem introduces a technique family, tag it `landmark`
- if you expect to need the pattern often, tag it `core`

### Status tags

Use exactly one active status tag.

- `unsolved`
- `solved_with_editorial`
- `solved_after_hint`
- `solved_clean`
- `re_solved_clean`
- `forgot_after_solving`

Meaning:

- `solved_clean`: solved alone without outside help
- `re_solved_clean`: later solved again from memory or understanding
- `forgot_after_solving`: once solved, but could not reproduce later

This group is important for honest tracking.

### Mistake tags

Use these to classify why the problem was hard.

Recommended set:

- `modeling_miss`
- `state_design_miss`
- `transition_bug`
- `complexity_miss`
- `proof_gap`
- `implementation_bug`
- `indexing`
- `overflow`
- `edge_case`
- `debug_heavy`
- `forgot_template`

These tags matter because review should target the failure mode, not only the topic.

### Implementation confidence

Use exactly one:

- `low`
- `medium`
- `high`

Meaning:

- `low`: understand idea but cannot code reliably
- `medium`: can code with some debugging
- `high`: can reproduce under contest conditions

## Review tags for cumulative learning

This is the important part for long-term retention.

Use a spaced-review stage tag:

- `r0`: just solved or just read editorial
- `r1`: first successful revisit
- `r2`: second successful revisit
- `r3`: stable
- `r4`: deeply internalized

Interpretation:

- `r0` means the idea is still fragile
- `r1` means you recovered it once
- `r2` means it is starting to stick
- `r3` means it is reliable
- `r4` means it is part of your active toolkit

## Suggested review schedule

Use the review stage to set the next review date.

- `r0 -> r1`: 1 day later
- `r1 -> r2`: 3 days later
- `r2 -> r3`: 7 days later
- `r3 -> r4`: 21 days later
- `r4`: review only when a similar problem fails or every 6-8 weeks

If you fail a review, drop the stage:

- fail at `r2` -> return to `r0` or `r1`
- fail at `r3` -> return to `r1`

Do not protect the tag. The tag should reflect reality.

## What counts as a successful review

A review is successful only if you can do one of these:

- explain the full approach without notes
- reconstruct the key invariant or recurrence
- re-implement the main solution in reasonable time

Just reading and nodding should not advance the review stage.

## Recommended review-specific tags

These are useful in addition to `r0`-`r4`:

- `review_due`
- `review_overdue`
- `review_failed`
- `review_passed`
- `pattern_unstable`
- `template_unstable`
- `needs_reimplementation`

Recommended use:

- add `needs_reimplementation` when you understood the editorial but have not coded it cleanly
- add `pattern_unstable` when the idea still feels non-obvious
- add `template_unstable` when the algorithm is known but the implementation is shaky

## Priority formula for what to revisit

When choosing what to review next, prioritize problems with this profile:

1. `core` or `landmark`
2. `review_overdue`
3. `forgot_after_solving` or `review_failed`
4. `implementation_confidence: low`
5. advanced topics like flow, DP optimization, string automata, tree queries

That combination is much better than reviewing by difficulty alone.

## Minimal tag set

If you want a compact version, keep only these:

- difficulty: `d1`-`d5`
- importance: `core` / `important` / `landmark`
- status: one of the status tags
- review_stage: `r0`-`r4`
- mistakes: 1-3 mistake tags
- implementation_confidence: `low` / `medium` / `high`
- next_review: date

This is the smallest set that still supports cumulative review.

## Example

```md
# Download Speed

- platform: `cses`
- topic: `graph`, `network_flow`
- difficulty: `d3`
- importance: `core`
- status: `solved_after_hint`
- tags: `max_flow`, `dinic`, `modeling`
- mistakes: `modeling_miss`, `implementation_bug`
- review_stage: `r0`
- last_reviewed: `2026-05-08`
- next_review: `2026-05-09`
- implementation_confidence: `medium`
- review_flags: `needs_reimplementation`, `pattern_unstable`
```

## Strong recommendation

For advanced study, treat these three as the most important fields:

- `importance`
- `review_stage`
- `implementation_confidence`

Difficulty tells you how hard a problem felt once.

These three tell you whether the technique is entering your actual toolkit.

For a ready-to-copy problem note format, use `docs/templates/PROBLEM_README_TEMPLATE.md`.
