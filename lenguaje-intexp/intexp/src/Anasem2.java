import java.util.HashMap;
import java.util.Map;

public class Anasem2 extends AnasintBaseVisitor<Boolean>{

    int contador_instrs = 0;

    // memoria:  para almacenar la ambigüedad de una variable: true implica ambígua,
    //           false implica no ambígua
    public Map<String,Boolean> memoria=new HashMap<>();

    // (Decisión 2) Detectar asignaciones ambiguas:

    //Inicialmente cada variable declarada tiene que tener un centinela indicando que es ambígua.
    //      Esto implica una memoria para almacenar esta información.
    //      La estructura de la memoria:  variable-centinela de ambigüedad
    //
    //     variables: IDENT COMA variables {memorizar IDENT como variable ambigua} #Ids
    public Boolean visitIds(Anasint.IdsContext ctx) {
        memoria.put(ctx.IDENT().getText(),true);
        visit(ctx.variables());
        return true;
    }

    //   variables: IDENT {memorizar IDENT como variable ambigua}  #Id
    public Boolean visitId(Anasint.IdContext ctx) {
        memoria.put(ctx.IDENT().getText(),true);
        return true;
    }

    //asignacion: IDENT ASIG c=expresion
    //          {Suponemos el cálculo del centinela de ambigüedad de la expresión (ver Decisión 1)
    //           Hay que actualizar la memoria de variables con el centinela asociado a la expresión
    //           Emitir mensaje en caso de asignación ambigua.}
    public Boolean visitAsignacion(Anasint.AsignacionContext ctx){
        contador_instrs++;
        String instr = ctx.IDENT().getText()+" "+ctx.ASIG().getText()+" "+ ctx.expresion().getText();
        //Suponemos el cálculo del centinela de ambigüedad de la expresión (ver Decisión 1)
        Boolean c = visit(ctx.expresion());
        //Hay que actualizar la memoria de variables con el centinela asociado a la expresión
        memoria.put(ctx.IDENT().getText(),c);
        //Emitir mensaje en caso de asignación ambigua.
        if (c) System.out.println("Asignación : "+instr+
                " es ambígua (Línea: "+ctx.IDENT().getSymbol().getLine()+
                ". Instrucción: "+contador_instrs+")");
        return true;
    }

    // expresion dev cent_amb: centinela1=expresion (MAS|MENOS|POR|DIV) centinela2=expresion  #OpBin
    //                   {a cada parte de la expresión le asociamos un centinela
    //                    La ambigüedad de la expresion cent_amb dependerá de la ambigüedad de cada parte de ésta.
    //                    Sólo en el caso de no ambigüdad en cada parte, la expresión será no ambigua.}
    public Boolean visitOpBin(Anasint.OpBinContext ctx){
        return visit(ctx.expresion(0)) || visit(ctx.expresion(1));
    }

    // Un número es no ambíguo
    //expresion dev cent_amb: NUMERO {cent_amb=no ambigua}    #Num
    public Boolean visitNum(Anasint.NumContext ctx){
        return false;
    }

    //Una variable no ambígua es no ambíguo
    //expresion dev cent_amb: IDENT PARENTESISABIERTO PARENTESISCERRADO  {cent_amb=no ambigua}    #VarNoAmb
    public Boolean visitVarNoAmb(Anasint.VarNoAmbContext ctx){
        return false;
    }

    //La ambigüedad de una variable está determinada por su centinela.
    //expresion dev cent_amb: IDENT {cent_amb=consultar en memoria si la variable es o no ambigua} #Var
    public Boolean visitVar(Anasint.VarContext ctx){
        return memoria.get(ctx.IDENT().getText());
    }

    //La ambigüedad de una expresión entre paréntesis está determinada por la ambigüedad
    // de la expresión encerrada entre paréntesis.
    // expresion dev cent_amb: PARENTESISABIERTO cent_amb=expresion PARENTESISCERRADO  #Par
    public Boolean visitPar(Anasint.ParContext ctx){
        return visit(ctx.expresion());
    }
}
