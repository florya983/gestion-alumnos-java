package beginnerstudentssystem;

import java.util.*;

public class Main {

     public static void main(String[] args) {
          int option = -1;
          Course course = new Course();
          Scanner console = new Scanner(System.in);
          System.out.println("Beginner Students System");
          System.out.println("Enter the number of students in the course");
          int numberOfStudents = console.nextInt();
          console.nextLine();
          List<Student> courseStudents = new ArrayList<>();
          for (int i = 0; i < numberOfStudents; i++) {
               Student student = new Student();
               System.out.println("Enter student's first and last name");
               String name = console.nextLine();
               if (student.validateName(name)) {
                    student.saveName(name);
               }
               System.out.println("Enter student grade");
               int grade = console.nextInt();
               while (!student.validateGrade(grade)) {
                    System.out.println("Invalid grade. Enter a grade between 1 and 10");
                    grade = console.nextInt();
               }
               student.saveGrade(grade);
               System.out.println("Did the student pass the project? Answer true/false");
               boolean project = console.nextBoolean();
               console.nextLine();
               student.saveProjectApproval(project);
               courseStudents.add(student);
          }

          while (option != 0) {
               System.out.println("""
                         Enter the desired option:
                         1: List all students in the course
                         2: Show the course average grade
                         3: Show the student with the highest grade
                         4: Show the student with the lowest grade
                         5: Show students who passed
                         6: Change a student's grade
                         0: Exit
                         """);
               option = console.nextInt();
               console.nextLine();
               switch (option) {
                    case 1:
                         course.showStudents(courseStudents);
                         break;

                    case 2:
                         float averageGrade = course.calculateCourseAverage(courseStudents);
                         System.out.println("The course average grade is: " + averageGrade);
                         break;

                    case 3:

                         int highestGrade = course.calculateHighestGrade(courseStudents);
                         String studentWithHighestGrade = course.findStudentWithHighestGrade(courseStudents,
                                   highestGrade);
                         System.out.println(
                                   "The highest grade in the course is: " + highestGrade + " from the student: "
                                             + studentWithHighestGrade);
                         break;

                    case 4:

                         int lowestGrade = course.calculateLowestGrade(courseStudents);
                         String studentWithLowestGrade = course.findStudentWithLowestGrade(courseStudents, lowestGrade);
                         System.out.println(
                                   "The lowest grade in the course is: " + lowestGrade + " from the student: "
                                             + studentWithLowestGrade);
                         break;

                    case 5:

                         List<Student> approvedStudents = course.getApprovedStudents(courseStudents);
                         for (Student s : approvedStudents) {
                              System.out.println(s.name);
                              System.out.println(s.grade);
                              System.out.println(s.project);

                         }
                         break;

                    case 6:

                         System.out.println("Enter student's first and last name");
                         String studentName = console.nextLine();
                         System.out.println("Enter new grade");
                         int newGrade = console.nextInt();
                         console.nextLine();
                         course.changeGrade(courseStudents, studentName, newGrade);
                         for (Student s : courseStudents) {
                              System.out.println(s.name);
                              System.out.println(s.grade);
                              System.out.println(s.project);

                         }
                         break;

                    case 0:

                         System.out.println("Exiting system");
                         break;

                    default:

                         System.out.println("Invalid option");
                         break;
               }
          }

          console.close();
     }
}
