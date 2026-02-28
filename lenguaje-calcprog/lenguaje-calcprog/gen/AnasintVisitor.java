// Generated from C:/Docencia/PL/PL2020-21/Laboratorio/Tema4/lenguaje-calcprog/src\Anasint.g4 by ANTLR 4.8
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
	 * Visit a parse tree produced by the {@code OrdenExpr}
	 * labeled alternative in {@link Anasint#orden}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrdenExpr(Anasint.OrdenExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OrdenAsig}
	 * labeled alternative in {@link Anasint#orden}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrdenAsig(Anasint.OrdenAsigContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OrdenFunc}
	 * labeled alternative in {@link Anasint#orden}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrdenFunc(Anasint.OrdenFuncContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#asignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignacion(Anasint.AsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#funcion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncion(Anasint.FuncionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentExpr(Anasint.IdentExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumExpr(Anasint.NumExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParExpr(Anasint.ParExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MenosExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMenosExpr(Anasint.MenosExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code UnarioMenosExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnarioMenosExpr(Anasint.UnarioMenosExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PorExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPorExpr(Anasint.PorExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LlamadaExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLlamadaExpr(Anasint.LlamadaExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MasExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMasExpr(Anasint.MasExprContext ctx);
}