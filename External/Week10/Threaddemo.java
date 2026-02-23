class GoodMorning extends Thread {
    public void run()
    {
        try
        {
            while(true){
                System.out.println("Good Morning");
                Thread.sleep(1000);
            }
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}

class Hello extends Thread {
    public void run()
    {
        try
        {
            while(true)
            {
                System.out.println("Hello");
                Thread.sleep(2000);
            }
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}

class Welcome extends Thread {
    public void run()
    {
        try
        {
            while(true)
            {
                System.out.println("Welcome");
                Thread.sleep(3000);
            }
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}

public class Threaddemo {
    public static void main(String[] args)
    {
        new GoodMorning().start();
        new Hello().start();
        new Welcome().start();
    }
}