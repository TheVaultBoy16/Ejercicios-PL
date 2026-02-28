import java.util.HashMap;
import java.util.Map;

public class EvaluadorExpresion  extends AnasintBaseVisitor<Integer>{

    public Map<String,Integer> memoria = new HashMap<>();

//    expr dev v: v1=expr MAS v2=expr  {v=v1+v2}  #Mas
//     | v1=expr MENOS v2=expr {v=v1-v2} #Menos
//     | v1=expr POR v2=expr   {v=v1*v2} #Por
//     | VAR  {v=valor de VAR en memoria}           #Var
//     | NUM  {v=interpretar NUM}          #Num
//     | PARENTESISABIERTO v=expr PARENTESISCERRADO  #ParExp
//    ;
    @Override
    public Integer visitMas(Anasint.MasContext ctx) {
        return visit(ctx.expr(0))+ visit(ctx.expr(1));
    }

    @Override
    public Integer visitNum(Anasint.NumContext ctx) {
        return Integer.valueOf(ctx.NUM().getText());
    }

    @Override
    public Integer visitMenos(Anasint.MenosContext ctx) {
        return visit(ctx.expr(0))- visit(ctx.expr(1));
    }

    @Override
    public Integer visitVar(Anasint.VarContext ctx) {
        return memoria.get(ctx.VAR().getText());
    }

    @Override
    public Integer visitParExp(Anasint.ParExpContext ctx) {
        return visit(ctx.expr());
    }

    @Override
    public Integer visitPor(Anasint.PorContext ctx) {
        return visit(ctx.expr(0))* visit(ctx.expr(1));
    }
}
