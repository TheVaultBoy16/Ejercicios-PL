// Generated from C:/Users/Gonzalo/Desktop/Uni TERCERO DE CARRERA/PL/lenguaje-R/src/Anasint2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class Anasint2 extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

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
			null, "' '", "'\\t'", null, "'VARIABLES'", "'ASIGNACIONES'", "'HList'", 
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
	public String getGrammarFileName() { return "Anasint2.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public Anasint2(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramaContext extends ParserRuleContext {
		public VariablesContext variables() {
			return getRuleContext(VariablesContext.class,0);
		}
		public AsignacionesContext asignaciones() {
			return getRuleContext(AsignacionesContext.class,0);
		}
		public TerminalNode EOF() { return getToken(Anasint2.EOF, 0); }
		public ProgramaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programa; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterPrograma(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitPrograma(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitPrograma(this);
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

	@SuppressWarnings("CheckReturnValue")
	public static class VariablesContext extends ParserRuleContext {
		public TerminalNode VARIABLES() { return getToken(Anasint2.VARIABLES, 0); }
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
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterVariables(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitVariables(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitVariables(this);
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
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6592L) != 0)) {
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

	@SuppressWarnings("CheckReturnValue")
	public static class Decl_varsContext extends ParserRuleContext {
		public TipoContext tipo() {
			return getRuleContext(TipoContext.class,0);
		}
		public VarsContext vars() {
			return getRuleContext(VarsContext.class,0);
		}
		public TerminalNode PyC() { return getToken(Anasint2.PyC, 0); }
		public Decl_varsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_decl_vars; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterDecl_vars(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitDecl_vars(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitDecl_vars(this);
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

	@SuppressWarnings("CheckReturnValue")
	public static class TipoContext extends ParserRuleContext {
		public TerminalNode HLIST() { return getToken(Anasint2.HLIST, 0); }
		public TerminalNode ILIST() { return getToken(Anasint2.ILIST, 0); }
		public TerminalNode BLIST() { return getToken(Anasint2.BLIST, 0); }
		public TerminalNode INT() { return getToken(Anasint2.INT, 0); }
		public TerminalNode BOOL() { return getToken(Anasint2.BOOL, 0); }
		public TipoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterTipo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitTipo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitTipo(this);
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
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 6592L) != 0)) ) {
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

	@SuppressWarnings("CheckReturnValue")
	public static class VarsContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint2.IDENT, 0); }
		public TerminalNode COMA() { return getToken(Anasint2.COMA, 0); }
		public VarsContext vars() {
			return getRuleContext(VarsContext.class,0);
		}
		public VarsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vars; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterVars(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitVars(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitVars(this);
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

	@SuppressWarnings("CheckReturnValue")
	public static class AsignacionesContext extends ParserRuleContext {
		public TerminalNode ASIGNACIONES() { return getToken(Anasint2.ASIGNACIONES, 0); }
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
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterAsignaciones(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitAsignaciones(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitAsignaciones(this);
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

	@SuppressWarnings("CheckReturnValue")
	public static class AsignacionContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint2.IDENT, 0); }
		public TerminalNode ASIG() { return getToken(Anasint2.ASIG, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode PyC() { return getToken(Anasint2.PyC, 0); }
		public AsignacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asignacion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterAsignacion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitAsignacion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitAsignacion(this);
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

	@SuppressWarnings("CheckReturnValue")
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
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitExpr(this);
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

	@SuppressWarnings("CheckReturnValue")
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
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterExpr_lista(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitExpr_lista(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitExpr_lista(this);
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

	@SuppressWarnings("CheckReturnValue")
	public static class Lista_por_extensionContext extends ParserRuleContext {
		public TerminalNode CORCHETEABIERTO() { return getToken(Anasint2.CORCHETEABIERTO, 0); }
		public TerminalNode CORCHETECERRADO() { return getToken(Anasint2.CORCHETECERRADO, 0); }
		public Seq_elemsContext seq_elems() {
			return getRuleContext(Seq_elemsContext.class,0);
		}
		public Lista_por_extensionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lista_por_extension; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterLista_por_extension(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitLista_por_extension(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitLista_por_extension(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Lista_por_extensionContext lista_por_extension() throws RecognitionException {
		Lista_por_extensionContext _localctx = new Lista_por_extensionContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_lista_por_extension);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(78);
			match(CORCHETEABIERTO);
			setState(80);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 3663360L) != 0)) {
				{
				setState(79);
				seq_elems();
				}
			}

			setState(82);
			match(CORCHETECERRADO);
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

	@SuppressWarnings("CheckReturnValue")
	public static class Lista_appendContext extends ParserRuleContext {
		public TerminalNode APPEND() { return getToken(Anasint2.APPEND, 0); }
		public TerminalNode PARENTESISABIERTO() { return getToken(Anasint2.PARENTESISABIERTO, 0); }
		public List<Expr_listaContext> expr_lista() {
			return getRuleContexts(Expr_listaContext.class);
		}
		public Expr_listaContext expr_lista(int i) {
			return getRuleContext(Expr_listaContext.class,i);
		}
		public TerminalNode COMA() { return getToken(Anasint2.COMA, 0); }
		public TerminalNode PARENTESISCERRADO() { return getToken(Anasint2.PARENTESISCERRADO, 0); }
		public Lista_appendContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lista_append; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterLista_append(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitLista_append(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitLista_append(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Lista_appendContext lista_append() throws RecognitionException {
		Lista_appendContext _localctx = new Lista_appendContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_lista_append);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(84);
			match(APPEND);
			setState(85);
			match(PARENTESISABIERTO);
			setState(86);
			expr_lista();
			setState(87);
			match(COMA);
			setState(88);
			expr_lista();
			setState(89);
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

	@SuppressWarnings("CheckReturnValue")
	public static class VariableContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint2.IDENT, 0); }
		public VariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableContext variable() throws RecognitionException {
		VariableContext _localctx = new VariableContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_variable);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(91);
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

	@SuppressWarnings("CheckReturnValue")
	public static class Funcion_booleana_binariaContext extends ParserRuleContext {
		public TerminalNode AND() { return getToken(Anasint2.AND, 0); }
		public TerminalNode OR() { return getToken(Anasint2.OR, 0); }
		public Funcion_booleana_binariaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcion_booleana_binaria; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterFuncion_booleana_binaria(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitFuncion_booleana_binaria(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitFuncion_booleana_binaria(this);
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
			setState(93);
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

	@SuppressWarnings("CheckReturnValue")
	public static class Expr_booleanaContext extends ParserRuleContext {
		public TerminalNode FALSE() { return getToken(Anasint2.FALSE, 0); }
		public TerminalNode TRUE() { return getToken(Anasint2.TRUE, 0); }
		public Funcion_booleana_binariaContext funcion_booleana_binaria() {
			return getRuleContext(Funcion_booleana_binariaContext.class,0);
		}
		public TerminalNode PARENTESISABIERTO() { return getToken(Anasint2.PARENTESISABIERTO, 0); }
		public List<Expr_booleanaContext> expr_booleana() {
			return getRuleContexts(Expr_booleanaContext.class);
		}
		public Expr_booleanaContext expr_booleana(int i) {
			return getRuleContext(Expr_booleanaContext.class,i);
		}
		public TerminalNode COMA() { return getToken(Anasint2.COMA, 0); }
		public TerminalNode PARENTESISCERRADO() { return getToken(Anasint2.PARENTESISCERRADO, 0); }
		public TerminalNode NOT() { return getToken(Anasint2.NOT, 0); }
		public VariableContext variable() {
			return getRuleContext(VariableContext.class,0);
		}
		public Expr_booleanaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr_booleana; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterExpr_booleana(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitExpr_booleana(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitExpr_booleana(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Expr_booleanaContext expr_booleana() throws RecognitionException {
		Expr_booleanaContext _localctx = new Expr_booleanaContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_expr_booleana);
		try {
			setState(110);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case FALSE:
				enterOuterAlt(_localctx, 1);
				{
				setState(95);
				match(FALSE);
				}
				break;
			case TRUE:
				enterOuterAlt(_localctx, 2);
				{
				setState(96);
				match(TRUE);
				}
				break;
			case AND:
			case OR:
				enterOuterAlt(_localctx, 3);
				{
				setState(97);
				funcion_booleana_binaria();
				setState(98);
				match(PARENTESISABIERTO);
				setState(99);
				expr_booleana();
				setState(100);
				match(COMA);
				setState(101);
				expr_booleana();
				setState(102);
				match(PARENTESISCERRADO);
				}
				break;
			case NOT:
				enterOuterAlt(_localctx, 4);
				{
				setState(104);
				match(NOT);
				setState(105);
				match(PARENTESISABIERTO);
				setState(106);
				expr_booleana();
				setState(107);
				match(PARENTESISCERRADO);
				}
				break;
			case IDENT:
				enterOuterAlt(_localctx, 5);
				{
				setState(109);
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

	@SuppressWarnings("CheckReturnValue")
	public static class Funcion_enteraContext extends ParserRuleContext {
		public TerminalNode ADD() { return getToken(Anasint2.ADD, 0); }
		public TerminalNode MINUS() { return getToken(Anasint2.MINUS, 0); }
		public TerminalNode TIMES() { return getToken(Anasint2.TIMES, 0); }
		public Funcion_enteraContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcion_entera; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterFuncion_entera(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitFuncion_entera(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitFuncion_entera(this);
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
			setState(112);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 57344L) != 0)) ) {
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

	@SuppressWarnings("CheckReturnValue")
	public static class Expr_enteraContext extends ParserRuleContext {
		public TerminalNode NUM() { return getToken(Anasint2.NUM, 0); }
		public Funcion_enteraContext funcion_entera() {
			return getRuleContext(Funcion_enteraContext.class,0);
		}
		public TerminalNode PARENTESISABIERTO() { return getToken(Anasint2.PARENTESISABIERTO, 0); }
		public List<Expr_enteraContext> expr_entera() {
			return getRuleContexts(Expr_enteraContext.class);
		}
		public Expr_enteraContext expr_entera(int i) {
			return getRuleContext(Expr_enteraContext.class,i);
		}
		public TerminalNode COMA() { return getToken(Anasint2.COMA, 0); }
		public TerminalNode PARENTESISCERRADO() { return getToken(Anasint2.PARENTESISCERRADO, 0); }
		public VariableContext variable() {
			return getRuleContext(VariableContext.class,0);
		}
		public Expr_enteraContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr_entera; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterExpr_entera(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitExpr_entera(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitExpr_entera(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Expr_enteraContext expr_entera() throws RecognitionException {
		Expr_enteraContext _localctx = new Expr_enteraContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_expr_entera);
		try {
			setState(123);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUM:
				enterOuterAlt(_localctx, 1);
				{
				setState(114);
				match(NUM);
				}
				break;
			case TIMES:
			case MINUS:
			case ADD:
				enterOuterAlt(_localctx, 2);
				{
				setState(115);
				funcion_entera();
				setState(116);
				match(PARENTESISABIERTO);
				setState(117);
				expr_entera();
				setState(118);
				match(COMA);
				setState(119);
				expr_entera();
				setState(120);
				match(PARENTESISCERRADO);
				}
				break;
			case IDENT:
				enterOuterAlt(_localctx, 3);
				{
				setState(122);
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

	@SuppressWarnings("CheckReturnValue")
	public static class Seq_elemsContext extends ParserRuleContext {
		public Expr_enteraContext expr_entera() {
			return getRuleContext(Expr_enteraContext.class,0);
		}
		public Expr_booleanaContext expr_booleana() {
			return getRuleContext(Expr_booleanaContext.class,0);
		}
		public TerminalNode COMA() { return getToken(Anasint2.COMA, 0); }
		public Seq_elemsContext seq_elems() {
			return getRuleContext(Seq_elemsContext.class,0);
		}
		public Seq_elemsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seq_elems; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterSeq_elems(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitSeq_elems(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitSeq_elems(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Seq_elemsContext seq_elems() throws RecognitionException {
		Seq_elemsContext _localctx = new Seq_elemsContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_seq_elems);
		try {
			setState(136);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(127);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
				case 1:
					{
					setState(125);
					expr_entera();
					}
					break;
				case 2:
					{
					setState(126);
					expr_booleana();
					}
					break;
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(131);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
				case 1:
					{
					setState(129);
					expr_entera();
					}
					break;
				case 2:
					{
					setState(130);
					expr_booleana();
					}
					break;
				}
				setState(133);
				match(COMA);
				setState(134);
				seq_elems();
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
		"\u0004\u0001\u001e\u008b\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0005\u0001)\b\u0001\n\u0001\f\u0001,\t"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u00047\b\u0004\u0001"+
		"\u0005\u0001\u0005\u0005\u0005;\b\u0005\n\u0005\f\u0005>\t\u0005\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0003\u0007H\b\u0007\u0001\b\u0001\b\u0001\b\u0003"+
		"\bM\b\b\u0001\t\u0001\t\u0003\tQ\b\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\f\u0001"+
		"\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003\ro\b\r\u0001"+
		"\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f|\b"+
		"\u000f\u0001\u0010\u0001\u0010\u0003\u0010\u0080\b\u0010\u0001\u0010\u0001"+
		"\u0010\u0003\u0010\u0084\b\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0003"+
		"\u0010\u0089\b\u0010\u0001\u0010\u0000\u0000\u0011\u0000\u0002\u0004\u0006"+
		"\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \u0000\u0003"+
		"\u0002\u0000\u0006\b\u000b\f\u0001\u0000\u0010\u0011\u0001\u0000\r\u000f"+
		"\u008a\u0000\"\u0001\u0000\u0000\u0000\u0002&\u0001\u0000\u0000\u0000"+
		"\u0004-\u0001\u0000\u0000\u0000\u00061\u0001\u0000\u0000\u0000\b3\u0001"+
		"\u0000\u0000\u0000\n8\u0001\u0000\u0000\u0000\f?\u0001\u0000\u0000\u0000"+
		"\u000eG\u0001\u0000\u0000\u0000\u0010L\u0001\u0000\u0000\u0000\u0012N"+
		"\u0001\u0000\u0000\u0000\u0014T\u0001\u0000\u0000\u0000\u0016[\u0001\u0000"+
		"\u0000\u0000\u0018]\u0001\u0000\u0000\u0000\u001an\u0001\u0000\u0000\u0000"+
		"\u001cp\u0001\u0000\u0000\u0000\u001e{\u0001\u0000\u0000\u0000 \u0088"+
		"\u0001\u0000\u0000\u0000\"#\u0003\u0002\u0001\u0000#$\u0003\n\u0005\u0000"+
		"$%\u0005\u0000\u0000\u0001%\u0001\u0001\u0000\u0000\u0000&*\u0005\u0004"+
		"\u0000\u0000\')\u0003\u0004\u0002\u0000(\'\u0001\u0000\u0000\u0000),\u0001"+
		"\u0000\u0000\u0000*(\u0001\u0000\u0000\u0000*+\u0001\u0000\u0000\u0000"+
		"+\u0003\u0001\u0000\u0000\u0000,*\u0001\u0000\u0000\u0000-.\u0003\u0006"+
		"\u0003\u0000./\u0003\b\u0004\u0000/0\u0005\u001a\u0000\u00000\u0005\u0001"+
		"\u0000\u0000\u000012\u0007\u0000\u0000\u00002\u0007\u0001\u0000\u0000"+
		"\u000036\u0005\u0015\u0000\u000045\u0005\u001b\u0000\u000057\u0003\b\u0004"+
		"\u000064\u0001\u0000\u0000\u000067\u0001\u0000\u0000\u00007\t\u0001\u0000"+
		"\u0000\u00008<\u0005\u0005\u0000\u00009;\u0003\f\u0006\u0000:9\u0001\u0000"+
		"\u0000\u0000;>\u0001\u0000\u0000\u0000<:\u0001\u0000\u0000\u0000<=\u0001"+
		"\u0000\u0000\u0000=\u000b\u0001\u0000\u0000\u0000><\u0001\u0000\u0000"+
		"\u0000?@\u0005\u0015\u0000\u0000@A\u0005\u001c\u0000\u0000AB\u0003\u000e"+
		"\u0007\u0000BC\u0005\u001a\u0000\u0000C\r\u0001\u0000\u0000\u0000DH\u0003"+
		"\u0010\b\u0000EH\u0003\u001a\r\u0000FH\u0003\u001e\u000f\u0000GD\u0001"+
		"\u0000\u0000\u0000GE\u0001\u0000\u0000\u0000GF\u0001\u0000\u0000\u0000"+
		"H\u000f\u0001\u0000\u0000\u0000IM\u0003\u0012\t\u0000JM\u0003\u0014\n"+
		"\u0000KM\u0003\u0016\u000b\u0000LI\u0001\u0000\u0000\u0000LJ\u0001\u0000"+
		"\u0000\u0000LK\u0001\u0000\u0000\u0000M\u0011\u0001\u0000\u0000\u0000"+
		"NP\u0005\u0018\u0000\u0000OQ\u0003 \u0010\u0000PO\u0001\u0000\u0000\u0000"+
		"PQ\u0001\u0000\u0000\u0000QR\u0001\u0000\u0000\u0000RS\u0005\u0019\u0000"+
		"\u0000S\u0013\u0001\u0000\u0000\u0000TU\u0005\u0013\u0000\u0000UV\u0005"+
		"\u0016\u0000\u0000VW\u0003\u0010\b\u0000WX\u0005\u001b\u0000\u0000XY\u0003"+
		"\u0010\b\u0000YZ\u0005\u0017\u0000\u0000Z\u0015\u0001\u0000\u0000\u0000"+
		"[\\\u0005\u0015\u0000\u0000\\\u0017\u0001\u0000\u0000\u0000]^\u0007\u0001"+
		"\u0000\u0000^\u0019\u0001\u0000\u0000\u0000_o\u0005\n\u0000\u0000`o\u0005"+
		"\t\u0000\u0000ab\u0003\u0018\f\u0000bc\u0005\u0016\u0000\u0000cd\u0003"+
		"\u001a\r\u0000de\u0005\u001b\u0000\u0000ef\u0003\u001a\r\u0000fg\u0005"+
		"\u0017\u0000\u0000go\u0001\u0000\u0000\u0000hi\u0005\u0012\u0000\u0000"+
		"ij\u0005\u0016\u0000\u0000jk\u0003\u001a\r\u0000kl\u0005\u0017\u0000\u0000"+
		"lo\u0001\u0000\u0000\u0000mo\u0003\u0016\u000b\u0000n_\u0001\u0000\u0000"+
		"\u0000n`\u0001\u0000\u0000\u0000na\u0001\u0000\u0000\u0000nh\u0001\u0000"+
		"\u0000\u0000nm\u0001\u0000\u0000\u0000o\u001b\u0001\u0000\u0000\u0000"+
		"pq\u0007\u0002\u0000\u0000q\u001d\u0001\u0000\u0000\u0000r|\u0005\u0014"+
		"\u0000\u0000st\u0003\u001c\u000e\u0000tu\u0005\u0016\u0000\u0000uv\u0003"+
		"\u001e\u000f\u0000vw\u0005\u001b\u0000\u0000wx\u0003\u001e\u000f\u0000"+
		"xy\u0005\u0017\u0000\u0000y|\u0001\u0000\u0000\u0000z|\u0003\u0016\u000b"+
		"\u0000{r\u0001\u0000\u0000\u0000{s\u0001\u0000\u0000\u0000{z\u0001\u0000"+
		"\u0000\u0000|\u001f\u0001\u0000\u0000\u0000}\u0080\u0003\u001e\u000f\u0000"+
		"~\u0080\u0003\u001a\r\u0000\u007f}\u0001\u0000\u0000\u0000\u007f~\u0001"+
		"\u0000\u0000\u0000\u0080\u0089\u0001\u0000\u0000\u0000\u0081\u0084\u0003"+
		"\u001e\u000f\u0000\u0082\u0084\u0003\u001a\r\u0000\u0083\u0081\u0001\u0000"+
		"\u0000\u0000\u0083\u0082\u0001\u0000\u0000\u0000\u0084\u0085\u0001\u0000"+
		"\u0000\u0000\u0085\u0086\u0005\u001b\u0000\u0000\u0086\u0087\u0003 \u0010"+
		"\u0000\u0087\u0089\u0001\u0000\u0000\u0000\u0088\u007f\u0001\u0000\u0000"+
		"\u0000\u0088\u0083\u0001\u0000\u0000\u0000\u0089!\u0001\u0000\u0000\u0000"+
		"\u000b*6<GLPn{\u007f\u0083\u0088";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}