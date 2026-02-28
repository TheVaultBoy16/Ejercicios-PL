public class Anasem extends AnasintBaseVisitor<Boolean> {

    //programa : {cent=NO hay break anterior}  instrucciones[cent] ;
    public Boolean visitPrograma(Anasint.ProgramaContext ctx)
    {
        return visitInstrucciones(ctx.instrucciones(),false);
    }

    //(1),(2.a),(2.b)
    //        instrucciones[cent_ext] :
    //             cent_int=instruccion[cent_ext] instrucciones[cent_int]
    //           | r=instruccion[cent_ext]
    public Boolean visitInstrucciones(Anasint.InstruccionesContext ctx, Boolean cent_ext){
        Boolean r = cent_ext;
        if (ctx.children.size()==2) {
            Boolean cent_int = visitInstruccion(ctx.instruccion(), cent_ext);
            r=visitInstrucciones(ctx.instrucciones(), cent_int);
        }
        else
            r=visitInstruccion(ctx.instruccion(), cent_ext);
        return null;
    }

    //(1)
    //        instruccion[cent] dev r : r=asignacion[cent]
    //                                | r=iteracion[cent]
    //                                | r=seleccion[cent]
    //                                | r=ruptura[cent]
    public Boolean visitInstruccion(Anasint.InstruccionContext ctx, Boolean cent){
        Boolean r=null;
        switch(ctx.start.getType()){
            case Anasint.IDENT: r=visitAsignacion(ctx.asignacion(),cent);break;
            case Anasint.WHILE: r=visitIteracion(ctx.iteracion(),cent);break;
            case Anasint.IF: r=visitSeleccion(ctx.seleccion(),cent);break;
            case Anasint.BREAK: r=visitRuptura(ctx.ruptura(),cent);break;
        }
        return r;
    }

    //asignacion[cent] dev r: IDENT ASIG expr PyC  {r=cent}
    public Boolean visitAsignacion(Anasint.AsignacionContext ctx, Boolean cent) {
        Boolean r=cent;
        return r;
    }

    //iteracion[cent] dev r: WHILE PA expr PC bloque[cent] {r=cent}
    public Boolean visitIteracion(Anasint.IteracionContext ctx, Boolean cent){
        Boolean r;
        visitBloque(ctx.bloque(),cent);
        r=cent;
        return r;
    }

    //seleccion[cent] dev r: IF PA expr PC bloque[cent] {r=cent}
    public Boolean visitSeleccion(Anasint.SeleccionContext ctx, Boolean cent){
        Boolean r;
        visitBloque(ctx.bloque(),cent);
        r=cent;
        return r;
    }

    //ruptura[cent] dev r: BREAK
    //           {r = SI hay break anterior
    //            si cent es igual a SI hay break anterior entonces
    //               emitir mensaje de break inalcanzable } (2.a)
    public Boolean visitRuptura(Anasint.RupturaContext ctx,Boolean cent) {
        Boolean r=true;
        if (cent) System.out.println("Break inalcanzable: (Línea " + ctx.start.getLine() + ")");
        return r;
    }

    //(1)
    //        bloque[cent]: instruccion[cent]
    //                    | LLA instrucciones[cent] LLC
    public Boolean visitBloque(Anasint.BloqueContext ctx, Boolean cent){
        if (ctx.children.size()==1)
           return visitInstruccion(ctx.instruccion(),cent);
        else
            return visitInstrucciones(ctx.instrucciones(),cent);
    }
}
