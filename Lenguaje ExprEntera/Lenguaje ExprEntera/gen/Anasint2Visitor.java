// Generated from C:/Users/profesor/IdeaProjects/Lenguaje ExprEntera/src/Anasint2.g4 by ANTLR 4.13.1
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
	 * Visit a parse tree produced by {@link Anasint2#inicializacion_variables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicializacion_variables(Anasint2.Inicializacion_variablesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#inicializacion_variable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicializacion_variable(Anasint2.Inicializacion_variableContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#expresiones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresiones(Anasint2.ExpresionesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresion(Anasint2.ExpresionContext ctx);
}