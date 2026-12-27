// package console;
// import java.util.*;
// public class DairyApp {
//     public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     String apple="apple",banana="banana",goa="goa";
//     final int apple_amt=100,goa_amt=20,banana_amt=40;
//     System.out.println("Enter you name :");
//     sc.next();
//     System.out.println("enter the items that u wnat and how many do u want :");
//     System.out.println("The only avalible thing are apple, banana, goa....");
//     System.out.println("Enter how many items do u want :");
//     int size=sc.nextInt();
//     String item[]=new String[size];
//     int quanty[]=new int[10];
//     int i=0,result=0;
//     while(true){
//         System.out.println("Enter the item that you want : ");
//         item[i]=sc.nextLine();
//         System.out.println("Enter the how much quanty do you want : ");
//         quanty[i]=sc.nextInt();
//         i++;
//     }
    
//     for(int z=0;z<item.length;z++){
//         double temp_result=0;
//         if(item[z]=="apple"){
//             temp_result=item[z]*quanty[z];
//             System.out.println("you amt for the apple is :"+temp_result);
//             result=result+temp_result;
//         }else if(item[z]=="banana"){
//             temp_result=item[z]*quanty[z];
//             System.out.println("you amt for the banana is :"+temp_result);
//             result=result+temp_result;
//         }else if(item[z]=="goa"){
//             temp_result=item[z]*quanty[z];
//             System.out.println("you amt for the goa is :"+temp_result);
//             result=result+temp_result;
//         }
//     }
//     System.out.println("your reault :"+result);
//     }
// }




package console;
import java.util.*;
public class DairyApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int apple_amt = 100, goa_amt = 20, banana_amt = 40;
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        System.out.println("The only available items are: apple, banana, goa");
        System.out.println("Enter how many items do you want:");
        int size = sc.nextInt();
        String item[] = new String[size];
        int quanty[] = new int[size];
        int i = 0;
        double result = 0;
        while (i < size) {
            System.out.println("Enter item " + (i + 1) + " that you want:");
            item[i] = sc.next();
            System.out.println("Enter how much quantity you want:");
            quanty[i] = sc.nextInt();
            i++;
        }
        System.out.println("\n--- Bill for " + name + " ---");
        for (int z = 0; z < item.length; z++) {
            double temp_result = 0;
            if (item[z].equalsIgnoreCase("apple")) {
                temp_result = apple_amt * quanty[z];
                System.out.println("Your amount for apple is: " + temp_result);
                result = result + temp_result;
            } else if (item[z].equalsIgnoreCase("banana")) {
                temp_result = banana_amt * quanty[z];
                System.out.println("Your amount for banana is: " + temp_result);
                result = result + temp_result;
            } else if (item[z].equalsIgnoreCase("goa")) {
                temp_result = goa_amt * quanty[z];
                System.out.println("Your amount for goa is: " + temp_result);
                result = result + temp_result;
            } else {
                System.out.println(item[z] + " is not available.");
            }
        }
        System.out.println("Your total result: " + result);
        sc.close();
    }
}
