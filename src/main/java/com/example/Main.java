package com.example;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Student s[]=new Student[50];

        int count=0;
        int choice;

        while(true)
        {
            IO.println("\n-------STUDENT MANAGEMENT SYSTEM-------\n");
            IO.println("1. Add Student");
            IO.println("2. Display All Students");
            IO.println("3. Search Student");
            IO.println("4. Update Student");
            IO.println("5. Delete Student");
            IO.println("6. Exit");

            IO.println("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice)
            {
                case 1:
                    s[count]=new Student();
                    IO.println("Enter Student id: ");
                    int id=sc.nextInt();
                    IO.println("Enter Student name: ");
                    String name=sc.next();
                    IO.println("Enter Student course: ");
                    String course=sc.next();
                    IO.println("Enter Student marks: ");
                    int marks=sc.nextInt();
                    s[count].setData(id,name,course,marks);
                    count++;
                    IO.println(".....Student Added Successfully....");
                    break;
                  case 2:
                      IO.println("\nID Name Course Marks");
                      for(int i=0;i<count;i++) {
                          s[i].display();
                      }
                      break;
                   case 3:
                       IO.println("Enter Student id to search: ");
                       int sid=sc.nextInt();
                       int flag=0;
                       for(int i=0;i<count;i++) {
                           if(s[i].getId()==sid)
                           {
                               s[i].display();
                               flag=1;
                           }
                       }
                       if(flag==0)
                       {
                           IO.println("Student not found");
                       }
                       break;
                       case 4:
                           IO.println("Enter Student id to update : ");
                           int uid=sc.nextInt();
                           for(int i=0;i<count;i++) {
                               if(s[i].getId()==uid)
                               {
                                   IO.println("Enter Student name to update : ");
                                   String name1=sc.next();
                                   s[i].setName(name1);
                                   IO.println("Enter Student course to update : ");
                                   String course1=sc.next();
                                   s[i].setCourse(course1);
                                   IO.println("Enter Student marks to update : ");
                                   int marks1=sc.nextInt();
                                   s[i].setMarks(marks1);
                                   IO.println("Student updated successfully.... ");

                               }
                           }
                           break;
                           case 5:
                               IO.println("Enter Student id to delete : ");
                               int deleteid=sc.nextInt();
                               for(int i=0;i<count;i++) {
                                   if(s[i].getId()==deleteid)
                                   {
                                       for(int j=i;j<count-1;j++) {
                                           s[j]=s[j+1];
                                       }
                                       count--;
                                       IO.println("Student deleted successfully....");
                                   }
                               }
                               break;
                               case 6:
                                   IO.println("End of project: ");
                                   System.exit(0);

                                default:
                                      IO.println("Invalid choice");            }



        }
    }
}
