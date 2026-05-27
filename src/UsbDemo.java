interface UsbInterface {
    void service();
}
class UDisk implements UsbInterface{
   public void service(){
       System.out.println("连接usb接口，开始传输数据！");
   }
}
class UsbMouse implements UsbInterface{
    public void service(){
        System.out.println("连接usb接口，开始操作鼠标！");
    }
}
class UsbFan implements UsbInterface {
    public void service() {
        System.out.println("连接usb接口，开始传送凉风！");
    }
}
public class UsbDemo {
    public static void main(String[] args){
        UsbInterface usb1=new UDisk();
        UsbInterface usb2=new UsbMouse();
        UsbInterface usb3=new UsbFan();
        usb1.service();
        usb2.service();
        usb3.service();
    }
}
