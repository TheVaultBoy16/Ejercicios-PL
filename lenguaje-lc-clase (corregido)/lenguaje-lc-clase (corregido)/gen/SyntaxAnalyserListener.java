// Generated from C:/Docencia/PL/PL2020-21/Laboratorio/Tema4/lenguaje-lc/src\SyntaxAnalyser.g4 by ANTLR 4.8
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link SyntaxAnalyser}.
 */
public interface SyntaxAnalyserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link SyntaxAnalyser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(SyntaxAnalyser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link SyntaxAnalyser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(SyntaxAnalyser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link SyntaxAnalyser#variables}.
	 * @param ctx the parse tree
	 */
	void enterVariables(SyntaxAnalyser.VariablesContext ctx);
	/**
	 * Exit a parse tree produced by {@link SyntaxAnalyser#variables}.
	 * @param ctx the parse tree
	 */
	void exitVariables(SyntaxAnalyser.VariablesContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Vars}
	 * labeled alternative in {@link SyntaxAnalyser#idents}.
	 * @param ctx the parse tree
	 */
	void enterVars(SyntaxAnalyser.VarsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Vars}
	 * labeled alternative in {@link SyntaxAnalyser#idents}.
	 * @param ctx the parse tree
	 */
	void exitVars(SyntaxAnalyser.VarsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Var}
	 * labeled alternative in {@link SyntaxAnalyser#idents}.
	 * @param ctx the parse tree
	 */
	void enterVar(SyntaxAnalyser.VarContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Var}
	 * labeled alternative in {@link SyntaxAnalyser#idents}.
	 * @param ctx the parse tree
	 */
	void exitVar(SyntaxAnalyser.VarContext ctx);
	/**
	 * Enter a parse tree produced by {@link SyntaxAnalyser#statements}.
	 * @param ctx the parse tree
	 */
	void enterStatements(SyntaxAnalyser.StatementsContext ctx);
	/**
	 * Exit a parse tree produced by {@link SyntaxAnalyser#statements}.
	 * @param ctx the parse tree
	 */
	void exitStatements(SyntaxAnalyser.StatementsContext ctx);
	/**
	 * Enter a parse tree produced by {@link SyntaxAnalyser#list_stmts}.
	 * @param ctx the parse tree
	 */
	void enterList_stmts(SyntaxAnalyser.List_stmtsContext ctx);
	/**
	 * Exit a parse tree produced by {@link SyntaxAnalyser#list_stmts}.
	 * @param ctx the parse tree
	 */
	void exitList_stmts(SyntaxAnalyser.List_stmtsContext ctx);
	/**
	 * Enter a parse tree produced by {@link SyntaxAnalyser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterStmt(SyntaxAnalyser.StmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link SyntaxAnalyser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitStmt(SyntaxAnalyser.StmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link SyntaxAnalyser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(SyntaxAnalyser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link SyntaxAnalyser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(SyntaxAnalyser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link SyntaxAnalyser#conditional}.
	 * @param ctx the parse tree
	 */
	void enterConditional(SyntaxAnalyser.ConditionalContext ctx);
	/**
	 * Exit a parse tree produced by {@link SyntaxAnalyser#conditional}.
	 * @param ctx the parse tree
	 */
	void exitConditional(SyntaxAnalyser.ConditionalContext ctx);
	/**
	 * Enter a parse tree produced by {@link SyntaxAnalyser#alternative}.
	 * @param ctx the parse tree
	 */
	void enterAlternative(SyntaxAnalyser.AlternativeContext ctx);
	/**
	 * Exit a parse tree produced by {@link SyntaxAnalyser#alternative}.
	 * @param ctx the parse tree
	 */
	void exitAlternative(SyntaxAnalyser.AlternativeContext ctx);
	/**
	 * Enter a parse tree produced by {@link SyntaxAnalyser#read}.
	 * @param ctx the parse tree
	 */
	void enterRead(SyntaxAnalyser.ReadContext ctx);
	/**
	 * Exit a parse tree produced by {@link SyntaxAnalyser#read}.
	 * @param ctx the parse tree
	 */
	void exitRead(SyntaxAnalyser.ReadContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Greater}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 */
	void enterGreater(SyntaxAnalyser.GreaterContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Greater}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 */
	void exitGreater(SyntaxAnalyser.GreaterContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Lesser}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 */
	void enterLesser(SyntaxAnalyser.LesserContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Lesser}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 */
	void exitLesser(SyntaxAnalyser.LesserContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Equal}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 */
	void enterEqual(SyntaxAnalyser.EqualContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Equal}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 */
	void exitEqual(SyntaxAnalyser.EqualContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NotEqual}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 */
	void enterNotEqual(SyntaxAnalyser.NotEqualContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NotEqual}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 */
	void exitNotEqual(SyntaxAnalyser.NotEqualContext ctx);
	/**
	 * Enter a parse tree produced by the {@code GreaterOrEqual}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 */
	void enterGreaterOrEqual(SyntaxAnalyser.GreaterOrEqualContext ctx);
	/**
	 * Exit a parse tree produced by the {@code GreaterOrEqual}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 */
	void exitGreaterOrEqual(SyntaxAnalyser.GreaterOrEqualContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LesserOrEqual}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 */
	void enterLesserOrEqual(SyntaxAnalyser.LesserOrEqualContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LesserOrEqual}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 */
	void exitLesserOrEqual(SyntaxAnalyser.LesserOrEqualContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Ident}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 */
	void enterIdent(SyntaxAnalyser.IdentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Ident}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 */
	void exitIdent(SyntaxAnalyser.IdentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Number}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 */
	void enterNumber(SyntaxAnalyser.NumberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Number}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 */
	void exitNumber(SyntaxAnalyser.NumberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParExpr}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 */
	void enterParExpr(SyntaxAnalyser.ParExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParExpr}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 */
	void exitParExpr(SyntaxAnalyser.ParExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Times}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 */
	void enterTimes(SyntaxAnalyser.TimesContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Times}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 */
	void exitTimes(SyntaxAnalyser.TimesContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Plus}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPlus(SyntaxAnalyser.PlusContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Plus}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPlus(SyntaxAnalyser.PlusContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Minus}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 */
	void enterMinus(SyntaxAnalyser.MinusContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Minus}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 */
	void exitMinus(SyntaxAnalyser.MinusContext ctx);
}