package polymporphismexample;

public class MainPolymorphismExample {

    public static void main(String[] args) {

        PerformSum performSum = new PerformSum();

        performSum.sum(4,5);
        performSum.sum(2,6,7);
        performSum.sum(4.5f,2);
        performSum.sum(8.98,9);
        performSum.sum(34.55,6.77);
    }
}
