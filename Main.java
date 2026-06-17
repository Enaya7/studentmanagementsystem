import java.util.Scanner;
public class Main {
public static void main(String[] args){

Scanner input = new Scanner(System.in);

StudentManager manager = new StudentManager();

FileManager.createFolder();

int choice;
// a do while loop is used to keep asking the user until it enter 0
do{


System.out.println("\n===== STUDENT SYSTEM =====");

System.out.println("1 Add Student");

System.out.println("2 Display");

System.out.println("3 Search");

System.out.println("4 Update");

System.out.println("5 Delete");

System.out.println("6 Report");

System.out.println("7 Save Files");

System.out.println("8 Backup");

System.out.println("9 File Info");

System.out.println("0 Exit");



System.out.print("Choice: ");

choice=input.nextInt();
// 1. The system looks at the number inside the 'choice' variable
switch(choice){
// 2. "If choice == 1, jump directly here!"
case 1:
 System.out.print("ID: ");
  int id = input.nextInt();
input.nextLine();

 System.out.print("Name: ");
 String name = input.nextLine();

System.out.print("Department: ");
 String dept = input.nextLine();

// --- THE VALIDATION  ---
 System.out.print("GPA: ");
 double gpa = input.nextDouble();

                    // While the input is out of bounds, keep trapping them here
 while (gpa < 0.0 || gpa > 4.0) {
System.out.println("Error: GPA must be between 0.0 and 4.0!");
System.out.print("Please enter a valid GPA: ");
 gpa = input.nextDouble();
                    }

   manager.add(new Students(id, name, dept, gpa));
  // 3. The Emergency Brake! Tells Java to jump out of the switch block completely. 
           break;



case 2:

manager.display();

break;

case 3:

System.out.print("ID: ");

manager.search(input.nextInt());

break;

case 4:

System.out.print("ID: ");

id=input.nextInt();

input.nextLine();

System.out.print("Name: ");

name=input.nextLine();

System.out.print("Department: ");

dept=input.nextLine();

System.out.print("GPA: ");

gpa=input.nextDouble();

manager.update(id,name,dept,gpa);

break;

case 5:

System.out.print("ID: ");

manager.delete(input.nextInt());

break;

case 6:

manager.report();

break;

case 7:

FileManager.saveText(manager.students);

FileManager.saveBinary(manager.students);

FileManager.saveObject(manager.students);

break;

case 8:

FileManager.backup();

break;

case 9:

FileManager.fileInfo();

break;

case 0:

System.out.println("Goodbye");

break;
// 5. The safety net. "If choice matches NONE of the cases, jump here!"

default:

System.out.println("Wrong choice");

}

}while(choice!=0);
input.close();
}
}