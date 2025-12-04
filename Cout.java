public class Cout {
    
    private  String AutomataCout;
    private  String AutomataCoutFF = "cout<<;";

    private String token1 = "cout";
    private String token2 = "<<";
    private String token3 = ";";


    

    //Constructor

    public Cout (String AutomataCout){

        this.AutomataCout = AutomataCout;
        
    }

    //getter

    public String getAutomataCout() {
        return AutomataCout;
    }

    public String getAutomataCoutFF() {
        return AutomataCoutFF;
    }


 
    //logica    

    public String Logica(String AutomataCout){
        
        int pos =0;
        char c;
        String Acomulador = "";
        

        for(int i = 0; i<AutomataCout.length(); i++){

            c = AutomataCout.charAt(i);


            //admite lo que sea entre << y ;

        if (pos == 6) {
            if (c == ';') {
  
                System.out.println("Obtuviste el token: " + token3);

                pos++; 
            }
            continue; 
        }


            //Espacios infinitos excepto cout y <<    
        
            if(c == ' '){
                
                if(pos>0&&pos<4){
                    return "No se aceptan espacios con cout";
                }

                if(pos==5){
                    return "No se aceptan espacios en <<";
                }

                else {
                    continue;
                }
            }

    
            
            //length siempre vale uno mas y si es igual se detiene
            if(pos>=AutomataCoutFF.length()){
                return "Sobran caracteres";
                
            }

            if(c == AutomataCoutFF.charAt(pos)){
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
                 pos++;
                
            }

            else{
                return "Caracter inesperado: " +c;
            }


        }

        // Aqui faltaron para llegar al final
        if(pos != AutomataCoutFF.length()){
                return "Falto una parte del cout";
                
            }

    return "Resultado esperado: cout;";
                


    }


    
    
}