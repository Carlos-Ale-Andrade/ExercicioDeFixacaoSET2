import java.util.HashMap;
import java.util.Map;

public class CourseManager {
    
   
    private static CourseManager instance;
    
    private Map<String, Course> poolDeCursos = new HashMap<>();

    private CourseManager() {}

    public static CourseManager getInstance() {
        if (instance == null) {
            instance = new CourseManager();
        }
        return instance;
    }

    
    public Course getOrCreateCourse(String nome, Instructor instructor) {
        Course curso = poolDeCursos.get(nome);
        if (curso != null) {
            return curso;
        }
        curso = new Course(nome, instructor);
        poolDeCursos.put(nome, curso);
        return curso;
    }

    public Map<String, Course> getPoolDeCursos() {
        return poolDeCursos;
    }

    public Course getCourse(String nome) {
        return poolDeCursos.get(nome);
    }
}