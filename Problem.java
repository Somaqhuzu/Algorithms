import java.util.Scanner;
public class Problem{
    public static void main(String[] women){
        int bounds = 100000;
        double[] matrix = new double[bounds];
        int num_elements = 0;
        Scanner input = new Scanner(System.in);
        double max =input.nextDouble();
        input.close();
        int l_index =0;
        for (int i = 1;i< bounds;i++){
            for (int j =1;j< bounds;j++){
                if(j == 1){
                    matrix[j] = j * (i/j);
                    continue;
                }
                matrix[j] = matrix[j-1] + j * (i/j);
                if(matrix[j] > max){
                    l_index = j;
                    break;
                }
                if( i == j){
                    num_elements += 1;
                    break;
                }
            }
            if(max < matrix[l_index]){
                break;
            }
        } 
        System.out.println(num_elements+2);
    }
}