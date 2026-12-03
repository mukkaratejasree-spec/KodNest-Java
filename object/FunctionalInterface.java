package object;

public class FunctionalInterface {
    @java.lang.FunctionalInterface
    interface ProgramInterface {
        void disp1(int a, int b);
    }

    public static void main(String[] args) {
        // Multi-line (block) lambda expression
        ProgramInterface p1 = (a, b) -> {
            System.out.println("Inside disp1: " + a + ", " + b);
        };
        p1.disp1(10, 20);

        // Single-line lambda expression
        ProgramInterface p2 = (a, b) -> System.out.println("Inside disp1");
        p2.disp1(10, 20);
    }
}
