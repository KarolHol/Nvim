interface Sterowanie {
  void start();

  void stop();
}

class Dron implements Sterowanie {
  @Override
  public void start() {
    System.out.println("Dron startuje - śmigła w górę.");
  }

  @Override
  public void stop() {
    System.out.println("Dron ląduje.");
  }
}
