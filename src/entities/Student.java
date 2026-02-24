
import java.util.HashSet;

import java.util.Set;

public class Student {
    private String name;
    private Integer idHashCode;
    private Set<Course> courses = new HashSet<>();

    public void addCourse(String[] course, String[] instructor){
        for(int i = 0; i < course.length; i++){
            Instructor instructor1 = new Instructor(instructor[i]);
            Course course1 = new Course(course[i], instructor1);
            this.courses.add(course1);
        }
    }

    public Student(String name, Course course){
        this.name = name;
        this.courses.add(course);
    }

    public Student(String name){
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
    public void setIdHashCode(Integer idHashCode) {
        this.idHashCode = idHashCode;
    }
    public Integer getIdHashCode() {
        return idHashCode;
    }


    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((idHashCode == null) ? 0 : idHashCode.hashCode());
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
        Student other = (Student) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (idHashCode == null) {
            if (other.idHashCode != null)
                return false;
        } else if (!idHashCode.equals(other.idHashCode))
            return false;
        return true;
    }
}
