import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    try {
      Service s = new Service();
      Scanner scanner = new Scanner(System.in);

      while (true) {
        System.out.println("\nWybierz opcję:");
        System.out.println("1 - Dodaj nowego studenta");
        System.out.println("2 - Wypisz wszystkich studentów");
        System.out.println("3 - Znajdź studenta po imieniu");
        System.out.println("4 - Usuń studenta");
        System.out.println("5 - Zaktualizuj dane studenta");
        System.out.println("0 - Wyjdź");

        int option = scanner.nextInt();
        scanner.nextLine();

        switch (option) {
          case 1:
            System.out.println("Podaj imię:");
            String name = scanner.nextLine();
            System.out.println("Podaj nazwisko:");
            String lastName = scanner.nextLine();
            System.out.println("Podaj wiek:");
            int age = scanner.nextInt();
            System.out.println("Podaj numer indeksu:");
            int indexNumber = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Podaj datę urodzenia (np. 15-04-2003):");
            String date = scanner.nextLine();

            s.addStudent(new Student(name, lastName, age, indexNumber, date));
            break;
          case 2:
            var students = s.getStudents();
            for (Student current : students) {
              System.out.println(current.ToString());
            }
            break;
          case 3:
            System.out.println("Podaj imię studenta do wyszukania:");
            String searchName = scanner.nextLine();
            Student found = s.findStudentByName(searchName);
            if (found != null) {
              System.out.println("Znaleziono: " + found.ToString());
            } else {
              System.out.println("Nie znaleziono studenta o takim imieniu.");
            }
            break;
          case 4:
            System.out.println("Podaj imię studenta do usunięcia:");
            String delName = scanner.nextLine();
            System.out.println("Podaj nazwisko studenta do usunięcia:");
            String delLastName = scanner.nextLine();
            if (s.deleteStudent(delName, delLastName)) {
              System.out.println("Student został usunięty.");
            } else {
              System.out.println("Nie znaleziono takiego studenta.");
            }
            break;
          case 5:
            System.out.println("Podaj imię studenta:");
            String updName = scanner.nextLine();
            System.out.println("Podaj nazwisko studenta:");
            String updLastName = scanner.nextLine();
            System.out.println("Podaj nowy wiek:");
            int newAge = scanner.nextInt();
            scanner.nextLine();

            if (s.updateStudentAge(updName, updLastName, newAge)) {
              System.out.println("Wiek studenta został zaktualizowany.");
            } else {
              System.out.println("Nie znaleziono takiego studenta.");
            }
            break;
          case 0:
            System.out.println("Koniec programu.");
            return;
          default:
            System.out.println("Nieznana opcja.");
        }
      }
    } catch (IOException e) {

    }
  }
}