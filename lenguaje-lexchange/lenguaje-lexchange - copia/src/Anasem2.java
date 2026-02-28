import java.util.HashMap;
import java.util.Map;

public class Anasem2 extends AnasintBaseVisitor<Integer> {

//    (1) almacen:  (global)
//    _________________________________
//    nombre tabla |  numero argumentos
//    _________________________________
    Map<String,Integer> almacen = new HashMap<>();  //Almácen


    //  signatura: IDENT PA num=atributos PC {(2) almacenar IDENT y numero de atributos} ;
    @Override
    public Integer visitSignatura(Anasint.SignaturaContext ctx){
        String nombre_tabla = ctx.IDENT().getText();
        int numero_argumentos =  visit(ctx.atributos());
        almacen.put(nombre_tabla,numero_argumentos);
        return null;
    }

//    atributos dev num: IDENT COMA num2=atributos {num= 1 + num2}
//                 | IDENT {num=1};

    public Integer visitAtributos(Anasint.AtributosContext ctx){
        if (ctx.getChildCount()==3) {
            Integer num2 = visit(ctx.atributos());
            return 1 + num2;
        }
        else
            return 1;
    }

//    tupla: IDENT PA num=terminos PC  {(3) comprobar si pertenece a alguna de las tablas declaradas
//        en el esquema} ;
    @Override
    public Integer visitTupla(Anasint.TuplaContext ctx){
        comprobar(ctx);
        return null;
    }


//    terminos dev num: termino COMA num2=terminos {num=1 + num2}
//                | termino {num=1}
    public Integer visitTerminos(Anasint.TerminosContext ctx){
        if (ctx.children.size()==3)
            return 1+visit(ctx.terminos());
        else
            return 1;
    }

    private void comprobar(Anasint.TuplaContext ctx) {
        String nombre_tabla = ctx.IDENT().getText();
        int numero_terminos =  visit(ctx.terminos());
        int error = 0;
        if (!almacen.containsKey(nombre_tabla)) error = 1;
        else if (almacen.get(nombre_tabla)!=numero_terminos) error = 2;
        switch (error) {
            case 0:
                break;
            case 1:
                System.out.println("ERROR (tabla no declarada) en la tupla localizada en línea: "+
                        ctx.IDENT().getSymbol().getLine());
                break;
            case 2:
                System.out.println("ERROR (número de atributos incorrecto) en la tupla localizada en línea: "+
                        ctx.IDENT().getSymbol().getLine());
                break;
            default:
        }
    }





}
