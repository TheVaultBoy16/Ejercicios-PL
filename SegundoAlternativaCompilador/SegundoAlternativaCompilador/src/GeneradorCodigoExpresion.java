import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class GeneradorCodigoExpresion  extends AnasintBaseVisitor<Object>{

    @Override
    public Object visitVar(Anasint.VarContext ctx) {
        return ctx.IDENT().getText();
    }

    @Override
    public Object visitMenos(Anasint.MenosContext ctx) {
        return ctx.expresion_entera(0) + "-" + ctx.expresion_entera(1);
    }

    @Override
    public Object visitNum(Anasint.NumContext ctx) {
        return ctx.NUM().getText();
    }

    @Override
    public Object visitMas(Anasint.MasContext ctx) {
        return visit(ctx.expresion_entera(0)) + "+" + visit(ctx.expresion_entera(1));
    }

    @Override
    public Object visitExpresion_lista(Anasint.Expresion_listaContext ctx) {
        List<String> sec_cod = (List<String>) visitExpresiones(ctx.expresiones());
        return sec_cod;
    }

    @Override
    public Object visitExpresiones(Anasint.ExpresionesContext ctx) {
        List<String> sec_cod = new ArrayList<>();
        sec_cod.add((String) visit(ctx.expresion()));
        if(ctx.expresiones()!=null) {
            sec_cod.addAll((List<String>) visitExpresiones(ctx.expresiones()));
        }
        return sec_cod;
    }
}
