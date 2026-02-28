import org.antlr.v4.runtime.RecognitionException;

import java.util.*;

public class Interprete extends AnasintBaseListener{
    ///////////////////////////
    // VARIABLES GLOBALES
    //////////////////////////

    //Evaluador de expresión
    Evaluador evaluador = new Evaluador();
    //Analizador que calcula las variables en una expresión.
    ExtraerVarsExpr extractor = new ExtraerVarsExpr();

    ///////////////////////////
    // METODOS GLOBALES
    //////////////////////////

    //(2.b) Testar ciclicidad en una variable v
    boolean test_ciclicidad(String v){
        try{
            Anasint.ExpresionContext d = evaluador.almacen_definiciones.get(v);
            Set<String> S = extractor.visit(d);
            if (S.isEmpty()) return false;
            else {
                List<String> aux=new LinkedList<String>();
                aux.add(v);
                return ciclo(aux,S);
            }
        }catch(RecognitionException excep)
        {System.out.println(excep.toString());return false;}
    }

    boolean contiene_algun_elemento(List<String> V,Set<String> S){
        return S.stream().anyMatch((e)->V.contains(e));
    }

    //(2.b) Testar ciclicidad en la definición de una variable v
    // V contiene una secuencia de dependencias entre variables
    // S contiene el conjunto de variables de la que depende la
    // última variable en V. Se trata de un algoritmo que busca
    // un ciclo. La idea es ir expandiendo un grafo de
    // (todas las posibles) dependencias paso a paso.
    // Cada paso expande las dependencias con una nueva variable.
    // Al encontrar ciclo, el algoritmo devuelve cierto.
    // Si genera todas las posibles dependencias sin encontrar ciclo,
    // el algoritmo devuelve falso.
    boolean ciclo(List<String> V,Set<String> S){
        try{
            if (contiene_algun_elemento(V,S))
                return true;
            else
                for (String z:S){
                    Anasint.ExpresionContext d = evaluador.almacen_definiciones.get(z);
                    Set<String> K = new HashSet<>();
                    if (d!=null) K = extractor.visit(d);
                    List<String> aux = new LinkedList<String>();
                    aux.addAll(V);aux.add(z);
                    if (ciclo(aux,K)) return true;
                }
            return false;
        }catch(RecognitionException excep)
        {System.out.println(excep.toString());return false;}
    }


    /////////////////////////
    //  REGLAS. ATRIBUCIONES.
    /////////////////////////

    //almacenar declaración de variable
    //idents :    VAR COMA idents   {actualizar almacen_definiciones con una definicion por defecto para VAR}
    //          | VAR   {actualizar almacen_definiciones con una definicion por defecto para VAR} #Id
    ;
    public void exitId(Anasint.IdContext ctx) { evaluador.declarar_variable(ctx.VAR().getText()); }
    //almacenar declaración de variable
    public void exitIds(Anasint.IdsContext ctx) {
        evaluador.declarar_variable(ctx.VAR().getText());
    }

    //definicion : VAR DEF expresion PyC
    //             {actualizar almacen_definiciones de VAR con expresion} #Def
    public void exitDef(Anasint.DefContext ctx) {
        evaluador.definir_variable(ctx.VAR().getText(),ctx.expresion());
    }

    // void mostrar memoria (Debug)
    void mostrar_memoria(){
        for (String k:evaluador.almacen_definiciones.keySet()) {
            if (evaluador.almacen_definiciones.get(k)!=null)
                System.out.println("  memoria: " + k + "-->" + evaluador.almacen_definiciones.get(k).toStringTree());
            else
                System.out.println("  memoria: " + k + "--> 0" );
        }
    }
    //evaluacion : EVAL VAR PyC
    //       {
    //   	       si (test_ciclicidad(VAR)=CICLO) entonces
    //   	          imprimir mensaje indicando que VAR tiene evaluación indefinida
    //   	       si no
    //   	          valor = evaluar(VAR)
    //   	          imprimir_mensaje indicando el valor de VAR
    //   	   }  #Ev
    public void exitEv(Anasint.EvContext ctx) {
        //mostrar_memoria();
        //System.out.println("(Intérprete) EVALUACIÓN  "+ctx.VAR().getText());
        if (test_ciclicidad(ctx.VAR().getText()))
            System.out.println("(Intérprete) Evaluación indefinida para la variable: "+ctx.VAR().getText());
        else{
            Integer r = evaluador.visit(evaluador.almacen_definiciones.get(ctx.VAR().getText()));
            System.out.println("(Intérprete) "+ctx.VAR().getText()+
                    " ---> "+r);
        }
    }

}
