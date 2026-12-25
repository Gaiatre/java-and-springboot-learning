package com.example.spring.test;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;

import org.springframework.jdbc.core.RowMapper;

@RestController
public class StudentController {

    private final JdbcTemplate jdbcTemplate;//declares object that we need to use for sql queries

    private final RowMapper<Student> mapper = (rs, rowNum) -> {
        return new Student(//creating student object
            rs.getInt("id"),
            rs.getString("name"),
            rs.getInt("age")
        );
    };

    public StudentController(JdbcTemplate jdbcTemplate) {//constructor injector
        this.jdbcTemplate = jdbcTemplate;
    }

    // @GetMapping("/students")
    // public String getStudents() {

    //     return jdbcTemplate.queryForList(
    //         "SELECT * FROM students"//executes SQL query and returns the results as a list of maps. i.e. List<Map<String, Object>>, so list of elements, these elements r key value pairs, i.e name:gayatri, age:23
    //     ).toString();
    // }
    @GetMapping("/students")
    public List<Student> getStudents() {


    return jdbcTemplate.query("SELECT * FROM students", mapper);//diff bw this and queryList is that automaticaly creates maps and returns it, in this u specify which java object the row becomes. in this case student
}
    @PostMapping("/students")
        public String addStudent(@RequestBody Student student) {

        String sql = "INSERT INTO students (name, age) VALUES (?, ?)";

        jdbcTemplate.update(
            sql,
            student.getName(),
            student.getAge()
     );

    return "Student added successfully!";
}
    @PutMapping("/students/{id}")
        public String updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        String sql = "UPDATE students SET name = ?, age = ? WHERE id = ?";

        jdbcTemplate.update(
            sql,
            student.getName(),
            student.getAge(),
            id
            );

        return "Student updated successfully!";
}
    @DeleteMapping("/students/{id}")
        public String deleteStudent(@PathVariable int id) {

        String sql = "DELETE FROM students WHERE id = ?";

        jdbcTemplate.update(sql, id);

        return "Student deleted successfully!";
}
    @GetMapping("/students/{id}")
        public Student getStudentById(@PathVariable int id) {

            String sql = "SELECT * FROM students WHERE id = ?";

            return jdbcTemplate.queryForObject(sql, mapper, id);
        }
}

//RowMapper<Student> mapper = new RowMapper<Student>() {

//     @Override
//     public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
//         return new Student(
//             rs.getInt("id"),
//             rs.getString("name"),
//             rs.getInt("age")
//         );
//     }
// };would look like this without lambda