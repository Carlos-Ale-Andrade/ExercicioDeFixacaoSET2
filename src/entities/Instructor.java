
import java.util.HashSet;

import java.util.Set;

public class Instructor {
    private String name;
    private Set<Student> students = new HashSet<>();
    private Set<Course> courses = new HashSet<>();
    
    public int incrementStudentList() {
        for (Course course : courses) {
            for (Student student : course.getStudents()) {
                students.add(student);
            }
        }
        return students.size();
    }
    
    public Instructor(String name){
        this.name = name;
    }




    public Set<Course> getCourses() {
        return courses;
    }
    public void setCourses(Course course) {
        this.courses.add(course);
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {

        this.name = name;
    }
    public Set<Student> getStudents() {
        return students;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Instructor other = (Instructor) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        return true;
    }
    
}
