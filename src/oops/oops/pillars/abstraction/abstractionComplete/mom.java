package oops.oops.pillars.abstraction.abstractionComplete;

interface Mom {
    void cook();
}

interface Dad {
    void cook();
}

class Child implements Mom, Dad {
    public void cook() {
        System.out.println("Child is cooking");
    }

    public static void main(String[] args) {
        Child c = new Child();
        c.cook();
    }
}