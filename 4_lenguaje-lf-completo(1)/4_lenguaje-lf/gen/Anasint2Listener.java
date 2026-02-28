// Generated from C:/Docencia/PL/PL2020-21/Teoria/lenguaje-lf/src\Anasint2.g4 by ANTLR 4.8
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint2}.
 */
public interface Anasint2Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by the {@code Prog}
	 * labeled alternative in {@link Anasint2#program}.
	 * @param ctx the parse tree
	 */
	void enterProg(Anasint2.ProgContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Prog}
	 * labeled alternative in {@link Anasint2#program}.
	 * @param ctx the parse tree
	 */
	void exitProg(Anasint2.ProgContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Vars}
	 * labeled alternative in {@link Anasint2#variables}.
	 * @param ctx the parse tree
	 */
	void enterVars(Anasint2.VarsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Vars}
	 * labeled alternative in {@link Anasint2#variables}.
	 * @param ctx the parse tree
	 */
	void exitVars(Anasint2.VarsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Ids}
	 * labeled alternative in {@link Anasint2#idents}.
	 * @param ctx the parse tree
	 */
	void enterIds(Anasint2.IdsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Ids}
	 * labeled alternative in {@link Anasint2#idents}.
	 * @param ctx the parse tree
	 */
	void exitIds(Anasint2.IdsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Id}
	 * labeled alternative in {@link Anasint2#idents}.
	 * @param ctx the parse tree
	 */
	void enterId(Anasint2.IdContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Id}
	 * labeled alternative in {@link Anasint2#idents}.
	 * @param ctx the parse tree
	 */
	void exitId(Anasint2.IdContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Stmts}
	 * labeled alternative in {@link Anasint2#statements}.
	 * @param ctx the parse tree
	 */
	void enterStmts(Anasint2.StmtsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Stmts}
	 * labeled alternative in {@link Anasint2#statements}.
	 * @param ctx the parse tree
	 */
	void exitStmts(Anasint2.StmtsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Def}
	 * labeled alternative in {@link Anasint2#definition}.
	 * @param ctx the parse tree
	 */
	void enterDef(Anasint2.DefContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Def}
	 * labeled alternative in {@link Anasint2#definition}.
	 * @param ctx the parse tree
	 */
	void exitDef(Anasint2.DefContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Ev}
	 * labeled alternative in {@link Anasint2#evaluation}.
	 * @param ctx the parse tree
	 */
	void enterEv(Anasint2.EvContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Ev}
	 * labeled alternative in {@link Anasint2#evaluation}.
	 * @param ctx the parse tree
	 */
	void exitEv(Anasint2.EvContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void enterIdExpr(Anasint2.IdExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void exitIdExpr(Anasint2.IdExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void enterNumExpr(Anasint2.NumExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void exitNumExpr(Anasint2.NumExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void enterParExpr(Anasint2.ParExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void exitParExpr(Anasint2.ParExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MenosExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void enterMenosExpr(Anasint2.MenosExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MenosExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void exitMenosExpr(Anasint2.MenosExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code UnarioMenosExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void enterUnarioMenosExpr(Anasint2.UnarioMenosExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code UnarioMenosExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void exitUnarioMenosExpr(Anasint2.UnarioMenosExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PorExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void enterPorExpr(Anasint2.PorExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PorExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void exitPorExpr(Anasint2.PorExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MasExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void enterMasExpr(Anasint2.MasExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MasExpr}
	 * labeled alternative in {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void exitMasExpr(Anasint2.MasExprContext ctx);
}