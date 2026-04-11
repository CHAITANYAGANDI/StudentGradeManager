public class Student {

    private String name;
    private int age;
    private int mark1;
    private int mark2;
    private int mark3;

    public Student(String name, int age, int mark1, int mark2, int mark3){

        setName(name);
        setAge(age);
        setMark1(mark1);
        setMark2(mark2);
        setMark3(mark3);

    }

    public int calculateTotal(){

        return mark1+mark2+mark3;


    }

    public double calculateAverage(){

            return (double) calculateTotal()/3.0;
    }

    public void displayStudentInfo(){

        System.out.println("Student Name: "+name);
        System.out.println("Student Age: "+age);
        System.out.println("Mark 1: "+mark1);
        System.out.println("Mark 2: "+mark2);
        System.out.println("Mark 3: "+mark3);

        System.out.println("Total marks: "+calculateTotal());
        System.out.printf("Average marks: "+"%.2f%n",calculateAverage());
        System.out.println("Result: "+getResult());
        System.out.println("Grade: "+getGrade());

        
    }

    public String getResult(){

        double average = calculateAverage();

       if(average>=35.00){

            return "Pass";
        }

        else{

            return "Fail";
        }
    }

    public void setName(String name){
        
        if(name!=null && !name.trim().isEmpty()){

            this.name = name;

        }

    }

    public String getName(){

        return name;
    }

    public void setAge(int age){

        if (age > 0 && age <= 100) {
            this.age = age;
        }
    }

    public int getAge(){

        return age;
    }

    public void setMark1(int mark1){

        if (mark1 >= 0 && mark1 <= 100) {
            this.mark1 = mark1;
        }
    }

    public int getMark1(){

        return mark1;
    }


     public void setMark2(int mark2){

        if (mark2 >= 0 && mark2 <= 100) {
            this.mark2 = mark2;
        }
    }

    public int getMark2(){

        return mark2;
    }


     public void setMark3(int mark3){

        if (mark3 >= 0 && mark3 <= 100) {
            this.mark3 = mark3;
        }
    }

    public int getMark3(){

        return mark3;
    }

    public String getGrade(){

        double average = calculateAverage();

        if(average>=90.00){

            return "A";

        }

        else if(average>=75.00){

            return "B";
        }

        else if(average>=50.00){

            return "C";
        }

        else{

            return "D";
        }
    }

}


