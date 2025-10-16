import java.util.Scanner;
import java.util.HashMap;

public class MinChange {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    
    int target = input.nextInt();
    int length = input.nextInt();
    int[] coins = new int[length];
    for(int i = 0; i < length;i++){
        coins[i] = input.nextInt();
    }

    int minChange = minChange(target, coins);
    input.close();
    }

    public static int minChange(int target,int[] coins){
        if (target == 0){
            return 0;
        }

        for (int i = 0;i<coins.length;i++){

        }
        
        return -1;
    
    }
    
}
