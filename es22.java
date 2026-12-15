//Scrivere
//un algoritmo che legga una sequenza di numeri interi inseriti dall'utente e che
//continui a richiedere nuovi numeri finché la sequenza rimane strettamente
//crescente. L'algoritmo deve terminare quando viene inserito un numero minore o
//uguale al precedente
import java.io.*;
public class es22 {
    public static void main(String[] args) throws Exception {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        int precedente, numero;
        System.out.println("Dammi il primo numero");
        precedente = Integer.parseInt(input.readLine());
        while (true) {
            System.out.println("Dammi il numero successivo");
            numero = Integer.parseInt(input.readLine());
            if (numero<=precedente) {
                System.out.println("La sequenza non è strettamente crescente");
                break;
            }
            precedente=numero;
        }
    }
}
