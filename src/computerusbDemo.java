interface Usb{
    void turnOn();
    void turnOff();
}
class KeyBoard implements Usb{
    public void turnOn(){
        System.out.println("键盘启动");
    }
    public void turnOff(){
        System.out.println("键盘关闭");
    }
}
class Mouse implements Usb{
    public void turnOn(){
        System.out.println("鼠标启动");
    }
    public void turnOff(){
        System.out.println("鼠标关闭");
    }
}
class Computer{
    private Usb[] usbArr=new Usb[4];
    public void add(Usb usb){
        for(int i=0;i<usbArr.length;i++){
            if(usbArr[i]==null){
                usbArr[i]=usb;
                break;
            }
        }
    }
    public void powerOn(){
        for(Usb usb:usbArr){
            if(usb!=null){
                usb.turnOn();
            }
        }
        System.out.println("电脑开机成功！");
    }
    public void powerOff(){
        for(Usb usb:usbArr){
            if(usb!=null){
                usb.turnOff();
            }
        }
        System.out.println("电脑关机成功！");
    }
}
public class computerusbDemo {
    public static void main(String[] args){
        Computer computer=new Computer();
        computer.add(new Mouse());
        computer.add(new KeyBoard());
        computer.powerOn();
        System.out.println("----------");
        computer.powerOff();
    }
}
