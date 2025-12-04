
public class Cin {

    private final String AutomataCin;
    private  String AutomataCinFF = "cin>>;";

    private String token1 = "cin";
    private String token2 = ">>";
    private String token3 = ";";
 


    public Cin (String AutomataCin){

        this.AutomataCin = AutomataCin;
        
    }


        //getters
    public String getAutomataCin() {
        return AutomataCin;
    }

    public String getAutomataCinFF() {
        return AutomataCinFF;
    }

    
    
    //Logica}

    public String Logica(String AutomataCin){

        char c;
        int pos = 0;
        String Acomulador = "";

        for(int i =0; i<AutomataCin.length(); i++){

            c = AutomataCin.charAt(i);

            //acepta cualquier cosa entre >> y ;

            if(pos==5){
                if(c == ';'){
                    System.out.println("Obtuviste el token: "+token3);
                    pos ++;
                }

               continue; 
            }


            //Espacios admitidos excepto con cin y >>
            if(c == ' '){
                if(pos>0&&pos<3){
                    return "No se admiten espacios en Cin";
                }

                if(pos==4){
                    return "No se admiten espacios en >>";
                }

                else{
                    continue;
                }
            }

            //si se pasa de elementos 
            if(pos >= AutomataCinFF.length()){
                return "sobran caracteres";
            }            

            //comparacion de cada char para verificar
            if(c == AutomataCinFF.charAt(pos)){
                Acomulador += c;
                //casos tokens
                if(Acomulador.equals(token1)){
                    System.out.println("Obtuviste el token: "+token1);
                    Acomulador = "";
                }

                if(Acomulador.equals(token2)){
                    System.out.println("Obtuviste el token: "+token2);
                    Acomulador = "";
                }
                if(Acomulador.equals(token3)){
                    System.out.println("Obtuviste el token: "+token3);
                    Acomulador = "";
                }
                pos++;
             
            }
            
            else{
                return "Caracter Inesperado: "+c;
            }
        

        }
        
        if(pos != AutomataCinFF.length()){
            return "Falto una parte del cin";
        }

    return "Exito al compilar: cin;";
        
    }
    
}
