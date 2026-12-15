import java.io.*;
public class abbigliamentoio {
    public static void main(String[] args)throws Exception {
        BufferedReader input=new BufferedReader(new InputStreamReader(System.in));
        String[] prodotti = {"maglietta", "pantaloni", "felpa", "giacca", "scarpe"};
        double[] prezzi = {20.0, 40.0, 35.0, 80.0, 50.0};
        int i=0;
        int m=5;
        double tot=0.0;
        String prod,risp,pres;
        boolean continua=true;
        for(i=0; i<m; i++){
        System.out.println(prodotti[i] + prezzi[i]);
        }
         while(continua){
        System.out.println("Benvenuto, quanti prodotti vuoi acquistare?");
        int nprod=Integer.parseInt(input.readLine());
        int q=0;
        
       
            while(q<nprod){
                System.out.println("quale prodotto vuoi acquistare?");
                prod=input.readLine();
                boolean trovato=false;
                for(i=0;i<m;i++){
                    if(prod.equals(prodotti[i])){
                        trovato=true;
                        System.out.println("Il prodotto: "+prodotti[i]+"costa: "+prezzi[i]);
                        q++;
                        System.out.println("vuoi acquistarlo?");
                        risp=input.readLine();
                        if(risp.equals("si")){
                            tot=tot+prezzi[i];
                        }
                    }
                }
                if(!trovato){
                    System.out.println("errore, prodotto non presente nella lista");
                }
                System.out.println("il totale è: "+tot);
            }
            System.out.println("è presente un altro cliente?");
            pres=input.readLine();
            if(pres.equals("si")){
                tot=0;

            }
            else{continua=false;}
        }   
    }
}
