import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class Service {

  public void addStudent(Student student) throws IOException {
    var f = new FileWriter("db.txt", true);
    var b = new BufferedWriter(f);
    b.append(student.ToString());
    b.newLine();
    b.close();
  }

  public Collection<Student> getStudents() throws IOException {
    var ret = new ArrayList<Student>();
    var f = new FileReader("db.txt");
    var reader = new BufferedReader(f);
    String line = "";
    while (true) {
      line = reader.readLine();
      if(line == null)
        break;
      ret.add(Student.Parse(line));
    }
    reader.close();
    return ret;
  }

  public Student findStudentByName(String name) throws IOException {
  var students = this.getStudents();
  for (Student current : students) {
    if (current.GetName().equals(name)) {
      return current;
    }
  }
  return null;
}
public boolean deleteStudent(String name, String lastName) throws IOException {
    var students = this.getStudents();
    boolean removed = students.removeIf(s -> s.GetName().equals(name) && s.GetLastName().equals(lastName));

    if (removed) {
      var f = new FileWriter("db.txt", false);
      var b = new BufferedWriter(f);
      for (Student s : students) {
        b.write(s.ToString());
        b.newLine();
      }
      b.close();
    }
    return removed;
  }
  public boolean updateStudentAge(String name, String lastName, int newAge) throws IOException {
    var students = this.getStudents();
    boolean updated = false;

    for (Student s : students) {
      if (s.GetName().equals(name) && s.GetLastName().equals(lastName)) {
        s.SetAge(newAge);
        updated = true;
      }
    }

    if (updated) {
      var f = new FileWriter("db.txt", false);
      var b = new BufferedWriter(f);
      for (Student s : students) {
        b.write(s.ToString());
        b.newLine();
      }
      b.close();
    }
    return updated;
  }
}