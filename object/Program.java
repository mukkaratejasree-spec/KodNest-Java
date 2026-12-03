package object;

public abstract class Program {
    abstract void disp1();
    abstract void disp2();

    public static void main(String[] args) {
        Program p = new Program() {
            @Override
            void disp1() {
                System.out.println("Inside disp1");
            }

            @Override
            void disp2() {
                System.out.println("Inside disp2");
            }
        };
        p.disp1();
        p.disp2();
    }
}
