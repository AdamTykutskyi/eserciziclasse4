// Costruisci un
//array di N ( deve essere un numero pari) Dividi un array in due parti e calcola
//la somma di ciascuna parte.
import java.io.*;
public class es21 {
    public static void main(String[] args)throws Exception {
        BufferedReader input= new BufferedReader(new InputStreamReader(System.in));
        int i=0;
        int n;
        int somma1=0;
        int somma2=0;
        System.out.println(" dammi n");
        n=Integer.parseInt(input.readLine());
        if(n%2!=0){
            System.out.println("solo numeri pari");
            return;
        }
        int m[]= new int[n];
        for(i=0;i<n;i++){
            System.out.println("dammi il numero in posizione: "+i);
            m[i]=Integer.parseInt(input.readLine());
            if(i<n/2){
                somma1=somma1+m[i];
            }
            else{
                somma2=somma2+m[i];
            }
        }
        System.out.println("la somma della prima metà è: "+somma1);
        System.out.println("la somma della seconda metà è: "+somma2);
    }
}
