# To-Do List - In Plain English

## What does this app do?
You type tasks you need to do. The app remembers them, even if you close it.
You can mark a task as done, or delete it.

## Step 1 - Hello World
Just check Java works. Print "My To-Do List" on screen.

## Step 2 - Variables
A variable is a box to store something.
`task` box stores the task name. `isDone` box stores true/false - is it finished?

## Step 3 - User Input
Instead of us writing the task in code, ask the user to type it.
`Scanner` is like a mic - it listens to what you type.

## Step 4 - If-Else
If user says "yes", mark as done. Else, mark as pending.
Like: If it rains, take umbrella. Else, don't.

## Step 5 - Loops
Keep asking for tasks again and again, until user types "exit".
Like going round in a circle until you say stop.

## Step 6 - Methods
Methods are small jobs. One job asks for task. One job shows summary.
Instead of writing same code many times, call the method.

## Step 7 - ArrayList
Before we only counted how many tasks. Now we keep the full list.
ArrayList is like a shopping list that can grow - you can add more items anytime.

## Step 8 - OOP (Objects)
Instead of just words, each task becomes a real object with its own name and done status.
Like each task is a separate card with its own details.

## Step 9 - File Saving
Before, when you closed the app, tasks were gone.
Now we write tasks to a file `tasks.txt` on your computer.
When you open again, it reads the file and brings tasks back.

## Step 10 - Menu + Mark Done + Delete
Show a menu: 1 Add, 2 View, 3 Mark Done, 4 Delete, 5 Exit.
Mark Done = tick the task. Delete = throw the card away.
When you exit, it saves everything to the file.

## How to Run
Type `javac TodoList.java Task.java` to build, then `java TodoList` to run.
