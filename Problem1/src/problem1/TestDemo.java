
package problem1;
public class TestDemo {
    public static void main(String[] args){
        Book ob=new Book("Python Basics",5);
        ob.addRating(4);
        ob.addRating(5);
        ob.addRating(3);
        ob.addRating(4);
        ob.showDetails();
        ob.isPopular();
    }
}
