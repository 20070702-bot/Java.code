abstract class Printer{
    public abstract void print();
}
class BlackPrinter extends Printer{
    public void print(){
        System.out.println("打印黑白纸张");
    }
}
class ColorPrinter extends Printer{
    public void print(){
        System.out.println("打印彩色纸张");
    }
}
public class printDEmo {
    public static void main(String[] args){
        Printer p=new BlackPrinter();
        p.print();
        System.out.println("----------");
        p=new ColorPrinter();
        p.print();
    }
}
