import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Anasem2 extends Anasint2BaseVisitor<String> {
    /*
    (global) memoria_variables  //Decisión 1
    
                 variable |    tipo
               ---------------------------
                   l1,l2  |  lista hibrida
                      l3  |  lista entera
                      l4  |  lista booleana
                     i,j  |  entero
                      b   |  booleano

    */
    Map<String,String> memoria_variables = new HashMap<>();

    /*
     decl_vars : t=tipo vs=vars PyC
            {almacenar en memoria_variables cada variable en vs con el tipo t } //Decision 1
    */
    @Override
    public String visitDecl_vars(Anasint2.Decl_varsContext ctx) {
        String t;
        List<String> vs = new LinkedList<>();
        t=visitTipo(ctx.tipo());
        visitVars(ctx.vars(),vs);
        for(String v:vs)
            if (t.equals("HList"))
               memoria_variables.put(v,"lista_hibrida");
            else
            if (t.equals("IList"))
                memoria_variables.put(v,"lista_entera");
            else
            if (t.equals("BList"))
                memoria_variables.put(v,"lista_booleana");
            else
            if (t.equals("Integer"))
                memoria_variables.put(v,"entero");
            else
                memoria_variables.put(v,"booleano");
        return null;
    }

    /*
       tipo dev t: t=HLIST | t=ILIST | t=BLIST | t=INT | t=BOOL  //Decision 1
    */
    @Override
    public String visitTipo(Anasint2.TipoContext ctx) {
        return ctx.getChild(0).getText();
    }

    /*
       vars dev vs: IDENT {añadir IDENT a vs}
                 (COMA aux=vars {añadir aux a vs})? //Decision 1
    */
    public void visitVars(Anasint2.VarsContext ctx,List<String> vs) {
       vs.add(ctx.IDENT().getText());
       if (ctx.getChildCount()>1){
           List<String> aux = new LinkedList<>();
           visitVars(ctx.vars(),aux);
           vs.addAll(aux);
       }
    }

    /*
    asignacion: IDENT {tipo_var=consultar IDENT en memoria_variable}
                ASIG tipo_expr=expr PyC
            {comprobar si la asignación está bien tipada suponiendo tipo_var
             y tipo_expr} //Decision 3

     */
    @Override
    public String visitAsignacion(Anasint2.AsignacionContext ctx) {
        String tipo_var=memoria_variables.get(ctx.IDENT().getText());
        String tipo_expr=visitExpr(ctx.expr());
        comprobar_si_asignacion_esta_bien_tipada(tipo_var,tipo_expr,ctx.getText());
        return null;
    }

    /*
    expr dev t: t=expr_lista   //Decision 2
       | t=expr_booleana
       | t=expr_entera
     */
    @Override
    public String visitExpr(Anasint2.ExprContext ctx) {
        String t=null;
        if (ctx.expr_lista()!=null)
            t=visitExpr_lista(ctx.expr_lista());
        else
           if (ctx.expr_booleana()!=null)
               t=visitExpr_booleana(ctx.expr_booleana());
           else
               t=visitExpr_entera(ctx.expr_entera());
        return t;
    }

    /*
    expr_lista dev t: t=lista_por_extension   //Decision 2
        | t=lista_append
        | t=variable
     */
    @Override
    public String visitExpr_lista(Anasint2.Expr_listaContext ctx) {
        String t = null;
        if (ctx.lista_por_extension()!=null)
            t=visitLista_por_extension(ctx.lista_por_extension());
        else
            if (ctx.lista_append()!=null)
                t=visitLista_append(ctx.lista_append());
            else
                t=visitVariable(ctx.variable());
        return super.visitExpr_lista(ctx);
    }

    /*
    lista_por_extension dev t:
       CORCHETEABIERTO (s=seq_elems)? CORCHETECERRADO  //Decision 2
       {calcular t desde los tipos en s}
     */
    @Override
    public String visitLista_por_extension(Anasint2.Lista_por_extensionContext ctx) {
        String t=null;
        List<String>s=new LinkedList<>();
        if (ctx.seq_elems()!=null){
            visitSeq_elems(ctx.seq_elems(),s);
        }
        t=calcular_tipo_lista_desde_tipos_de_elementos(s);
        return t;
    }

    /*
    lista_append dev t: APPEND PARENTESISABIERTO           //Decision 2
                        t1=expr_lista COMA t2=expr_lista
                     PARENTESISCERRADO
                     { si t1 o t2 es error entonces t es error
                       sino
                          si t1 y t2 son listas enteras, boolenas o híbridas
                             si t1 es igual a t2 entonces  t es t1
                             sino
                                si t1 o t2 es lista hibrida entonces t es lista hibrida
                                sino
                                    si t1 es lista entonces t es t2
                                    sino   t es t1
                                    fsi
                                fsi
                             fsi
                          sino
                             t es error
                          fsi
                       fsi  }
     */
    private boolean lista(String l){
        return  l.equals("lista") || l.equals("lista_entera")||
                l.equals("lista_booleana")|| l.equals("lista_hibrida");
    }
    @Override
    public String visitLista_append(Anasint2.Lista_appendContext ctx) {
        String t=null,t1=null,t2=null;
        t1=visitExpr_lista(ctx.expr_lista(0));
        t2=visitExpr_lista(ctx.expr_lista(1));
        if (t1.equals("error") || t2.equals("error")) t="error";
        else
           if (lista(t1) && lista(t2))
               if (t1.equals(t2))
                   t=t1;
               else
                   if (t1.equals("lista_hibrida")||t2.equals("lista_hibrida"))
                       t="lista_hibrida";
                   else
                       if (t1.equals("lista")) t=t2;
                       else t=t1;
           else
               t="error";
        return t;
    }

    /*
    variable dev t: IDENT { consultar tipo t para la variable IDENT en memoria_variables }  //Decision 2
     */
    @Override
    public String visitVariable(Anasint2.VariableContext ctx) {
        String t= memoria_variables.get(ctx.IDENT().getText());
        return t;
    }

    /*
    expr_booleana dev t: FALSE  { t es booleano } //Decision 2
    | TRUE  { t es booleano }
    | funcion_booleana_binaria
          PARENTESISABIERTO
             t1=expr_booleana COMA t2=expr_booleana
          PARENTESISCERRADO
          {  si t1 o t2 es error entonces t es error
             sino
                si t1 y t2 son booleanos
                   t es booleano
                sino
                   t es error
                fsi
             fsi  }
    | NOT PARENTESISABIERTO t1=expr_booleana PARENTESISCERRADO
      {  si t1 es error entonces t es error
         sino
            si t1 es booleano
               t es booleano
            sino
               t es error
            fsi
         fsi  }
    | t=variable
     */
    @Override
    public String visitExpr_booleana(Anasint2.Expr_booleanaContext ctx) {
        String t=null,t1=null,t2=null;
        if (ctx.getChildCount()==1)  // constate o variable
            if (ctx.variable()!=null)
                t=visitVariable(ctx.variable());
            else
                t="booleano";
        else
            if (ctx.funcion_booleana_binaria()!=null){ // funcion_booleana_binaria
                t1=visitExpr_booleana(ctx.expr_booleana(0));
                t2=visitExpr_booleana(ctx.expr_booleana(1));
                if (t1.equals("error") || t2.equals("error")) t="error";
                else
                    if (t1.equals("booleano") && t2.equals("booleano")) t="booleano";
                    else t="error";
            }
            else{   //negación
                t1=visitExpr_booleana(ctx.expr_booleana(0));
                if (t1.equals("error")) t="error";
                else
                   if (t1.equals("booleano")) t="booleano";
                   else t="error";
            }
        return t;
    }

    /*
    expr_entera: NUM { t es entero }         //Decision 2
         | funcion_entera PARENTESISABIERTO
                             t1=expr_entera COMA t2=expr_entera
                          PARENTESISCERRADO
          { si t1 o t2 es error entonces t es error
            sino
               si t1 y t2 son enteros
                  t es entero
               sino
                  t es error
               fsi
            fsi  }

         | t=variable
     */

    @Override
    public String visitExpr_entera(Anasint2.Expr_enteraContext ctx) {
        String t=null,t1=null,t2=null;
        if (ctx.getChildCount()==1)  // constate o variable
            if (ctx.variable()!=null)
                t=visitVariable(ctx.variable());
            else
                t="entero";
        else { // funcion_entera
            t1=visitExpr_entera(ctx.expr_entera(0));
            t2=visitExpr_entera(ctx.expr_entera(1));
            if (t1.equals("error") || t2.equals("error")) t="error";
            else
               if (t1.equals("entero") && t2.equals("entero")) t="entero";
               else t="error";
        }
        return t;
    }

    /*
    seq_elems dev s: (t1=expr_entera | t1=expr_booleana) { añadir t1 a s }   //Decision 2
          | (t1=expr_entera | t1=expr_booleana) COMA t2=seq_elems
            { añadir t1 y t2 a s }
    */
    public void visitSeq_elems(Anasint2.Seq_elemsContext ctx,List<String>s) {
        String t1=null;
        if (ctx.expr_entera()!=null) t1=visitExpr_entera(ctx.expr_entera());
        else t1=visitExpr_booleana(ctx.expr_booleana());
        s.add(t1);
        if (ctx.getChildCount()==3){
            List<String>t2=new LinkedList<>();
            visitSeq_elems(ctx.seq_elems(),t2);
            s.addAll(t2);
       }
    }

    /*
    Una asignación está bien tipada sii:
       (a) la variable asignada es entera y la expresión asignada es entera
       (b) la variable asignada es booleana y la expresión asignada es booleana
       (c) la variable asignada es lista entera y la expresión asignada es
        lista entera
       (d) la variable asignada es lista de booleanos y la expresion asignada es
        lista booleana
       (e) la variable asignada es lista híbrida y la expresión asignada es lista
        (entera, booleana o híbrida).
     */
    private void comprobar_si_asignacion_esta_bien_tipada(String tipo_var,String tipo_expr,
                                                          String expr){
        if ((tipo_var.equals("entero") && tipo_expr.equals("entero")) ||
                (tipo_var.equals("booleano") && tipo_expr.equals("booleano")) ||
                (tipo_var.equals("lista_entera") && (tipo_expr.equals("lista_entera")||tipo_expr.equals("lista"))) ||
                (tipo_var.equals("lista_booleana") && (tipo_expr.equals("lista_booleana")||tipo_expr.equals("lista"))) ||
                (tipo_var.equals("lista_hibrida") && lista(tipo_expr)))
            System.out.println("Asignacion: "+expr+" bien tipada: "+tipo_var+", "+tipo_expr);
        else
            System.out.println("Asignacion: "+expr+" mal tipada: "+tipo_var+", "+tipo_expr);

    }

    private String calcular_tipo_lista_desde_tipos_de_elementos(List<String>s){
        String tipo = "lista";
        for(String t:s) {
            if (tipo.equals("lista")) {
                if (t.equals("entero")) tipo = "lista_entera";
                else if (t.equals("booleano")) tipo = "lista_booleana";
                     else return "error";
            } else if (t.equals("error")) return "error";
                   else if (t.equals("entero") & tipo.equals("lista_entera")) tipo = "lista_entera";
                        else if (t.equals("entero") & tipo.equals("lista_booleana")) tipo = "lista_hibrida";
                             else if (t.equals("booleano") & tipo.equals("lista_booleana")) tipo = "lista_booleana";
                                  else tipo = "lista_hibrida";
        }
        return tipo;
    }
}
