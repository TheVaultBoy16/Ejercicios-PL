// Generated from C:/Users/manue/OneDrive - UNIVERSIDAD DE SEVILLA/0_PL/Laboratorio/Tema3/lenguaje-lexchange/src\Anasint.g4 by ANTLR 4.10.1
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
	 * Visit a parse tree produced by {@link Anasint#entrada}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEntrada(Anasint.EntradaContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#esquema_fuente}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEsquema_fuente(Anasint.Esquema_fuenteContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#signatura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSignatura(Anasint.SignaturaContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#atributos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtributos(Anasint.AtributosContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#datos_fuente}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDatos_fuente(Anasint.Datos_fuenteContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#esquema_destino}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEsquema_destino(Anasint.Esquema_destinoContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#restricciones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRestricciones(Anasint.RestriccionesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#restriccion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRestriccion(Anasint.RestriccionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariables(Anasint.VariablesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#vars}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVars(Anasint.VarsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#implicacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImplicacion(Anasint.ImplicacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#tupla}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTupla(Anasint.TuplaContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#terminos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTerminos(Anasint.TerminosContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#termino}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTermino(Anasint.TerminoContext ctx);
}