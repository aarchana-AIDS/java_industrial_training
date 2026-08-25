package oops.Threads.lambda.WithoutLambda;

interface Greeting {
    void sayHello();
}
class demo {
    public static void main(String[] args) {
        Greeting g = new Greeting() {
            @Override public void sayHello() {
                System.out.println("Hello World");
            }
        };
        g.sayHello();
    }
}
