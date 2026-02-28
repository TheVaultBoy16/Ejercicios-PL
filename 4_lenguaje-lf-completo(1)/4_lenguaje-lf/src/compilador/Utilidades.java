import org.antlr.v4.runtime.RecognitionException;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Utilidades {

    Map<String,Anasint.ExpresionContext> almacen_definiciones;
    FileWriter fichero;
    Generador generador;

    //Calcular el conjunto de variables de la que depende una dada
    //Se trata de un algoritmo de punto fijo: el algoritmo para cuando genera todas las posibles
    //dependencias.

    public Set<String> cierre(String var){
        ExtraerVarsExpr extractor = new ExtraerVarsExpr();
        Set<String> antes = new HashSet<String>();
        Set<String> despues = new HashSet<String>();
        try{
            despues.add(var);
            while (antes.size()!=despues.size()){ //chequear la consecución de punto fijo (f(x)=x)
                antes.addAll(despues);
                //Acumular dependencias en un siguiente paso
                Set<String> aux = new HashSet<String>(despues);
                aux.stream().forEach((v)->{Anasint.ExpresionContext expr = almacen_definiciones.get(v);
                    if (expr!=null) despues.addAll(extractor.visit(expr));});
            }
        }catch(RecognitionException e){}
        return despues;
    }

     public void gencode_espacios(){

     }

    public void gencode_secuencia_asignaciones(List<String> secuencia){
        try{
            ListIterator<String> it = secuencia.listIterator();
            while (it.hasNext()){
                String var = it.next();
                Anasint.ExpresionContext exp = almacen_definiciones.get(var);
                String txt_exp;
                if (exp==null) txt_exp="0";
                else txt_exp = generador.visit(exp);
                gencode_espacios();
                fichero.write(var+"="+txt_exp+";\n");
            }
        }catch(IOException e){}
    }



}
