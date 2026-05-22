# Demo checklist — test before commit

Student **2025759** | Run `CA_2.Main` in NetBeans

## Test flow

| Step | Input | Expected |
|------|--------|----------|
| 1 | `1` then `Applicants_Form.txt` | File read successfully, ~46 records |
| 2 | `2` | SORT selected, 20 names A–Z |
| 3 | `3` then `Daniel Walker` | Manager Type + Department shown |
| 4 | `4` then `Aksa Test`, manager `2`, dept `2` | Success message + new record listed |
| 5 | `5` | Binary tree created, node count ≥ 20 |
| 6 | `6` | Level-order list, height, node count |
| 7 | `7` | Goodbye |

## Quick invalid checks

- Option `2` before `1` → asks to read file first
- Option `3` with bad name → invalid message
- Option `6` before `5` → create tree first
