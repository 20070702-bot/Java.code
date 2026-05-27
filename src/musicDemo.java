interface Instrument{
    void makeSound(String name);
}
class Erhu implements Instrument{
    public void makeSound(String name){
        System.out.println(name+"弹奏二胡！");
    }
}
class Piano implements Instrument{
    public void makeSound(String name){
        System.out.println(name+"弹奏钢琴!");
    }
}
class Violin implements Instrument{
    public void makeSound(String name){
        System.out.println(name+"弹奏小提琴!");
    }
}
class Musician{
    private String name;
    public Musician(){

    }
    public Musician(String name){
        this.name=name;
    }
    public void playInstrument(Instrument i){
        i.makeSound(name);
    }
}
public class musicDemo {
    public static void main(String[] args){
        Musician m=new Musician("阿炳");
        Instrument i=new Erhu();
        m.playInstrument(i);
        i=new Piano();
        m.playInstrument(i);
        i=new Violin();
        m.playInstrument(i);
    }
}
