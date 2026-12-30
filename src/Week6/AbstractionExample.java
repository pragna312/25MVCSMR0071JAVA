package Week6;
//
abstract class Aishu{
    abstract void engine();
}

class Hansini extends Aishu{

    @Override
    void engine() {
        System.out.println("I know how engine works");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
        Aishu obj=new Hansini();
        obj.engine();
    }
}


/*
Abstraction -2 types

abstract class
interface

hiding implementation,showing only essential parts

Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it
------------------------------------------------------------------------------
Abstract class

can have instance variables
contain constructor
supports only single inheritance
uses extends keywords
can have abstract or concrete keywords
instance and static variable
cannot create object
--------------------------------------------------------------------------------
Interface

only public static final variable
no constructor
supports multiple inheritance
uses implements keywords
can have abstract and private,default,static keywords
constants only
cannot create object
 */