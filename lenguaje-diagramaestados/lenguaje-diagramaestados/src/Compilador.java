import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Compilador extends AnasintBaseListener {

    GeneradorCodigoCondicion g = new GeneradorCodigoCondicion(); //Generador código condición
    boolean debug = true; //centinela para generar código de depuración

    //(1)	Inicializar memorias
    // cada estado se asocia a sus asignaciones
    Map<String, List<Anasint.AsignacionContext>> memoria_estados = new HashMap<>();

    // cada estado se asocia a sus transiciones. La transición contiene el estado destino y la condición de transición.
    Map<String, Map<String, Anasint.CondicionContext>> memoria_transiciones = new HashMap<>();

    // estado inicial
    String inicial;
    // variables usadas en el diagrama
    Set<String> variables = new HashSet<String>();



    void almacenar_transicion_memoria_transiciones(String estado_inicial,
                                                   String estado_final, Anasint.CondicionContext condicion) {
        Map<String, Anasint.CondicionContext> trans;
        if (!memoria_transiciones.keySet().contains(estado_inicial))
            trans = new HashMap<String, Anasint.CondicionContext>();
        else
            trans = memoria_transiciones.get(estado_inicial);
        trans.put(estado_final, condicion);
        memoria_transiciones.put(estado_inicial, trans);
    }


    FileWriter fichero;  //Fichero de salida
    int indent = 0;      //Indentación (número de espacios)

    void abrir_fichero() {
        try {
            fichero = new FileWriter("src//_Diagrama.java");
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

    //(6)	Generar código comienzo clase y main
    void generar_codigo_comienzo_clase_y_main() {
        indent = 0;
        escribir("public class _Diagrama {\n");
        indent += 3;
        escribir("public static void main(String[] args) {\n");
        indent += 3;
    }

    //(7)	Generar código declaración de variables en el diagrama de estados
    void generar_codigo_declaracion_variables() {
        if (variables.size() > 0) {
            int cont = 0;
            escribir("int ");
            for (String v : variables) {
                cont++;
                escribir_sin_indentar(v + "=0");
                if (variables.size() > cont) escribir_sin_indentar(", ");
            }
            escribir_sin_indentar(";\n");
        }
        //escribir("boolean fin=false;\n");
    }


//    (8)	Generar código diagrama (incluidos generar códigos estado y condición)

//    generar_codigo_diagrama_desde(estado){
//        escribir_codigo_estado(estado)
//        si hay alguna transición desde(estado) entonces
//           para cada transición a un estado_destino desde estado hacer
//              escribir(if (condición de la transición){)
//              generar_codigo_diagrama_desde(estado_destino)
//              escribir(})
//              si no es la ultima transición entonces
//                 escribir(else);
//              fsi
//           finpara
//        finsi
//      }
    void generar_codigo_diagrama_desde(String estado) {
        escribir_estado(estado);
        if (memoria_transiciones.keySet().contains(estado)) {
            int n = memoria_transiciones.get(estado).keySet().size();
            int i = 1;
            for(String estado_destino:memoria_transiciones.get(estado).keySet()){
                escribir("if ( ");
                escribir_sin_indentar(generar_codigo_condicion(memoria_transiciones.get(estado).get(estado_destino)));
                escribir_sin_indentar("){\n"); indent+=3;
                generar_codigo_diagrama_desde(estado_destino); indent-=3;
                escribir("}\n");
                if (i<n)
                    escribir("else\n");
                i++;
            }
        }
    }


    //Generar código para estado
    void escribir_estado(String estado) {
        escribir("//Estado: " + estado + "\n");
        List<Anasint.AsignacionContext> asignaciones = memoria_estados.get(estado);
        for (Anasint.AsignacionContext asignacion : asignaciones)
            generar_codigo_asignacion(asignacion);
        if (debug) generar_codigo_mostrar_estado(estado);
    }

    //Generar código para cada asignación en un estado
    void generar_codigo_asignacion(Anasint.AsignacionContext asignacion) {
        escribir(asignacion.IDENT().getText());
        escribir_sin_indentar(asignacion.ASIG().getText());
        escribir_sin_indentar(asignacion.term().getText());
        escribir_sin_indentar(";\n");
    }

    //Generar código de depuración para mostrar el estado
    void generar_codigo_mostrar_estado(String estado) {
        escribir("System.out.println(\"Estado: " + estado + "\");\n");
        generar_codigo_evaluar_variables();
    }

    //Generar código de depuración para mostrar el estado
    void generar_codigo_evaluar_variables() {
        for (String v : variables)
            escribir("System.out.println(" + "\"   " + v + "\"+" + "\"" + " = " + "\"+" + v + ");\n");
    }

    String generar_codigo_condicion(Anasint.CondicionContext condicion) {
        return g.visit(condicion);
    }

    //(10)	Generar código finalización main y clase
    void generar_codigo_finalizacion_main_y_clase() {
        indent -= 3;
        escribir("}\n");
        indent -= 3;
        escribir("}");
    }

    ///////////////////////////////////////
    // (DEBUG)
    void mostrar_memoria() {
        for (String e : memoria_estados.keySet()) {
            System.out.println("Estado: " + e);
            for (Anasint.AsignacionContext a : memoria_estados.get(e))
                System.out.println("   Asignación: " + a.toStringTree());
        }
        for (String i : memoria_transiciones.keySet()) {
            System.out.println("Estado inicial: " + i);
            for (String j : memoria_transiciones.get(i).keySet())
                System.out.println("   Estado final: " + j + " condición " + memoria_transiciones.get(i).get(j).toStringTree());
        }
    }

    // (DEBUG)
    void mostrar_secs(Set<List<String>> secs) {
        System.out.println("Extensión:");
        for (List<String> sec : secs)
            System.out.println("Secuencia: " + sec);
    }

    // (DEBUG)
    void generar_codigo_evaluar_variables(String msg) {
        escribir("// " + msg + "\n");
        escribir("System.out.println(\"" + msg + ":\");\n");
        for (String v : variables)
            escribir("System.out.println(" + "\"   " + v + "\"+" + "\"" + " = " + "\"+" + v + ");\n");
    }

    /////////////////////
    // REGLAS
    ////////////////////

    //(4) Almacenar variables

    // vars: IDENT {almacenar IDENT en variables} vars
    //    |
    //    ;
    @Override
    public void exitVars(Anasint.VarsContext ctx) {
        if (ctx.children != null){
            variables.add(ctx.IDENT().getText());
        }
    }

    //(2)	Almacenar estado en la memoria de estados

    //estado: IDENT s=asignaciones  {almacenar (IDENT,s) en memoria_estados}
    public void exitEstado(Anasint.EstadoContext ctx) {
        List<Anasint.AsignacionContext>s=new LinkedList<>();
        exitAsignaciones(ctx.asignaciones(),s);
        memoria_estados.put(ctx.IDENT().getText(),s);
    }

    //asignaciones dev l: x:asignacion {añade x a l} l1=asignaciones {añade l1 a l}
    //            | { l = lista vacía }
    public void exitAsignaciones(Anasint.AsignacionesContext ctx,List<Anasint.AsignacionContext>l) {
        if (ctx.children!=null) {
            Anasint.AsignacionContext x=ctx.asignacion();
            l.add(x);
            List<Anasint.AsignacionContext>l1=new LinkedList<>();
            exitAsignaciones(ctx.asignaciones(),l1);
            l.addAll(l1);
        }
    }

    //(5)	Almacenar estado inicial

    // inicial: INICIAL IDENT {inicial = IDENT}
    public void exitInicial(Anasint.InicialContext ctx){
       inicial=ctx.IDENT().getText();
    }

    //(3)	Almacenar transición en la memoria de transiciones

    //transicion: 0:IDENT 1:IDENT condicion PUNTOYCOMA
    //    {almacenar_transicion_memoria_transiciones(0:IDENT,1:IDENT,condicion)};
    public void exitTransicion(Anasint.TransicionContext ctx) {
        almacenar_transicion_memoria_transiciones(ctx.IDENT(0).getText(),
                ctx.IDENT(1).getText(), ctx.condicion());
    }

    // diagrama: {(1)} DIAGRAMA IDENT variables estados inicial transiciones
    //                { (6), (7), (8), (9) };
    //(6)	Generar código comienzo clase y main
    //(7)	Generar código declaración de variables
    //(8)	Generar código diagrama (incluidos generar códigos estado y condición)
    //(9)	Generar código finalización main y clase
    public void exitDiagrama(Anasint.DiagramaContext ctx){
        abrir_fichero();
        generar_codigo_comienzo_clase_y_main();
        generar_codigo_declaracion_variables();
        generar_codigo_diagrama_desde(inicial);
        generar_codigo_finalizacion_main_y_clase();
        cerrar_fichero();
    }
}
