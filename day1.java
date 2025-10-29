// yaad rakhna java me classname hmesha Capital letter se start honi chahiye or java Case sensitive language hai 
//question 1
import java.util.Scanner ;
public class day1 {
public static void main (String[]args){

  Scanner sc = new Scanner(System.in);
   System.out.println("please enter your num ");
  int num = sc.nextInt();
 
   if (num<0){
    System.out.println(num + "is negative");
   }
   else if(num>0){
    System.out.println(num + "is positive");
   }
   else{
    System.out.println(num + "is zero ");
   }
}

}