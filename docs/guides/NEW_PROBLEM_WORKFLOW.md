# New Problem Workflow

Use this when adding a new problem to the archive.

## Goal

Keep every problem folder consistent so that:

- similar problems stay grouped together
- notes are easy to revisit
- re-solves and multiple implementations are easy to track

## Standard folder shape

```text
topic/subtopic/platform/problem_slug/
  README.md
  v1/
    Main.java or Solution.java
  v2/
    Main.java or Solution.java
```

Notes:

- create `v2` only when you really have a second approach
- if you have only notes and no code yet, keep just `README.md`
- if you have code but only one approach, keep only `v1`

## Step-by-step

### 1. Choose the topic first

Pick the main technique family, not the platform.

Examples:

- shortest path problem -> `graph/shortest_path`
- max flow problem -> `graph/network_flow`
- suffix array problem -> `string/suffix_array_and_lcp`
- rerooting problem -> `tree/rerooting_dp`

If a problem fits multiple areas, choose the one that best matches the core solve idea.

## 2. Choose the platform folder

Under the subtopic, create the platform folder if needed.

Examples:

- `boj`
- `cses`
- `programmers`
- `leetcode`
- `atcoder`
- `hackerrank`
- `algospot`

## 3. Create a problem slug

Use lowercase snake_case.

Good examples:

- `download_speed`
- `flight_discount`
- `boj_1238`
- `farthest_node`

Bad examples:

- `Download Speed`
- `[CSES]DownloadSpeed`
- `BOJ-1238`

## 4. Create the problem folder

Example:

```text
graph/network_flow/cses/download_speed/
```

Then add:

```text
graph/network_flow/cses/download_speed/
  README.md
```

## 5. Copy the README template

Use:

- `docs/templates/PROBLEM_README_TEMPLATE.md`

Copy it into the problem folder as:

- `README.md`

Fill the metadata first, even if the rest is still blank.

## 6. Add implementation folders only when needed

If you write one solution:

```text
graph/network_flow/cses/download_speed/
  README.md
  v1/
    Main.java
```

If you later add another approach:

```text
graph/network_flow/cses/download_speed/
  README.md
  v1/
    Main.java
  v2/
    Main.java
```

## 7. Choose the Java filename correctly

Use:

- `Main.java` for platforms like BOJ, CSES, AtCoder, HackerRank
- `Solution.java` for platforms like Programmers, LeetCode

This is only for local organization. Submission may still require small adjustments.

## 8. What to update after solving

At minimum, update these fields in the problem `README.md`:

- `status`
- `mistakes`
- `review_stage`
- `last_reviewed`
- `next_review`
- `implementation_confidence`

If the problem changed how you think about a technique, also update:

- `importance`
- `tags`

## Recommended solve states

Use one of:

- `unsolved`
- `solved_with_editorial`
- `solved_after_hint`
- `solved_clean`
- `re_solved_clean`
- `forgot_after_solving`

## Recommended review flow

Immediately after first solve:

- `review_stage: r0`
- schedule `next_review`

After first clean revisit:

- `status: re_solved_clean`
- `review_stage: r1`

If you fail to reconstruct the idea later:

- lower `review_stage`
- set `status: forgot_after_solving`
- add `review_flags: needs_reimplementation`

## When to create `v2`

Create `v2` only if one of these is true:

- there is a genuinely different algorithm
- the first implementation is too messy to keep as the main version
- you want an optimized version after a clean but slower baseline

Do not create `v2` only for tiny refactors.

## How to handle multiple possible categories

Pick one home folder only.

Use tags in the problem `README.md` to record secondary techniques.

Example:

- folder: `graph/network_flow/cses/problem_name`
- tags: `max_flow`, `bipartite_matching`, `reduction`

This avoids duplicate storage.

## Three concrete examples

### Example 1

```text
graph/shortest_path/cses/flight_discount/
  README.md
  v1/
    Main.java
```

### Example 2

```text
tree/rerooting_dp/atcoder/subtree/
  README.md
  v1/
    Main.java
  v2/
    Main.java
```

### Example 3

```text
string/aho_corasick_and_trie/leetcode/stream_of_characters/
  README.md
  v1/
    Solution.java
```

## Practical rule

When unsure, decide in this order:

1. what technique actually solved the problem
2. which subtopic best matches that technique
3. which platform hosted it
4. whether a second implementation is meaningfully different
