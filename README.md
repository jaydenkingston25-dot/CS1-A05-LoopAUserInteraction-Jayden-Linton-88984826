# Loop A User Interaction 🔄

### Welcome!
This repository is where you will work and submit your activity *Loop A User Interaction*.

```text
Note: Please read all the information below before starting the activity!
```

For detailed instructions, you can check the presentation here: [Loop A User Interaction Presentation](https://docs.google.com/presentation/d/1eF3rXUwJQ3nV0KGlyXaBxGiw9kMsrwDlaYj5uzfdnKg/edit?usp=sharing).

---

## Activity Instructions

In this activity, you will ask the user for a number `n` and a `name`. Your goal is to print that name exactly `n` times on a single line. To practice different loop structures, you must write the logic three separate times using a `for` loop, a `while` loop, and a `do-while` loop!

1. Open the `LoopInteraction.java` starter file.
2. Setup a `Scanner` to ask the user to enter a number `n`.
3. Ask the user to enter a `name` (String).
4. Use a **for-loop** to print the name `n` times, separated by commas.
5. Use a **while-loop** to do the exact same thing.
6. Use a **do-while** loop to do the exact same thing.

> [!WARNING]
> ### 👾 Break-Proofing Your Code (Adversarial Thinking):
> * **The Trailing Comma Trap:** If you just use `System.out.print(name + ", ");` inside your loop, your output will end with an ugly comma: `Turing, Turing, `! You must use an `if/else` statement inside your loops to check if you are on the *last* iteration `(i == n - 1)`. If you are, print just the name. If not, print the name with a comma.
> * **Infinite Loops:** `for` loops automatically update your counter variable. `while` and `do-while` loops **do not**! If you forget to write `i++;` at the bottom of your `while` loop, it will print forever and crash your program.
> * **Variable Scope Error:** If you declare `int i = 0` for your `while` loop, you cannot write `int i = 0` again for your `do-while` loop. Java will give you an error saying the variable is already defined. Instead, just reset the existing variable back to zero: `i = 0;`.

### Expected Output
```text
n: 5
Name: Turing

for: Turing, Turing, Turing, Turing, Turing
while: Turing, Turing, Turing, Turing, Turing
do while: Turing, Turing, Turing, Turing, Turing
```

> [!IMPORTANT]
> ### How to submit your activity:

<details>
<summary>If you're using your own VS Code (Recommended):</summary>

```text
1. In your GitHub assignment, open the LoopInteraction.java file.
2. Click the pencil icon ("edit this file") in the right upper corner.
3. Paste the code from your VS Code into GitHub.
4. Click "Commit changes" (Green button in the right upper corner).
5. Accept/confirm any prompts, and that's it! You've submitted your activity.
```
</details>

<details>
<summary>If you're using GitHub Codespaces:</summary>

```text
1. Whenever you're ready to submit the activity, click on the "Source Control" tab (usually on the left of your screen).
2. Write your Student ID in the Message textbox (above the green "Commit" button).
3. Click on commit (if prompted to stage changes, click "Yes").
4. Click on the button "Sync changes," accept everything, and that's it!
If you didn't get any errors, you've submitted your activity successfully. Otherwise, send me a message with your error.
```
</details>
