//anonymous class
class Anonymous{
    public void MakeSound(){
        System.out.println("woof woof");
    }
}

public class Main{
    public static void main(String[]args){
        //anonymous class that overides makesound
        Anonymous myAnimal= new Anonymous(){
         public void MakeSound(){
            System.out.println("meow");
         }
        };

        myAnimal.MakeSound();
    }
}