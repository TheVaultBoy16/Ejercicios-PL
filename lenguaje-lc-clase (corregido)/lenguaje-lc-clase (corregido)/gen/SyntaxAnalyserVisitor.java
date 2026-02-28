// Generated from C:/Docencia/PL/PL2020-21/Laboratorio/Tema4/lenguaje-lc/src\SyntaxAnalyser.g4 by ANTLR 4.8
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link SyntaxAnalyser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface SyntaxAnalyserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link SyntaxAnalyser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(SyntaxAnalyser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link SyntaxAnalyser#variables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariables(SyntaxAnalyser.VariablesContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Vars}
	 * labeled alternative in {@link SyntaxAnalyser#idents}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVars(SyntaxAnalyser.VarsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Var}
	 * labeled alternative in {@link SyntaxAnalyser#idents}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVar(SyntaxAnalyser.VarContext ctx);
	/**
	 * Visit a parse tree produced by {@link SyntaxAnalyser#statements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatements(SyntaxAnalyser.StatementsContext ctx);
	/**
	 * Visit a parse tree produced by {@link SyntaxAnalyser#list_stmts}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_stmts(SyntaxAnalyser.List_stmtsContext ctx);
	/**
	 * Visit a parse tree produced by {@link SyntaxAnalyser#stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStmt(SyntaxAnalyser.StmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link SyntaxAnalyser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(SyntaxAnalyser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link SyntaxAnalyser#conditional}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConditional(SyntaxAnalyser.ConditionalContext ctx);
	/**
	 * Visit a parse tree produced by {@link SyntaxAnalyser#alternative}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAlternative(SyntaxAnalyser.AlternativeContext ctx);
	/**
	 * Visit a parse tree produced by {@link SyntaxAnalyser#read}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRead(SyntaxAnalyser.ReadContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Greater}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGreater(SyntaxAnalyser.GreaterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Lesser}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLesser(SyntaxAnalyser.LesserContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Equal}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqual(SyntaxAnalyser.EqualContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NotEqual}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotEqual(SyntaxAnalyser.NotEqualContext ctx);
	/**
	 * Visit a parse tree produced by the {@code GreaterOrEqual}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGreaterOrEqual(SyntaxAnalyser.GreaterOrEqualContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LesserOrEqual}
	 * labeled alternative in {@link SyntaxAnalyser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLesserOrEqual(SyntaxAnalyser.LesserOrEqualContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Ident}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdent(SyntaxAnalyser.IdentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Number}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumber(SyntaxAnalyser.NumberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParExpr}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParExpr(SyntaxAnalyser.ParExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Times}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTimes(SyntaxAnalyser.TimesContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Plus}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlus(SyntaxAnalyser.PlusContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Minus}
	 * labeled alternative in {@link SyntaxAnalyser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMinus(SyntaxAnalyser.MinusContext ctx);
}