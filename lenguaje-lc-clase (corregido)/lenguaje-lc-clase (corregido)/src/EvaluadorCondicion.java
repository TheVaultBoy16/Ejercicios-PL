import java.util.Map;
import java.util.Set;

public class EvaluadorCondicion  extends AnasintBaseVisitor<Boolean>{
    EvaluadorExpresion evaluadorExpresion=new EvaluadorExpresion();
    /*
    condicion[estado] dev r: r1=expr[estado] MAYOR r2=expr[estado]
                   { si r1 o r2 son desconocidos entonces
                        r es desconocido
                     sino
                        si r1 es mayor r2 entonces
                           r es cierto
                        sino
                           r es falso
                        fsi
                    fsi }
               | r1=expr[estado] MENOR r2=expr[estado]
                   { si r1 o r2 son desconocidos entonces
                       r es desconocido
                     sino
                       si r1 es menor r2 entonces  r es cierto  sino  r es falso  fsi
                     fsi }
               | r1=expr[estado] IGUAL r2=expr[estado]
                  { si r1 o r2 son desconocidos entonces
                     r es desconocido
                    sino
                       si r1 es igual r2 entonces  r es cierto  sino  r es falso  fsi
                    fsi }
               | r1=expr[estado] DISTINTO r2=expr[estado]
                  { si r1 o r2 son desconocidos entonces
                       r es desconocido
                    sino
                       si r1 no es igual r2 entonces r es cierto sino r es falso fsi
                    fsi }
              | r1=expr[estado] MAYORIGUAL r2=expr[estado]
                 { si r1 o r2 son desconocidos entonces
                      r es desconocido
                   sino
                      si r1 es mayor o igual r2 entonces r es cierto sino r es falso fsi
                   fsi }
              | r1=expr[estado] MENORIGUAL r2=expr[estado]
                 { si r1 o r2 son desconocidos entonces
                      r es desconocido
                   sino
                      si r1 menor o igual r2 entonces r es cierto sino r es falso fsi
                   fsi }
     */
    public Boolean visitCondicion(Anasint.CondicionContext ctx,
                                  Set<Map<String,Integer>> estado) {
        Boolean r=null;
        Integer r1,r2;
        r1=evaluadorExpresion.visitExpr(ctx.expr(0),estado);
        r2=evaluadorExpresion.visitExpr(ctx.expr(1),estado);
        if (ctx.getChild(1).getText().equals(">"))
            if (r1==null||r2==null) return null; else r=r1>r2;
        else
           if (ctx.getChild(1).getText().equals("<"))
               if (r1==null||r2==null) return null; else r=r1<r2;
           else
              if (ctx.getChild(1).getText().equals("=="))
                  if (r1==null||r2==null) return null; else r=r1==r2;
              else
                  if (ctx.getChild(1).getText().equals("!="))
                      if (r1==null||r2==null) return null; else r=r1!=r2;
                  else
                      if (ctx.getChild(1).getText().equals(">="))
                          if (r1==null||r2==null) return null; else r=r1>=r2;
                      else
                          if (r1==null||r2==null) return null; else r=r1<=r2;
        return r;
    }
}
