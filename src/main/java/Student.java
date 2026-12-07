public class Student {

  private String Imie;
  private int Wiek;
  private String DataUrodzenia;

  public Student(String imie, int wiek, String dataUrodzenia) {
    Imie = imie;
    Wiek = wiek;
    DataUrodzenia = dataUrodzenia;
  }

  public String GetImie() {return Imie;}
  public int GetWIek() {return Wiek;}
  public String GetDataUrodzenia() {return DataUrodzenia;}

  public String ToString() {
    return Imie + " " + Integer.toString(Wiek) +  " " + DataUrodzenia;
  }

  public static Student Parse(String str) {
    String[] data = str.split(" ");
    if(data.length != 3) 
      return new Student("Parse Error", -1, "");
    return new Student(data[0], Integer.parseInt(data[1]), data[2]);
  }
}