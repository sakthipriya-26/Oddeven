import java.util.Scanner;
public class Arr2 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int a = sc.nextInt();
        System.out.println("Enter the number for array");

        int[] arr =new int[a];
        for(int i=0;i<a;i++){
            arr[i]= sc.nextInt();
        }

        int even = 0;
        int odd = 0;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Number of elements in Even :"+even);
        System.out.println("Number of elements in Odd :"+odd);
    }

}
