import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

public class Anasem extends AnasintBaseListener{


// (global) relacion_de_inclusion_entre_bloques  (1,a)
   private Stack<Set<String>> relacion_inclusion_entre_bloques;


//  programa: {inicializar relacion_inclusion_entre_bloques como pila vacía} bloque (1,a)
    @Override
    public void enterPrograma(Anasint.ProgramaContext ctx) {
        relacion_inclusion_entre_bloques = new Stack<Set<String>>();
    }

//  bloque: BLOQUE memoria=variables
//        {apilar memoria en relacion_inclusion_entre_bloques} (1,a,b)
//           instrucciones FBLOQUE
//        {desapilar de relacion_inclusion_entre_bloques} (1,a)
    @Override
    public void enterBloque(Anasint.BloqueContext ctx) {
        Set<String>memoria=new HashSet<>();
        exitVariables(ctx.variables(),memoria);
        relacion_inclusion_entre_bloques.push(memoria);
    }

    @Override
    public void exitBloque(Anasint.BloqueContext ctx) {
        relacion_inclusion_entre_bloques.pop();
    }

//  variables dev memoria:
//   {añadir a memoria las variables de la cima de relacion_de_inclusion_entre_bloques si hay cima} (2,b)
//        aux=vars
//   {añadir cada variable en aux a memoria} (2,a)
//        PyC
    public void exitVariables(Anasint.VariablesContext ctx,Set<String>memoria) {
        if (!relacion_inclusion_entre_bloques.empty())
            memoria.addAll(relacion_inclusion_entre_bloques.peek());
        Set<String>aux=new HashSet<>();
        exitVars(ctx.vars(),aux);
        memoria.addAll(aux);
    }

//  vars dev memoria: VAR COMA aux=vars {añadir VAR y cada elemento en aux a memoria (2)}
//                | VAR               {añadir VAR a memoria (2)}
    public void exitVars(Anasint.VarsContext ctx,Set<String>memoria) {
        if (ctx.getChildCount()==1) memoria.add(ctx.VAR().getText());
        else{
            Set<String>aux=new HashSet<>();
            exitVars(ctx.vars(),aux);
            memoria.add(ctx.VAR().getText());
            memoria.addAll(aux);
        }
    }

//  asignacion: VAR ASIG variables_no_declaradas=expr PyC
//         { añadir VAR a variables_no_declaradas si
//           VAR no ocurre en la cima de relacion_de_inclusion_entre_bloques y
//           emitir mensaje de error si procede con la información contenida en
//           variables_no_declaradas (3)}
    @Override
    public void exitAsignacion(Anasint.AsignacionContext ctx) {
        Set<String> variables_no_declaradas = new HashSet<>();
        exitExpr(ctx.expr(),variables_no_declaradas);
        if (!relacion_inclusion_entre_bloques.peek().contains(ctx.VAR().getText()))
            variables_no_declaradas.add(ctx.VAR().getText());
        if (!variables_no_declaradas.isEmpty())
           emitir_mensaje_error(variables_no_declaradas,ctx);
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

    public void exitExpr(Anasint.ExprContext ctx,Set<String>variables_no_declaradas) {
        switch(ctx.getChildCount()){
            case 3:
                if (ctx.PA()!=null)
                   exitExpr(ctx.expr(0),variables_no_declaradas);
                else{
                    Set<String>variables_no_declaradas1=new HashSet<>();
                    Set<String>variables_no_declaradas2=new HashSet<>();
                    exitExpr(ctx.expr(0),variables_no_declaradas1);
                    exitExpr(ctx.expr(1),variables_no_declaradas2);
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