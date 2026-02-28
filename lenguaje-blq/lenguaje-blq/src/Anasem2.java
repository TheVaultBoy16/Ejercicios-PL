import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

public class Anasem2 extends AnasintBaseVisitor<Set<String>>{


// (global) relacion_de_inclusion_entre_bloques  (1,a)
   private Stack<Set<String>> relacion_inclusion_entre_bloques;


//  programa: {inicializar relacion_inclusion_entre_bloques como pila vacía} bloque (1,a)
    @Override
    public Set<String> visitPrograma(Anasint.ProgramaContext ctx) {
        relacion_inclusion_entre_bloques = new Stack<Set<String>>();
        visitBloque(ctx.bloque());
        return null;
    }

//  bloque: BLOQUE memoria=variables
//        {apilar memoria en relacion_inclusion_entre_bloques} (1,a,b)
//           instrucciones FBLOQUE
//        {desapilar de relacion_inclusion_entre_bloques} (1,a)
    @Override
    public Set<String> visitBloque(Anasint.BloqueContext ctx) {
        Set<String>memoria=visitVariables(ctx.variables());
        relacion_inclusion_entre_bloques.push(memoria);
        visitInstrucciones(ctx.instrucciones());
        relacion_inclusion_entre_bloques.pop();
        return null;
    }

//  variables dev memoria:
//   {añadir a memoria las variables de la cima de relacion_de_inclusion_entre_bloques si hay cima} (2,b)
//        aux=vars
//   {añadir cada variable en aux a memoria} (2,a)
//        PyC
    @Override
    public Set<String> visitVariables(Anasint.VariablesContext ctx){
        Set<String>memoria=new HashSet<>();
        if (!relacion_inclusion_entre_bloques.empty())
            memoria.addAll(relacion_inclusion_entre_bloques.peek());
        Set<String>aux=visitVars(ctx.vars());
        memoria.addAll(aux);
        return memoria;
    }

//  vars dev memoria: VAR COMA aux=vars {añadir VAR y cada elemento en aux a memoria (2)}
//                | VAR               {añadir VAR a memoria (2)}
    @Override
    public Set<String> visitVars(Anasint.VarsContext ctx) {
        Set<String>memoria=new HashSet<>();
        if (ctx.getChildCount()==1) memoria.add(ctx.VAR().getText());
        else{
            Set<String>aux=visitVars(ctx.vars());
            memoria.add(ctx.VAR().getText());
            memoria.addAll(aux);
        }
        return memoria;
    }


//  asignacion: VAR ASIG variables_no_declaradas=expr PyC
//         { añadir VAR a variables_no_declaradas si
//           VAR no ocurre en la cima de relacion_de_inclusion_entre_bloques y
//           emitir mensaje de error si procede con la información contenida en
//           variables_no_declaradas (3)}
    @Override
    public Set<String> visitAsignacion(Anasint.AsignacionContext ctx) {
        Set<String> variables_no_declaradas = visitExpr(ctx.expr());
        if (!relacion_inclusion_entre_bloques.peek().contains(ctx.VAR().getText()))
            variables_no_declaradas.add(ctx.VAR().getText());
        if (!variables_no_declaradas.isEmpty())
           emitir_mensaje_error(variables_no_declaradas,ctx);
        return null;
    }

//Cálculo de variables no declaradas en expresion
//  expr devuelve variables_no_declaradas :
//       variables_no_declaradas1=expr (MAS|MENOS|POR|DIV) variables_no_declaradas2=expr
//          {variables_no_declaradas = union de variables_no_declaradas1 y
//           variables_no_declaradas2}
//     | NUMERO
//     | VAR  {si (VAR no esta incluida en la cima de relacion_de_inclusion_entre_bloques) entonces
//                añadir VAR a variables_no_declaradas
//             fsi}
//     | PA variables_no_declaradas=expr PC

    public Set<String> visitExpr(Anasint.ExprContext ctx) {
        Set<String>variables_no_declaradas=new HashSet<>();
        switch(ctx.getChildCount()){
            case 3:
                if (ctx.PA()!=null)
                   variables_no_declaradas.addAll(visitExpr(ctx.expr(0)));
                else{
                    Set<String>variables_no_declaradas1=new HashSet<>();
                    Set<String>variables_no_declaradas2=new HashSet<>();
                    variables_no_declaradas1.addAll(visitExpr(ctx.expr(0)));
                    variables_no_declaradas2.addAll(visitExpr(ctx.expr(1)));
                    variables_no_declaradas.addAll(variables_no_declaradas1);
                    variables_no_declaradas.addAll(variables_no_declaradas2);
                }
                break;
            default:
                if (ctx.VAR()!=null){
                    if (!relacion_inclusion_entre_bloques.peek().contains(ctx.VAR().getText()))
                        variables_no_declaradas.add(ctx.VAR().getText());
                }
        }
        return variables_no_declaradas;
    }

    private void emitir_mensaje_error(Set<String>variables_no_declaradas,
                                      Anasint.AsignacionContext ctx){
        String aux = "";
        if (!variables_no_declaradas.isEmpty()) {
            int cont = 0;
            for (String v : variables_no_declaradas) {
                cont++;
                if (cont == 1) aux = v;
                else aux += "," + v;
            }
        }
        switch(variables_no_declaradas.size()) {
            case 0: break;
            case 1:
                System.out.println("Variable "+aux+" no declarada: instrucción "+ctx.getText());
                break;
            default:
                System.out.println("Variables "+aux+" no declaradas: instrucción "+ctx.getText());
        }
    }
}