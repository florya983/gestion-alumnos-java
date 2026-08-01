
package beeginerstudentssystem;

import java.util.ArrayList;
import java.util.List;

public class Course {

    public void changeGrade(List<Student> courseStudents, String nameToSearch, int newGrade) {
        for (Student s : courseStudents) {
            System.out.println("Searching: " + nameToSearch);
            System.out.println("Current student: " + s.name);
            if (s.name.equalsIgnoreCase(nameToSearch)) {
                System.out.println("Student found!");
                s.grade = newGrade;
            }
        }
    }

    public float calculateCourseAverage(List<Student> courseStudents) {
        int sum = 0;

        for (Student s : courseStudents) {
            sum += s.grade;
        }

        return (float) sum / courseStudents.size();
    }

    public int calculateHighestGrade(List<Student> courseStudents) {
        if (courseStudents.isEmpty()) {
            return -1;
        }

        int highestGrade = courseStudents.get(0).grade;

        for (Student s : courseStudents) {
            if (s.grade > highestGrade) {
                highestGrade = s.grade;
            }
        }

        return highestGrade;
    }

    public int calculateLowestGrade(List<Student> courseStudents) {
        if (courseStudents.isEmpty()) {
            return -1;
        }

        int lowestGrade = courseStudents.get(0).grade;

        for (Student s : courseStudents) {
            if (s.grade < lowestGrade) {
                lowestGrade = s.grade;
            }
        }

        return lowestGrade;
    }

    public String findStudentWithHighestGrade(List<Student> courseStudents, int highestGrade) {

        String studentFound = "";

        for (Student s : courseStudents) {
            if (s.grade == highestGrade) {
                studentFound = s.name;
            }
        }

        return studentFound;
    }

    public String findStudentWithLowestGrade(List<Student> courseStudents, int lowestGrade) {

        String studentFound = "";

        for (Student s : courseStudents) {
            if (s.grade == lowestGrade) {
                studentFound = s.name;
            }
        }

        return studentFound;
    }

    public List<Student> getApprovedStudents(List<Student> courseStudents) {

        List<Student> approvedStudents = new ArrayList<>();

        for (Student s : courseStudents) {
            if (s.grade >= 4 && s.project) {
                approvedStudents.add(s);
            }
        }

        return approvedStudents;
    }

    public void showStudents(List<Student> courseStudents) {

        System.out.println("Students in the course:");

        for (Student s : courseStudents) {
            System.out.println(s.name);
            System.out.println(s.grade);
            System.out.println(s.project);
        }
    }
}
