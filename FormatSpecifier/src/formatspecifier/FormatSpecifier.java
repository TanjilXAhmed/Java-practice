package formatspecifier;
public class FormatSpecifier {
    public static void main(String[] args) {
        boolean b;
        char c;
        short s=32677;
        int i=126587;
        float f=10.2f;
        double d=15.23434564;
        b=true;
        c='A';
        System.out.printf("Boolean b= %b\n",b);
        System.out.printf("Character c= %c\n",c);
        System.out.printf("Short s= %d\n",s);
        System.out.printf("Integer i= %d\n",i);
        System.out.printf("Float f= %.2f\n",f);
        System.out.printf("Double d= %.2lf\n",d);
    }
}
