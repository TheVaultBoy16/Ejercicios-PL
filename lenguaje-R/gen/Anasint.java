// Generated from C:/Docencia/PL/PL2021-22/Teoria/lenguaje-R/src\Anasint.g4 by ANTLR 4.8
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class Anasint extends Parser {
	static { RuntimeMetaData.checkVersion("4.8", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		BLANCO=1, TABULADOR=2, FIN_LINEA=3, VARIABLES=4, ASIGNACIONES=5, HLIST=6, 
		ILIST=7, BLIST=8, TRUE=9, FALSE=10, INT=11, BOOL=12, TIMES=13, MINUS=14, 
		ADD=15, AND=16, OR=17, NOT=18, APPEND=19, NUM=20, IDENT=21, PARENTESISABIERTO=22, 
		PARENTESISCERRADO=23, CORCHETEABIERTO=24, CORCHETECERRADO=25, PyC=26, 
		COMA=27, ASIG=28, COMENTARIO_BLOQUE=29, COMENTARIO_LINEA=30;
	public static final int
		RULE_programa = 0, RULE_variables = 1, RULE_decl_vars = 2, RULE_tipo = 3, 
		RULE_vars = 4, RULE_asignaciones = 5, RULE_asignacion = 6, RULE_expr = 7, 
		RULE_expr_lista = 8, RULE_lista_por_extension = 9, RULE_lista_append = 10, 
		RULE_variable = 11, RULE_funcion_booleana_binaria = 12, RULE_expr_booleana = 13, 
		RULE_funcion_entera = 14, RULE_expr_entera = 15, RULE_seq_elems = 16;
	private static String[] makeRuleNames() {
		return new String[] {
			"programa", "variables", "decl_vars", "tipo", "vars", "asignaciones", 
			"asignacion", "expr", "expr_lista", "lista_por_extension", "lista_append", 
			"variable", "funcion_booleana_binaria", "expr_booleana", "funcion_entera", 
			"expr_entera", "seq_elems"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "' '", "'\t'", null, "'VARIABLES'", "'ASIGNACIONES'", "'HList'", 
			"'IList'", "'BList'", "'true'", "'false'", "'Integer'", "'Boolean'", 
			"'times'", "'minus'", "'add'", "'and'", "'or'", "'not'", "'append'", 
			null, null, "'('", "')'", "'['", "']'", "';'", "','", "'='"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "BLANCO", "TABULADOR", "FIN_LINEA", "VARIABLES", "ASIGNACIONES", 
			"HLIST", "ILIST", "BLIST", "TRUE", "FALSE", "INT", "BOOL", "TIMES", "MINUS", 
			"ADD", "AND", "OR", "NOT", "APPEND", "NUM", "IDENT", "PARENTESISABIERTO", 
			"PARENTESISCERRADO", "CORCHETEABIERTO", "CORCHETECERRADO", "PyC", "COMA", 
			"ASIG", "COMENTARIO_BLOQUE", "COMENTARIO_LINEA"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Anasint.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public Anasint(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	public static class ProgramaContext extends ParserRuleContext {
		public VariablesContext variables() {
			return getRuleContext(VariablesContext.class,0);
		}
		public AsignacionesContext asignaciones() {
			return getRuleContext(AsignacionesContext.class,0);
		}
		public TerminalNode EOF() { return getToken(Anasint.EOF, 0); }
		public ProgramaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programa; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterPrograma(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitPrograma(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitPrograma(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramaContext programa() throws RecognitionException {
		ProgramaContext _localctx = new ProgramaContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_programa);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(34);
			variables();
			setState(35);
			asignaciones();
			setState(36);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class VariablesContext extends ParserRuleContext {
		public TerminalNode VARIABLES() { return getToken(Anasint.VARIABLES, 0); }
		public List<Decl_varsContext> decl_vars() {
			return getRuleContexts(Decl_varsContext.class);
		}
		public Decl_varsContext decl_vars(int i) {
			return getRuleContext(Decl_varsContext.class,i);
		}
		public VariablesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variables; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterVariables(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitVariables(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitVariables(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariablesContext variables() throws RecognitionException {
		VariablesContext _localctx = new VariablesContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_variables);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(38);
			match(VARIABLES);
			setState(42);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << HLIST) | (1L << ILIST) | (1L << BLIST) | (1L << INT) | (1L << BOOL))) != 0)) {
				{
				{
				setState(39);
				decl_vars();
				}
				}
				setState(44);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Decl_varsContext extends ParserRuleContext {
		public TipoContext tipo() {
			return getRuleContext(TipoContext.class,0);
		}
		public VarsContext vars() {
			return getRuleContext(VarsContext.class,0);
		}
		public TerminalNode PyC() { return getToken(Anasint.PyC, 0); }
		public Decl_varsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_decl_vars; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterDecl_vars(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitDecl_vars(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitDecl_vars(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Decl_varsContext decl_vars() throws RecognitionException {
		Decl_varsContext _localctx = new Decl_varsContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_decl_vars);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(45);
			tipo();
			setState(46);
			vars();
			setState(47);
			match(PyC);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class TipoContext extends ParserRuleContext {
		public TerminalNode HLIST() { return getToken(Anasint.HLIST, 0); }
		public TerminalNode ILIST() { return getToken(Anasint.ILIST, 0); }
		public TerminalNode BLIST() { return getToken(Anasint.BLIST, 0); }
		public TerminalNode INT() { return getToken(Anasint.INT, 0); }
		public TerminalNode BOOL() { return getToken(Anasint.BOOL, 0); }
		public TipoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterTipo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitTipo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitTipo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoContext tipo() throws RecognitionException {
		TipoContext _localctx = new TipoContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_tipo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(49);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << HLIST) | (1L << ILIST) | (1L << BLIST) | (1L << INT) | (1L << BOOL))) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class VarsContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint.IDENT, 0); }
		public TerminalNode COMA() { return getToken(Anasint.COMA, 0); }
		public VarsContext vars() {
			return getRuleContext(VarsContext.class,0);
		}
		public VarsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vars; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterVars(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitVars(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitVars(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VarsContext vars() throws RecognitionException {
		VarsContext _localctx = new VarsContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_vars);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(51);
			match(IDENT);
			setState(54);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMA) {
				{
				setState(52);
				match(COMA);
				setState(53);
				vars();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class AsignacionesContext extends ParserRuleContext {
		public TerminalNode ASIGNACIONES() { return getToken(Anasint.ASIGNACIONES, 0); }
		public List<AsignacionContext> asignacion() {
			return getRuleContexts(AsignacionContext.class);
		}
		public AsignacionContext asignacion(int i) {
			return getRuleContext(AsignacionContext.class,i);
		}
		public AsignacionesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asignaciones; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterAsignaciones(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitAsignaciones(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitAsignaciones(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AsignacionesContext asignaciones() throws RecognitionException {
		AsignacionesContext _localctx = new AsignacionesContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_asignaciones);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(56);
			match(ASIGNACIONES);
			setState(60);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENT) {
				{
				{
				setState(57);
				asignacion();
				}
				}
				setState(62);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class AsignacionContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint.IDENT, 0); }
		public TerminalNode ASIG() { return getToken(Anasint.ASIG, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode PyC() { return getToken(Anasint.PyC, 0); }
		public AsignacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asignacion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterAsignacion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitAsignacion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AsignacionContext asignacion() throws RecognitionException {
		AsignacionContext _localctx = new AsignacionContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_asignacion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(63);
			match(IDENT);
			setState(64);
			match(ASIG);
			setState(65);
			expr();
			setState(66);
			match(PyC);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ExprContext extends ParserRuleContext {
		public Expr_listaContext expr_lista() {
			return getRuleContext(Expr_listaContext.class,0);
		}
		public Expr_booleanaContext expr_booleana() {
			return getRuleContext(Expr_booleanaContext.class,0);
		}
		public Expr_enteraContext expr_entera() {
			return getRuleContext(Expr_enteraContext.class,0);
		}
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprContext expr() throws RecognitionException {
		ExprContext _localctx = new ExprContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_expr);
		try {
			setState(71);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(68);
				expr_lista();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(69);
				expr_booleana();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(70);
				expr_entera();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Expr_listaContext extends ParserRuleContext {
		public Lista_por_extensionContext lista_por_extension() {
			return getRuleContext(Lista_por_extensionContext.class,0);
		}
		public Lista_appendContext lista_append() {
			return getRuleContext(Lista_appendContext.class,0);
		}
		public VariableContext variable() {
			return getRuleContext(VariableContext.class,0);
		}
		public Expr_listaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr_lista; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterExpr_lista(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitExpr_lista(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitExpr_lista(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Expr_listaContext expr_lista() throws RecognitionException {
		Expr_listaContext _localctx = new Expr_listaContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_expr_lista);
		try {
			setState(76);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CORCHETEABIERTO:
				enterOuterAlt(_localctx, 1);
				{
				setState(73);
				lista_por_extension();
				}
				break;
			case APPEND:
				enterOuterAlt(_localctx, 2);
				{
				setState(74);
				lista_append();
				}
				break;
			case IDENT:
				enterOuterAlt(_localctx, 3);
				{
				setState(75);
				variable();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Lista_por_extensionContext extends ParserRuleContext {
		public Lista_por_extensionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lista_por_extension; }
	 
		public Lista_por_extensionContext() { }
		public void copyFrom(Lista_por_extensionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class ListaExtVaciaContext extends Lista_por_extensionContext {
		public TerminalNode CORCHETEABIERTO() { return getToken(Anasint.CORCHETEABIERTO, 0); }
		public TerminalNode CORCHETECERRADO() { return getToken(Anasint.CORCHETECERRADO, 0); }
		public ListaExtVaciaContext(Lista_por_extensionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterListaExtVacia(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitListaExtVacia(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitListaExtVacia(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class ListaExtNoVaciaContext extends Lista_por_extensionContext {
		public TerminalNode CORCHETEABIERTO() { return getToken(Anasint.CORCHETEABIERTO, 0); }
		public Seq_elemsContext seq_elems() {
			return getRuleContext(Seq_elemsContext.class,0);
		}
		public TerminalNode CORCHETECERRADO() { return getToken(Anasint.CORCHETECERRADO, 0); }
		public ListaExtNoVaciaContext(Lista_por_extensionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterListaExtNoVacia(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitListaExtNoVacia(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitListaExtNoVacia(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Lista_por_extensionContext lista_por_extension() throws RecognitionException {
		Lista_por_extensionContext _localctx = new Lista_por_extensionContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_lista_por_extension);
		try {
			setState(84);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				_localctx = new ListaExtVaciaContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(78);
				match(CORCHETEABIERTO);
				setState(79);
				match(CORCHETECERRADO);
				}
				break;
			case 2:
				_localctx = new ListaExtNoVaciaContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(80);
				match(CORCHETEABIERTO);
				setState(81);
				seq_elems();
				setState(82);
				match(CORCHETECERRADO);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Lista_appendContext extends ParserRuleContext {
		public TerminalNode APPEND() { return getToken(Anasint.APPEND, 0); }
		public TerminalNode PARENTESISABIERTO() { return getToken(Anasint.PARENTESISABIERTO, 0); }
		public List<Expr_listaContext> expr_lista() {
			return getRuleContexts(Expr_listaContext.class);
		}
		public Expr_listaContext expr_lista(int i) {
			return getRuleContext(Expr_listaContext.class,i);
		}
		public TerminalNode COMA() { return getToken(Anasint.COMA, 0); }
		public TerminalNode PARENTESISCERRADO() { return getToken(Anasint.PARENTESISCERRADO, 0); }
		public Lista_appendContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lista_append; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterLista_append(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitLista_append(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitLista_append(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Lista_appendContext lista_append() throws RecognitionException {
		Lista_appendContext _localctx = new Lista_appendContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_lista_append);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(86);
			match(APPEND);
			setState(87);
			match(PARENTESISABIERTO);
			setState(88);
			expr_lista();
			setState(89);
			match(COMA);
			setState(90);
			expr_lista();
			setState(91);
			match(PARENTESISCERRADO);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class VariableContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint.IDENT, 0); }
		public VariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableContext variable() throws RecognitionException {
		VariableContext _localctx = new VariableContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_variable);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(93);
			match(IDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Funcion_booleana_binariaContext extends ParserRuleContext {
		public TerminalNode AND() { return getToken(Anasint.AND, 0); }
		public TerminalNode OR() { return getToken(Anasint.OR, 0); }
		public Funcion_booleana_binariaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcion_booleana_binaria; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterFuncion_booleana_binaria(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitFuncion_booleana_binaria(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitFuncion_booleana_binaria(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Funcion_booleana_binariaContext funcion_booleana_binaria() throws RecognitionException {
		Funcion_booleana_binariaContext _localctx = new Funcion_booleana_binariaContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_funcion_booleana_binaria);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(95);
			_la = _input.LA(1);
			if ( !(_la==AND || _la==OR) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Expr_booleanaContext extends ParserRuleContext {
		public Expr_booleanaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr_booleana; }
	 
		public Expr_booleanaContext() { }
		public void copyFrom(Expr_booleanaContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class ExprBoolIdContext extends Expr_booleanaContext {
		public VariableContext variable() {
			return getRuleContext(VariableContext.class,0);
		}
		public ExprBoolIdContext(Expr_booleanaContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterExprBoolId(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitExprBoolId(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitExprBoolId(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class ExprBoolTRUEContext extends Expr_booleanaContext {
		public TerminalNode TRUE() { return getToken(Anasint.TRUE, 0); }
		public ExprBoolTRUEContext(Expr_booleanaContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterExprBoolTRUE(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitExprBoolTRUE(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitExprBoolTRUE(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class ExprBoolFALSEContext extends Expr_booleanaContext {
		public TerminalNode FALSE() { return getToken(Anasint.FALSE, 0); }
		public ExprBoolFALSEContext(Expr_booleanaContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterExprBoolFALSE(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitExprBoolFALSE(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitExprBoolFALSE(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class ExprBoolFuncContext extends Expr_booleanaContext {
		public Funcion_booleana_binariaContext funcion_booleana_binaria() {
			return getRuleContext(Funcion_booleana_binariaContext.class,0);
		}
		public TerminalNode PARENTESISABIERTO() { return getToken(Anasint.PARENTESISABIERTO, 0); }
		public List<Expr_booleanaContext> expr_booleana() {
			return getRuleContexts(Expr_booleanaContext.class);
		}
		public Expr_booleanaContext expr_booleana(int i) {
			return getRuleContext(Expr_booleanaContext.class,i);
		}
		public TerminalNode COMA() { return getToken(Anasint.COMA, 0); }
		public TerminalNode PARENTESISCERRADO() { return getToken(Anasint.PARENTESISCERRADO, 0); }
		public ExprBoolFuncContext(Expr_booleanaContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterExprBoolFunc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitExprBoolFunc(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitExprBoolFunc(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class ExprBoolNotContext extends Expr_booleanaContext {
		public TerminalNode NOT() { return getToken(Anasint.NOT, 0); }
		public TerminalNode PARENTESISABIERTO() { return getToken(Anasint.PARENTESISABIERTO, 0); }
		public Expr_booleanaContext expr_booleana() {
			return getRuleContext(Expr_booleanaContext.class,0);
		}
		public TerminalNode PARENTESISCERRADO() { return getToken(Anasint.PARENTESISCERRADO, 0); }
		public ExprBoolNotContext(Expr_booleanaContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterExprBoolNot(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitExprBoolNot(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitExprBoolNot(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Expr_booleanaContext expr_booleana() throws RecognitionException {
		Expr_booleanaContext _localctx = new Expr_booleanaContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_expr_booleana);
		try {
			setState(112);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case FALSE:
				_localctx = new ExprBoolFALSEContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(97);
				match(FALSE);
				}
				break;
			case TRUE:
				_localctx = new ExprBoolTRUEContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(98);
				match(TRUE);
				}
				break;
			case AND:
			case OR:
				_localctx = new ExprBoolFuncContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(99);
				funcion_booleana_binaria();
				setState(100);
				match(PARENTESISABIERTO);
				setState(101);
				expr_booleana();
				setState(102);
				match(COMA);
				setState(103);
				expr_booleana();
				setState(104);
				match(PARENTESISCERRADO);
				}
				break;
			case NOT:
				_localctx = new ExprBoolNotContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(106);
				match(NOT);
				setState(107);
				match(PARENTESISABIERTO);
				setState(108);
				expr_booleana();
				setState(109);
				match(PARENTESISCERRADO);
				}
				break;
			case IDENT:
				_localctx = new ExprBoolIdContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(111);
				variable();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Funcion_enteraContext extends ParserRuleContext {
		public TerminalNode ADD() { return getToken(Anasint.ADD, 0); }
		public TerminalNode MINUS() { return getToken(Anasint.MINUS, 0); }
		public TerminalNode TIMES() { return getToken(Anasint.TIMES, 0); }
		public Funcion_enteraContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcion_entera; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterFuncion_entera(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitFuncion_entera(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitFuncion_entera(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Funcion_enteraContext funcion_entera() throws RecognitionException {
		Funcion_enteraContext _localctx = new Funcion_enteraContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_funcion_entera);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(114);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << TIMES) | (1L << MINUS) | (1L << ADD))) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Expr_enteraContext extends ParserRuleContext {
		public Expr_enteraContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr_entera; }
	 
		public Expr_enteraContext() { }
		public void copyFrom(Expr_enteraContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class ExprEntIdContext extends Expr_enteraContext {
		public VariableContext variable() {
			return getRuleContext(VariableContext.class,0);
		}
		public ExprEntIdContext(Expr_enteraContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterExprEntId(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitExprEntId(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitExprEntId(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class ExprEntFuncContext extends Expr_enteraContext {
		public Funcion_enteraContext funcion_entera() {
			return getRuleContext(Funcion_enteraContext.class,0);
		}
		public TerminalNode PARENTESISABIERTO() { return getToken(Anasint.PARENTESISABIERTO, 0); }
		public List<Expr_enteraContext> expr_entera() {
			return getRuleContexts(Expr_enteraContext.class);
		}
		public Expr_enteraContext expr_entera(int i) {
			return getRuleContext(Expr_enteraContext.class,i);
		}
		public TerminalNode COMA() { return getToken(Anasint.COMA, 0); }
		public TerminalNode PARENTESISCERRADO() { return getToken(Anasint.PARENTESISCERRADO, 0); }
		public ExprEntFuncContext(Expr_enteraContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterExprEntFunc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitExprEntFunc(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitExprEntFunc(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class ExprEntNUMContext extends Expr_enteraContext {
		public TerminalNode NUM() { return getToken(Anasint.NUM, 0); }
		public ExprEntNUMContext(Expr_enteraContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterExprEntNUM(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitExprEntNUM(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitExprEntNUM(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Expr_enteraContext expr_entera() throws RecognitionException {
		Expr_enteraContext _localctx = new Expr_enteraContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_expr_entera);
		try {
			setState(125);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUM:
				_localctx = new ExprEntNUMContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(116);
				match(NUM);
				}
				break;
			case TIMES:
			case MINUS:
			case ADD:
				_localctx = new ExprEntFuncContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(117);
				funcion_entera();
				setState(118);
				match(PARENTESISABIERTO);
				setState(119);
				expr_entera();
				setState(120);
				match(COMA);
				setState(121);
				expr_entera();
				setState(122);
				match(PARENTESISCERRADO);
				}
				break;
			case IDENT:
				_localctx = new ExprEntIdContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(124);
				variable();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Seq_elemsContext extends ParserRuleContext {
		public Seq_elemsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seq_elems; }
	 
		public Seq_elemsContext() { }
		public void copyFrom(Seq_elemsContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class SeqElemsIdContext extends Seq_elemsContext {
		public VariableContext variable() {
			return getRuleContext(VariableContext.class,0);
		}
		public TerminalNode COMA() { return getToken(Anasint.COMA, 0); }
		public Seq_elemsContext seq_elems() {
			return getRuleContext(Seq_elemsContext.class,0);
		}
		public SeqElemsIdContext(Seq_elemsContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterSeqElemsId(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitSeqElemsId(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitSeqElemsId(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class SeqElemsEntContext extends Seq_elemsContext {
		public Expr_enteraContext expr_entera() {
			return getRuleContext(Expr_enteraContext.class,0);
		}
		public TerminalNode COMA() { return getToken(Anasint.COMA, 0); }
		public Seq_elemsContext seq_elems() {
			return getRuleContext(Seq_elemsContext.class,0);
		}
		public SeqElemsEntContext(Seq_elemsContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterSeqElemsEnt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitSeqElemsEnt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitSeqElemsEnt(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class SeqElemsBoolContext extends Seq_elemsContext {
		public Expr_booleanaContext expr_booleana() {
			return getRuleContext(Expr_booleanaContext.class,0);
		}
		public TerminalNode COMA() { return getToken(Anasint.COMA, 0); }
		public Seq_elemsContext seq_elems() {
			return getRuleContext(Seq_elemsContext.class,0);
		}
		public SeqElemsBoolContext(Seq_elemsContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterSeqElemsBool(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitSeqElemsBool(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitSeqElemsBool(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Seq_elemsContext seq_elems() throws RecognitionException {
		Seq_elemsContext _localctx = new Seq_elemsContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_seq_elems);
		int _la;
		try {
			setState(142);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				_localctx = new SeqElemsEntContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(127);
				expr_entera();
				setState(130);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMA) {
					{
					setState(128);
					match(COMA);
					setState(129);
					seq_elems();
					}
				}

				}
				break;
			case 2:
				_localctx = new SeqElemsBoolContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(132);
				expr_booleana();
				setState(135);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMA) {
					{
					setState(133);
					match(COMA);
					setState(134);
					seq_elems();
					}
				}

				}
				break;
			case 3:
				_localctx = new SeqElemsIdContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(137);
				variable();
				setState(140);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMA) {
					{
					setState(138);
					match(COMA);
					setState(139);
					seq_elems();
					}
				}

				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\3 \u0093\4\2\t\2\4"+
		"\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t"+
		"\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\3\2\3\2\3\2\3\2\3\3\3\3\7\3+\n\3\f\3\16\3.\13\3\3\4\3\4\3\4\3\4\3\5\3"+
		"\5\3\6\3\6\3\6\5\69\n\6\3\7\3\7\7\7=\n\7\f\7\16\7@\13\7\3\b\3\b\3\b\3"+
		"\b\3\b\3\t\3\t\3\t\5\tJ\n\t\3\n\3\n\3\n\5\nO\n\n\3\13\3\13\3\13\3\13\3"+
		"\13\3\13\5\13W\n\13\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\r\3\r\3\16\3\16\3\17"+
		"\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17"+
		"\5\17s\n\17\3\20\3\20\3\21\3\21\3\21\3\21\3\21\3\21\3\21\3\21\3\21\5\21"+
		"\u0080\n\21\3\22\3\22\3\22\5\22\u0085\n\22\3\22\3\22\3\22\5\22\u008a\n"+
		"\22\3\22\3\22\3\22\5\22\u008f\n\22\5\22\u0091\n\22\3\22\2\2\23\2\4\6\b"+
		"\n\f\16\20\22\24\26\30\32\34\36 \"\2\5\4\2\b\n\r\16\3\2\22\23\3\2\17\21"+
		"\2\u0094\2$\3\2\2\2\4(\3\2\2\2\6/\3\2\2\2\b\63\3\2\2\2\n\65\3\2\2\2\f"+
		":\3\2\2\2\16A\3\2\2\2\20I\3\2\2\2\22N\3\2\2\2\24V\3\2\2\2\26X\3\2\2\2"+
		"\30_\3\2\2\2\32a\3\2\2\2\34r\3\2\2\2\36t\3\2\2\2 \177\3\2\2\2\"\u0090"+
		"\3\2\2\2$%\5\4\3\2%&\5\f\7\2&\'\7\2\2\3\'\3\3\2\2\2(,\7\6\2\2)+\5\6\4"+
		"\2*)\3\2\2\2+.\3\2\2\2,*\3\2\2\2,-\3\2\2\2-\5\3\2\2\2.,\3\2\2\2/\60\5"+
		"\b\5\2\60\61\5\n\6\2\61\62\7\34\2\2\62\7\3\2\2\2\63\64\t\2\2\2\64\t\3"+
		"\2\2\2\658\7\27\2\2\66\67\7\35\2\2\679\5\n\6\28\66\3\2\2\289\3\2\2\29"+
		"\13\3\2\2\2:>\7\7\2\2;=\5\16\b\2<;\3\2\2\2=@\3\2\2\2><\3\2\2\2>?\3\2\2"+
		"\2?\r\3\2\2\2@>\3\2\2\2AB\7\27\2\2BC\7\36\2\2CD\5\20\t\2DE\7\34\2\2E\17"+
		"\3\2\2\2FJ\5\22\n\2GJ\5\34\17\2HJ\5 \21\2IF\3\2\2\2IG\3\2\2\2IH\3\2\2"+
		"\2J\21\3\2\2\2KO\5\24\13\2LO\5\26\f\2MO\5\30\r\2NK\3\2\2\2NL\3\2\2\2N"+
		"M\3\2\2\2O\23\3\2\2\2PQ\7\32\2\2QW\7\33\2\2RS\7\32\2\2ST\5\"\22\2TU\7"+
		"\33\2\2UW\3\2\2\2VP\3\2\2\2VR\3\2\2\2W\25\3\2\2\2XY\7\25\2\2YZ\7\30\2"+
		"\2Z[\5\22\n\2[\\\7\35\2\2\\]\5\22\n\2]^\7\31\2\2^\27\3\2\2\2_`\7\27\2"+
		"\2`\31\3\2\2\2ab\t\3\2\2b\33\3\2\2\2cs\7\f\2\2ds\7\13\2\2ef\5\32\16\2"+
		"fg\7\30\2\2gh\5\34\17\2hi\7\35\2\2ij\5\34\17\2jk\7\31\2\2ks\3\2\2\2lm"+
		"\7\24\2\2mn\7\30\2\2no\5\34\17\2op\7\31\2\2ps\3\2\2\2qs\5\30\r\2rc\3\2"+
		"\2\2rd\3\2\2\2re\3\2\2\2rl\3\2\2\2rq\3\2\2\2s\35\3\2\2\2tu\t\4\2\2u\37"+
		"\3\2\2\2v\u0080\7\26\2\2wx\5\36\20\2xy\7\30\2\2yz\5 \21\2z{\7\35\2\2{"+
		"|\5 \21\2|}\7\31\2\2}\u0080\3\2\2\2~\u0080\5\30\r\2\177v\3\2\2\2\177w"+
		"\3\2\2\2\177~\3\2\2\2\u0080!\3\2\2\2\u0081\u0084\5 \21\2\u0082\u0083\7"+
		"\35\2\2\u0083\u0085\5\"\22\2\u0084\u0082\3\2\2\2\u0084\u0085\3\2\2\2\u0085"+
		"\u0091\3\2\2\2\u0086\u0089\5\34\17\2\u0087\u0088\7\35\2\2\u0088\u008a"+
		"\5\"\22\2\u0089\u0087\3\2\2\2\u0089\u008a\3\2\2\2\u008a\u0091\3\2\2\2"+
		"\u008b\u008e\5\30\r\2\u008c\u008d\7\35\2\2\u008d\u008f\5\"\22\2\u008e"+
		"\u008c\3\2\2\2\u008e\u008f\3\2\2\2\u008f\u0091\3\2\2\2\u0090\u0081\3\2"+
		"\2\2\u0090\u0086\3\2\2\2\u0090\u008b\3\2\2\2\u0091#\3\2\2\2\16,8>INVr"+
		"\177\u0084\u0089\u008e\u0090";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}