import java.util.Stack;

public class Anasem2 extends AnasintBaseListener {

    //(global) pila de centinelas (inicialmente vacía)
    Stack<Boolean>pila=new Stack<>();

    //programa : {apilar NO hay break anterior}  instrucciones  {desapilar};
    public void enterPrograma(Anasint.ProgramaContext ctx) {
        pila.push(false);
    }
    public void exitPrograma(Anasint.ProgramaContext ctx){
        pila.pop();
    }

    //ruptura: BREAK
    //           { si cima de pila de centinelas es igual
    //                a SI hay break anterior entonces
    //                   emitir mensaje de break inalcanzable
    //             sino
    //                desapilar y apilar SI hay break anterior
    //             fsi
    //           } (2.a)
    public void exitRuptura(Anasint.RupturaContext ctx){
        if (pila.peek())
            System.out.println("Break inalcanzable: (Línea " + ctx.start.getLine() + ")");
        else{
            pila.pop();pila.push(true);
        }
    }

    //(2.b)
    //        bloque: {apilar la cima de la pila de centinelas}
    //                    instruccion
    //                {desapilar}
    //            | {apilar la cima de la pila de centinelas}
    //                    LLA instrucciones LLC
    //              {desapilar}
    public void enterBloque(Anasint.BloqueContext ctx){
        pila.push(pila.peek());
    }
    public void exitBloque(Anasint.BloqueContext ctx){
        pila.pop();
    }
}
