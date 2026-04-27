class Pojazd {
  String marka = "Generyczna";
}

class Samochod extends Pojazd {
  int liczbaDrzwi = 5;

  public void info() {
    System.out.println("Marka: " + marka + ", Drzwi: " + liczbaDrzwi);
  }
}
