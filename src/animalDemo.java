class animal{
    public void eat(){
    }
    public void sleep(){
        System.out.println("睡觉");
    }
}
class Rabbit extends animal{
    public void eat(){
        System.out.println("兔子吃草");
    }
}
class Tiger extends animal{
    public void eat(){
        System.out.println("老虎吃肉");
    }
}
public class animalDemo {
    public static void main(String[] args){
        Rabbit rabbit=new Rabbit();
        rabbit.eat();
        rabbit.sleep();
        System.out.println();
        Tiger tiger=new Tiger();
        tiger.eat();
        tiger.sleep();
    }
}
