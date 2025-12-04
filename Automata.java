import java.util.Scanner;

public class Automata {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in); 
        
        
        String Automata;
        
        String ResultadoCout;
        String ResultadoCin;

        
        System.out.print("Hola dame un comando, se puede usar cout y cin: ");
        Automata = entrada.nextLine();
        
        System.out.println("");
        
        
        Cout cout = new Cout(Automata); 
        Cin cin = new Cin(Automata);

        //resultado leido

        ResultadoCout = cout.Logica(Automata);
        ResultadoCin = cin.Logica(Automata);
        
        // contador para que imprima el caso al que mas se asemeje
        int conCout = 0;
        int conCin = 0;

        char c;
        

        for(int i = 0; i<Automata.length(); i++){
          c = Automata.charAt(i);
          //Casos cout++

          if(c == cout.getAutomataCoutFF().charAt(conCout)){
                conCout++;
          }

          //caso cin ++

          if(c == cin.getAutomataCinFF().charAt(conCin)){

            conCin ++;
          }

        }

        
        //El caso con mas similitudes se imprimira

        if (conCout>conCin) 
            System.out.println(ResultadoCout);
                

        else
            System.out.println(ResultadoCin);




        System.out.println("");
        
    }
}