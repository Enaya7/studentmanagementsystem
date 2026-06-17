# Student Record Management System

A Java-based CRUD (Create, Read, Update, Delete) console application designed to manage student database profiles, compute performance , and handle permanent system persistence using Object Serialization.

* **Full CRUD Operations:** Add, Display, Search, Update, and Delete student profiles.
* **Data Integrity Validation:** Strict bounds restriction ensuring GPA inputs stay between `0.0` and `4.0`.
* **Automated Analytics:** Generates real-time reports featuring high/low GPA cutoffs and calculated class averages.
* **Triple-Stream Storage:** Exports records simultaneously byusing text logs (`.txt`), dense binary fields (`.dat`), and serialized objects (`.obj`).
* **Desktop Batch Launcher:** Includes a pre-configured Windows executable script (`run.bat`) for external console deployment.

##  How to Run
1. Clone or download this repository.
2. If on Windows, simply double-click the `run.bat` file to execute the terminal console interface directly.
3. Alternatively, compile and run via your terminal:
   ```bash
   javac *.java
   java Main