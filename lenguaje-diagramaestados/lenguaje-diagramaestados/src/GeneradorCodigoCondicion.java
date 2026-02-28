public class GeneradorCodigoCondicion extends AnasintBaseVisitor<String> {
    //condicion dev codigo: cod1=condicion Y cod2=condicion  {codigo=cod1 && cod2}
    @Override
    public String visitCondY(Anasint.CondYContext ctx) {
        return visit(ctx.condicion(0))+" && "+visit(ctx.condicion(1));
    }

    //condicion dev codigo: cod1=condicion O cod2=condicion  {codigo=cod1 || cod2}
    @Override
    public String visitCondO(Anasint.CondOContext ctx) {
        return visit(ctx.condicion(0))+" || "+visit(ctx.condicion(1));
    }

    //condicion dev codigo: NO cod1=condicion {codigo=! cod1}
    @Override
    public String visitCondNo(Anasint.CondNoContext ctx) {
        return " !"+"("+visit(ctx.condicion())+")";
    }

    //condicion dev codigo: PARENTESISABIERTO cod1=condicion PARENTESISCERRADO   {codigo=(cod1)}
    @Override
    public String visitCondPar(Anasint.CondParContext ctx) {
        return "("+visit(ctx.condicion())+")";
    }

    //condicion dev codigo: cod1=term MAYOR cod2=term        {codigo=cod1 > cod2}
    @Override
    public String visitCondMayor(Anasint.CondMayorContext ctx) {
        return visit(ctx.term(0))+" > "+visit(ctx.term(1));
    }

    //condicion dev codigo: cod1=term MENOR cod2=term {codigo=cod1 < cod2}
    @Override
    public String visitCondMenor(Anasint.CondMenorContext ctx) {
        return visit(ctx.term(0))+" < "+visit(ctx.term(1));
    }

    //condicion dev codigo: cod1=term IGUAL cod2=term  {codigo=cod1 == cod2}
    @Override
    public String visitCondIgual(Anasint.CondIgualContext ctx) {
        return visit(ctx.term(0))+" == "+visit(ctx.term(1));
    }

    //condicion dev codigo: cod1=term DISTINTO cod2=term  {codigo=cod1 != cod2}
    @Override
    public String visitCondDistinto(Anasint.CondDistintoContext ctx) {
        return visit(ctx.term(0))+" != "+visit(ctx.term(1));
    }

    //condicion dev codigo: cod1=term MAYORIGUAL cod2=term   {codigo=cod1 >= cod2}
    @Override
    public String visitCondMayorIgual(Anasint.CondMayorIgualContext ctx) {
        return visit(ctx.term(0))+" >= "+visit(ctx.term(1));
    }

    //condicion dev codigo: cod1=term MENORIGUAL cod2=term   {codigo=cod1 <= cod2}
    @Override
    public String visitCondMenorIgual(Anasint.CondMenorIgualContext ctx) {
        return visit(ctx.term(0))+" <= "+visit(ctx.term(1));
    }

    //term dev codigo: NUMERO {codigo=NUMERO}| IDENT {codigo=IDENT}
    @Override
    public String visitTerm(Anasint.TermContext ctx) {
        return ctx.getText();
    }
}
