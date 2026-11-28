package beginnerjava;
public class IncrementDecrement {
    public static void main(String[] args){
        int x=25;
        int y;
        y=--x;//Predecrement-x=24
        System.out.println("Y= "+y);
        y=x--;//Postdecrement-agee x=24 thakbe poree kome x=23 hobe
        System.out.println("Y= "+y);
        y=++x;////Preincrement-x=23 theke bere x=24 hobe
        System.out.println("Y= "+y);
        y=x++;//Postincrement-x=24 agee use hobe poree x=25 hobe
        System.out.println("Y= "+y);
    }
}
