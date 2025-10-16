import java.util.Scanner;
import java.util.HashMap;

public class SumProblem {
    public static HashMap<Integer,Integer> map = new HashMap<>();
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int targetValue = input.nextInt();
        int arrLength = input.nextInt();
        int[] values = new int[arrLength];
        for(int i = 0;i < arrLength;i++){
            values[i] = input.nextInt();
        }
        
        HashMap<Integer,Boolean> memo = new HashMap<>();
        boolean canSum = canSumTo(targetValue,values,memo);
        if(canSum){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
        input.close();
    }

    public static boolean canSumTo(int target, int[] values,HashMap<Integer,Boolean> memo){
        if (target == 0){
            return  true;
        }

        if (target < 0){
            return false;
        }

        if (memo.containsKey(target)){
            return memo.get(target);
        }

        for (int i = 0; i < values.length; i++ ){
            if (canSumTo(target - values[i],values,memo)){
                memo.put(target,true);
                return true;
            }
        }

        memo.put(target,false);
        return false;
    }
}
