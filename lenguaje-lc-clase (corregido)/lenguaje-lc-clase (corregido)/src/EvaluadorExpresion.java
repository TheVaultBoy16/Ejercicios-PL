import java.util.*;
import java.util.stream.Collectors;

public class EvaluadorExpresion extends AnasintBaseVisitor<Integer>{

    /*
        (3) calcular valor expresión aritmética:

           expr[estado] dev r: r1=expr[estado] MAS r2=expr[estado]
                  {si r1 o r2 son desconocidos entonces r es desconocido sino r = r1+r2 fsi }
              | r1=expr[estado] MENOS r2=expr[estado]
                  {si r1 o r2 son desconocidos entonces r es desconocido sino r = r1-r2 fsi }
              | r1=expr[estado] POR r2=expr[estado]
                  {si r1 o r2 son desconocidos entonces r es desconocido sino r = r1*r2 fsi }
              | IDENT { si to-dos los valores de IDENT en estado coinciden entonces r es igual a dicho valor
                          sino r = desconocido fsi }
              | NUMERO {r = NUMERO}
              | PARENTESISABIERTO r=expr PARENTESISCERRADO

     */
    private Integer consultar_valor(Set<Map<String,Integer>> estado,
                                    String ident){
        Integer r = null;
        List<Integer> l=new LinkedList<>();
        for(Map<String,Integer>conf:estado)
            l.add(conf.get(ident));
        if (l.stream().anyMatch(e->e==null))
            return null;
        else
            if (l.stream().collect(Collectors.toSet()).size()>1)
                return null;
            else
                return l.get(0);
    }
    public Integer visitExpr(Anasint.ExprContext ctx,
                             Set<Map<String,Integer>> estado) {
        Integer r=null;
        Integer r1,r2;
        if (ctx.children.size()==3){
            if  (ctx.getChild(1).getText().equals("+")) {
                r1=visitExpr(ctx.expr(0),estado);
                r2=visitExpr(ctx.expr(1),estado);
                if (r1==null || r2==null) r=null;
                else  r=r1+r2;
            }
            else
            if  (ctx.getChild(1).getText().equals("-")) {
                r1=visitExpr(ctx.expr(0),estado);
                r2=visitExpr(ctx.expr(1),estado);
                if (r1==null || r2==null) r=null;
                else r=r1-r2;
            }
            else{
                if  (ctx.getChild(1).getText().equals("*")) {
                    r1 = visitExpr(ctx.expr(0), estado);
                    r2 = visitExpr(ctx.expr(1), estado);
                    if (r1 == null || r2 == null) r = null;
                    else r = r1 * r2;
                }
                else
                    r = visitExpr(ctx.expr(0), estado);
            }
        }
        else
           if (ctx.IDENT()!=null)
               r=consultar_valor(estado,ctx.IDENT().getText());
           else
               r=Integer.valueOf(ctx.getText());
        return r;
    }
}
