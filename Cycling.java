import java.util.Scanner;
import java.util.HashMap;

public class Cycling{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int numInputs = input.nextInt();
        int[] stops = new int[numInputs];
        for(int i = numInputs - 1; i > -1; i--){ //Reverse Order;
            stops[i] = input.nextInt();
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        input.close();
        updateMap(map,stops,0);
    }


    public static void updateMap(HashMap<Integer,Integer> map,int[] stops, int initial){
        int n = stops.length;
        if(n == initial){
            return;
        }

        
    }
}