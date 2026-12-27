package Abstraction;

abstract class vehicle {
    abstract void start();
}
class car extends vehicle{

    void start()
    {
        System.out.println("The car starts with the key...!!!");
    }
}

class bike extends vehicle{
    void start()
    {
        System.out.println("The bike starts with slef button...!!");
    }
}
