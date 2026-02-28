// Generated from C:/Docencia/PL/PL2020-21/Laboratorio/Tema4/lenguaje-calcprog/src\Anasint.g4 by ANTLR 4.8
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
	 * Enter a parse tree produced by the {@code OrdenExpr}
	 * labeled alternative in {@link Anasint#orden}.
	 * @param ctx the parse tree
	 */
	void enterOrdenExpr(Anasint.OrdenExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OrdenExpr}
	 * labeled alternative in {@link Anasint#orden}.
	 * @param ctx the parse tree
	 */
	void exitOrdenExpr(Anasint.OrdenExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OrdenAsig}
	 * labeled alternative in {@link Anasint#orden}.
	 * @param ctx the parse tree
	 */
	void enterOrdenAsig(Anasint.OrdenAsigContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OrdenAsig}
	 * labeled alternative in {@link Anasint#orden}.
	 * @param ctx the parse tree
	 */
	void exitOrdenAsig(Anasint.OrdenAsigContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OrdenFunc}
	 * labeled alternative in {@link Anasint#orden}.
	 * @param ctx the parse tree
	 */
	void enterOrdenFunc(Anasint.OrdenFuncContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OrdenFunc}
	 * labeled alternative in {@link Anasint#orden}.
	 * @param ctx the parse tree
	 */
	void exitOrdenFunc(Anasint.OrdenFuncContext ctx);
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
	 * Enter a parse tree produced by {@link Anasint#funcion}.
	 * @param ctx the parse tree
	 */
	void enterFuncion(Anasint.FuncionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#funcion}.
	 * @param ctx the parse tree
	 */
	void exitFuncion(Anasint.FuncionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdentExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void enterIdentExpr(Anasint.IdentExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdentExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void exitIdentExpr(Anasint.IdentExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void enterNumExpr(Anasint.NumExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void exitNumExpr(Anasint.NumExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void enterParExpr(Anasint.ParExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void exitParExpr(Anasint.ParExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MenosExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void enterMenosExpr(Anasint.MenosExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MenosExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void exitMenosExpr(Anasint.MenosExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code UnarioMenosExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void enterUnarioMenosExpr(Anasint.UnarioMenosExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code UnarioMenosExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void exitUnarioMenosExpr(Anasint.UnarioMenosExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PorExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void enterPorExpr(Anasint.PorExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PorExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void exitPorExpr(Anasint.PorExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LlamadaExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void enterLlamadaExpr(Anasint.LlamadaExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LlamadaExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void exitLlamadaExpr(Anasint.LlamadaExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MasExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void enterMasExpr(Anasint.MasExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MasExpr}
	 * labeled alternative in {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void exitMasExpr(Anasint.MasExprContext ctx);
}