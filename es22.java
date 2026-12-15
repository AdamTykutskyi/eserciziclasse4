//Scrivere
//un algoritmo che legga una sequenza di numeri interi inseriti dall'utente e che
//continui a richiedere nuovi numeri finché la sequenza rimane strettamente
//crescente. L'algoritmo deve terminare quando viene inserito un numero minore o
//uguale al precedente
import java.io.*;
public class es22 {
    public static void main(String[] args)throws Exception {
        BufferedReader input= new BufferedReader(new InputStreamReader(System.in));
        int i=0;
        int n;
        int num;
        System.out.println(" dammi n");
        n=Integer.parseInt(input.readLine());
        int m[]= new int[n];
        for(i=0;i<n;i++){
            System.out.println("dammi il numero in posizione: "+i);
            m[i]=Integer.parseInt(input.readLine());
            if(i>0){
                if(m[i]<=m[i-1]){
                    System.out.println("la sequenza non è crescente");
                    break;
                }
            }
        }
    }
}
