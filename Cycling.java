import java.util.Scanner;
import java.util.HashMap;

public class Cycling{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int numInputs = input.nextInt();
        int[] stops = new int[numInputs];
        for(int i = 0; i < numInputs; i++){ //Reverse Order;
            stops[i] = input.nextInt();
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        input.close();
        int max = updateMap(map,stops,0);
    
        System.out.println(max);
    }


    public static int updateMap(HashMap<Integer,Integer> map,int[] stops, int initial){
        int maxSoFar = 0;
        int maxEndingHere = 0;

        for (int i = 0; i < stops.length; i++) {
            maxEndingHere = Math.max(0, maxEndingHere + stops[i]);  // extend or start new
            maxSoFar = Math.max(maxSoFar, maxEndingHere);            // track global max
            map.put(i, maxEndingHere); // optional: store the best sum ending at index i
            }

            return maxSoFar;
        }
    
}