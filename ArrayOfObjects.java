class Student {
    int rollNo;
    String name = "";
    int marks;
}

public class ArrayOfObjects {
    public static void main(String[] args)
    {
        Student s1 = new Student();
        s1.rollNo = 1;
        s1.name = "Shubham";
        s1.marks = 99;

        Student s2 = new Student();
        s2.rollNo = 2;
        s2.name = "Navin";
        s2.marks = 88;

        Student s3 = new Student();
        s3.rollNo = 3;
        s3.name = "Suraj";
        s3.marks = 78;

        Student students[] = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        // Normal For loop
        for(int i = 0; i<students.length; i++)
        {
            System.out.println(students[i].name + " : " + students[i].marks);
        }

        // Enhanced For loop
        System.out.println("\nby using enhanced for loop");
        for (Student stud : students)
        {
            System.out.println(stud.name + " : " + stud.marks);
        }
    }
}
