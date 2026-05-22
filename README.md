# BankSystemCA2

CCT HDip — **Student 2025759** | Package `CA_2` | Organisation: **Bank**

https://github.com/2025759/BankSystemCA2

## Run (NetBeans)

Open this folder as a Maven project → Run **`CA_2.Main`**

## Menu

1. Read `Applicants_Form.txt`
2. SORT (merge sort, first 20 names)
3. SEARCH (binary search by name)
4. ADD RECORDS
5. Create Binary Tree (level-order, min 20 records)
6. Display Binary Tree
7. EXIT

## Main classes (simple layout)

| What | Classes |
|------|---------|
| Start + menu | `Main`, `MenuOption`, `ApplicationController` |
| File + list | `FileHandler`, `ApplicantRecord`, `EmployeeDataStore` |
| Algorithms | `RecursiveMergeSort`, `BinarySearch` |
| Tree | `EmployeeBinaryTree`, `TreeNode` |
| OOP (3 parents × 3 subtypes) | `Employee`, `Manager`, `Department` + subclasses |
| Helpers | `InputValidator`, `OrganizationFactory`, `ManagerType`, `DepartmentType` |

Test steps: see `docs/DEMO_CHECKLIST.md`
