import java.util.HashMap;
import java.util.Map;

public class EvaluadorExpresion extends AnasintBaseVisitor<Integer> {

    /*
    (1) Dado que el programa calcprog se interpreta secuencialmente, se necesita una
        memoria para almacenar el valor de cada variable y la definición de cada función.

        memoria de variables: El único tipo de datos de calcprog es el tipo entero. Las
        variables toman valores enteros.

     nombre variable  |   valor variable
     -----------------------------------
         a            |        2
                     ...
     */
    Map<String,Integer> variables = new HashMap<>();

    /*
    (1) memoria de funciones:

     nombre funcion   |   parametro funcion   |   cuerpo funcion
     ---------------------------------------------------
         f            |        a              |  10 * a;
         g            |        x              |  10*f(x) + a;

     */
    Map<String,String> parametros = new HashMap<>();  //memoria parametros formales de funciones
    Map<String,Anasint.ExpresionContext> cuerpos = new HashMap<>(); //memoria definición(cuerpo) de funciones

    /*
    (2) La interpretación de las expresiones no altera ninguna memoria.
        Las asignaciones alteran la memoria de las variables y las declaraciones
        de funciones alteran la memoria de funciones.
     */
    //Actualización de la memoria de variables
    public void actualizar_variable(String variable, Integer valor){
        variables.put(variable, valor);  }

    //Actualización de la memoria de funciones
    public void almacenar_funcion(String id_funcion, String par_formal, Anasint.ExpresionContext cuerpo){
        parametros.put(id_funcion,par_formal);
        cuerpos.put(id_funcion,cuerpo);  }

    /*
    (3) Interpretar expresión.
       ¿Cómo distinguir la interpretación de una expresión convencional a la expresión correspondiente a
       una llamada a función?  En la primera no hay parámetros pero en la segunda sí.
       Ambas interpretaciones se pueden fusionar añadiendo un centinela para distinguir un caso del otro:

expresion[centinela, parametro, valor] dev r:
            PARENTESISABIERTO r=expresion[centinela, parametro, valor] PARENTESISCERRADO
          | MENOS v=expresion[centinela, parametro, valor] { r = -v }
          | v1=expresion[centinela, parametro, valor] POR v2=expresion[centinela, parametro, valor]
              { r = v1 * v2 }
          | v1=expresion[centinela, parametro, valor] MAS v2=expresion[centinela, parametro, valor]
              { r = v1 + v2 }
          | v1=expresion[centinela, parametro, valor] MENOS v2=expresion[centinela, parametro, valor]
              { r = v1 - v2 }
          | NUMERO {r=NUMERO}
          | IDENT  {si centinela = llamada a funcion entonces
                       si parametro es IDENT entonces
                          r = valor
                       sino
                          r = consultar el valor de IDENT en memoria de variables
                       fsi
                    sino
                       sino r = consultar el valor de IDENT en memoria de variables
                    fsi}
          | IDENT PARENTESISABIERTO v=expresion[centinela, parametro, valor] PARENTESISCERRADO
            { (parametro, expresion)=consultar la funcion IDENT en la memoria de funciones
              r = interpretar la expresion resultante de sustituir parametro por valor v en cuerpo}
     */


    //expresion[centinela, parametro, valor] dev r: ...
    //| IDENT  {si centinela = llamada a funcion entonces
    //             si parametro es IDENT entonces
    //                r = valor
    //             sino
    //                r = consultar el valor de IDENT en memoria de variables
    //             fsi
    //          sino
    //             r = consultar el valor de IDENT en memoria de variables
    //          fsi}
    public Integer visitIdentExpr(Anasint.IdentExprContext ctx,
            boolean centinela, String parametro, Integer valor) {
        Integer r = null;
        if (centinela) {
            if (ctx.IDENT().getText().equals(parametro))
                r=valor;
            else
                r=variables.get(ctx.IDENT().getText());
        } else
            r=variables.get(ctx.IDENT().getText());
        return r;
    }

    //expresion[centinela, parametro, valor] dev r: ...
    //| NUMERO {r=NUMERO}
    public Integer visitNumExpr(Anasint.NumExprContext ctx,
            boolean centinela, String parametro, Integer valor) {
        return Integer.valueOf(ctx.NUMERO().getText()); }

    //expresion[centinela, parametro, valor] dev r: ...
    //            PARENTESISABIERTO r=expresion[centinela, parametro, valor] PARENTESISCERRADO
    public Integer visitParExpr(Anasint.ParExprContext ctx,
            boolean centinela, String parametro, Integer valor){
        return visit(ctx.expresion(),centinela,parametro,valor); }

    //expresion[centinela, parametro, valor] dev r: ...
    //| v1=expresion[centinela, parametro, valor] MENOS v2=expresion[centinela, parametro, valor]
    //              { r = v1 - v2 }
    public Integer visitMenosExpr(Anasint.MenosExprContext ctx,
            boolean centinela, String parametro, Integer valor) {
        Integer r=null;
        Integer v1=visit(ctx.expresion(0),centinela,parametro,valor);
        Integer v2=visit(ctx.expresion(1),centinela,parametro,valor);
        r=v1-v2;
        return r;
    }

    //expresion[centinela, parametro, valor] dev r: ...
    //| MENOS v=expresion[centinela, parametro, valor] { r = -v }
    public Integer visitUnarioMenosExpr(Anasint.UnarioMenosExprContext ctx,
                                        boolean centinela, String parametro, Integer valor) {
        Integer r = null;
        r=-1*visit(ctx.expresion(),centinela,parametro,valor);
        return r;
    }

    //expresion[centinela, parametro, valor] dev r: ...
    //| v1=expresion[centinela, parametro, valor] POR v2=expresion[centinela, parametro, valor]
    //              { r = v1 * v2 }
    public Integer visitPorExpr(Anasint.PorExprContext ctx,
                                boolean centinela, String parametro, Integer valor) {
        Integer r=null;
        Integer v1=visit(ctx.expresion(0),centinela,parametro,valor);
        Integer v2=visit(ctx.expresion(1),centinela,parametro,valor);
        r=v1*v2;
        return r;
    }

    //expresion[centinela, parametro, valor] dev r: ...
    //| v1=expresion[centinela, parametro, valor] MAS v2=expresion[centinela, parametro, valor]
    //              { r = v1 + v2 }
    public Integer visitMasExpr(Anasint.MasExprContext ctx,
                                boolean centinela, String parametro, Integer valor) {
        Integer r=null;
        Integer v1=visit(ctx.expresion(0),centinela,parametro,valor);
        Integer v2=visit(ctx.expresion(1),centinela,parametro,valor);
        r=v1+v2;
        return r;
    }

    //| IDENT PARENTESISABIERTO v=expresion[centinela, parametro, valor] PARENTESISCERRADO
    //            { (parametro, expresion)=consultar la funcion IDENT en la memoria de funciones
    //              r = interpretar la expresion resultante de sustituir parametro por valor v en cuerpo}
    public Integer visitLlamadaExpr(Anasint.LlamadaExprContext ctx,
                                    boolean centinela, String parametro, Integer valor) {
        Integer v = visit(ctx.expresion(),centinela,parametro,valor);
        return visit(cuerpos.get(ctx.IDENT().getText()),
                true,parametros.get(ctx.IDENT().getText()),v);  }


    // Interpretar expresión (necesaria debido a los parámetros)
    public Integer visit(Anasint.ExpresionContext ctx,
                         boolean centinela, String parametro, Integer valor) {
        Integer r = null;
        if (ctx instanceof Anasint.LlamadaExprContext)
            return visitLlamadaExpr((Anasint.LlamadaExprContext)ctx,centinela,parametro,valor);
        if (ctx instanceof Anasint.MasExprContext)
            return visitMasExpr((Anasint.MasExprContext)ctx,centinela,parametro,valor);
        if (ctx instanceof Anasint.PorExprContext)
            return visitPorExpr((Anasint.PorExprContext)ctx,centinela,parametro,valor);
        if (ctx instanceof Anasint.UnarioMenosExprContext)
            return visitUnarioMenosExpr((Anasint.UnarioMenosExprContext)ctx,centinela,parametro,valor);
        if (ctx instanceof Anasint.MenosExprContext)
            return visitMenosExpr((Anasint.MenosExprContext)ctx,centinela,parametro,valor);
        if (ctx instanceof Anasint.IdentExprContext)
            return visitIdentExpr((Anasint.IdentExprContext)ctx,centinela,parametro,valor);
        if (ctx instanceof Anasint.ParExprContext)
            return visitParExpr((Anasint.ParExprContext)ctx,centinela,parametro,valor);
        if (ctx instanceof Anasint.NumExprContext)
            return visitNumExpr((Anasint.NumExprContext)ctx,centinela,parametro,valor);
        return r; }

}
