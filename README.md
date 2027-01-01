# Data structures and algorithms in Java

Data structures written from scratch, without the Java collections library. I built them for the DSA course in my BS Software Engineering degree at COMSATS University Islamabad, Abbottabad Campus.

## Linked lists

| Program | What it covers | Main class |
|---|---|---|
| [singly](linked-lists/singly) | Insert, delete, traverse and search | `singly.Singly` |
| [singly-with-end-pointer](linked-lists/singly-with-end-pointer) | The same list with a reference to the last node | `singlywer.SinglyWER` |
| [doubly](linked-lists/doubly) | Nodes linked both ways | `doubly.Doubly` |
| [circular-singly](linked-lists/circular-singly) | Last node points back to the first | `circularll.CircularLL` |
| [circular-doubly](linked-lists/circular-doubly) | Circular list linked both ways | `circulardll.CircularDLL` |

## Stacks

| Program | What it covers | Main class |
|---|---|---|
| [array-stack-and-infix-to-postfix](stacks/array-stack-and-infix-to-postfix) | Array stack, used to convert infix to postfix | `stacki.StackI` |
| [linked-stack-and-expression-conversion](stacks/linked-stack-and-expression-conversion) | Generic linked stack, infix to postfix and infix to prefix | `stackwll.StackWLL` |

## Queues

| Program | What it covers | Main class |
|---|---|---|
| [array-queue](queues/array-queue) | Simple array queue | `queue.Queue` |
| [circular-array-queue](queues/circular-array-queue) | Array queue that reuses freed space | `queuewitharray.QueueWithArray` |
| [linked-queue](queues/linked-queue) | Generic queue on a linked list | `queuewll.QueueWLL` |
| [circular-linked-queue](queues/circular-linked-queue) | Generic queue on a circular linked list | `queuecll.QueueCLL` |
| [deque-circular-array](queues/deque-circular-array) | Double-ended queue on a circular array | `deque.DEque` |
| [deque-linked-list](queues/deque-linked-list) | Generic double-ended queue on a linked list | `doubleendedque.DoubleEndedQue` |
| [deque-linked-list-v2](queues/deque-linked-list-v2) | A second version of the linked double-ended queue | `double_ended_queue.Double_Ended_Queue` |

## Trees

| Program | What it covers | Main class |
|---|---|---|
| [binary-search-tree](trees/binary-search-tree) | Insert, delete, search, min, max, range and the three traversals | `trees.MainBST` |
| [avl-tree](trees/avl-tree) | Self-balancing tree with left and right rotations, plus height and node level | `avl_tree.MainAVL` |

## Searching and sorting

| Program | What it covers | Main class |
|---|---|---|
| [binary-search](searching-and-sorting/binary-search) | Recursive binary search | `binary_search.Binary_Search` |
| [bubble-and-selection-sort](searching-and-sorting/bubble-and-selection-sort) | Bubble sort and selection sort | `bubblesort.BubbleSort` |

## Lab work

| Program | What it covers | Main class |
|---|---|---|
| [ticket-queue-mid-lab](lab-exams/ticket-queue-mid-lab) | Mid-term lab: ticket sales handled with a queue | `midlab.MidLab` |
| [singly-list-lab-task](lab-exams/singly-list-lab-task) | Lab task on a singly linked list | `dsa_labtask.DSA_LabTask` |

## LeetCode

| Program | What it covers | Main class |
|---|---|---|
| [1342-steps-to-reduce-to-zero](leetcode/1342-steps-to-reduce-to-zero) | [Number of Steps to Reduce a Number to Zero](https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/) | `leetcode1.LeetCode1` |

## Project

| Program | What it covers | Main class |
|---|---|---|
| [book-shop-with-stack-and-queue](projects/book-shop-with-stack-and-queue) | Semester project: the book shop app rebuilt on my own stack and queue classes. The redesigned version is in [book-shop-java](https://github.com/sayyam1864/book-shop-java) | `book.shop.management.system.BookShopManagementSystemMain` |

## How to run

You need a Java JDK (17 or newer). Open a terminal in any program folder, then:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out <main class from the table>
```

On Windows, run these in Git Bash, or open the folder in IntelliJ IDEA, NetBeans or VS Code and press Run.

## About the commit history

I wrote these programs during my semesters without using GitHub and uploaded them together later. That is why the history starts with one large commit.

## Related

- [Java OOP practice](https://github.com/sayyam1864/java-oop-practice)
- [All my university coursework](https://github.com/sayyam1864/university-coursework)
