

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {
  public static void main(String[] args) {
    try {
      Service s = new Service();
      var reader = new BufferedReader(new InputStreamReader(System.in));

      while (true) {
        System.out.println("1 - Dodaj studenta");
        System.out.println("2 - wypisz wszystkich studentów");
        System.out.println("0 - wyjście");

        String choice = reader.readLine();

        if (choice.equals("1")) {
          System.out.print("Podaj imie studenta ");
          String imie = reader.readLine();

          System.out.print("Podaj wiek studenta ");
          int wiek = Integer.parseInt(reader.readLine());

          System.out.print("Podaj date urodzenia studenta. ");
          String dataUrodzenia = reader.readLine();

          s.addStudent(new Student(imie, wiek, dataUrodzenia));
  
        } else if (choice.equals("2")) {
          var students = s.getStudents();
          for (Student current : students) {
            System.out.println(" Imie:" + current.GetImie() +  ",  Wiek: " + current.GetWIek() + ",  Data urodzenia: " + current.GetDataUrodzenia());
          }
        } else if (choice.equals("0")) {
          break;
        } else {
          System.out.println("nieprawidlowa opcja ");
        }
      }
    } catch (IOException e) {
      System.out.println("Błąd operacji " + e.getMessage());
    }
  }
}
/*
  Commit5_1.1.  Zmodyfikuj klasę Main i Student oraz dostosuj resztę programu, aby dodawać dodatkowo datę urodzenia studenta (jako String).

Commit5_1.2. Zaimplementuj metodę findStudentByName klasy Service. 

  */