abstract class Figura {
    abstract double obliczPole();
}

class Kwadrat extends Figura {
    double bok = 5.0;

    @Override
    double obliczPole() {
        return bok * bok;
    }
}

