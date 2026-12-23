# Java To-Do List - Steps Detailed

## Step 1 - Hello World
- What: Verify Java works
- Code: `System.out.println("My To-Do List")`
- Result: PASS

## Step 2 - Variables
- What: Store 1 task with `String` + `boolean`
- Learned: `String task`, `boolean isDone`
- Result: PASS

## Step 3 - User Input
- What: `Scanner` + `nextLine()` to ask user for task
- Result: PASS - Typed "1" / task, program printed it back

## Step 4 - If-Else
- What: Ask `Is it done? (yes/no)` + `equalsIgnoreCase`
- Learned: `if (answer.equalsIgnoreCase("yes")) isDone = true`
- Result: PASS - "buy groceery" -> DONE ✅

## Step 5 - Loops + Count
- What: `while(true)` + `break` on `exit`, `count++`
- Result: PASS - Added "order food", "get grab", Total: 2

## Step 6 - Methods
- What: Split into `askTask()` + `showSummary()`
- Bug Fix: Empty task rejected with `trim().isEmpty()` + `continue`
- Result: PASS - 3 tasks added

## Step 7 - ArrayList
- What: `ArrayList<String>` to remember full history, not just count
- Learned: `tasks.add()`, `tasks.get(i)`, `tasks.size()`, numbered list
- Result: PASS - 5 tasks listed

## Step 8 - OOP
- What: Created `Task.java` class with `name`, `isDone`, constructor, `toString()`
- Changed: `ArrayList<String>` -> `ArrayList<Task>`
- Result: PASS - Tasks show PENDING ⏳

## Step 9 - File Saving
- What: Save to `tasks.txt` with `PrintWriter` / `FileWriter`, load with `BufferedReader` / `FileReader`
- Bug: Pasted `#` comment lines into terminal -> `zsh: command not found: #` (comments are not commands)
- Result: PASS - "Loaded 3 tasks from file."

## Step 10 - Menu + Mark Done + Delete - FINAL
- What: Menu loop 1-5, `Mark as Done` sets `isDone = true`, `Delete` uses `tasks.remove(num-1)`
- File Format: `name|true/false` to save Done status
- Result: PASS - Marked "taek taxi" DONE ✅, Deleted "book movie", 2 tasks left

## How to Run
```bash
javac TodoList.java Task.java
java TodoList
