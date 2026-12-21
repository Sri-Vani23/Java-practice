import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to Area Calculator!");
        System.out.println("1. Square");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");
        int choice=sc.nextInt();
        System.out.println("enter your choice:"+choice);
        switch(choice){
            case 1:
                System.out.println("enter side:");//we can remove this if we want..by using int side we can enter the valuess.
                int side=sc.nextInt();
                System.out.println("area ="+side * side);
                break;
            case 2:
                System.out.println("enter length:");
                int length=sc.nextInt();
                System.out.println("enter breadth:");
                int breadth=sc.nextInt();
                System.out.println("area=" +length * breadth);
                break;
            case 3:
                System.out.println("enter base:");
                int base=sc.nextInt();
                System.out.println("enter height:");
                int height=sc.nextInt();
                System.out.println("area=" +(base*height)/2);
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
