//costruisci un array di N elementi interi. Calcola la media escludendo il numero più grande e
//quello più piccolo.
import java.io.*;
public class es20{
    public static void main(String[] args)throws Exception {
        BufferedReader input= new BufferedReader(new InputStreamReader(System.in));
        int i=0;
        int n;
        int somma=0;
        int max=0;
        int min=0;
        System.out.println(" dammi n");
        n=Integer.parseInt(input.readLine());
        int m[]= new int[n];
        for(i=0;i<n;i++){
            System.out.println("dammi il numero in posizione: "+i);
            m[i]=Integer.parseInt(input.readLine());
            somma=somma+m[i];
            if(i==0){
                max=m[i];
                min=m[i];
            }
            else{
                if(m[i]>max){
                    max=m[i];
                }
                if(m[i]<min){
                    min=m[i];
                }
            }
        }
    }
}