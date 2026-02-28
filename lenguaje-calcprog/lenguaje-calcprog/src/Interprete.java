public class Interprete extends AnasintBaseListener {

    EvaluadorExpresion evaluador = new EvaluadorExpresion();

    /////////////////////////
    //  Reglas. Atribuciones.
    /////////////////////////

    //orden: r=expresion[no llamada a funcion, nada, nada] {mostrar mensaje correspondiente}
    @Override
    public void exitOrdenExpr(Anasint.OrdenExprContext ctx) {
        System.out.println("Expresión: " + ctx.expresion().getText() +
                " vale " + evaluador.visit(ctx.expresion(), false, null, null));
    }

    //orden: ...
    //     | asignacion
    @Override
    public void exitOrdenAsig(Anasint.OrdenAsigContext ctx) {
    }

    //orden: ...
    //     | funcion
    @Override
    public void exitOrdenFunc(Anasint.OrdenFuncContext ctx){
    }

    //asignacion :  IDENT ASIG r=expresion[no llamada a funcion,nada,nada]
    //              {actualizar almacen de variables con un valor r para IDENT
    //               mostrar mensaje correspondiente};
    @Override
    public void exitAsignacion(Anasint.AsignacionContext ctx){
        Integer r=evaluador.visit(ctx.expresion(),false,null,null);
        evaluador.actualizar_variable(ctx.IDENT().getText(), r);
        System.out.println("Asignación: "+ctx.IDENT().getText()+" vale "+r);
    }

    //funcion : a:IDENT PARENTESISABIERTO b:IDENT PARENTESISCERRADO ASIG r=expresion[no llamada a funcion,nada,nada]
    //          {actualizar almacen de funciones con una funcion a:IDENT
    //           con parametro b:IDENT y cuerpo expresion
    //           mostrar mensaje correspondiente };
    @Override
    public void exitFuncion(Anasint.FuncionContext ctx){
        evaluador.almacenar_funcion(ctx.IDENT(0).getText(),ctx.IDENT(1).getText(),ctx.expresion());
        System.out.println("Función: "+ctx.IDENT(0)+ctx.PARENTESISABIERTO().getText()+ctx.IDENT(1)+ctx.PARENTESISCERRADO()+" vale "+
                ctx.expresion().getText());
    }
}
