package practise1;
import java.util.Scanner;
public class Practise1 {
    public int count(String s){
        int count=0;
        for(int i=0;i<s.length;i++){
            if(s[i]=='a'|| s[i]=='e'|| s[i]=='i'||s[i]=='o'|| s[i]=='u'||s[i]=='a'|| s[i]=='e'|| s[i]=='i'||s[i]=='o'|| s[i]=='u'){
                count++;
            }
        }
    return count;
    }
    public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    String a="Apple";
    int result=count("Apple");
    System.out.println("Total: "+result);
    
    }
    
}
