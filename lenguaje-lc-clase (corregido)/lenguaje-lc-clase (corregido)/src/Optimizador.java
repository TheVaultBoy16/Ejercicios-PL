import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Optimizador extends AnasintBaseVisitor<Informacion>{

    private EvaluadorExpresion evaluadorExpresion = new EvaluadorExpresion();
    private EvaluadorCondicion evaluadorCondicion = new EvaluadorCondicion();

    private String nombre_fichero;
    private FileWriter fichero;
    private int indent=0;
    public void init(String n){
        nombre_fichero = new String(n);
    }
    private void abrir_fichero(String f){
        try{
            fichero = new FileWriter("src/codigo_optimizado.lc");
        }
        catch (IOException e){}
    }
    private void cerrar_fichero(){
        try{
            fichero.close();
        }
        catch(IOException e){}
    }

    private void escribir(String codigo){
        try{
            for(int i=0;i<indent;i++) fichero.write(' ');
            fichero.write(codigo);
        }
        catch(IOException e){}
    }

    private void escribir_sin_indentar(String codigo){
        try{
            fichero.write(codigo);
        }
        catch(IOException e){}
    }

//
//    programa : {abrir_fichero(nombre_fichero); escribir("PROGRAMA\n");}
//    PROGRAMA _,estado=variables instrucciones[estado,positivo] EOF ;
//    {cerrar_fichero();};
    @Override
    public Informacion visitPrograma(Anasint.ProgramaContext ctx) {
        abrir_fichero(nombre_fichero);
        escribir("PROGRAMA\n");indent+=3;
        Informacion i = visitVariables(ctx.variables());
        visitInstrucciones(ctx.instrucciones(), i.getEstado(), true);
        cerrar_fichero();
        return null;
    }

//    variables dev codigo, estado: VARIABLES {escribir("VARIABLES\n");}
//    codigo,estado=lista_vars PUNTOYCOMA;
//    {escribir(codigo); escribir(";\n")}

    @Override
    public Informacion visitVariables(Anasint.VariablesContext ctx) {
       escribir("VARIABLES\n"); indent+=3;
       Informacion i = visitLista_vars(ctx.lista_vars());
       escribir(i.getCodigo()+ ";\n");indent-=3;
       return i;
    }

//lista_vars dev codigo, estado:
//    IDENT COMA codigo2,estado=lista_vars
//    { almacenar_variable_con_valor(estado,IDENT,0);
//        codigo=concatenar IDENT COMA codigo2}
//    | IDENT { almacenar_variable_con_valor(estado,IDENT,0); codigo=IDENT}
    ;
    @Override
    public Informacion visitLista_vars(Anasint.Lista_varsContext ctx) {
        Informacion i = new Informacion();
        // Caso recursivo -> x,y,z;
        // IDENT(x) COMA(,) lista_vars (y,z)
        if (ctx.getChildCount() == 3) {
            i = visitLista_vars(ctx.lista_vars());
            // �Qu� hay en i? estado-> {{y=0,z=0}} codigo-> "y,z"
            Set<Map<String, Integer>> estado = i.getEstado();
            for (Map<String, Integer> m : estado) {
                m.put(ctx.IDENT().getText(), 0);
            }
            // �Qu� hay en i? estado-> {{x=0,y=0,z=0}} codigo-> "y,z"
            i.setCodigo(ctx.IDENT().getText()
                    + ctx.COMA() + i.getCodigo());
            // �Qu� hay en i? estado-> {{x=0,y=0,z=0}} codigo-> "x,y,z"
        } else {
            // Caso base: solo tengo un IDENT -> z;
            // Informacion:
            // estado->{ 1 Map vac�o} (conjunto con 1 elemento que es un map vac�o}
            // c�digo-> ""
            Set<Map<String, Integer>> estado = i.getEstado();
            for (Map<String, Integer> m : estado) {
                m.put(ctx.IDENT().getText(), 0);
            }
            i.setCodigo(ctx.IDENT().getText());
            // Informacion:
            // estado->{ {z:0}} (conjunto con 1
            // elemento que es un map que tiene un elemento z y valor 0}
            // c�digo-> "z"
        }
        return i;
    }
//        instrucciones[estado,centinela_interpretar] :
//        INSTRUCCIONES
//        {escribir("INSTRUCCIONES\n");}
//        (lista_instrs[estado,centinela_interpretar])? ;
    public Informacion visitInstrucciones(Anasint.InstruccionesContext ctx,
        Set<Map<String,Integer>> estado, Boolean centinela_interpretar) {
        escribir("INSTRUCCIONES\n"); indent+=3;
        System.out.println("(estado inicial) "+estado);
        if(ctx.getChildCount()==2){
            Informacion i = visitLista_instrs(ctx.lista_instrs(),
                    estado, centinela_interpretar);
            System.out.println("(estado final) "+ i.getEstado());
        }
        return null;
    }

//        lista_instrs[estado_inicial, centinela_interpretar] dev estado_actualizado:
//        estado_actualizado=instruccion[estado_inicial, centinela_interpretar]
//   | estado_intermedio=instruccion[estado_inicial, centinela_interpretar]
//        estado_actualizado=lista_instrs[estado_intermedio, centinela_interpretar] ;

    public Informacion visitLista_instrs(Anasint.Lista_instrsContext ctx,
                                         Set<Map<String,Integer>> estado_inicial, Boolean centinela_interpretar){
        Informacion i_actualizado;
        if(ctx.getChildCount()==1){
            i_actualizado=visitInstruccion(ctx.instruccion(),
                    estado_inicial,
                    centinela_interpretar);
        }
        else{
            Informacion i_intermedio = visitInstruccion(ctx.instruccion(),
                    estado_inicial, centinela_interpretar);
            i_actualizado=visitLista_instrs(ctx.lista_instrs(),
                    i_intermedio.getEstado(),centinela_interpretar);
        }
        return i_actualizado;
    }

    //instruccion[estado_inicial, centinela_interpretar] dev estado_actualizado:
//        estado_actualizado=asignacion[estado_inicial, centinela_interpretar]
//        | estado_actualizado=condicional[estado_inicial, centinela_interpretar]
//        | estado_actualizado=leer[estado_inicial,centinela_interpretar]
//        ;

    public Informacion visitInstruccion(Anasint.InstruccionContext ctx,
                    Set<Map<String,Integer>> estado_inicial, Boolean centinela_interpretar) {
        Informacion i_actualizado;
        if(ctx.asignacion()!=null){
            i_actualizado = visitAsignacion(ctx.asignacion(),estado_inicial, centinela_interpretar);
        } else if (ctx.condicional()!=null) {
            i_actualizado = visitCondicional(ctx.condicional(),estado_inicial, centinela_interpretar);
        }
        else{
            i_actualizado = visitLeer(ctx.leer(),estado_inicial, centinela_interpretar);
        }
        return i_actualizado;
    }

    private Set<Map<String,Integer>>copiaEstado(Set<Map<String,Integer>>estado) {
        Set<Map<String,Integer>>estado_copia = new HashSet<>();
        for (Map<String,Integer>e:estado) {
            Map<String,Integer>e_copia=new HashMap<>();
            e_copia.putAll(e);
            estado_copia.add(e_copia);
        }
        return estado_copia;
    }


    //    asignacion[estado_inicial,centinela_interpretar] dev estado_actualizado:
//    IDENT ASIG expr PUNTOYCOMA;
//    { estado_actualizado = copia del estado_inicial
//        si centinela_interpretar es positivo entonces
//            v=evaluar(expr)
//        almacenar_variable_con_valor(estado_actualizado,IDENT,v);
//        escribir_asignacion(IDENT, expr);
//        fsi }
    public Informacion visitAsignacion(Anasint.AsignacionContext ctx,
                                       Set<Map<String,Integer>> estado_inicial, Boolean centinela_interpretar) {
        Informacion i = new Informacion();
        i.setEstado(copiaEstado(estado_inicial));
        if(ctx.getText().equals("z=y;")) {
            Integer a = 0;
        }
        if(centinela_interpretar==true){
            // v=evaluar(expr)
            Integer v= evaluadorExpresion.visitExpr(ctx.expr(), i.getEstado());

            // almacenar_variable_con_valor(estado_actualizado,IDENT,v);
            Set<Map<String, Integer>> estado = i.getEstado();
            for (Map<String, Integer> m : estado) {
                m.put(ctx.IDENT().getText(), v);
            }

//            i.setEstado(estado);

            // escribir_asignacion(IDENT, expr);
            escribir(ctx.IDENT().getText());
            escribir_sin_indentar(" = ");
            escribir_sin_indentar(ctx.expr().getText());
            escribir_sin_indentar(";\n");

            System.out.println("(asignaci�n "+ctx.IDENT().getText()+" = "+ctx.expr().getText()+") "+
                    i.getEstado());
        }
        return i;
    }

    /*
   leer [estado_inicial,centinela_interpretar] dev estado_actualizado:
       LEER PARENTESISABIERTO IDENT PARENTESISCERRADO PUNTOYCOMA ;
       {  estado_actualizado = copia del estado_inicial
          si centinela_interpretar es positivo o desconocido entonces
             almacenar_variable_con_valor(estado_actualizado,IDENT,desconocido);
             escribir_leer(IDENT);
          fsi }
    */
    public Informacion visitLeer(Anasint.LeerContext ctx,
                                              Set<Map<String,Integer>> estado_inicial,
                                              Boolean centinela_interpretar) {
        Informacion i = new Informacion();
        i.setEstado(copiaEstado(estado_inicial));

        if (centinela_interpretar==true) {
            // almacenar_variable_con_valor(estado_actualizado,IDENT,v);
            Set<Map<String, Integer>> estado = i.getEstado();
            for (Map<String, Integer> m : estado) {
                m.put(ctx.IDENT().getText(), null);
            }
            escribir("leer("+ctx.IDENT().getText()+");\n");
            System.out.println("(leer "+ctx.IDENT().getText()+") "+i.getEstado());
        }
        return i;
    }

    /*
    condicional[estado_inicial,centinela_interpretar] dev estado_actualizado :
           SI PARENTESISABIERTO condicion PARENTESISCERRADO ENTONCES
              { si centinela_interpretar es positivo o desconocido entonces
                   v = evaluar(condicion,estado_inicial)
                   si v es cierto entonces
                      centinela_interpretar_bloque_si = positivo
                      centinela_interpretar_bloque_sino = negativo
                   sino
                      si v es falso entonces
                         centinela_interpretar_bloque_si = negativo
                         centinela_interpretar_bloque_sino = positivo
                      sino
                         centinela_interpretar_bloque_si = positivo
                         centinela_interpretar_bloque_sino = positivo
                         escribir(SI PARENTESISABIERTO condicion PARENTESISCERRADO ENTONCES)
                      fsi
                   fsi
                sino
                   centinela_interpretar_bloque_si = negativo
                   centinela_interpretar_bloque_sino = negativo
                fsi }
           estado_actualizado_bloque_si=lista_instrs[estado_inicial,centinela_interpretar_bloque_si]
                { estado_actualizado = copia del estado_actualizado_bloque_si }
           (estado_actualizado_bloque_sino=alternativa[estado_inicial,centinela_interpretar_bloque_si,centinela_interpretar_bloque_sino]
               { si centinela_interpretar_bloque_si y centinela_interpretar_bloque_sino son positivos entonces
                    estado_actualizado = union de estado_actualizado_bloque_si y estado_actualizado_bloque_sino
                 sino
                    si centinela_interpretar_bloque_sino es positivo entonces
                       estado_actualizado = copia del estado_actualizado_bloque_sino
                    fsi
                 fsi })?
           FINSI
           { si centinela_interpretar_bloque_si y centinela_interpretar_bloque_sino son positivos entonces
                escribir(FINSI)
             fsi };
     */
    public Informacion visitCondicional(Anasint.CondicionalContext ctx,
                                        Set<Map<String,Integer>> estado_inicial,
                                        Boolean centinela_interpretar) {
        Informacion i_estadoActualizado = new Informacion();
        Boolean centinelaInterpretarBloqueSi,centinelaInterpretarBloqueSino;

        if (centinela_interpretar==true) {
            Boolean v = evaluadorCondicion.visitCondicion(ctx.condicion(),estado_inicial);
            System.out.println("(condici�n "+ctx.condicion().getText()+") "+v);
            if (v==null){
                centinelaInterpretarBloqueSi=true;
                centinelaInterpretarBloqueSino=true;
                escribir("si (" + ctx.condicion().getText() + ") entonces\n");
                indent+=3;
            }
            else if (v==false){
                centinelaInterpretarBloqueSi=false;
                centinelaInterpretarBloqueSino=true;
            }
            else{
                centinelaInterpretarBloqueSi=true;
                centinelaInterpretarBloqueSino=false;
            }
        }
        else{
            centinelaInterpretarBloqueSi=false;
            centinelaInterpretarBloqueSino=false;
        }
        Informacion i_bloqueSi=visitLista_instrs(ctx.lista_instrs(),estado_inicial,centinelaInterpretarBloqueSi);
        i_estadoActualizado.setEstado(copiaEstado(i_bloqueSi.getEstado()));

        if (ctx.children.size()==8) {
            Informacion i_bloqueSino = visitAlternativa(ctx.alternativa(), estado_inicial,
                    centinelaInterpretarBloqueSi,centinelaInterpretarBloqueSino);
            if (centinelaInterpretarBloqueSi==true &&
                    centinelaInterpretarBloqueSino==true)
                i_estadoActualizado.setEstado(union(i_bloqueSi.getEstado(),i_bloqueSino.getEstado()));
            else if (centinelaInterpretarBloqueSino==true)
                i_estadoActualizado.setEstado(copiaEstado(i_bloqueSino.getEstado()));
        }

        if (centinelaInterpretarBloqueSi==true &&
                centinelaInterpretarBloqueSino==true){
            indent-=3;
            escribir("fsi\n");
        }

        return i_estadoActualizado;
    }

    //union de estados
    private Set<Map<String,Integer>>union(Set<Map<String,Integer>>estado1,
                                          Set<Map<String,Integer>>estado2) {
        Set<Map<String,Integer>>estado=new HashSet<>();
        for(Map<String,Integer>conf:estado1)
            estado.add(conf);
        for(Map<String,Integer>conf:estado2)
            estado.add(conf);
        System.out.println("union: "+estado);
        return estado;
    }

    /*
    alternativa[estado_inicial,centinela_interpretar_bloque_si,centinela_interpretar_bloque_sino] dev estado_actualizado_bloque_sino:
           SINO  { si centinela_interpretar_bloque_si y centinela_interpretar_bloque_sino son positivos entonces
                      escribir(SINO)
                   fsi }
           estado_actualizado_bloque_sino=lista_instrs[estado_inicial,centinela_interpretar_bloque_sino]
     */
    public Informacion visitAlternativa(Anasint.AlternativaContext ctx,
                                                     Set<Map<String,Integer>> estadoInicial,
                                                     Boolean centinelaInterpretarBloqueSi,
                                                     Boolean centinelaInterpretarBloqueSino){
        Informacion i_estadoActualizadoBloqueSino = new Informacion();
        if (centinelaInterpretarBloqueSi==true &&
                centinelaInterpretarBloqueSino==true){
            indent-=3; escribir("sino\n"); indent+=3;}
        i_estadoActualizadoBloqueSino=visitLista_instrs(ctx.lista_instrs(),estadoInicial,centinelaInterpretarBloqueSino);
        return i_estadoActualizadoBloqueSino;
    }

}


