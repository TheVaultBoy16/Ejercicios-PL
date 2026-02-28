import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class OptimizadorParcial extends AnasintBaseVisitor<Informacion>{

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

    private Set<Map<String,Integer>>copiaEstado(Set<Map<String,Integer>>estado) {
        Set<Map<String,Integer>>estado_copia = new HashSet<>();
        for (Map<String,Integer>e:estado) {
            Map<String,Integer>e_copia=new HashMap<>();
            e_copia.putAll(e);
            estado_copia.add(e_copia);
        }
        return estado_copia;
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

//
//    programa : {abrir_fichero(nombre_fichero); escribir("PROGRAMA\n");}
//    PROGRAMA _,estado=variables instrucciones[estado,positivo] EOF ;
//    {cerrar_fichero();};
    @Override
    public Informacion visitPrograma(Anasint.ProgramaContext ctx) {
        return null;
    }

//    variables dev codigo, estado: VARIABLES {escribir("VARIABLES\n");}
//    codigo,estado=lista_vars PUNTOYCOMA;
//    {escribir(codigo); escribir(";\n")}

    @Override
    public Informacion visitVariables(Anasint.VariablesContext ctx) {
        return null;
    }

//lista_vars dev codigo, estado:
//    IDENT COMA codigo2,estado=lista_vars
//    { almacenar_variable_con_valor(estado,IDENT,0);
//        codigo=concatenar IDENT COMA codigo2}
//    | IDENT { almacenar_variable_con_valor(estado,IDENT,0); codigo=IDENT}
    ;
    @Override
    public Informacion visitLista_vars(Anasint.Lista_varsContext ctx) {
        return null;
    }
//        instrucciones[estado,centinela_interpretar] :
//        INSTRUCCIONES
//        {escribir("INSTRUCCIONES\n");}
//        (lista_instrs[estado,centinela_interpretar])? ;
    @Override
    public Informacion visitInstrucciones(Anasint.InstruccionesContext ctx) {
            return null;
    }

//        lista_instrs[estado_inicial, centinela_interpretar] dev estado_actualizado:
//        estado_actualizado=instruccion[estado_inicial, centinela_interpretar]
//   | estado_intermedio=instruccion[estado_inicial, centinela_interpretar]
//        estado_actualizado=lista_instrs[estado_intermedio, centinela_interpretar] ;

    @Override
    public Informacion visitLista_instrs(Anasint.Lista_instrsContext ctx){
        return null;
    }

    //instruccion[estado_inicial, centinela_interpretar] dev estado_actualizado:
//        estado_actualizado=asignacion[estado_inicial, centinela_interpretar]
//        | estado_actualizado=condicional[estado_inicial, centinela_interpretar]
//        | estado_actualizado=leer[estado_inicial,centinela_interpretar]
//        ;

    @Override
    public Informacion visitInstruccion(Anasint.InstruccionContext ctx) {
        return null;
    }


    //    asignacion[estado_inicial,centinela_interpretar] dev estado_actualizado:
//    IDENT ASIG expr PUNTOYCOMA;
//    { estado_actualizado = copia del estado_inicial
//        si centinela_interpretar es positivo entonces
//            v=evaluar(expr)
//        almacenar_variable_con_valor(estado_actualizado,IDENT,v);
//        escribir_asignacion(IDENT, expr);
//        fsi }
    @Override
    public Informacion visitAsignacion(Anasint.AsignacionContext ctx) {
        return null;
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
    @Override
    public Informacion visitLeer(Anasint.LeerContext ctx) {
        return null;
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
    @Override

    public Informacion visitCondicional(Anasint.CondicionalContext ctx) {
        return null;
    }



    /*
    alternativa[estado_inicial,centinela_interpretar_bloque_si,centinela_interpretar_bloque_sino] dev estado_actualizado_bloque_sino:
           SINO  { si centinela_interpretar_bloque_si y centinela_interpretar_bloque_sino son positivos entonces
                      escribir(SINO)
                   fsi }
           estado_actualizado_bloque_sino=lista_instrs[estado_inicial,centinela_interpretar_bloque_sino]
     */
    @Override
    public Informacion visitAlternativa(Anasint.AlternativaContext ctx){
        return null;
    }

}


