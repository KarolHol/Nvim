class Paliwo {
  String typ = "Benzyna";
}

class Silnik {
  void zatankuj(Paliwo p) {
    System.out.println("Tankowanie typu: " + p.typ);
  }
}

public class Mechanika {
  public static void main(String[] args) {
    Silnik s = new Silnik();
    Paliwo bak = new Paliwo();
    s.zatankuj(bak);
  }
}
