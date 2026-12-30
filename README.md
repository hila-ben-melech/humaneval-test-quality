# HumanEval-X Test Quality


## Dataset

`data/humaneval_java.jsonl.gz` contains the 164 Java problems of HumanEval-X.
Source: https://github.com/THUDM/CodeGeeX
(`codegeex/benchmark/humaneval-x/java/data`), downloaded on 2026-12-30.

## Output format

All results are written to `results/`. `task_id` is the id from the dataset, e.g. `Java/5`.
`status` is `OK` or `ERROR`, so a failed run is never reported as a score of 0.

| File | Columns |
|---|---|
| `mutation.csv` | `task_id, killed, total, score, status` |
| `coverage.csv` | `task_id, line_covered, line_total, branch_covered, branch_total, status` |
| `inputs.csv` | `task_id, category, count` |
| `results.csv` | combined summary, one row per problem |