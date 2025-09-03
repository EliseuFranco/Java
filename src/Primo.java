import java.util.ArrayList;



public class Primo {

    public static boolean isPrime(int n){

        if (n <= 1) return false;
        for(int i = 2; i <= Math.sqrt(n); i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }


    public static int[] convertBackToInt(ArrayList<Integer> values){

        int[] result = new int[values.size()];
        for(int i = 0; i < values.size(); i++){
            result[i] = values.get(i);
        }

        return result;
    }

    public static int[] getPrimes(int[] values){

        if(values.length == 0) return new int[0];

        ArrayList<Integer> primes = new ArrayList<>();

        for(int val : values){

            if(isPrime(val)){
                primes.add(val);
            };
        }
        return convertBackToInt(primes);
    }

    public static void main(String[] args) {

        int[] arr = {1,60,74,1};
        for (int i = 0; i < arr.length - 1; i++){
            for(int j = 0; j < arr.length - i - 1; j++){
                if (arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            };
        }


        for (int val : arr){
            System.out.println(val);
        }



    }
}




