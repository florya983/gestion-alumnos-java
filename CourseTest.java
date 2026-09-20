
package beginnerstudentssystem;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class CourseTest {

    @Test
    public void testValidateName() {
        Student student = new Student();

        assertTrue(student.validateName("Student 1"));
        assertFalse(student.validateName(""));
        assertFalse(student.validateName(null));
    }

    @Test
    public void testValidateGrade() {
        Student student = new Student();

        assertTrue(student.validateGrade(5));
        assertTrue(student.validateGrade(10));
        assertFalse(student.validateGrade(0));
        assertFalse(student.validateGrade(11));
    }

    @Test
    public void testSaveStudentData() {
        Student student = new Student();

        student.saveName("Student 1");
        student.saveGrade(8);
        student.saveProjectApproval(true);

        assertEquals("Student 1", student.name);
        assertEquals(8, student.grade);
        assertTrue(student.project);
    }

    @Test
    public void testCalculateCourseAverage() {
        Course course = new Course();

        Student student1 = new Student();
        student1.saveGrade(8);

        Student student2 = new Student();
        student2.saveGrade(6);

        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);

        assertEquals(7.0, course.calculateCourseAverage(students));
    }

    @Test
    public void testCalculateHighestGrade() {
        Course course = new Course();

        Student student1 = new Student();
        student1.saveGrade(6);

        Student student2 = new Student();
        student2.saveGrade(9);

        Student student3 = new Student();
        student3.saveGrade(7);

        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);

        assertEquals(9, course.calculateHighestGrade(students));
    }

    @Test
    public void testCalculateLowestGrade() {
        Course course = new Course();

        Student student1 = new Student();
        student1.saveGrade(6);

        Student student2 = new Student();
        student2.saveGrade(9);

        Student student3 = new Student();
        student3.saveGrade(7);

        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);

        assertEquals(6, course.calculateLowestGrade(students));
    }

    @Test
    public void testFindStudentWithHighestGrade() {
        Course course = new Course();

        Student student1 = new Student();
        student1.saveName("Student 1");
        student1.saveGrade(6);

        Student student2 = new Student();
        student2.saveName("Student 2");
        student2.saveGrade(9);

        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);

        assertEquals("Student 2", course.findStudentWithHighestGrade(students, 9));
    }

    @Test
    public void testFindStudentWithLowestGrade() {
        Course course = new Course();

        Student student1 = new Student();
        student1.saveName("Student 1");
        student1.saveGrade(6);

        Student student2 = new Student();
        student2.saveName("Student 2");
        student2.saveGrade(9);

        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);

        assertEquals("Student 1", course.findStudentWithLowestGrade(students, 6));
    }

    @Test
    public void testGetApprovedStudents() {
        Course course = new Course();

        Student student1 = new Student();
        student1.saveName("Student 1");
        student1.saveGrade(8);
        student1.saveProjectApproval(true);

        Student student2 = new Student();
        student2.saveName("Student 2");
        student2.saveGrade(8);
        student2.saveProjectApproval(false);

        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);

        List<Student> approvedStudents = course.getApprovedStudents(students);

        assertEquals(1, approvedStudents.size());
        assertEquals("Student 1", approvedStudents.get(0).name);
    }

    @Test
    public void testChangeGrade() {
        Course course = new Course();

        Student student = new Student();
        student.saveName("Student 1");
        student.saveGrade(5);

        List<Student> students = new ArrayList<>();
        students.add(student);

        course.changeGrade(students, "Student 1", 9);

        assertEquals(9, student.grade);
    }

}
