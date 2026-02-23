class Circle {
    int radius = 0;
    Synchronized void calculated() {
        System.out.println("Calculate & display area of circle");
        if(radius == 0) {
            System.out.println("Waiting for radius");
            try {
                wait();
            }
            catch(Exception e) {
                System.out.println("Interupt Exception");
            }
        }
        System.out.println("Area = " + 3.14*radius*radius);
    }
    Synchronized void get(int r) {
        System.out.println("Entering radius");
        radius = r;
        System.out.println("radius value received");
        notify();
    }
    class Circle() {
        public static void main(String[] args) {
            Circle c = new Circle();
            newThread() {
                public void run() {
                    c.Calculate();
                }
            }
            start();
        }
    }
}