import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        String path = "C:\\Users\\CARLOS\\Downloads\\itens.csv";
        CourseManager courseManager = CourseManager.getInstance();
        List<Student> students = new ArrayList<>();
        List<Instructor> instructors = new ArrayList<>();
        

        try (BufferedReader bf = new BufferedReader(new FileReader(path))) 
        {
            String line = bf.readLine();
            line = bf.readLine();

            while (line != null) {
                String[] fields = line.split(",");
                
                String[] coursename = fields[1].split(";");
                String[] instructorname = fields[2].split(";");
                
                for(int i = 0; i < coursename.length; i++){
                    
                    Instructor instructor = new Instructor(instructorname[i]);
                    Course course = courseManager.getOrCreateCourse(coursename[i], instructor);
                    Student student = new Student(fields[0], courseManager.getCourse(coursename[i]));
                    student.addCourse(coursename, instructorname);
                    student.setIdHashCode(student.hashCode());
                    students.add(student);
                    
                    course.setStudents(student);
                    instructor.setCourses(course);
                    if(!instructors.contains(instructor)){
                        instructors.add(instructor);
                    }
                }      
                line = bf.readLine();
            }
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
        
        for (Instructor instructor : instructors) {
            
            int i = instructor.incrementStudentList();
            System.out.println(instructor.getName() + ": " + " Students: " + i);
        }
        sc.close();
    }

}

