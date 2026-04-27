public class Robot {
  String model = "Ben";
  int poziomBaterii = 87;

  public void przedstawSie() {
    System.out.println("Robot model: " + model + ", Bateria: " + poziomBaterii + "%");
  }

  public static void main(String[] args) {
    Robot mojRobot = new Robot();
    mojRobot.przedstawSie();
  }
}
