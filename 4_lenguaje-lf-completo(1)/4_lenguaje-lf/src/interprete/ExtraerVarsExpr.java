import java.util.HashSet;
import java.util.Set;
//Extraer variables de una expresion
// dev variables_expresion {variables_aux1,variables_aux2}:
//          variables_aux1=expr (MAS|MENOS|POR) variables_aux2=expr
//               {variables_expresion es la union de variables_aux1 y variables_aux2}
//        | NUMERO
//        | MENOS variables_expresion=expr
//        | v:VAR {añadir v a variables_expresion}
//        | PA variables_expresion=expr PC
//        ;
public class ExtraerVarsExpr extends AnasintBaseVisitor<Set<String>> {

    public Set<String> visitIdExpr(Anasint.IdExprContext ctx) {
        Set<String> s= new HashSet<>(); s.add(ctx.VAR().getText());
        return s; }

    public Set<String> visitNumExpr(Anasint.NumExprContext ctx) {
        return new HashSet<>(); }

    public Set<String> visitParExpr(Anasint.ParExprContext ctx){
        return visit(ctx.expresion()); }

    public Set<String> visitMenosExpr(Anasint.MenosExprContext ctx) {
        Set<String> s= new HashSet<>();
        s.addAll(visit(ctx.expresion(0)));
        s.addAll(visit(ctx.expresion(1)));
        return s; }

    public Set<String> visitUnarioMenosExpr(Anasint.UnarioMenosExprContext ctx) {
        return visit(ctx.expresion()); }

    public Set<String> visitPorExpr(Anasint.PorExprContext ctx) {
        Set<String> s=new HashSet<>();
        s.addAll(visit(ctx.expresion(0)));
        s.addAll(visit(ctx.expresion(1)));
        return s; }

    public Set<String> visitMasExpr(Anasint.MasExprContext ctx) {
        Set<String> s= new HashSet<>();
        s.addAll(visit(ctx.expresion(0)));
        s.addAll(visit(ctx.expresion(1)));
        return s; }
}
