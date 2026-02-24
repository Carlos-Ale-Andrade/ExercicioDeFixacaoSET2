
import java.util.HashSet;

import java.util.Set;

public class Course implements Comparable<Course> {
    private String coursename;
    private Instructor instructor;
    private Set<Student> students = new HashSet<>();
   
    
    public Course(String name, Instructor instructor2){
        this.coursename = name;
        this.instructor = instructor2;
        
    }


    public String getCoursename() {
        return coursename;
    }
    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }
    public Instructor getInstructor() {
        return instructor;
    }
    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }
    public Set<Student> getStudents() {
        return students;
    }
    public void setStudents(Student student) {
        this.students.add(student);
    }


    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((coursename == null) ? 0 : coursename.hashCode());
        result = prime * result + ((students == null) ? 0 : students.hashCode());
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
        Course other = (Course) obj;
        if (coursename == null) {
            if (other.coursename != null)
                return false;
        } else if (!coursename.equals(other.coursename))
            return false;
        if (students == null) {
            if (other.students != null)
                return false;
        } else if (!students.equals(other.students))
            return false;
        return true;
    }


    @Override
    public int compareTo(Course o) {
        for(Student thisStudent : students){
            for(Student otherStudent : o.getStudents()){
                if(thisStudent.getName().equals(otherStudent.getName())){
                    return 1;
                }
            }
        }
        return 0;
    }

}
