import java.util.*;
class palindrome{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String s=sc.nextLine();
        System.out.println("The string"+s);
        int i;
        int flag=0;
        int left=0;
        int length=s.length();
        int right = length-1;
        for( i =0;i<length;i++){
            if(s.charAt(i)!=s.charAt(right-i))
            {
                flag=1;
                
                break;
            }
        }if(flag==1){
            System.out.print ("is not palindrome");
        }else{
        System.out.print("palindrome");}

    }
}