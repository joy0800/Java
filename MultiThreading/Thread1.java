class A extends Thread1{
    void run(){
        for(int i=1;i<=50;i++)
            System.out.println("A: "+ i+1);
    }

}
class B extends Thread1{
    void run(){
        for(int i=1;i<=50;i++)
            System.out.println("B: "+ i+1);
    }
}
class C extends Thread1{
    void run(){
        for(int i=1;i<=50;i++)
            System.out.println("C: "+ i+1);
    }
}

public class Thread1 {
    public static void main(String[] args) {
        A thrA = new A();
        B thrB = new B();
        C thrC = new A();
        thrA.start();
        thrB.start();
        thrC.start();
    }
}