package org.example;

import org.example.entities.Student;

import java.util.List;
import java.util.Scanner;

public class Option {

    Scanner sc=new Scanner(System.in);
    void addStore(){
        sc.nextLine();
        Student student=new Student();
        StudentService service=new StudentService();
        System.out.println("Enter Name: ");
        String name=sc.nextLine();
        student.setName(name);
        sc.nextLine();
        System.out.println("Enter Course: ");
        String course=sc.nextLine();
        student.setCourse(course);
        service.saveStudent(student);

    }
    void getStudentById(){
        Student student=new Student();
        StudentService service=new StudentService();
        System.out.println("Enter ID For Display ");
        long id=sc.nextLong();
        Student ss=service.getById(id);
        System.out.println(ss.getId());
        System.out.println(ss.getName());
        System.out.println(ss.getCourse());

    }
    void update_ById() {
        System.out.println("Enter ID For Update ");
        long id = sc.nextLong();
        sc.nextLine();

        System.out.println("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Enter course: ");
        String course = sc.nextLine();

        Student student = new Student();
        student.setName(name);
        student.setCourse(course);

        StudentService service = new StudentService();
        Student studnet=service.updateStudent(id, student);
        if(studnet!=null) {

            System.out.println("Successfully Updated!");
        }else{
            System.out.println("Data Not Update Beacouse Id is not Exist ");
        }
    }

    void  delete_Id(){
        System.out.println("Enter Id For Delete: ");
        long id=sc.nextLong();
        StudentService service=new StudentService();
        service.deleteStudent(id);


    }
    void getAllStudent(){
        StudentService service=new StudentService();
        List<Student> stu=service.getAllStudent();

            for (Student s : stu) {
                System.out.println("ID:  " + s.getId() + "  NAME:   " + s.getName() + "   COURSE  " + s.getCourse());
            }

    }


    void optionChoose(){
        int option;
        while(true){
            System.out.println("Choose Any Option: ");
            System.out.println("1-Add Student: ");
            System.out.println("2-Get Student ByID: ");
            System.out.println("3-Update Student ByID: ");
            System.out.println("4- Delete Student By ID: ");
            System.out.println("5- Get All Student: ");
            option=sc.nextInt();
            switch (option){
                case 1:
                    addStore();
                    break;
                case 2:
                    getStudentById();
                    break;
                case 3:
                    update_ById();
                    break;
                case 4:
                    delete_Id();
                    break;
                case 5:
                    allStudent();
                    break;
                default:
                    System.out.println("Choose Correct option! ");
                    break;
            }
        }
    }
}

