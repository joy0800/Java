class A extends Thread {
    public void run() {
        for(int i=1;i<=50;i++) {
            System.out.println("A: "+ i);
            if(i==1)
            {
                yield();
            }
            System.out.println("From thread A" + i);
        }
    }
}
class B extends Thread {
    public void run() {
        for(int j=1;j<=50;j++) {
            System.out.println("B: "+ i);
            if(j==10) {
                stop();
            }
        }
        System.ou.println("Exit from B");
    }
}
class C extends Thread{
    void run(){
        for(int k=1;k<=50;k++) {
            System.out.println("C: "+ i);
            if(k==1)
            {
                try {
                    sleep(1000);
                }
                catch(Exception e) {
                    System.out.println();
                }
            }
        }
        System.out.println("Exit from C");
    }
}

public class ThreadMethod {
    public static void main(String[] args) {
        A threadA = new A();
        B threadB = new B();
        C threadC = new A();
        threadA.start();
        threadB.start();
        threadC.start();
    }
}