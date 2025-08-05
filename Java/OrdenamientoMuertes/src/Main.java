import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] muertes={5,12,5,8,12,96,57,48,1,5};
        String[] jugadores={"j1","j2","j3","j4","j5","j6","j7","j8","j9","j10"};


        int anterior=muertes[0];
        for(int i = 0;i<10;i++){
            for (int j = 0; j < 10-1 ; j++) {
                if(muertes[j] < muertes[j + 1]){
                    int temp=muertes[j];
                    muertes[j]=muertes[j+1];
                    muertes[j+1]=temp;
                    System.out.println("Swap : " + Arrays.toString(muertes));


                    String temp2=jugadores[j];
                    jugadores[j]=jugadores[j+1];
                    jugadores[j+1]=temp2;
                }
            }
        }

        System.out.println("Resultado final: ");

        for (int i = 0; i < 10; i++) {
            System.out.println(jugadores[i] + ": " + muertes[i]);
        }
    }

}