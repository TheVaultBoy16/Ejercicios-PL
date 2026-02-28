import java.sql.Array;
import java.util.*;

public class Interprete extends AnasintBaseVisitor<Object>{

    Map<String,Object> memoria = new HashMap<>();


//    tipo dev t: LIST | INT;

    @Override
    public Integer visitTipo(Anasint.TipoContext ctx) {
        Integer r=0;
        if(ctx.getChild(0).equals(Anasint.LIST)) r=1;
        return r;
    }


//    decl_vars : t=tipo vs=vars PUNTOYCOMA // Decisión 1
//    {si t==LIST entonces
//        almacenar cada IDENT de vs en memoria_variables con valor lista vacía []
//            sino
//        almacenar cada IDENT en memoria_variables con valor 0
//    }

    @Override
    public Integer visitDecl_vars(Anasint.Decl_varsContext ctx) {
        Integer t= visitTipo(ctx.tipo());
        List<String> vs = new ArrayList<>();
        visitVars(ctx.vars(), vs);
        if(t==0){ //INT
            for(String v:vs){
                memoria.put(v,0);
            }
        }
        else{ //LIST
            for(String v:vs){
                memoria.put(v,new ArrayList<>());
            }
        }

        return null;
    }

//    vars dev vs: IDENT COMA vs2=vars {añadir IDENT a vs y todos los elementos de vs2}
//     | IDENT {añadir IDENT a vs}
//
    public Integer visitVars(Anasint.VarsContext ctx, List<String> vs) {
        String v = ctx.IDENT().getText();
        vs.add(v);
        if(ctx.getChildCount()>1){
            visitVars(ctx.vars(),vs);
        }
        return null;
    }


//    instrucciones : INSTRUCCIONES {cent=SI INTERPRETAR}(lista_instrs[cent])?
    @Override
    public Integer visitInstrucciones(Anasint.InstruccionesContext ctx) {
        if(ctx.getChildCount()==2){
            Integer cent=1;
            visitLista_instrs(ctx.lista_instrs(),cent);
        }
        return null;
    }


//    lista_instrs[cent] : cent_nuevo=instruccion[cent] (lista_instrs[cent_nuevo])?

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

//    instruccion[cent] dev cent_nuevo : cent_nuevo=asignacion[cent]
//            | cent_nuevo=condicional[cent]
//            | cent_nuevo=impresion[cent]
//    ;

    public Integer visitInstruccion(Anasint.InstruccionContext ctx, Integer cent) {
        Integer cent_nuevo;
        if(ctx.asignacion()!=null){
            cent_nuevo= (Integer) visitAsignacion(ctx.asignacion(),cent);
        }
        else if(ctx.condicional()!=null){
            cent_nuevo= (Integer) visitCondicional(ctx.condicional(),cent);
        }
        else{
            cent_nuevo=visitImpresion(ctx.impresion(),cent);
        }
        return cent_nuevo;
    }

//    asignacion[cent] dev cent_nuevo : IDENT (pos=indice)? ASIG v=expresion PUNTOYCOMA
//    { si cent==SI INTEPRETAR entonces
//        si se indica un indíce de una lista entonces
//        sobreescribir el valor en memoria de la posición pos de la lista IDENT por valor v
//        sino
//        actualizar el valor de IDENT en memoria con valor v
//        fsi
//                fsi
//        cent_nuevo=cent
//    }

    public Object visitAsignacion(Anasint.AsignacionContext ctx, Integer cent) {
        Object v = visit(ctx.expresion());
        if(cent==1){ // SI INTERPRETAR
            if(ctx.indice()!=null){
                Integer pos= (Integer) visitIndice(ctx.indice());
                ((List<Integer>) memoria.get(ctx.IDENT().getText())).set(pos,(Integer) v);
            }
            else{
                memoria.put(ctx.IDENT().getText(),v);

            }
        }
        Integer cent_nuevo=cent;
        return cent_nuevo;
    }

//    indice dev pos: CORCHETEABIERTO pos=expresion_entera CORCHETECERRADO;


    @Override
    public Object visitIndice(Anasint.IndiceContext ctx) {
        return visit(ctx.expresion_entera());
    }


//    condicional[cent_ext] dev cent_nuevo:
//    SI PARENTESISABIERTO v=condicion PARENTESISCERRADO ENTONCES
//    {
//        si cent_ext==SI INTERPRETAR entonces
//        si v==true entonces
//            cent_condicion=SI INTEPRETAR
//            sino
//        cent_condicion=NO INTERPRETAR
//            fsi
//        sino
//                cent_condicion=NO INTERPRETAR
//            fsi
//    }
//    lista_instrs[cent_condicion]
//    FINSI;
//    {cent_nuevo=cent_ext}

    public Object visitCondicional(Anasint.CondicionalContext ctx, Integer cent_ext) {
        Object v = visit(ctx.condicion());
        Integer cent_condicion;
        if(cent_ext==1){ //SI INTERPRETAR
            if((Integer) v==1){
                cent_condicion=1;
            }
            else{
                cent_condicion=0;
            }
        }
        else{
            cent_condicion=0;
        }
        visitLista_instrs(ctx.lista_instrs(), cent_condicion);
        Integer cent_nuevo=cent_ext;
        return cent_nuevo;
    }


//    impresion[cent] dev cent_nuevo : MOSTRAR PARENTESISABIERTO vs=vars PARENTESISCERRADO PUNTOYCOMA ;
//    { si cent==SI INTERPRETAR entonces
//        imprimir valores de vars por pantalla
//        fsi
//                cent_nuevo=cent
//    }

    public Integer visitImpresion(Anasint.ImpresionContext ctx, Integer cent) {
        List<String> vs = new ArrayList<>();
        visitVars(ctx.vars(),vs);
        if(cent==1){ // SI INTERPRETAR
            Iterator<String> it = vs.iterator();
            while(it.hasNext()){
                String s = it.next();
                System.out.print(s + "=" + memoria.get(s));
                if(it.hasNext()) System.out.print(",");
            }
            System.out.println();
        }
        Integer cent_nuevo=cent;
        return cent_nuevo;
    }





//    condicion dev v: v1=expresion_entera MAYOR v2=expresion_entera {v es cierto si v1 es mayor que v2; sino v es falso}        #Mayor
//           | v1=expresion_entera MENOR v2=expresion_entera {v es cierto si v1 es menos que v2; sino v es falso}          #Menor
//           | v1=expresion_entera IGUAL v2=expresion_entera {v es cierto si v1 es igual que v2; sino v es falso}          #Igual
//           | v1=expresion_entera DISTINTO v2=expresion_entera {v es cierto si v1 es distinto que v2; sino v es falso}       #Distinto
//           | v1=expresion_entera MAYORIGUAL v2=expresion_entera {v es cierto si v1 es mayor o igual que v2; sino v es falso}     #MayorIgual
//           | v1=expresion_entera MENORIGUAL v2=expresion_entera  {v es cierto si v1 es menor o igual que v2; sino v es falso}    #MenorIgual
//    ;

    //    condicion dev v:
//    v1=expr MAYOR v2=expr {v es cierto si v1 es mayor que v2; sino v es falso}
    public Integer visitMayor(Anasint.MayorContext ctx){
        Integer v1= (Integer) visit(ctx.expresion_entera(0));
        Integer v2= (Integer) visit(ctx.expresion_entera(1));
        Integer v= (v1>v2) ? 1:0;
        return v;
    }

    // | v1=expr MENOR v2=expr { si (v1 < v2) entonces v = cierto sino v = falso fsi }  (2.d)
    public Integer visitMenor(Anasint.MenorContext ctx){
        Integer v,v1,v2;
        v1= (Integer) visit(ctx.expresion_entera(0));
        v2= (Integer) visit(ctx.expresion_entera(1));
        v=(v1<v2) ? 1: 0;
        return v;
    }


//    expresion_entera dev v: v1=expr MAS v2=expr {v=v1+v2}   #Mas
//      | v1=expr MENOS v2=expr {v=v1-v2} #Menos
//      | v1=expr POR v2=expr {v=v1*v2}    #Por
//      | IDENT {v= consultar valor de IDENT en memoria_variables}  #Var
//      | NUM  {v= interpretar NUM}            #Num
//      | PARENTESISABIERTO v=expr PARENTESISCERRADO #ParExp
//      | IDENT CORCHETEABIERTO pos=expresion_entera CORCHETECERRADO
//          {v=selecciona el elemento de IDENT en memoria correspondiente a la posición pos} #ElementoLista
//    ;

    //expr dev v: v1=expr MAS v2=expr {v = v1 + v2}  (2.a)
    public Integer visitMas(Anasint.MasContext ctx){
        Integer v,v1,v2;
        v1= (Integer) visit(ctx.expresion_entera(0));
        v2= (Integer) visit(ctx.expresion_entera(1));
        v=v1+v2;
        return v;
    }
    // | v1=expr MENOS v2=expr {v = v1 - v2}         (2.a)
    public Integer visitMenos(Anasint.MenosContext ctx){
        Integer v,v1,v2;
        v1= (Integer) visit(ctx.expresion_entera(0));
        v2= (Integer) visit(ctx.expresion_entera(1));
        v=v1-v2;
        return v;
    }
    // | VAR { v = el valor de IDENT en la memoria}    (2.a)
    public Integer visitVar(Anasint.VarContext ctx){
        Integer v;
        v= (Integer) memoria.get(ctx.IDENT().getText());
        return v;
    }
    // | NUM {v = NUM }                              (2.a)
    public Integer visitNum(Anasint.NumContext ctx){
        Integer v;
        v=Integer.valueOf(ctx.NUM().getText());
        return v;
    }

//    | IDENT CORCHETEABIERTO pos=expresion_entera CORCHETECERRADO
//    {v=selecciona el elemento de IDENT en memoria correspondiente a la posición pos}
    @Override
    public Integer visitElemLista(Anasint.ElemListaContext ctx) {
        Integer pos= (Integer) visit(ctx.expresion_entera());
        return ((List<Integer>) memoria.get(ctx.IDENT().getText())).get(pos);
    }

    //    expresion dev v: v=expresion_entera | v=expresion_lista;

    @Override
    public Object visitExpresion(Anasint.ExpresionContext ctx) {
        return visit(ctx.getChild(0));
    }

//    expresion_lista dev v:
//    CORCHETEABIERTO (sec_valores=expresiones)? CORCHETECERRADO
//    {valor=lista con sec_valores como elementos}

    @Override
    public Object visitExpresion_lista(Anasint.Expresion_listaContext ctx) {
        return visitExpresiones(ctx.expresiones());
    }


//    expresiones dev sec_valores: v=expresion (COMA sec=expresiones)*
//    {añadir v al inicio de la lista sec_valores y detrás todos los elementos de sec};


    @Override
    public Object visitExpresiones(Anasint.ExpresionesContext ctx) {
        List<Integer> r = new ArrayList<>();
        Integer v = (Integer) visit(ctx.expresion_entera());
        r.add(v);
        if(ctx.expresiones()!=null){
            r.addAll((List<Integer>) visitExpresiones(ctx.expresiones()));
        }
        return r;
    }
}
