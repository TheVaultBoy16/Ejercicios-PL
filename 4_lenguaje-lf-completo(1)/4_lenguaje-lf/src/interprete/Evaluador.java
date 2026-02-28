import org.antlr.v4.runtime.tree.ParseTree;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Evaluador extends AnasintBaseVisitor<Integer> {

    //(1) Cada localización del programa tiene un conjunto de definiciones asociado.
    Map<String, Anasint.ExpresionContext> almacen_definiciones = new HashMap<>();

    //(2.a) Actualizar almacen_definiciones con una definicion
    //por defecto para variable var
    void declarar_variable(String var){
        almacen_definiciones.put(var, null);
    }

    //(2.a) Actualizar almacen_definiciones con una definicion expr para var
    void definir_variable(String var, Anasint.ExpresionContext expr){
        //System.out.println("Definición de variable: "+var+" = "+expr.toStringTree());
        almacen_definiciones.put(var, expr);
    }

    public Integer visitIdExpr(Anasint.IdExprContext ctx) {
        Anasint.ExpresionContext d=almacen_definiciones.get(ctx.VAR().getText());

        if (d==null) {
            //System.out.println("Variable:"+ctx.VAR().getText()+" = 0");
            return 0; //definición por defecto en la declaración
        }
        else {
            //System.out.println("Variable:"+ctx.VAR().getText()+" = "+visit(d));
            return visit(d);
        }
    }

    public Integer visitNumExpr(Anasint.NumExprContext ctx) {
        //System.out.println("Numero:"+ctx.NUMERO().getText()+" = "+Integer.valueOf(ctx.NUMERO().getText()));
        return Integer.valueOf(ctx.NUMERO().getText()); }

    public Integer visitParExpr(Anasint.ParExprContext ctx){
        //System.out.println("Expresión entre paréntesis:"+ctx.expresion().toStringTree()+" = "+visit(ctx.expresion()));
        return visit(ctx.expresion()); }

    public Integer visitMenosExpr(Anasint.MenosExprContext ctx) {
        Integer i=visit(ctx.expresion(0));
        Integer j=visit(ctx.expresion(1));
        //System.out.println("Expresión (menos binario)):"+ctx.toStringTree()+" = "+(i-j));
        return i-j; }

    public Integer visitUnarioMenosExpr(Anasint.UnarioMenosExprContext ctx) {
        //System.out.println("Expresión (menos unario)):"+ctx.toStringTree()+" = "+(-1*visit(ctx.expresion())));
        return -1*visit(ctx.expresion()); }

    public Integer visitPorExpr(Anasint.PorExprContext ctx) {
        Integer i=visit(ctx.expresion(0));
        Integer j=visit(ctx.expresion(1));
        //System.out.println("Expresión (por binario)):"+ctx.toStringTree()+" = "+(i*j));
        return i*j; }

    public Integer visitMasExpr(Anasint.MasExprContext ctx) {
        Integer i=visit(ctx.expresion(0));
        Integer j=visit(ctx.expresion(1));
        //System.out.println("Expresión (más binario)):"+ctx.toStringTree()+" = "+(i+j));
        return i+j; }
}
