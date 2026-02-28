// Generated from C:/Docencia/PL/PL2021-22/Teoria/lenguaje-R/src\Anasint.g4 by ANTLR 4.8
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint}.
 */
public interface AnasintListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint#programa}.
	 * @param ctx the parse tree
	 */
	void enterPrograma(Anasint.ProgramaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#programa}.
	 * @param ctx the parse tree
	 */
	void exitPrograma(Anasint.ProgramaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 */
	void enterVariables(Anasint.VariablesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 */
	void exitVariables(Anasint.VariablesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#decl_vars}.
	 * @param ctx the parse tree
	 */
	void enterDecl_vars(Anasint.Decl_varsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#decl_vars}.
	 * @param ctx the parse tree
	 */
	void exitDecl_vars(Anasint.Decl_varsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#tipo}.
	 * @param ctx the parse tree
	 */
	void enterTipo(Anasint.TipoContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#tipo}.
	 * @param ctx the parse tree
	 */
	void exitTipo(Anasint.TipoContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#vars}.
	 * @param ctx the parse tree
	 */
	void enterVars(Anasint.VarsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#vars}.
	 * @param ctx the parse tree
	 */
	void exitVars(Anasint.VarsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#asignaciones}.
	 * @param ctx the parse tree
	 */
	void enterAsignaciones(Anasint.AsignacionesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#asignaciones}.
	 * @param ctx the parse tree
	 */
	void exitAsignaciones(Anasint.AsignacionesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#asignacion}.
	 * @param ctx the parse tree
	 */
	void enterAsignacion(Anasint.AsignacionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#asignacion}.
	 * @param ctx the parse tree
	 */
	void exitAsignacion(Anasint.AsignacionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(Anasint.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(Anasint.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#expr_lista}.
	 * @param ctx the parse tree
	 */
	void enterExpr_lista(Anasint.Expr_listaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#expr_lista}.
	 * @param ctx the parse tree
	 */
	void exitExpr_lista(Anasint.Expr_listaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ListaExtVacia}
	 * labeled alternative in {@link Anasint#lista_por_extension}.
	 * @param ctx the parse tree
	 */
	void enterListaExtVacia(Anasint.ListaExtVaciaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ListaExtVacia}
	 * labeled alternative in {@link Anasint#lista_por_extension}.
	 * @param ctx the parse tree
	 */
	void exitListaExtVacia(Anasint.ListaExtVaciaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ListaExtNoVacia}
	 * labeled alternative in {@link Anasint#lista_por_extension}.
	 * @param ctx the parse tree
	 */
	void enterListaExtNoVacia(Anasint.ListaExtNoVaciaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ListaExtNoVacia}
	 * labeled alternative in {@link Anasint#lista_por_extension}.
	 * @param ctx the parse tree
	 */
	void exitListaExtNoVacia(Anasint.ListaExtNoVaciaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#lista_append}.
	 * @param ctx the parse tree
	 */
	void enterLista_append(Anasint.Lista_appendContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#lista_append}.
	 * @param ctx the parse tree
	 */
	void exitLista_append(Anasint.Lista_appendContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#variable}.
	 * @param ctx the parse tree
	 */
	void enterVariable(Anasint.VariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#variable}.
	 * @param ctx the parse tree
	 */
	void exitVariable(Anasint.VariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#funcion_booleana_binaria}.
	 * @param ctx the parse tree
	 */
	void enterFuncion_booleana_binaria(Anasint.Funcion_booleana_binariaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#funcion_booleana_binaria}.
	 * @param ctx the parse tree
	 */
	void exitFuncion_booleana_binaria(Anasint.Funcion_booleana_binariaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprBoolFALSE}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 */
	void enterExprBoolFALSE(Anasint.ExprBoolFALSEContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprBoolFALSE}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 */
	void exitExprBoolFALSE(Anasint.ExprBoolFALSEContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprBoolTRUE}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 */
	void enterExprBoolTRUE(Anasint.ExprBoolTRUEContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprBoolTRUE}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 */
	void exitExprBoolTRUE(Anasint.ExprBoolTRUEContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprBoolFunc}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 */
	void enterExprBoolFunc(Anasint.ExprBoolFuncContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprBoolFunc}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 */
	void exitExprBoolFunc(Anasint.ExprBoolFuncContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprBoolNot}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 */
	void enterExprBoolNot(Anasint.ExprBoolNotContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprBoolNot}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 */
	void exitExprBoolNot(Anasint.ExprBoolNotContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprBoolId}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 */
	void enterExprBoolId(Anasint.ExprBoolIdContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprBoolId}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 */
	void exitExprBoolId(Anasint.ExprBoolIdContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#funcion_entera}.
	 * @param ctx the parse tree
	 */
	void enterFuncion_entera(Anasint.Funcion_enteraContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#funcion_entera}.
	 * @param ctx the parse tree
	 */
	void exitFuncion_entera(Anasint.Funcion_enteraContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprEntNUM}
	 * labeled alternative in {@link Anasint#expr_entera}.
	 * @param ctx the parse tree
	 */
	void enterExprEntNUM(Anasint.ExprEntNUMContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprEntNUM}
	 * labeled alternative in {@link Anasint#expr_entera}.
	 * @param ctx the parse tree
	 */
	void exitExprEntNUM(Anasint.ExprEntNUMContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprEntFunc}
	 * labeled alternative in {@link Anasint#expr_entera}.
	 * @param ctx the parse tree
	 */
	void enterExprEntFunc(Anasint.ExprEntFuncContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprEntFunc}
	 * labeled alternative in {@link Anasint#expr_entera}.
	 * @param ctx the parse tree
	 */
	void exitExprEntFunc(Anasint.ExprEntFuncContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprEntId}
	 * labeled alternative in {@link Anasint#expr_entera}.
	 * @param ctx the parse tree
	 */
	void enterExprEntId(Anasint.ExprEntIdContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprEntId}
	 * labeled alternative in {@link Anasint#expr_entera}.
	 * @param ctx the parse tree
	 */
	void exitExprEntId(Anasint.ExprEntIdContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SeqElemsEnt}
	 * labeled alternative in {@link Anasint#seq_elems}.
	 * @param ctx the parse tree
	 */
	void enterSeqElemsEnt(Anasint.SeqElemsEntContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SeqElemsEnt}
	 * labeled alternative in {@link Anasint#seq_elems}.
	 * @param ctx the parse tree
	 */
	void exitSeqElemsEnt(Anasint.SeqElemsEntContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SeqElemsBool}
	 * labeled alternative in {@link Anasint#seq_elems}.
	 * @param ctx the parse tree
	 */
	void enterSeqElemsBool(Anasint.SeqElemsBoolContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SeqElemsBool}
	 * labeled alternative in {@link Anasint#seq_elems}.
	 * @param ctx the parse tree
	 */
	void exitSeqElemsBool(Anasint.SeqElemsBoolContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SeqElemsId}
	 * labeled alternative in {@link Anasint#seq_elems}.
	 * @param ctx the parse tree
	 */
	void enterSeqElemsId(Anasint.SeqElemsIdContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SeqElemsId}
	 * labeled alternative in {@link Anasint#seq_elems}.
	 * @param ctx the parse tree
	 */
	void exitSeqElemsId(Anasint.SeqElemsIdContext ctx);
}