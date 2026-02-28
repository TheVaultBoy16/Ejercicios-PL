// Generated from D:/0_PL/Laboratorio/Tema4/lenguaje-cond1/src\Anasint.g4 by ANTLR 4.10.1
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
	 * Enter a parse tree produced by {@link Anasint#lista_vars}.
	 * @param ctx the parse tree
	 */
	void enterLista_vars(Anasint.Lista_varsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#lista_vars}.
	 * @param ctx the parse tree
	 */
	void exitLista_vars(Anasint.Lista_varsContext ctx);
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
	 * Enter a parse tree produced by {@link Anasint#alternativa}.
	 * @param ctx the parse tree
	 */
	void enterAlternativa(Anasint.AlternativaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#alternativa}.
	 * @param ctx the parse tree
	 */
	void exitAlternativa(Anasint.AlternativaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#ruptura}.
	 * @param ctx the parse tree
	 */
	void enterRuptura(Anasint.RupturaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#ruptura}.
	 * @param ctx the parse tree
	 */
	void exitRuptura(Anasint.RupturaContext ctx);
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
	 * Enter a parse tree produced by the {@code Igual}
	 * labeled alternative in {@link Anasint#condicion}.
	 * @param ctx the parse tree
	 */
	void enterIgual(Anasint.IgualContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Igual}
	 * labeled alternative in {@link Anasint#condicion}.
	 * @param ctx the parse tree
	 */
	void exitIgual(Anasint.IgualContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Distinto}
	 * labeled alternative in {@link Anasint#condicion}.
	 * @param ctx the parse tree
	 */
	void enterDistinto(Anasint.DistintoContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Distinto}
	 * labeled alternative in {@link Anasint#condicion}.
	 * @param ctx the parse tree
	 */
	void exitDistinto(Anasint.DistintoContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MayorIgual}
	 * labeled alternative in {@link Anasint#condicion}.
	 * @param ctx the parse tree
	 */
	void enterMayorIgual(Anasint.MayorIgualContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MayorIgual}
	 * labeled alternative in {@link Anasint#condicion}.
	 * @param ctx the parse tree
	 */
	void exitMayorIgual(Anasint.MayorIgualContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MenorIgual}
	 * labeled alternative in {@link Anasint#condicion}.
	 * @param ctx the parse tree
	 */
	void enterMenorIgual(Anasint.MenorIgualContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MenorIgual}
	 * labeled alternative in {@link Anasint#condicion}.
	 * @param ctx the parse tree
	 */
	void exitMenorIgual(Anasint.MenorIgualContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Por}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterPor(Anasint.PorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Por}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitPor(Anasint.PorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParExp}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterParExp(Anasint.ParExpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParExp}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitParExp(Anasint.ParExpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Var}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterVar(Anasint.VarContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Var}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitVar(Anasint.VarContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Menos}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterMenos(Anasint.MenosContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Menos}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitMenos(Anasint.MenosContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Num}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterNum(Anasint.NumContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Num}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitNum(Anasint.NumContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Mas}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterMas(Anasint.MasContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Mas}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitMas(Anasint.MasContext ctx);
}