import java.util.ArrayList;
import java.util.Scanner;

public class StudentTest{

    public static void addStudent(Scanner input, ArrayList<Student> students){

        input.nextLine();

        System.out.println("Enter name: ");
        String studentName = input.nextLine();
        
        System.out.println("Enter age: ");
        int studentAge = input.nextInt();

        System.out.println("Enter mark1: ");
        int studentMark1 = input.nextInt();
        
        System.out.println("Enter mark2: ");
        int studentMark2 = input.nextInt();

        System.out.println("Enter mark3: ");
        int studentMark3 = input.nextInt();


        students.add(new Student(studentName,studentAge,studentMark1,studentMark2,studentMark3));

        System.out.println("Student added successfully");


    }

    public static void viewAllStudents(ArrayList<Student> students){

        if(students.isEmpty()){

            System.out.println("No student data for now");
        }

        else{

            System.out.println("Total students: " + students.size());
            
            for(Student s:students){
        
                s.displayStudentInfo();
                System.out.println();
            }
        }
    }

    public static Student findStudentByName(ArrayList<Student> students, String studentName){

         for(Student student:students){

            if(student.getName().equalsIgnoreCase(studentName)){

                return student;

            }
         }

         return null;

    }

    public static void searchStudent(Scanner input, ArrayList<Student> students){

        input.nextLine();

        System.out.println("Enter student name to search: ");
        String studentName = input.nextLine();

        Student foundStudent = findStudentByName(students, studentName);

        if(foundStudent!=null){

            foundStudent.displayStudentInfo();
        }

        else{

            System.out.println("Student not found");
        }
    }


    public static void deleteStudent(Scanner input, ArrayList<Student> students){


        input.nextLine();

        System.out.println("Enter student name to delete: ");
        String studentName = input.nextLine();

        Student foundStudent = findStudentByName(students, studentName);

        if(foundStudent!=null){

            students.remove(foundStudent);
            System.out.println("Student deleted successfully");
        }

        else{

            System.out.println("Student not found");
        }

    }


    public static void updateStudentMarks(Scanner input, ArrayList<Student> students){

        input.nextLine();

        System.out.println("Enter student name to update marks: ");
        String studentName = input.nextLine();

        Student foundStudent = findStudentByName(students, studentName);

        
        if(foundStudent!=null){

                System.out.println("Enter updated mark1: ");
                int updatedStudentMark1 = input.nextInt();

                System.out.println("Enter updated mark2: ");
                int updatedStudentMark2 = input.nextInt();

                System.out.println("Enter updated mark3: ");
                int updatedStudentMark3 = input.nextInt();

                foundStudent.setMark1(updatedStudentMark1);
                foundStudent.setMark2(updatedStudentMark2);
                foundStudent.setMark3(updatedStudentMark3);

                System.out.println("Student marks updated successfully");
        }

        else{

            System.out.println("Student not found");
        }

    }

    public static void menu(){

        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Exit");
        System.out.println("4. Search Student by Name");
        System.out.println("5. Remove Student by Name");
        System.out.println("6. Update Student marks by Name");

    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();


        while(true){

            menu();

            int userChoice = input.nextInt();

            if(userChoice == 1){

                addStudent(input, students);
            }

            else if(userChoice == 2){

                viewAllStudents(students);
                
            }

            else if(userChoice == 3){

                System.out.println("Exiting...");
                break;
            }

            else if(userChoice == 4){
                
                searchStudent(input,students);

            }

            else if(userChoice == 5){

                deleteStudent(input, students);

            }

            else if(userChoice == 6){

                updateStudentMarks(input, students);

            }   


            else{

                System.out.println("Invalid choice");
            }

        }

        input.close();
        

    }

}