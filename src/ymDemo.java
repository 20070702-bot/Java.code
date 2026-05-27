interface Film{
    void film();
}
interface TelePlay{
    void teleplay();
}
interface Sing{
    void sing();
}
class Actor implements Film,TelePlay,Sing{
    private String name;
    public Actor(String name){
        this.name=name;
    }
    public void film(){
        System.out.println("我能演电影！");
    }
    public void teleplay(){
        System.out.println("我能演电视剧!");
    }
    public void  sing(){
        System.out.println("我能唱歌！");
    }
    public void show(){
        System.out.println("大家好，我是"+name+"!");
    }
}
public class ymDemo {
    public static void main(String[] args){
        Actor actor=new Actor("杨幂");
        actor.show();
        actor.film();
        actor.teleplay();
        actor.sing();
    }
}
