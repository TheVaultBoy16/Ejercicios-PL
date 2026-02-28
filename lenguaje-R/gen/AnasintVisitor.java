// Generated from C:/Docencia/PL/PL2021-22/Teoria/lenguaje-R/src\Anasint.g4 by ANTLR 4.8
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AnasintVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(Anasint.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariables(Anasint.VariablesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#decl_vars}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecl_vars(Anasint.Decl_varsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#tipo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipo(Anasint.TipoContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#vars}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVars(Anasint.VarsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#asignaciones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignaciones(Anasint.AsignacionesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#asignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignacion(Anasint.AsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(Anasint.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#expr_lista}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr_lista(Anasint.Expr_listaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ListaExtVacia}
	 * labeled alternative in {@link Anasint#lista_por_extension}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaExtVacia(Anasint.ListaExtVaciaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ListaExtNoVacia}
	 * labeled alternative in {@link Anasint#lista_por_extension}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaExtNoVacia(Anasint.ListaExtNoVaciaContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#lista_append}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLista_append(Anasint.Lista_appendContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#variable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariable(Anasint.VariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#funcion_booleana_binaria}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncion_booleana_binaria(Anasint.Funcion_booleana_binariaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprBoolFALSE}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprBoolFALSE(Anasint.ExprBoolFALSEContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprBoolTRUE}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprBoolTRUE(Anasint.ExprBoolTRUEContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprBoolFunc}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprBoolFunc(Anasint.ExprBoolFuncContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprBoolNot}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprBoolNot(Anasint.ExprBoolNotContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprBoolId}
	 * labeled alternative in {@link Anasint#expr_booleana}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprBoolId(Anasint.ExprBoolIdContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#funcion_entera}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncion_entera(Anasint.Funcion_enteraContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprEntNUM}
	 * labeled alternative in {@link Anasint#expr_entera}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprEntNUM(Anasint.ExprEntNUMContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprEntFunc}
	 * labeled alternative in {@link Anasint#expr_entera}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprEntFunc(Anasint.ExprEntFuncContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprEntId}
	 * labeled alternative in {@link Anasint#expr_entera}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprEntId(Anasint.ExprEntIdContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SeqElemsEnt}
	 * labeled alternative in {@link Anasint#seq_elems}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeqElemsEnt(Anasint.SeqElemsEntContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SeqElemsBool}
	 * labeled alternative in {@link Anasint#seq_elems}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeqElemsBool(Anasint.SeqElemsBoolContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SeqElemsId}
	 * labeled alternative in {@link Anasint#seq_elems}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeqElemsId(Anasint.SeqElemsIdContext ctx);
}