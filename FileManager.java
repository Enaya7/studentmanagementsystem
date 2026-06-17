import java.io.*;
import java.util.ArrayList;

public class FileManager {
    static String folder="studentmanagement";
    // Create folder

    public static void createFolder(){

        File file = new File(folder);


        if(!file.exists()){

            file.mkdir();

        }
    }
    // Text File
    public static void saveText(ArrayList<Students> students){

        try{

            PrintWriter writer =
                    new PrintWriter(folder+"/students.txt");

            for(Students s:students){


                writer.println(s);
            }

            writer.close();


            System.out.println("Text Saved");

        }
        catch(Exception e){


            System.out.println("Error");

        }


    }
    // Binary File
    public static void saveBinary(ArrayList<Students> students){

        try{

            DataOutputStream out =
                    new DataOutputStream(
                    new FileOutputStream(folder+"/students.dat"));

            for(Students s:students){

                out.writeInt(s.getStudentID());

                out.writeUTF(s.getName());

                out.writeDouble(s.getGpa());


            }
            out.close();
            System.out.println("Binary Saved");

        }

        catch(Exception e){

            System.out.println("Error");

        }

    }
    // Object File
    public static void saveObject(ArrayList<Students> students){

        try{

            ObjectOutputStream out =
                    new ObjectOutputStream(
                    new FileOutputStream(folder+"/students.obj"));

            out.writeObject(students);

            out.close();

            System.out.println("Object Saved");

        }

        catch(Exception e){

            System.out.println("Error");

        }

    }
    // Backup
    public static void backup(){

        try{

            FileInputStream in =
                    new FileInputStream(folder+"/students.obj");

            FileOutputStream out =
                    new FileOutputStream(folder+"/backup.obj");

            int data;

            while((data=in.read())!=-1){

                out.write(data);


            }
            in.close();

            out.close();

            System.out.println("Backup Done");

        }

        catch(Exception e){

            System.out.println("Error");

        }


    }
    // File info
    public static void fileInfo(){

        File file =
                new File(folder+"/students.txt");

        System.out.println("Name: "+file.getName());

        System.out.println("Path: "+file.getAbsolutePath());

        System.out.println("Size: "+file.length()+" bytes");


    }



}