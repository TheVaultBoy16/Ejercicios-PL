import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Compilador extends AnasintBaseListener{

    GeneradorCodigoExpresion g = new GeneradorCodigoExpresion();
    FileWriter fichero;  //Fichero de salida
    int indent = 0;      //Indentación (número de espacios)

    Map<String,String> memoria_variables = new HashMap<>();

    void abrir_fichero() {
        try {
            fichero = new FileWriter("src//_Programa.java");
        } catch (IOException e) {
        }
    }

    void cerrar_fichero() {
        try {
            fichero.close();
        } catch (IOException e) {
        }
    }

    //Escribir código
    void escribir(String codigo) {
        try {
            for (int i = 0; i < indent; i++) fichero.write(' ');
            fichero.write(codigo);
        } catch (IOException e) {
        }
    }

    void escribir_sin_indentar(String codigo) {
        try {
            fichero.write(codigo);
        } catch (IOException e) {
        }
    }

    public void enterPrograma(Anasint.ProgramaContext ctx){
        abrir_fichero();
        indent = 0;
        escribir("import java.io.*;\n");
        escribir("import java.util.*;\n");
        escribir("public class _Programa {\n");
        indent += 3;

    }

    public void enterVariables(Anasint.VariablesContext ctx){
        escribir("public static void main(String[] args) {\n");
        indent += 3;
    }

    public void exitPrograma(Anasint.ProgramaContext ctx){
        indent -= 3;
        escribir("}\n");
        indent -= 3;
        escribir("}");
        cerrar_fichero();
    }


//    decl_vars : t=tipo vs=vars PUNTOYCOMA
//    {   txt=""
//        para cada IDENT en vs
//        txt += IDENT
//        si IDENT no es el último entonces
//        txt += ","
//        fsi
//
//        si t==INT entonces
//        escribir en fichero: Integer txt ;
//        sino
//        escribir en fichero: List<Integer> txt ;
//    };
    @Override
    public void exitDecl_vars(Anasint.Decl_varsContext ctx) {
        String tipo = ctx.tipo().getText();
        Set<String> vs = extraerVars(ctx.vars());
        Iterator<String> it = vs.iterator();
        escribir("");
        while(it.hasNext()){
            String v = it.next();
            memoria_variables.put(v,tipo);
            if(tipo.equals("INT")){
                escribir_sin_indentar("Integer " + v + "=0;");
            }
            else{
                escribir_sin_indentar("List<Integer> " + v + "=new ArrayList<>();");
            }
        }
        escribir_sin_indentar("\n");

    }

//    vars : IDENT COMA vars
//     | IDENT
//    ;

    public  Set<String> extraerVars(Anasint.VarsContext ctx){
        Set<String> vs = new HashSet<>();
        vs.add(ctx.IDENT().getText());
        if(ctx.getChildCount()>1){
            vs.addAll(extraerVars(ctx.vars()));
        }
        return vs;
    }


    @Override
    public void exitAsignacion(Anasint.AsignacionContext ctx) {
        String tipo = memoria_variables.get(ctx.IDENT().getText());
        Object cod = g.visit(ctx.expresion());
        if(tipo.equals("INT")){
            escribir(ctx.IDENT().getText() + "=" + cod + ";\n");
        }
        else{
            List<String> sec_cod = (List<String>) cod;
            escribir(ctx.IDENT().getText() +"=new ArrayList<>();");
            for(String c:sec_cod){
                escribir_sin_indentar(ctx.IDENT().getText() + ".add(" + c + ");");
            }
            escribir_sin_indentar("\n");
        }
    }

    @Override
    public void exitImpresion(Anasint.ImpresionContext ctx) {
        Set<String> vs = extraerVars(ctx.vars());
        String cod = "";

        Iterator<String> it = vs.iterator();
        while(it.hasNext()){
            String v = it.next();
            cod += v;
            if (it.hasNext()) cod+="+\",\"+";
        }
        escribir("System.out.println(" + cod + ");\n");
    }
}
