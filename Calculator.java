class Calculator {

    int Add(int a, int b){
        return a + b;
    }

    int Add(int a, int b, int c){
        return a + b + c;
    }

    double Add(double a, double b){
        return a + b;
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println("Add 2 int = " + c.Add(3, 4));
        System.out.println("Add 3 int = " + c.Add(3, 4, 5));
        System.out.println("Add 2 double = " + c.Add(10, 20));
    }
}