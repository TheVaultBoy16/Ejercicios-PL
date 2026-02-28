// Generated from C:/Docencia/PL/PL2020-21/Teoria/lenguaje-lf/src\Anasint2.g4 by ANTLR 4.8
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
	 * Visit a parse tree produced by the {@code Prog}
	 * labeled alternative in {@link Anasint2#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProg(Anasint2.ProgContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Vars}
	 * labeled alternative in {@link Anasint2#variables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVars(Anasint2.VarsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Ids}
	 * labeled alternative in {@link Anasint2#idents}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIds(Anasint2.IdsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Id}
	 * labeled alternative in {@link Anasint2#idents}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitId(Anasint2.IdContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Stmts}
	 * labeled alternative in {@link Anasint2#statements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStmts(Anasint2.StmtsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Def}
	 * labeled alternative in {@link Anasint2#definition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDef(Anasint2.DefContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Ev}
	 * labeled alternative in {@link Anasint2#evaluation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEv(Anasint2.EvContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdExpr(Anasint2.IdExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumExpr(Anasint2.NumExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParExpr(Anasint2.ParExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MenosExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMenosExpr(Anasint2.MenosExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code UnarioMenosExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnarioMenosExpr(Anasint2.UnarioMenosExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PorExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPorExpr(Anasint2.PorExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MasExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMasExpr(Anasint2.MasExprContext ctx);
}