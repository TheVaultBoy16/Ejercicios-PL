public class Generador extends AnasintBaseVisitor<String> {

    //Generar texto correspondiente a variable
    public String visitIdExpr(Anasint.IdExprContext ctx) {
        return ctx.VAR().getText();
    }
    //Generar texto correspondiente a número
    public String visitNumExpr(Anasint.NumExprContext ctx) {
        //System.out.println("Numero:"+ctx.NUMERO().getText()+" = "+Integer.valueOf(ctx.NUMERO().getText()));
        return ctx.NUMERO().getText(); }
    //Generar texto correspondiente a expresión parentizada
    public String visitParExpr(Anasint.ParExprContext ctx){
        //System.out.println("Expresión entre paréntesis:"+ctx.expresion().toStringTree()+" = "+visit(ctx.expresion()));
        return visit(ctx.expresion()); }
    //Generar texto correspondiente a diferencia de expresiones
    public String visitMenosExpr(Anasint.MenosExprContext ctx) {
        String i=visit(ctx.expresion(0));
        String j=visit(ctx.expresion(1));
        //System.out.println("Expresión (menos binario)):"+ctx.toStringTree()+" = "+(i-j));
        return i+"-"+j; }
    //Generar texto correspondiente a expresión negativa
    public String visitUnarioMenosExpr(Anasint.UnarioMenosExprContext ctx) {
        //System.out.println("Expresión (menos unario)):"+ctx.toStringTree()+" = "+(-1*visit(ctx.expresion())));
        return "-("+visit(ctx.expresion())+")"; }
    //Generar texto correspondiente a producto de expresiones
    public String visitPorExpr(Anasint.PorExprContext ctx) {
        String i=visit(ctx.expresion(0));
        String j=visit(ctx.expresion(1));
        //System.out.println("Expresión (por binario)):"+ctx.toStringTree()+" = "+(i*j));
        return i+"*"+j; }
    //Generar texto correspondiente a suma de expresiones
    public String visitMasExpr(Anasint.MasExprContext ctx) {
        String i=visit(ctx.expresion(0));
        String j=visit(ctx.expresion(1));
        //System.out.println("Expresión (más binario)):"+ctx.toStringTree()+" = "+(i+j));
        return i+"+"+j; }
}
