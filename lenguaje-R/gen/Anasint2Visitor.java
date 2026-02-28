// Generated from C:/Users/Gonzalo/Desktop/Uni TERCERO DE CARRERA/PL/lenguaje-R/src/Anasint2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint2}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface Anasint2Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint2#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(Anasint2.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#variables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariables(Anasint2.VariablesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#decl_vars}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecl_vars(Anasint2.Decl_varsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#tipo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipo(Anasint2.TipoContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#vars}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVars(Anasint2.VarsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#asignaciones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignaciones(Anasint2.AsignacionesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#asignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignacion(Anasint2.AsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(Anasint2.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#expr_lista}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr_lista(Anasint2.Expr_listaContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#lista_por_extension}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLista_por_extension(Anasint2.Lista_por_extensionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#lista_append}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLista_append(Anasint2.Lista_appendContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#variable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariable(Anasint2.VariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#funcion_booleana_binaria}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncion_booleana_binaria(Anasint2.Funcion_booleana_binariaContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#expr_booleana}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr_booleana(Anasint2.Expr_booleanaContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#funcion_entera}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncion_entera(Anasint2.Funcion_enteraContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#expr_entera}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr_entera(Anasint2.Expr_enteraContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#seq_elems}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeq_elems(Anasint2.Seq_elemsContext ctx);
}