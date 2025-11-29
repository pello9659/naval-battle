import java.io.Console;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class baattagliavavale {
private static final char[] ETICHETTE_RIGHE = {'A', 'B', 'C'};
    private static final int COLONNE = 4;
    private static final int RIGHE = ETICHETTE_RIGHE.length; 

    public static void stampaTabellone(List<String> board, String nomeTabellone) {
        
        System.out.println("\n*** " + nomeTabellone + " ***");
        

        System.out.print("   |");
        for (int c = 1; c <= COLONNE; c++) {
            System.out.print(String.format(" %2d |", c));
        }
        System.out.println();

        System.out.println("-------------------------"); 

        for (int r = 0; r < RIGHE; r++) {
            

            System.out.print(" " + ETICHETTE_RIGHE[r] + " |"); 
            
            for (int c = 0; c < COLONNE; c++) {
                int indice = r * COLONNE + c;
                

                System.out.print(String.format("%3s", board.get(indice).trim()));

                if (c < COLONNE - 1) {
                    System.out.print(" |");
                }
            }
            
            System.out.println();
            
            if (r < RIGHE - 1) {
                System.out.println("-------------------------");
            }
        }
        System.out.println("-------------------------");
    }
    public static void main(String[] args) {
        Console console = System.console();
        Scanner input = new Scanner(System.in);
        List<String> c = new ArrayList<>();
         c.add("a1");
         c.add("a2");
         c.add("a3");
         c.add("a4");
         c.add("b1");
         c.add("b2");
         c.add("b3");
         c.add("b4");
         c.add("c1");
         c.add("c2");
         c.add("c3");
         c.add("c4");
        List<String> t = new ArrayList<>();
         t.add("a1");
         t.add("a2");
         t.add("a3");
         t.add("a4");
         t.add("b1");
         t.add("b2");
         t.add("b3");
         t.add("b4");
         t.add("c1");
         t.add("c2");
         t.add("c3");
         t.add("c4");
        stampaTabellone(c, "TABELLONE");
        char[] nave1p = console.readPassword(" primo: giocatore: dove vuoi posizionare la barca che occupa una casella: ");
        char[] nave2p = console.readPassword(" primo: giocatore: dove vuoi posizionare la barca che occupa una casella: ");
        char[] nave3p = console.readPassword(" primo: giocatore: dove vuoi posizionare la barca che occupa una casella: ");
        char[] nave1s = console.readPassword(" secondo: giocatore: dove vuoi posizionare la barca che occupa una casella: ");
        char[] nave2s = console.readPassword(" secondo: giocatore: dove vuoi posizionare la barca che occupa una casella: ");
        char[] nave3s = console.readPassword(" secondo: giocatore: dove vuoi posizionare la barca che occupa una casella: ");
        String nave1g1 = new String(nave1p);
        String nave2g1 = new String(nave2p);
        String nave3g1 = new String(nave3p);
        String nave1g2 = new String(nave1s);
        String nave2g2 = new String(nave2s);
        String nave3g2 = new String(nave3s);
        while (true){
            while (true){
                stampaTabellone(c, "Colpi di Giocatore 1");
                System.out.print("primo: in che casella vuoi mettere la tua giocata?: ");
                String mossa = input.nextLine();
                switch (mossa){
                    case "a1":
                    if (c.get(0).equals("a1")){  
                    if ( mossa.equals(nave1g2) || mossa.equals(nave2g2) || mossa.equals(nave3g2)){
                        System.out.println("colpito e affondato!");
                        c.set(0, "X");
                    }else{
                        System.out.println("nada :(");
                        c.set(0, "O");
                    }
                    }else{
                        System.out.println("casella già occupata");
                    }   
                    break;
                    case "a2":
                        if (c.get(1).equals("a2")){
                    if ( mossa.equals(nave1g2) || mossa.equals(nave2g2) || mossa.equals(nave3g2)){
                        System.out.println("colpito e affondato!");
                        c.set(1, "X");
                    
                    }else{
                        System.out.println("nada :(");
                        c.set(1, "O");
                   
                    }
                    }else{
                        System.out.println("casella già occupata");
                    }
                     break;
                    case "a3":
                         if (c.get(2).equals("a3")){
                     if ( mossa.equals(nave1g2) || mossa.equals(nave2g2) || mossa.equals(nave3g2)){
                        System.out.println("colpito e affondato!");
                         c.set(2, "X");
                    }else{
                        System.out.println("nada :(");
                        c.set(2, "O");
                    }
                    }else{
                      System.out.println("casella già occupata");  
                    }
                    break;
                    case "a4":
                     if (c.get(3).equals("a4")){
                        if ( mossa.equals(nave1g2) || mossa.equals(nave2g2) || mossa.equals(nave3g2)){
                        System.out.println("colpito e affondato!");
                        c.set(3, "X");
                    }else{
                        System.out.println("nada :(");
                        c.set(3, "O");
                    
                    }
                    }else{
                          System.out.println("casella già occupata"); 
                    }
                    break;
                    case "b1":
                        if (c.get(4).equals("b1")){
                        if ( mossa.equals(nave1g2) || mossa.equals(nave2g2) || mossa.equals(nave3g2)){
                            System.out.println("colpito e affondato!");
                            c.set(4, "X");
                    }else{
                        System.out.println("nada :(");
                        c.set(4, "O");
                   
                    }
                    }else{
                        System.out.println("casella già occupata"); 
                    }
                    break;
                    case "b2":
                     if (c.get(5).equals("b2")){
                        if ( mossa.equals(nave1g2) || mossa.equals(nave2g2) || mossa.equals(nave3g2)){
                            System.out.println("colpito e affondato!");
                            c.set(5, "X");
                        }else{
                            System.out.println("nada :(");
                            c.set(5, "O");
                   
                    }
                    }else{
                    System.out.println("casella già occupata"); 
                    }   
                    break;
                    case "b3":
                        if (c.get(6).equals("b3")){
                        if ( mossa.equals(nave1g2) || mossa.equals(nave2g2) || mossa.equals(nave3g2)){
                            System.out.println("colpito e affondato!");
                            c.set(6, "X");
                        }else{
                            System.out.println("nada :(");
                            c.set(6, "O");
                    
                    }
                    }else{
                        System.out.println("casella già occupata");  
                    }
                    break;
                    case "b4":
                        if (c.get(7).equals("b4")){
                        if ( mossa.equals(nave1g2) || mossa.equals(nave2g2) || mossa.equals(nave3g2)){
                            System.out.println("colpito e affondato!");
                            c.set(7, "X");
                        }else{
                            System.out.println("nada :(");
                            c.set(7, "O");
                    
                    }
                    }else{
                        System.out.println("casella già occupata"); 
                    }
                    break;
                    case "c1":
                        if (c.get(8).equals("c1")){
                        if ( mossa.equals(nave1g2) || mossa.equals(nave2g2) || mossa.equals(nave3g2)){
                            System.out.println("colpito e affondato!");
                            c.set(8, "X");
                        }else{
                            System.out.println("nada :(");
                            c.set(8, "O");
                            
                    }
                    }else{
                         System.out.println("casella già occupata"); 
                    }
                    break;
                    case "c2":
                        if (c.get(9).equals("c2")){
                        if ( mossa.equals(nave1g2) || mossa.equals(nave2g2) || mossa.equals(nave3g2)){
                            System.out.println("colpito e affondato!");
                            c.set(9, "X");
                        }else{
                            System.out.println("nada :(");
                            c.set(9, "O");
                   
                    }
                    }else{
                        System.out.println("casella già occupata");  
                    }
                     break;
                    case "c3":
                        if (c.get(10).equals("c3")){
                        if ( mossa.equals(nave1g2) || mossa.equals(nave2g2) || mossa.equals(nave3g2)){
                            System.out.println("colpito e affondato!");
                            c.set(10, "X");
                        }else{
                            System.out.println("nada :(");
                            c.set(10, "O");
                    
                    }
                    }else{
                        System.out.println("casella già occupata"); 
                    }
                    break;
                    case "c4":
                            if (c.get(11).equals("c4")){
                        if ( mossa.equals(nave1g2) || mossa.equals(nave2g2) || mossa.equals(nave3g2)){
                            System.out.println("colpito e affondato!");
                            c.set(11, "X");
                        }else{
                            System.out.println("nada :(");
                            c.set(11, "O");
                    
                    }
                    }else{
                       System.out.println("casella già occupata");  
                    }
                    break;
                    default:
                
                break;
                }
            
            while (true){
                stampaTabellone(t, "Colpi di Giocatore 2");
                System.out.print("secondo: in che casella vuoi mettere la tua giocata?: ");
                String mossas = input.nextLine();
                switch(mossas){

        
                 case "a1":
                    if (t.get(0).equals("a1")){
                if ( mossas.equals(nave1g1) || mossas.equals(nave2g1) || mossas.equals(nave3g1)){
                    System.out.println("colpito e affondato!");
                    t.set(0, "X");
                }else{
                    System.out.println("nada :(");
                    t.set(0, "O");
                    
                }
                }else{
                   System.out.println("casella già occupata");   
                }
                break;
                case "a2":
                    if (t.get(1).equals("a2")){
                 if ( mossas.equals(nave1g1) || mossas.equals(nave2g1) || mossas.equals(nave3g1)){
                    System.out.println("colpito e affondato!");
                    t.set(1, "X");
                   
                }else{
                    System.out.println("nada :(");
                    t.set(1, "O");
                    
                }
                }else{
                    System.out.println("casella già occupata");   
                }
                 break;
                case "a3":
                    if (t.get(2).equals("a3")){
                 if ( mossas.equals(nave1g1) || mossas.equals(nave2g1) || mossas.equals(nave3g1)){
                    System.out.println("colpito e affondato!");
                    t.set(2, "X");
                }else{
                    System.out.println("nada :(");
                    t.set(2, "O");
                 
                    
                }
                }else{
                     System.out.println("casella già occupata");   
                }
                 break;
                case "a4":
                     if (t.get(3).equals("a4")){
                     if ( mossas.equals(nave1g1) || mossas.equals(nave2g1) || mossas.equals(nave3g1)){
                    System.out.println("colpito e affondato!");
                    t.set(3, "X");
                }else{
                    System.out.println("nada :(");
                    t.set(3, "O");
                    
            }
            }else{
                 System.out.println("casella già occupata"); 
            }
              break;
            case "b1":
                if (t.get(4).equals("b1")){
                if ( mossas.equals(nave1g1) || mossas.equals(nave2g1) || mossas.equals(nave3g1)){
                    System.out.println("colpito e affondato!");
                    t.set(4, "X");
                }else{
                    System.out.println("nada :(");
                    t.set(4, "O");
                    
            }
            }else{
               System.out.println("casella già occupata");   
            }
            break;
            case "b2":
                 if (t.get(5).equals("b2")){
                if ( mossas.equals(nave1g1) || mossas.equals(nave2g1) || mossas.equals(nave3g1)){
                    System.out.println("colpito e affondato!");
                    t.set(5, "X");
                }else{
                    System.out.println("nada :(");
                    t.set(5, "O");
                    
            }
            }else{
                 System.out.println("casella già occupata"); 
            }
            break;
            case "b3":
             if (t.get(6).equals("b3")){
                if ( mossas.equals(nave1g1) || mossas.equals(nave2g1) || mossas.equals(nave3g1)){
                    System.out.println("colpito e affondato!");
                    t.set(6, "X");
                }else{
                    System.out.println("nada :(");
                    t.set(6, "O");
                    
            }
            }else{
             System.out.println("casella già occupata");   
            }     
            break;
            case "b4":
                if (t.get(7).equals("b4")){
                if ( mossas.equals(nave1g1) || mossas.equals(nave2g1) || mossas.equals(nave3g1)){
                    System.out.println("colpito e affondato!");
                    t.set(7, "X");
                }else{
                    System.out.println("nada :(");
                    t.set(7, "O");
                   
            }
            }else{
              System.out.println("casella già occupata");   
            }
             break;
            case "c1":
                 if (t.get(8).equals("c1")){
                if ( mossas.equals(nave1g1) || mossas.equals(nave2g1) || mossas.equals(nave3g1)){
                    System.out.println("colpito e affondato!");
                    t.set(8, "X");
                }else{
                    System.out.println("nada :(");
                    t.set(8, "O");
                   
            } 
            }else{
                System.out.println("casella già occupata");   
            }
            break;
            case "c2":
                if (t.get(9).equals("c2")){
                if ( mossas.equals(nave1g1) || mossas.equals(nave2g1) || mossas.equals(nave3g1)){
                    System.out.println("colpito e affondato!");
                    t.set(9, "X");
                }else{
                    System.out.println("nada :(");
                    t.set(9, "O");
                    
            }
            break;
        }else{
            System.out.println("casella già occupata"); 
        }
            case "c3":
                if (t.get(10).equals("c3")){
                if ( mossas.equals(nave1g1) || mossas.equals(nave2g1) || mossas.equals(nave3g1)){
                    System.out.println("colpito e affondato!");
                    t.set(10, "X");
                }else{
                    System.out.println("nada :(");
                    t.set(10, "O");
                    
            }
        }else{
            System.out.println("casella già occupata"); 
        }
            break;
            case "c4":
                if (t.get(11).equals("c4")){
                if ( mossas.equals(nave1g1) || mossas.equals(nave2g2) || mossas.equals(nave3g1)){
                    System.out.println("colpito e affondato!");
                    t.set(11, "X");
                }else{
                    System.out.println("nada :(");
                    t.set(11, "O");
                    
            }
        }else{
           System.out.println("casella già occupata");   
        }
            break;
            default:
        
        }
        
        break;
        
    }
 }
}
}
}
  

