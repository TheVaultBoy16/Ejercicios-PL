import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Interprete extends AnasintBaseVisitor<Integer>{

    Map<String,Integer> memoria = new HashMap<>();

//    lista_vars : VAR COMA lista_vars {almacenar VAR en memoria con valor 0}
//           | VAR {almacenar VAR en memoria con valor 0}
    @Override
    public Integer visitLista_vars(Anasint.Lista_varsContext ctx){
        if(ctx.getChildCount()==3){
            String var = ctx.VAR().getText();
            memoria.put(var,0);
            visitLista_vars(ctx.lista_vars());
        }
        else{
            String var = ctx.VAR().getText();
            memoria.put(var,0);
        }
        return null;
    }

//    instrucciones : INSTRUCCIONES {cent=SI INTERPRETAR}(lista_instrs[cent])? ;
    @Override
    public Integer visitInstrucciones(Anasint.InstruccionesContext ctx) {
        if(ctx.getChildCount()==2){
            Integer cent=1;
            visitLista_instrs(ctx.lista_instrs(),cent);
        }
        return null;
    }

//    lista_instrs[cent] : cent_nuevo=instruccion[cent]
//            (lista_instrs[cent_nuevo])? ;
    public Integer visitLista_instrs(Anasint.Lista_instrsContext ctx, Integer cent) {
        if(ctx.getChildCount()>1){
            Integer cent_nuevo=visitInstruccion(ctx.instruccion(),cent);
            visitLista_instrs(ctx.lista_instrs(),cent_nuevo);
        }
        else{
            Integer cent_nuevo=visitInstruccion(ctx.instruccion(),cent);
        }
        return null;
    }

//    instruccion[cent] dev cent_nuevo: cent_nuevo=asignacion[cent]
//            | cent_nuevo=condicional[cent]
//            | cent_nuevo=ruptura[cent]
//            | cent_nuevo=impresion[cent]
//    ;

    public Integer visitInstruccion(Anasint.InstruccionContext ctx, Integer cent) {
        Integer cent_nuevo;
        if(ctx.asignacion()!=null){
            cent_nuevo=visitAsignacion(ctx.asignacion(),cent);
        }
        else if(ctx.condicional()!=null){
            cent_nuevo=visitCondicional(ctx.condicional(),cent);
        }
        else if (ctx.ruptura()!=null){
            cent_nuevo=visitRuptura(ctx.ruptura(),cent);
        }
        else{
            cent_nuevo=visitImpresion(ctx.impresion(),cent);
        }
        return cent_nuevo;
    }

//    asignacion[cent] dev cent_nuevo : VAR ASIG v=expr PUNTOYCOMA;
//    {
//        si cent igual a SI INTERPRETAR entonces
//             almacenar VAR en memoria con valor v
//        fsi
//        cent_nuevo=cent
//    }

    public Integer visitAsignacion(Anasint.AsignacionContext ctx, Integer cent) {
        Integer v = visit(ctx.expr());
        if(cent==1){ // SI INTERPRETAR
            memoria.put(ctx.VAR().getText(),v);
        }
        Integer cent_nuevo=cent;
        return cent_nuevo;
    }

//    ruptura[cent] dev cent_nuevo: RUPTURA PUNTOYCOMA
//    {cent_nuevo=NO INTERPRETAR};
    public Integer visitRuptura(Anasint.RupturaContext ctx, Integer cent) {
        Integer cent_nuevo=0;
        return cent_nuevo;
    }


//    impresion[cent] dev cent_nuevo : MOSTRAR PARENTESISABIERTO vs=vars PARENTESISCERRADO PUNTOYCOMA ;
//    { si cent igual a SI INTERPRETAR
//        entonces imprimir valores de vars por pantalla
//            fsi
//        cent_nuevo=cent
//    }
    public Integer visitImpresion(Anasint.ImpresionContext ctx, Integer cent) {
        Set<String> vs = new HashSet<>();
        visitVars(ctx.vars(),vs);
        if(cent==1){ // SI INTERPRETAR
            for(String s:vs){
                System.out.print(s + "=" + memoria.get(s)+ ",");
            }
            System.out.println();
        }
        Integer cent_nuevo=cent;
        return cent_nuevo;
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

//    condicional[cent_ext] dev cent_nuevo:  SI PARENTESISABIERTO v=condicion PARENTESISCERRADO
//    ENTONCES
//    { si cent_ext es SI INTERPRETAR
//        si v es true entonces
//            centinela_si=SI INTERPRETRAR
//            centinela_sino=NO INTERPRETAR
//            sino
//        centinela_si=NO INTERPRETRAR
//            centinela_sino=SI INTERPRETAR
//            fsi
//        sino
//                centinela_si= NO INTERPRETAR
//            centinela_sino= NO INTEPRETAR
//            fsi
//    }
//    lista_instrs[centinela_si]
//            (alternativa[centinela_sino])?
//    FINSI;
//    {cent_nuevo=cent_ext}
//

    public Integer visitCondicional(Anasint.CondicionalContext ctx, Integer cent_ext) {
        Integer v = visit(ctx.condicion());
        Integer cent_si, cent_sino;
        if(cent_ext==1){ //SI INTERPRETAR
            if(v==1){
                cent_si=1; cent_sino=0;
            }
            else{
                cent_si=0; cent_sino=1;
            }
        }
        else{
            cent_si=0; cent_sino=0;
        }
        visitLista_instrs(ctx.lista_instrs(), cent_si);
        if(ctx.alternativa()!=null){
            visitAlternativa(ctx.alternativa(), cent_sino);
        }
        Integer cent_nuevo=cent_ext;
        return cent_nuevo;
    }

//    alternativa[centinela] : SINO lista_instrs[centinela] ;
    public Integer visitAlternativa(Anasint.AlternativaContext ctx, Integer cent) {
        visitLista_instrs(ctx.lista_instrs(), cent);
        return null;
    }

//    condicion dev v:
//    v1=expr MAYOR v2=expr {v es cierto si v1 es mayor que v2; sino v es falso}
    public Integer visitMayor(Anasint.MayorContext ctx){
        Integer v1=visit(ctx.expr(0));
        Integer v2= visit(ctx.expr(1));
        Integer v= (v1>v2) ? 1:0;
        return v;
    }

    // | v1=expr MENOR v2=expr { si (v1 < v2) entonces v = cierto sino v = falso fsi }  (2.d)
    public Integer visitMenor(Anasint.MenorContext ctx){
        Integer v,v1,v2;
        v1=visit(ctx.expr(0));
        v2=visit(ctx.expr(1));
        v=(v1<v2) ? 1: 0;
        return v;
    }
    // | v1=expr IGUAL v2=expr { si (v1 == v2) entonces v = cierto sino v = falso fsi } (2.d)
    public Integer visitIgual(Anasint.IgualContext ctx){
        Integer v,v1,v2;
        v1=visit(ctx.expr(0));
        v2=visit(ctx.expr(1));
        v=(v1==v2) ? 1: 0;
        return v;
    }
    // | v1=expr DISTINTO v2=expr { si (v1 != v2) entonces v = cierto sino v = falso fsi } (2.d)
    public Integer visitDistinto(Anasint.DistintoContext ctx){
        Integer v,v1,v2;
        v1=visit(ctx.expr(0));
        v2=visit(ctx.expr(1));
        v=(v1!=v2) ? 1: 0;
        return v;
    }
    // | v1=expr MAYORIGUAL v2=expr { si (v1 >= v2) entonces v = cierto sino v = falso fsi } (2.d)
    public Integer visitMayorIgual(Anasint.MayorIgualContext ctx){
        Integer v,v1,v2;
        v1=visit(ctx.expr(0));
        v2=visit(ctx.expr(1));
        v=(v1>=v2) ? 1: 0;
        return v;
    }
    // | v1=expr MENORIGUAL v2=expr { si (v1 <= v2) entonces v = cierto sino v = falso fsi }  (2.d)
    public Integer visitMenorIgual(Anasint.MenorIgualContext ctx){
        Integer v,v1,v2;
        v1=visit(ctx.expr(0));
        v2=visit(ctx.expr(1));
        v=(v1<=v2) ? 1: 0;
        return v;
    }

    //expr dev v: v1=expr MAS v2=expr {v = v1 + v2}  (2.a)
    public Integer visitMas(Anasint.MasContext ctx){
        Integer v,v1,v2;
        v1=visit(ctx.expr(0));
        v2=visit(ctx.expr(1));
        v=v1+v2;
        return v;
    }
    // | v1=expr MENOS v2=expr {v = v1 - v2}         (2.a)
    public Integer visitMenos(Anasint.MenosContext ctx){
        Integer v,v1,v2;
        v1=visit(ctx.expr(0));
        v2=visit(ctx.expr(1));
        v=v1-v2;
        return v;
    }
    // | v1=expr POR v2=expr {v = v1 * v2}           (2.a)
    public Integer visitPor(Anasint.PorContext ctx){
        Integer v,v1,v2;
        v1=visit(ctx.expr(0));
        v2=visit(ctx.expr(1));
        v=v1*v2;
        return v;
    }
    // | VAR { v = el valor de VAR en la memoria}    (2.a)
    public Integer visitVar(Anasint.VarContext ctx){
        Integer v;
        v=memoria.get(ctx.VAR().getText());
        return v;
    }
    // | NUM {v = NUM }                              (2.a)
    public Integer visitNum(Anasint.NumContext ctx){
        Integer v;
        v=Integer.valueOf(ctx.NUM().getText());
        return v;
    }
    // | PARENTESISABIERTO v=expr PARENTESISCERRADO  (2.a)
    public Integer visitParExp(Anasint.ParExpContext ctx){
        Integer v;
        v=visit(ctx.expr());
        return v;
    }



}
