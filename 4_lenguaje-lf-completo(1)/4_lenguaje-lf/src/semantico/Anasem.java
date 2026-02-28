// Analizador semántico de programa LF
// Se comprueban los siguientes aspectos
//    (a) variable definida no declarada.
//    (b) expresión con alguna variable no declarada.
//    (c) variable evaluada no declarada.


import org.antlr.v4.runtime.tree.ParseTree;

import java.util.HashSet;
import java.util.Set;

public class Anasem extends AnasintBaseListener {

    //Recursos globales
    //Centinela de error en el análisis semántico (es público porque será consultado por el programa principal)
    public boolean error;

    //Contador de instrucciones para precisar mensaje de error
    int cont;

    //almacen_variables_declaradas   (global)
    Set<String> almacen_variables_declaradas=new HashSet<String>();

    //Procedimientos
    //Analizador que calcula las variables en una expresión.
    ExtraerVarsExpr extractor = new ExtraerVarsExpr();

    // Almacenar v en almacen_variables_declaradas
    void almacenar_variable_declarada(String v){
        almacen_variables_declaradas.add(v);
    }

    // Comprobar si v ocurre en almacen_variables_declaradas
    boolean esta_declarada(String v){
        return almacen_variables_declaradas.contains(v);
    }

    // Comprobar, para cada variable en expr, si ésta
    // ocurre en almacen_variables_declaradas
    boolean estan_declaradas(Set<String>s){
        return s.stream().allMatch((v)->almacen_variables_declaradas.contains(v));
    }

    //Representación
    //en forma de string del árbol parse.
    public String convertir_expresion_a_texto(ParseTree node){
        if (node.getChildCount()==1)
            return node.getChild(0).getText();
        else
            if (node.getChildCount()==2)
                return node.getChild(0).getText()+convertir_expresion_a_texto(node.getChild(1));
            else
                if (node.getChild(0).getText().equals("("))
                    return node.getChild(0).getText()+convertir_expresion_a_texto(node.getChild(1))+node.getChild(2).getText();
                else
                    return convertir_expresion_a_texto(node.getChild(0))+node.getChild(1).getText()+
                            convertir_expresion_a_texto(node.getChild(2));
    }

    public String convertir_definicion_a_texto(Anasint.DefContext ctx){
        return ctx.VAR().getText()+" "+ctx.DEF().getText()+" "+convertir_expresion_a_texto(ctx.expresion())+";";
    }

    public String convertir_evaluacion_a_texto(Anasint.EvContext ctx){
        return ctx.EVAL().getText()+" "+ctx.VAR().getText()+";";
    }

    /////////////////////////
    //  Reglas. Atribuciones.
    /////////////////////////

    //Inicializar centinela de error.
    public void enterProg(Anasint.ProgContext ctx) {
        error=false;
    }
    //Inicializar contador de instrucciones.
    public void enterInstrs(Anasint.InstrsContext ctx) {
        cont=0;
    }

    //idents :    VAR COMA idents {almacenar VAR en almacen_variables_declaradas}
    //              | VAR {almacenar VAR en almacen_variables_declaradas}
    //              ;
    //almacenar declaración de variable
    public void exitId(Anasint.IdContext ctx) {
        almacenar_variable_declarada(ctx.VAR().getText());
    }
    //almacenar declaración de variable
    public void exitIds(Anasint.IdsContext ctx) {
        almacenar_variable_declarada(ctx.VAR().getText());
    }

    //Actualizar contador de instrucciones
    public void enterDef(Anasint.DefContext ctx) {
        cont++;
    }
    public void enterEv(Anasint.EvContext ctx) {
        cont++;
    }

    //Detectar errores en la instrucción de definicion
    //definicion : VAR DEF expr PyC
    //                      {comprobar si VAR ocurre en almacen_variables_declaradas}
    //                      {extraer las variables de expr
    //                       para cada variable extraida, comprobar si ésta
    //                       ocurre en almacen_variables_declaradas}
    //               ;
    public void exitDef(Anasint.DefContext ctx) {
        if (!esta_declarada(ctx.VAR().getText())) {
            System.out.println("(Analizador Semántico) Variable " +
                    ctx.VAR().getText() +
                    " definida no declarada en instrucción número: " + cont + " (" + convertir_definicion_a_texto(ctx) + ")");
            error=true;
        }
        Set<String>s=extractor.visit(ctx.expresion());
        if (!estan_declaradas(s)) {
            System.out.println("(Analizador Semántico) Expresión con alguna" +
                    " variable no declarada en instrucción número: " + cont + " (" + convertir_definicion_a_texto(ctx) + ")");
            error = true;
        }
    }

    //Detectar error en la instrucción de evaluación
    //evaluacion : EVAL VAR PyC {comprobar si VAR ocurre en
    //                               almacen_variables_declaradas}
    //               ;
    public void exitEv(Anasint.EvContext ctx) {
        if (!esta_declarada(ctx.VAR().getText()))
            System.out.println("(Analizador Semántico) Variable evaluada "+
                    ctx.VAR().getText()+
                    " no declarada en instrucción número: "+cont+" ("+convertir_evaluacion_a_texto(ctx)+")");
    }
}