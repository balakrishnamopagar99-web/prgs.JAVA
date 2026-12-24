interface flyable {
    void fly();
}

interface swimmable {
    void swim();
}

class duck implements flyable, swimmable {
    @Override
    public void fly() {
        System.out.println("duck is flying");
    }

    @Override
    public void swim() {
        System.out.println("duck is swimming");
    }

    public static void main(String[] args) {
        duck d = new duck();
        d.fly();
        d.swim();
    }
}