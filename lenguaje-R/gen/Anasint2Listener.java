// Generated from C:/Users/Gonzalo/Desktop/Uni TERCERO DE CARRERA/PL/lenguaje-R/src/Anasint2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint2}.
 */
public interface Anasint2Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint2#programa}.
	 * @param ctx the parse tree
	 */
	void enterPrograma(Anasint2.ProgramaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#programa}.
	 * @param ctx the parse tree
	 */
	void exitPrograma(Anasint2.ProgramaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#variables}.
	 * @param ctx the parse tree
	 */
	void enterVariables(Anasint2.VariablesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#variables}.
	 * @param ctx the parse tree
	 */
	void exitVariables(Anasint2.VariablesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#decl_vars}.
	 * @param ctx the parse tree
	 */
	void enterDecl_vars(Anasint2.Decl_varsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#decl_vars}.
	 * @param ctx the parse tree
	 */
	void exitDecl_vars(Anasint2.Decl_varsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#tipo}.
	 * @param ctx the parse tree
	 */
	void enterTipo(Anasint2.TipoContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#tipo}.
	 * @param ctx the parse tree
	 */
	void exitTipo(Anasint2.TipoContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#vars}.
	 * @param ctx the parse tree
	 */
	void enterVars(Anasint2.VarsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#vars}.
	 * @param ctx the parse tree
	 */
	void exitVars(Anasint2.VarsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#asignaciones}.
	 * @param ctx the parse tree
	 */
	void enterAsignaciones(Anasint2.AsignacionesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#asignaciones}.
	 * @param ctx the parse tree
	 */
	void exitAsignaciones(Anasint2.AsignacionesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#asignacion}.
	 * @param ctx the parse tree
	 */
	void enterAsignacion(Anasint2.AsignacionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#asignacion}.
	 * @param ctx the parse tree
	 */
	void exitAsignacion(Anasint2.AsignacionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(Anasint2.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(Anasint2.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#expr_lista}.
	 * @param ctx the parse tree
	 */
	void enterExpr_lista(Anasint2.Expr_listaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#expr_lista}.
	 * @param ctx the parse tree
	 */
	void exitExpr_lista(Anasint2.Expr_listaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#lista_por_extension}.
	 * @param ctx the parse tree
	 */
	void enterLista_por_extension(Anasint2.Lista_por_extensionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#lista_por_extension}.
	 * @param ctx the parse tree
	 */
	void exitLista_por_extension(Anasint2.Lista_por_extensionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#lista_append}.
	 * @param ctx the parse tree
	 */
	void enterLista_append(Anasint2.Lista_appendContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#lista_append}.
	 * @param ctx the parse tree
	 */
	void exitLista_append(Anasint2.Lista_appendContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#variable}.
	 * @param ctx the parse tree
	 */
	void enterVariable(Anasint2.VariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#variable}.
	 * @param ctx the parse tree
	 */
	void exitVariable(Anasint2.VariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#funcion_booleana_binaria}.
	 * @param ctx the parse tree
	 */
	void enterFuncion_booleana_binaria(Anasint2.Funcion_booleana_binariaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#funcion_booleana_binaria}.
	 * @param ctx the parse tree
	 */
	void exitFuncion_booleana_binaria(Anasint2.Funcion_booleana_binariaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#expr_booleana}.
	 * @param ctx the parse tree
	 */
	void enterExpr_booleana(Anasint2.Expr_booleanaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#expr_booleana}.
	 * @param ctx the parse tree
	 */
	void exitExpr_booleana(Anasint2.Expr_booleanaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#funcion_entera}.
	 * @param ctx the parse tree
	 */
	void enterFuncion_entera(Anasint2.Funcion_enteraContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#funcion_entera}.
	 * @param ctx the parse tree
	 */
	void exitFuncion_entera(Anasint2.Funcion_enteraContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#expr_entera}.
	 * @param ctx the parse tree
	 */
	void enterExpr_entera(Anasint2.Expr_enteraContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#expr_entera}.
	 * @param ctx the parse tree
	 */
	void exitExpr_entera(Anasint2.Expr_enteraContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#seq_elems}.
	 * @param ctx the parse tree
	 */
	void enterSeq_elems(Anasint2.Seq_elemsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#seq_elems}.
	 * @param ctx the parse tree
	 */
	void exitSeq_elems(Anasint2.Seq_elemsContext ctx);
}