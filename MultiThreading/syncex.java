class power {
    void printPower(int n) {
        int temp = 1;
        for(int i=1;i<=5;i++) {
            temp = n*temp;
            System.out.println(Thread.currentThread().getName()+ " " + temp);
            try {
                Thread.sleep(500);
            }
            catch(Exception e) {
                System.out.println(e);
            }
        }
    }
}

class Thread1 extends Thread {
    power p;
    Thread (power p)
    {
        this.p=p;
    } 
    public void run()
    {
        p.printpower(4);
    }
}

class Thread2 extends Thread {
    power p;
    Thread (power p)
    {
        this.p=p;
    } 
    public void run()
    {
        p.printpower(10);
    }
}

public class syncex {
    public static void main(String[] args) {
        power obj1 = new power();
        Thread1 p1 = new Thread1(obj1);
        Thread2 p2 = new Thread2(obj1);
        p1.start();
        p2.start();
    }
}

