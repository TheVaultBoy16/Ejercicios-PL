// Generated from C:/Users/manue/OneDrive - UNIVERSIDAD DE SEVILLA/0_PL/Laboratorio/Tema3/lenguaje-lexchange/src\Anasint.g4 by ANTLR 4.10.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint}.
 */
public interface AnasintListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint#entrada}.
	 * @param ctx the parse tree
	 */
	void enterEntrada(Anasint.EntradaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#entrada}.
	 * @param ctx the parse tree
	 */
	void exitEntrada(Anasint.EntradaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#esquema_fuente}.
	 * @param ctx the parse tree
	 */
	void enterEsquema_fuente(Anasint.Esquema_fuenteContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#esquema_fuente}.
	 * @param ctx the parse tree
	 */
	void exitEsquema_fuente(Anasint.Esquema_fuenteContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#signatura}.
	 * @param ctx the parse tree
	 */
	void enterSignatura(Anasint.SignaturaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#signatura}.
	 * @param ctx the parse tree
	 */
	void exitSignatura(Anasint.SignaturaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#atributos}.
	 * @param ctx the parse tree
	 */
	void enterAtributos(Anasint.AtributosContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#atributos}.
	 * @param ctx the parse tree
	 */
	void exitAtributos(Anasint.AtributosContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#datos_fuente}.
	 * @param ctx the parse tree
	 */
	void enterDatos_fuente(Anasint.Datos_fuenteContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#datos_fuente}.
	 * @param ctx the parse tree
	 */
	void exitDatos_fuente(Anasint.Datos_fuenteContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#esquema_destino}.
	 * @param ctx the parse tree
	 */
	void enterEsquema_destino(Anasint.Esquema_destinoContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#esquema_destino}.
	 * @param ctx the parse tree
	 */
	void exitEsquema_destino(Anasint.Esquema_destinoContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#restricciones}.
	 * @param ctx the parse tree
	 */
	void enterRestricciones(Anasint.RestriccionesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#restricciones}.
	 * @param ctx the parse tree
	 */
	void exitRestricciones(Anasint.RestriccionesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#restriccion}.
	 * @param ctx the parse tree
	 */
	void enterRestriccion(Anasint.RestriccionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#restriccion}.
	 * @param ctx the parse tree
	 */
	void exitRestriccion(Anasint.RestriccionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 */
	void enterVariables(Anasint.VariablesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 */
	void exitVariables(Anasint.VariablesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#vars}.
	 * @param ctx the parse tree
	 */
	void enterVars(Anasint.VarsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#vars}.
	 * @param ctx the parse tree
	 */
	void exitVars(Anasint.VarsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#implicacion}.
	 * @param ctx the parse tree
	 */
	void enterImplicacion(Anasint.ImplicacionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#implicacion}.
	 * @param ctx the parse tree
	 */
	void exitImplicacion(Anasint.ImplicacionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#tupla}.
	 * @param ctx the parse tree
	 */
	void enterTupla(Anasint.TuplaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#tupla}.
	 * @param ctx the parse tree
	 */
	void exitTupla(Anasint.TuplaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#terminos}.
	 * @param ctx the parse tree
	 */
	void enterTerminos(Anasint.TerminosContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#terminos}.
	 * @param ctx the parse tree
	 */
	void exitTerminos(Anasint.TerminosContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#termino}.
	 * @param ctx the parse tree
	 */
	void enterTermino(Anasint.TerminoContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#termino}.
	 * @param ctx the parse tree
	 */
	void exitTermino(Anasint.TerminoContext ctx);
}