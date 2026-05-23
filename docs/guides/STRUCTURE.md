# Project Structure Guide

## Why this structure

This project is an archive, not a single application. The main browsing axis should be problem type, not platform.

If all graph problems are split across `boj/graph`, `cses/graph`, and `leetcode/graph`, the archive becomes harder to scan and compare. So the top-level folders are topic-based.

## Folder rules

Use topic folders at the project root.

Current roots:

- `graph`
- `tree`
- `dp`
- `string`
- `data_structure`
- `math`
- `geometry`
- `greedy`

Inside each topic, group by subtopic, then platform, then problem name.

Recommended shape:

```text
topic/subtopic/platform/problem_slug/
  README.md
  v1/
    Main.java or Solution.java
  v2/
    Main.java or Solution.java
```

Example for the current problem:

```text
graph/network_flow/cses/download_speed/
  README.md
  v1/
    Main.java
```

## Why this is better than platform-first

This keeps similar problems together.

Examples:

- all max-flow problems stay under `graph/network_flow/...`
- all tree traversal problems stay under `tree/traversal/...`
- all knapsack problems stay under `dp/knapsack/...`

Platform becomes metadata inside the topic path, not the main split.

## Why lowercase folder names

IntelliJ treats folders under a source root as Java package paths.

That means folder names should be safe for Java packages:

- use lowercase letters
- use underscores instead of spaces
- avoid brackets like `[CSES]`

Bad examples:

- `Graph/Network/[CSES]DownloadSpeed`
- `Programmers/DFS BFS`

Good examples:

- `graph/network_flow/cses/download_speed`
- `graph/bfs/programmers/farthest_node`
- `dp/knapsack/boj/boj_12865`

## How IntelliJ should be used

`graph`, `tree`, `dp`, `string`, `data_structure`, `math`, `geometry`, and `greedy` are marked as source roots.

Effect:

- right-click inside those folders and `New > Package` works cleanly
- inside a package folder, `New > Java Class` works
- IntelliJ can auto-generate the correct `package ...;` line

## Problem folder convention

Each problem folder should usually contain:

- `README.md`: problem summary, approach, complexity, mistakes
- `v1/`, `v2/`: separate solution versions
- inside each version folder, one runnable Java file

Optional files later:

- `NOTES.md`: extra observations
- `input.txt`: local test input only
- `failed_attempt.md`: why a previous approach broke

## Java file naming

Use the class name expected by the platform.

- `Main.java`: platforms that expect `public class Main`
- `Solution.java`: platforms that expect `class Solution` or `public class Solution`

Typical usage:

- `BOJ`, `CSES`, `AtCoder`, `HackerRank`: usually `Main.java`
- `Programmers`, `LeetCode`: usually `Solution.java`

## Package convention

Use package declarations that match the full folder path including the version directory.

Important:

- the source root itself is not part of the package name
- since `graph/` is marked as a source root, files under it start package names from `network_flow/...`
- since `tree/` is marked as a source root, files under it start package names from the first folder under `tree/`

Example:

```java
package network_flow.cses.download_speed.v1;
```

This keeps identical class names like `Main` reusable across many problems and versions.

When submitting to an online judge:

1. remove the `package` line
2. submit the class body as required by the judge

## What `Main.java` is

`Main.java` is the source file that contains the entry point:

```java
public static void main(String[] args)
```

For judges such as BOJ or CSES, the platform usually expects the executable class to be named `Main`, so keeping a local `Main.java` mirrors the submission format.

## What `.class` files are

`.class` files are compiled bytecode generated from `.java` source files.

Examples:

- `Main.class`: compiled outer class
- `Main$Dinic.class`: compiled inner class `Dinic`
- `Main$Edge.class`: compiled inner class `Edge`
- `Main$FastReader.class`: compiled inner class `FastReader`

The `$` appears because Java stores inner classes as separate compiled files.

These files are build artifacts, not source code. They should be deleted or ignored by Git, which is why `*.class` is in `.gitignore`.

## What `.gitkeep` was

`.gitkeep` is just a dummy placeholder file people sometimes add so Git can keep an otherwise empty folder.

It has no Java meaning and no IntelliJ meaning. Since this project is not relying on empty directories being tracked, it is unnecessary here, so it has been removed from the structure.

## Adding a new problem

For a new BOJ graph shortest-path problem:

```text
graph/shortest_path/boj/boj_1238/
  README.md
  v1/
    Main.java
  v2/
    Main.java
```

For a new Programmers graph problem:

```text
graph/bfs/programmers/farthest_node/
  README.md
  v1/
    Solution.java
```

For a new LeetCode DP problem:

```text
dp/knapsack/leetcode/target_sum/
  README.md
  v1/
    Solution.java
```

## Java version

This project is standardized on Java 17.

If IntelliJ shows a message like `bytecode version: 65.0`, it means some `.class` file was compiled with Java 21.

Fix:

1. keep project SDK and language level on Java 17
2. delete old `.class` files
3. rebuild with Java 17

## Advanced roadmap note

The current category layout is intentionally biased toward harder contest-style topics.

The grouping is inspired by the chapter progression in `JMBook`, especially:

- dynamic programming and DP techniques
- greedy and decision/optimization patterns
- string algorithms and trie-based matching
- tree and range-query structures
- shortest path, MST, and network flow

The category files under each root are meant to act as an advanced reading and problem-collection index, not as solved-code templates.

For problem tagging and cumulative review rules, see `docs/guides/TAGS_AND_REVIEW.md`.
