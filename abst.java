/* Important points for the abstract class
1. An abstract class cannot be instantiated
2. An abstract class can have constructors
3. Abstract class can have variables
4. Abstract class can have final methods
Final methods cannot be overridden.
5. Abstract class can extend another abstract class
6.Abstract class can have abstract and non-abstract methods
*/

abstract class Base {
    int x=10;
    public abstract void func1();   //Abstract function does not have a body.
    public void func2(){        //Normal function with a body
        System.out.println("Function in the abstract class");
    }
}

class Derived extends Base {
    @Override
    //This is a overridden function from the abstract class used  to make an object of the base class.
    public void func1() {
        System.out.println("This is the same function as of the base class function");
    }
}

class Main {
    public static void main(String[] args) {
        System.out.println("An abstract base class");
        Base obj = new Derived(); // polymorphism imp.
        obj.func1();
        obj.func2();
    }
}
