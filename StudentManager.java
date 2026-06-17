import java.util.ArrayList;
public class StudentManager {
    ArrayList<Students> students = new ArrayList<>();

    // Adding sstudents to the expanding list 
    public void add(Students s){

        students.add(s);

        System.out.println("Student Added");

    }
    // Display

    public void display(){

        if(students.isEmpty()){

            System.out.println("No Students");

        }


        for(Students s : students){

            System.out.println(s);

        }

    }

    // Search

    public void search(int id){
        for(Students s : students){

            if(s.getStudentID()==id){

                System.out.println(s);

                return;
            }
        }
        System.out.println("Student Not Found");

    }
    // Update

    public void update(int id,String name,String dept,double gpa){

        for(Students s : students){
            if(s.getStudentID()==id){

                s.setName(name);

                s.setDepartment(dept);

                s.setGpa(gpa);


                System.out.println("Updated");

                return;

            }

        }

        System.out.println("Not Found");


    }
    // Delete
    public void delete(int id){
        for(int i=0;i<students.size();i++){


            if(students.get(i).getStudentID()==id){


                students.remove(i);


                System.out.println("Deleted");


                return;


            }

        }


        System.out.println("Not Found");


    }
    // Report
    public void report(){
        if(students.isEmpty()){

            System.out.println("No Data");

            return;

        }



        double highest = students.get(0).getGpa();

        double lowest = students.get(0).getGpa();

        double total = 0;




        for(Students s:students){
            if(s.getGpa()>highest){

                highest=s.getGpa();

            }



            if(s.getGpa()<lowest){

                lowest=s.getGpa();

            }



            total += s.getGpa();


        }



        System.out.println("Total Students: "+students.size());

        System.out.println("Highest GPA: "+highest);

        System.out.println("Lowest GPA: "+lowest);

        System.out.println("Average GPA: "+total/students.size());

    }



}