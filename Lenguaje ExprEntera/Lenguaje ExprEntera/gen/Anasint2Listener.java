// Generated from C:/Users/profesor/IdeaProjects/Lenguaje ExprEntera/src/Anasint2.g4 by ANTLR 4.13.1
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
	 * Enter a parse tree produced by {@link Anasint2#inicializacion_variables}.
	 * @param ctx the parse tree
	 */
	void enterInicializacion_variables(Anasint2.Inicializacion_variablesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#inicializacion_variables}.
	 * @param ctx the parse tree
	 */
	void exitInicializacion_variables(Anasint2.Inicializacion_variablesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#inicializacion_variable}.
	 * @param ctx the parse tree
	 */
	void enterInicializacion_variable(Anasint2.Inicializacion_variableContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#inicializacion_variable}.
	 * @param ctx the parse tree
	 */
	void exitInicializacion_variable(Anasint2.Inicializacion_variableContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#expresiones}.
	 * @param ctx the parse tree
	 */
	void enterExpresiones(Anasint2.ExpresionesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#expresiones}.
	 * @param ctx the parse tree
	 */
	void exitExpresiones(Anasint2.ExpresionesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#expresion}.
	 * @param ctx the parse tree
	 */
	void enterExpresion(Anasint2.ExpresionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#expresion}.
	 * @param ctx the parse tree
	 */
	void exitExpresion(Anasint2.ExpresionContext ctx);
}