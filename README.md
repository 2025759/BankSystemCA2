# Bank Employee Management System (BankSystemCA2)

CCT College Dublin — HDip in Computing  
Assignment: System Modelling & Build · Package `CA_2`  
Student: **2025759**

GitHub: https://github.com/2025759/BankSystemCA2

## Run

**NetBeans:** open as Maven project → run `CA_2.Main`

**Terminal:**

```bash
mvn compile exec:java
```

## Console menu

| # | Action |
|---|--------|
| 1 | Read `Applicants_Form.txt` |
| 2 | Sort employee list (recursive merge sort — first 20 names A–Z) |
| 3 | Search employee by name (recursive binary search) |
| 4 | Add new employee |
| 5 | Create employee hierarchy binary tree (level-order insertion) |
| 6 | Display binary tree (level-order, height, node count) |
| 7 | Exit |

## Project structure (`CA_2`)

| Area | Classes |
|------|---------|
| Entry / menu | `Main`, `MenuOption`, `ApplicationController`, `InputValidator` |
| File I/O | `FileHandler`, `ApplicantRecord`, `EmployeeDataStore` |
| Algorithms | `RecursiveMergeSort`, `BinarySearch` |
| Binary tree | `EmployeeBinaryTree`, `TreeNode` |
| Hierarchy | `Employee`, `Manager`, `Department` + 3 subtypes each |
| Original kept | `Maintenance` (Employee subtype), BFS tree logic in `EmployeeBinaryTree` |

## Git push (use Aksa's account)

When pushing, sign in with the **2025759** GitHub account when the browser/credential prompt appears.
