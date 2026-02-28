// Generated from C:/Users/manue/OneDrive - UNIVERSIDAD DE SEVILLA/0_PL/Examenes/SegundoAlternativa/src\Anasint.g4 by ANTLR 4.10.1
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
	 * Enter a parse tree produced by {@link Anasint#tipo}.
	 * @param ctx the parse tree
	 */
	void enterTipo(Anasint.TipoContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#tipo}.
	 * @param ctx the parse tree
	 */
	void exitTipo(Anasint.TipoContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#decl_vars}.
	 * @param ctx the parse tree
	 */
	void enterDecl_vars(Anasint.Decl_varsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#decl_vars}.
	 * @param ctx the parse tree
	 */
	void exitDecl_vars(Anasint.Decl_varsContext ctx);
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
	 * Enter a parse tree produced by {@link Anasint#instrucciones}.
	 * @param ctx the parse tree
	 */
	void enterInstrucciones(Anasint.InstruccionesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#instrucciones}.
	 * @param ctx the parse tree
	 */
	void exitInstrucciones(Anasint.InstruccionesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#lista_instrs}.
	 * @param ctx the parse tree
	 */
	void enterLista_instrs(Anasint.Lista_instrsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#lista_instrs}.
	 * @param ctx the parse tree
	 */
	void exitLista_instrs(Anasint.Lista_instrsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#instruccion}.
	 * @param ctx the parse tree
	 */
	void enterInstruccion(Anasint.InstruccionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#instruccion}.
	 * @param ctx the parse tree
	 */
	void exitInstruccion(Anasint.InstruccionContext ctx);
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
	 * Enter a parse tree produced by {@link Anasint#indice}.
	 * @param ctx the parse tree
	 */
	void enterIndice(Anasint.IndiceContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#indice}.
	 * @param ctx the parse tree
	 */
	void exitIndice(Anasint.IndiceContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#condicional}.
	 * @param ctx the parse tree
	 */
	void enterCondicional(Anasint.CondicionalContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#condicional}.
	 * @param ctx the parse tree
	 */
	void exitCondicional(Anasint.CondicionalContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#impresion}.
	 * @param ctx the parse tree
	 */
	void enterImpresion(Anasint.ImpresionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#impresion}.
	 * @param ctx the parse tree
	 */
	void exitImpresion(Anasint.ImpresionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Mayor}
	 * labeled alternative in {@link Anasint#condicion}.
	 * @param ctx the parse tree
	 */
	void enterMayor(Anasint.MayorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Mayor}
	 * labeled alternative in {@link Anasint#condicion}.
	 * @param ctx the parse tree
	 */
	void exitMayor(Anasint.MayorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Menor}
	 * labeled alternative in {@link Anasint#condicion}.
	 * @param ctx the parse tree
	 */
	void enterMenor(Anasint.MenorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Menor}
	 * labeled alternative in {@link Anasint#condicion}.
	 * @param ctx the parse tree
	 */
	void exitMenor(Anasint.MenorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void enterExpresion(Anasint.ExpresionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#expresion}.
	 * @param ctx the parse tree
	 */
	void exitExpresion(Anasint.ExpresionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ElemLista}
	 * labeled alternative in {@link Anasint#expresion_entera}.
	 * @param ctx the parse tree
	 */
	void enterElemLista(Anasint.ElemListaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ElemLista}
	 * labeled alternative in {@link Anasint#expresion_entera}.
	 * @param ctx the parse tree
	 */
	void exitElemLista(Anasint.ElemListaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Var}
	 * labeled alternative in {@link Anasint#expresion_entera}.
	 * @param ctx the parse tree
	 */
	void enterVar(Anasint.VarContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Var}
	 * labeled alternative in {@link Anasint#expresion_entera}.
	 * @param ctx the parse tree
	 */
	void exitVar(Anasint.VarContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Menos}
	 * labeled alternative in {@link Anasint#expresion_entera}.
	 * @param ctx the parse tree
	 */
	void enterMenos(Anasint.MenosContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Menos}
	 * labeled alternative in {@link Anasint#expresion_entera}.
	 * @param ctx the parse tree
	 */
	void exitMenos(Anasint.MenosContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Num}
	 * labeled alternative in {@link Anasint#expresion_entera}.
	 * @param ctx the parse tree
	 */
	void enterNum(Anasint.NumContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Num}
	 * labeled alternative in {@link Anasint#expresion_entera}.
	 * @param ctx the parse tree
	 */
	void exitNum(Anasint.NumContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Mas}
	 * labeled alternative in {@link Anasint#expresion_entera}.
	 * @param ctx the parse tree
	 */
	void enterMas(Anasint.MasContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Mas}
	 * labeled alternative in {@link Anasint#expresion_entera}.
	 * @param ctx the parse tree
	 */
	void exitMas(Anasint.MasContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#expresion_lista}.
	 * @param ctx the parse tree
	 */
	void enterExpresion_lista(Anasint.Expresion_listaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#expresion_lista}.
	 * @param ctx the parse tree
	 */
	void exitExpresion_lista(Anasint.Expresion_listaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#expresiones}.
	 * @param ctx the parse tree
	 */
	void enterExpresiones(Anasint.ExpresionesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#expresiones}.
	 * @param ctx the parse tree
	 */
	void exitExpresiones(Anasint.ExpresionesContext ctx);
}