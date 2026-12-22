// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int n3=sc.nextInt();
        if(n1>n2){
            System.out.println(n1+" is greater than "+n2+","+n3);
        }else if (n2>n3) {
            System.out.println(n2+" is greater than "+n3+","+n1);
        }else{
            System.out.println(n3+" is greater than "+n1+","+n2);
        }
    }
}
