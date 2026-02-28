import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Interprete2 extends AnasintBaseVisitor<Boolean>{
    public EvaluadorExpresion evaluador = new EvaluadorExpresion();

//    lista_vars : VAR COMA lista_vars {añadir a memoria (VAR,0)}
//           | VAR  {añadir a memoria (VAR,0)}
//    ;
    @Override
    public Boolean visitLista_vars(Anasint.Lista_varsContext ctx) {
        evaluador.memoria.put(ctx.VAR().getText(),0);
        if(ctx.getChildCount()>1 //ctx.lista_vars()!=null
        ){
            visit(ctx.lista_vars());
        }
        return null;
    }

//    instrucciones : INSTRUCCIONES {cent=SI INTERPRETAR}
//                      (lista_instrs[cent])? ;

    @Override
    public Boolean visitInstrucciones(Anasint.InstruccionesContext ctx) {
        Boolean cent=true;
        if(ctx.lista_instrs()!=null)
            visitLista_instrs(ctx.lista_instrs(), cent);
        return null;
    }

//    lista_instrs[cent] :
//    cent_nuevo=instruccion[cent]
//            (lista_instrs[cent_nuevo])? ;

    public Boolean visitLista_instrs(Anasint.Lista_instrsContext ctx,
                                     Boolean cent) {
        Boolean cent_nuevo=visitInstruccion(ctx.instruccion(),cent);
        if(ctx.lista_instrs()!=null)
            visitLista_instrs(ctx.lista_instrs(),cent_nuevo);
        return null;
    }


//    instruccion[cent] dev cent_nuevo : asignacion[cent] {cent_nuevo=cent}
//            | condicional[cent] {cent_nuevo=cent}
//            | ruptura {cent_nuevo=NO INTERPRETAR}
//            | impresion[cent] {cent_nuevo=cent}
//    ;

    public Boolean visitInstruccion(Anasint.InstruccionContext ctx,
                                    Boolean cent) {
        Boolean cent_nuevo=cent;
        if(ctx.asignacion()!=null){
            visitAsignacion(ctx.asignacion(),cent);
        }
        else if(ctx.condicional()!=null){
            visitCondicional(ctx.condicional(),cent);
        }
        else if (ctx.ruptura()!=null){
            cent_nuevo=false;
            visitRuptura(ctx.ruptura());
        }
        else{
            visitImpresion(ctx.impresion(),cent);
        }
        return cent_nuevo;
    }

//    asignacion[cent] : VAR ASIG v=expr PUNTOYCOMA;
//    {   si cent==SI INTERPRETAR entonces
//              actualizar en memoria VAR con valor v
//            fsi
//    }


    public Boolean visitAsignacion(Anasint.AsignacionContext ctx, Boolean cent) {
        if(cent==true){
            Integer v= evaluador.visit(ctx.expr());
            evaluador.memoria.put(ctx.VAR().getText(), v);
        }
        return null;
    }


//    impresion[cent] : MOSTRAR PARENTESISABIERTO vs=vars PARENTESISCERRADO PUNTOYCOMA ;
//    {   si cent==SI INTERPRETAR entonces
//        imprimo por pantalla cada variable de vs con su valor
//        (consultando en memoria)
//        fsi
//    }


    public Boolean visitImpresion(Anasint.ImpresionContext ctx, Boolean cent) {
        Set<String> vs = new HashSet<>();
        visitVars(ctx.vars(),vs);
        if(cent==true){
            for(String s:vs){
                System.out.print(s + "=" + evaluador.memoria.get(s)+ ",");
            }
            System.out.println();
        }
        return null;
    }

    //    vars dev vs : VAR COMA vs2=vars {añadir VAR a vs y
//        todos los elementos de vs2}
//     | VAR  {añadir VAR a vs}
//    ;
    public Integer visitVars(Anasint.VarsContext ctx, Set<String> vs){
        String v = ctx.VAR().getText();
        vs.add(v);
        if(ctx.getChildCount()>1){
            visitVars(ctx.vars(),vs);
        }
        return null;
    }

//    condicional[cent] :  SI PARENTESISABIERTO v=condicion PARENTESISCERRADO ENTONCES
//    {   si cent==NO INTERPRETAR entonces
//            cent_si=NO INTERPRETAR
//            cent_sino=NO INTERPRETAR
//            sino
//        si v==cierto entonces
//        cent_si=SÍ INTERPRETAR
//            cent_sino=NO INTERPRETAR
//            sino
//        cent_si=NO INTERPRETAR
//            cent_sino=SÍ INTERPRETAR
//            fsi
//        fsi
//    }
//    lista_instrs[cent_si] (alternativa[cent_sino])?
//    FINSI;
    public Boolean visitCondicional(Anasint.CondicionalContext ctx, Boolean cent) {
        Boolean v = visit(ctx.condicion());
        Boolean cent_si, cent_sino;
        if(cent==false){ //SI INTERPRETAR
            cent_si=false; cent_sino=false;
        }
        else{
            if(v==true){
                cent_si=true; cent_sino=false;
            }
            else{
                cent_si=false; cent_sino=true;
            }
        }
        visitLista_instrs(ctx.lista_instrs(), cent_si);
        if(ctx.alternativa()!=null){
            visitAlternativa(ctx.alternativa(), cent_sino);
        }
        return null;
    }

//    alternativa[cent] : SINO lista_instrs[cent] ;
    public Boolean visitAlternativa(Anasint.AlternativaContext ctx, Boolean cent) {
        return visitLista_instrs(ctx.lista_instrs(),cent);
    }


//    condicion dev v: v1=expr MAYOR v2=expr {v es cierto si v1 es mayor que v2; sino v es falso}        #Mayor
//          | v1=expr MENOR v2=expr {v es cierto si v1 es menos que v2; sino v es falso}          #Menor
//          | v1=expr IGUAL v2=expr {v es cierto si v1 es igual que v2; sino v es falso}          #Igual
//          | v1=expr DISTINTO v2=expr {v es cierto si v1 es distinto que v2; sino v es falso}       #Distinto
//          | v1=expr MAYORIGUAL v2=expr {v es cierto si v1 es mayor o igual que v2; sino v es falso}     #MayorIgual
//          | v1=expr MENORIGUAL v2=expr  {v es cierto si v1 es menor o igual que v2; sino v es falso}    #MenorIgual

    @Override
    public Boolean visitMayor(Anasint.MayorContext ctx) {
        return evaluador.visit(ctx.expr(0))> evaluador.visit(ctx.expr(1));
    }

    @Override
    public Boolean visitMenor(Anasint.MenorContext ctx) {
        return evaluador.visit(ctx.expr(0))< evaluador.visit(ctx.expr(1));    }

    @Override
    public Boolean visitIgual(Anasint.IgualContext ctx) {
        return evaluador.visit(ctx.expr(0))== evaluador.visit(ctx.expr(1));
    }

    @Override
    public Boolean visitDistinto(Anasint.DistintoContext ctx) {
        return evaluador.visit(ctx.expr(0))!= evaluador.visit(ctx.expr(1));
    }

    @Override
    public Boolean visitMayorIgual(Anasint.MayorIgualContext ctx) {
        return evaluador.visit(ctx.expr(0))>= evaluador.visit(ctx.expr(1));
    }

    @Override
    public Boolean visitMenorIgual(Anasint.MenorIgualContext ctx) {
        return evaluador.visit(ctx.expr(0))<= evaluador.visit(ctx.expr(1));    }
}
