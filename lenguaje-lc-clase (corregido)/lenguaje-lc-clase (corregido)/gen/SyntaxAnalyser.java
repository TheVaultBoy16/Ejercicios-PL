// Generated from C:/Docencia/PL/PL2020-21/Laboratorio/Tema4/lenguaje-lc/src\SyntaxAnalyser.g4 by ANTLR 4.8
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class SyntaxAnalyser extends Parser {
	static { RuntimeMetaData.checkVersion("4.8", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		PROGRAM=1, VARIABLES=2, STATEMENTS=3, IF=4, THEN=5, ELSE=6, ENDIF=7, READ=8, 
		BLANk=9, TAB=10, NL=11, COMMLINE=12, COMM=13, IDENT=14, NUMBER=15, ASSIG=16, 
		OPENPARENTHESIS=17, CLOSEDPARENTHESIS=18, COMMA=19, SEMICOLON=20, PLUS=21, 
		MINUS=22, TIMES=23, GREATER=24, LESSER=25, GREATEROREQUAL=26, LESSEROREQUAL=27, 
		EQUAL=28, NOTEQUAL=29;
	public static final int
		RULE_program = 0, RULE_variables = 1, RULE_idents = 2, RULE_statements = 3, 
		RULE_list_stmts = 4, RULE_stmt = 5, RULE_assignment = 6, RULE_conditional = 7, 
		RULE_alternative = 8, RULE_read = 9, RULE_condition = 10, RULE_expression = 11;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "variables", "idents", "statements", "list_stmts", "stmt", 
			"assignment", "conditional", "alternative", "read", "condition", "expression"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'program'", "'variables'", "'statements'", "'if'", "'then'", "'else'", 
			"'endif'", "'read'", "' '", "'\t'", null, null, null, null, null, "'='", 
			"'('", "')'", "','", "';'", "'+'", "'-'", "'*'", "'>'", "'<'", "'>='", 
			"'<='", "'=='", "'!='"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "PROGRAM", "VARIABLES", "STATEMENTS", "IF", "THEN", "ELSE", "ENDIF", 
			"READ", "BLANk", "TAB", "NL", "COMMLINE", "COMM", "IDENT", "NUMBER", 
			"ASSIG", "OPENPARENTHESIS", "CLOSEDPARENTHESIS", "COMMA", "SEMICOLON", 
			"PLUS", "MINUS", "TIMES", "GREATER", "LESSER", "GREATEROREQUAL", "LESSEROREQUAL", 
			"EQUAL", "NOTEQUAL"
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
	public String getGrammarFileName() { return "SyntaxAnalyser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public SyntaxAnalyser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode PROGRAM() { return getToken(SyntaxAnalyser.PROGRAM, 0); }
		public VariablesContext variables() {
			return getRuleContext(VariablesContext.class,0);
		}
		public StatementsContext statements() {
			return getRuleContext(StatementsContext.class,0);
		}
		public TerminalNode EOF() { return getToken(SyntaxAnalyser.EOF, 0); }
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(24);
			match(PROGRAM);
			setState(25);
			variables();
			setState(26);
			statements();
			setState(27);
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
		public TerminalNode VARIABLES() { return getToken(SyntaxAnalyser.VARIABLES, 0); }
		public IdentsContext idents() {
			return getRuleContext(IdentsContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(SyntaxAnalyser.SEMICOLON, 0); }
		public VariablesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variables; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterVariables(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitVariables(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitVariables(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariablesContext variables() throws RecognitionException {
		VariablesContext _localctx = new VariablesContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_variables);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(29);
			match(VARIABLES);
			setState(30);
			idents();
			setState(31);
			match(SEMICOLON);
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

	public static class IdentsContext extends ParserRuleContext {
		public IdentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_idents; }
	 
		public IdentsContext() { }
		public void copyFrom(IdentsContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class VarsContext extends IdentsContext {
		public TerminalNode IDENT() { return getToken(SyntaxAnalyser.IDENT, 0); }
		public TerminalNode COMMA() { return getToken(SyntaxAnalyser.COMMA, 0); }
		public IdentsContext idents() {
			return getRuleContext(IdentsContext.class,0);
		}
		public VarsContext(IdentsContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterVars(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitVars(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitVars(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class VarContext extends IdentsContext {
		public TerminalNode IDENT() { return getToken(SyntaxAnalyser.IDENT, 0); }
		public VarContext(IdentsContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterVar(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitVar(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitVar(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdentsContext idents() throws RecognitionException {
		IdentsContext _localctx = new IdentsContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_idents);
		try {
			setState(37);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
			case 1:
				_localctx = new VarsContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(33);
				match(IDENT);
				setState(34);
				match(COMMA);
				setState(35);
				idents();
				}
				break;
			case 2:
				_localctx = new VarContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(36);
				match(IDENT);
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

	public static class StatementsContext extends ParserRuleContext {
		public TerminalNode STATEMENTS() { return getToken(SyntaxAnalyser.STATEMENTS, 0); }
		public List_stmtsContext list_stmts() {
			return getRuleContext(List_stmtsContext.class,0);
		}
		public StatementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statements; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterStatements(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitStatements(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitStatements(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementsContext statements() throws RecognitionException {
		StatementsContext _localctx = new StatementsContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_statements);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(39);
			match(STATEMENTS);
			setState(41);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << READ) | (1L << IDENT))) != 0)) {
				{
				setState(40);
				list_stmts();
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

	public static class List_stmtsContext extends ParserRuleContext {
		public StmtContext stmt() {
			return getRuleContext(StmtContext.class,0);
		}
		public List_stmtsContext list_stmts() {
			return getRuleContext(List_stmtsContext.class,0);
		}
		public List_stmtsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_stmts; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterList_stmts(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitList_stmts(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitList_stmts(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_stmtsContext list_stmts() throws RecognitionException {
		List_stmtsContext _localctx = new List_stmtsContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_list_stmts);
		try {
			setState(47);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(43);
				stmt();
				setState(44);
				list_stmts();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(46);
				stmt();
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

	public static class StmtContext extends ParserRuleContext {
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public ConditionalContext conditional() {
			return getRuleContext(ConditionalContext.class,0);
		}
		public ReadContext read() {
			return getRuleContext(ReadContext.class,0);
		}
		public StmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StmtContext stmt() throws RecognitionException {
		StmtContext _localctx = new StmtContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_stmt);
		try {
			setState(52);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENT:
				enterOuterAlt(_localctx, 1);
				{
				setState(49);
				assignment();
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 2);
				{
				setState(50);
				conditional();
				}
				break;
			case READ:
				enterOuterAlt(_localctx, 3);
				{
				setState(51);
				read();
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

	public static class AssignmentContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(SyntaxAnalyser.IDENT, 0); }
		public TerminalNode ASSIG() { return getToken(SyntaxAnalyser.ASSIG, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(SyntaxAnalyser.SEMICOLON, 0); }
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterAssignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitAssignment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitAssignment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_assignment);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(54);
			match(IDENT);
			setState(55);
			match(ASSIG);
			setState(56);
			expression(0);
			setState(57);
			match(SEMICOLON);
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

	public static class ConditionalContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(SyntaxAnalyser.IF, 0); }
		public TerminalNode OPENPARENTHESIS() { return getToken(SyntaxAnalyser.OPENPARENTHESIS, 0); }
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public TerminalNode CLOSEDPARENTHESIS() { return getToken(SyntaxAnalyser.CLOSEDPARENTHESIS, 0); }
		public TerminalNode THEN() { return getToken(SyntaxAnalyser.THEN, 0); }
		public List_stmtsContext list_stmts() {
			return getRuleContext(List_stmtsContext.class,0);
		}
		public AlternativeContext alternative() {
			return getRuleContext(AlternativeContext.class,0);
		}
		public TerminalNode ENDIF() { return getToken(SyntaxAnalyser.ENDIF, 0); }
		public ConditionalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_conditional; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterConditional(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitConditional(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitConditional(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConditionalContext conditional() throws RecognitionException {
		ConditionalContext _localctx = new ConditionalContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_conditional);
		try {
			setState(76);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(59);
				match(IF);
				setState(60);
				match(OPENPARENTHESIS);
				setState(61);
				condition();
				setState(62);
				match(CLOSEDPARENTHESIS);
				setState(63);
				match(THEN);
				setState(64);
				list_stmts();
				setState(65);
				alternative();
				setState(66);
				match(ENDIF);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(68);
				match(IF);
				setState(69);
				match(OPENPARENTHESIS);
				setState(70);
				condition();
				setState(71);
				match(CLOSEDPARENTHESIS);
				setState(72);
				match(THEN);
				setState(73);
				list_stmts();
				setState(74);
				match(ENDIF);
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

	public static class AlternativeContext extends ParserRuleContext {
		public TerminalNode ELSE() { return getToken(SyntaxAnalyser.ELSE, 0); }
		public List_stmtsContext list_stmts() {
			return getRuleContext(List_stmtsContext.class,0);
		}
		public AlternativeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_alternative; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterAlternative(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitAlternative(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitAlternative(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AlternativeContext alternative() throws RecognitionException {
		AlternativeContext _localctx = new AlternativeContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_alternative);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(78);
			match(ELSE);
			setState(79);
			list_stmts();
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

	public static class ReadContext extends ParserRuleContext {
		public TerminalNode READ() { return getToken(SyntaxAnalyser.READ, 0); }
		public TerminalNode OPENPARENTHESIS() { return getToken(SyntaxAnalyser.OPENPARENTHESIS, 0); }
		public TerminalNode IDENT() { return getToken(SyntaxAnalyser.IDENT, 0); }
		public TerminalNode CLOSEDPARENTHESIS() { return getToken(SyntaxAnalyser.CLOSEDPARENTHESIS, 0); }
		public TerminalNode SEMICOLON() { return getToken(SyntaxAnalyser.SEMICOLON, 0); }
		public ReadContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_read; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterRead(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitRead(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitRead(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReadContext read() throws RecognitionException {
		ReadContext _localctx = new ReadContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_read);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(81);
			match(READ);
			setState(82);
			match(OPENPARENTHESIS);
			setState(83);
			match(IDENT);
			setState(84);
			match(CLOSEDPARENTHESIS);
			setState(85);
			match(SEMICOLON);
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

	public static class ConditionContext extends ParserRuleContext {
		public ConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condition; }
	 
		public ConditionContext() { }
		public void copyFrom(ConditionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class LesserContext extends ConditionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LESSER() { return getToken(SyntaxAnalyser.LESSER, 0); }
		public LesserContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterLesser(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitLesser(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitLesser(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NotEqualContext extends ConditionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode NOTEQUAL() { return getToken(SyntaxAnalyser.NOTEQUAL, 0); }
		public NotEqualContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterNotEqual(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitNotEqual(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitNotEqual(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class EqualContext extends ConditionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode EQUAL() { return getToken(SyntaxAnalyser.EQUAL, 0); }
		public EqualContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterEqual(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitEqual(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitEqual(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class LesserOrEqualContext extends ConditionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LESSEROREQUAL() { return getToken(SyntaxAnalyser.LESSEROREQUAL, 0); }
		public LesserOrEqualContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterLesserOrEqual(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitLesserOrEqual(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitLesserOrEqual(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class GreaterContext extends ConditionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode GREATER() { return getToken(SyntaxAnalyser.GREATER, 0); }
		public GreaterContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterGreater(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitGreater(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitGreater(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class GreaterOrEqualContext extends ConditionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode GREATEROREQUAL() { return getToken(SyntaxAnalyser.GREATEROREQUAL, 0); }
		public GreaterOrEqualContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterGreaterOrEqual(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitGreaterOrEqual(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitGreaterOrEqual(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConditionContext condition() throws RecognitionException {
		ConditionContext _localctx = new ConditionContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_condition);
		try {
			setState(111);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				_localctx = new GreaterContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(87);
				expression(0);
				setState(88);
				match(GREATER);
				setState(89);
				expression(0);
				}
				break;
			case 2:
				_localctx = new LesserContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(91);
				expression(0);
				setState(92);
				match(LESSER);
				setState(93);
				expression(0);
				}
				break;
			case 3:
				_localctx = new EqualContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(95);
				expression(0);
				setState(96);
				match(EQUAL);
				setState(97);
				expression(0);
				}
				break;
			case 4:
				_localctx = new NotEqualContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(99);
				expression(0);
				setState(100);
				match(NOTEQUAL);
				setState(101);
				expression(0);
				}
				break;
			case 5:
				_localctx = new GreaterOrEqualContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(103);
				expression(0);
				setState(104);
				match(GREATEROREQUAL);
				setState(105);
				expression(0);
				}
				break;
			case 6:
				_localctx = new LesserOrEqualContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(107);
				expression(0);
				setState(108);
				match(LESSEROREQUAL);
				setState(109);
				expression(0);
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

	public static class ExpressionContext extends ParserRuleContext {
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	 
		public ExpressionContext() { }
		public void copyFrom(ExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	public static class IdentContext extends ExpressionContext {
		public TerminalNode IDENT() { return getToken(SyntaxAnalyser.IDENT, 0); }
		public IdentContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterIdent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitIdent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitIdent(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class NumberContext extends ExpressionContext {
		public TerminalNode NUMBER() { return getToken(SyntaxAnalyser.NUMBER, 0); }
		public NumberContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitNumber(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class ParExprContext extends ExpressionContext {
		public TerminalNode OPENPARENTHESIS() { return getToken(SyntaxAnalyser.OPENPARENTHESIS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSEDPARENTHESIS() { return getToken(SyntaxAnalyser.CLOSEDPARENTHESIS, 0); }
		public ParExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterParExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitParExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitParExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class TimesContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode TIMES() { return getToken(SyntaxAnalyser.TIMES, 0); }
		public TimesContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterTimes(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitTimes(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitTimes(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class PlusContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode PLUS() { return getToken(SyntaxAnalyser.PLUS, 0); }
		public PlusContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterPlus(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitPlus(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitPlus(this);
			else return visitor.visitChildren(this);
		}
	}
	public static class MinusContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode MINUS() { return getToken(SyntaxAnalyser.MINUS, 0); }
		public MinusContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).enterMinus(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SyntaxAnalyserListener ) ((SyntaxAnalyserListener)listener).exitMinus(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SyntaxAnalyserVisitor ) return ((SyntaxAnalyserVisitor<? extends T>)visitor).visitMinus(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 22;
		enterRecursionRule(_localctx, 22, RULE_expression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(120);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case OPENPARENTHESIS:
				{
				_localctx = new ParExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(114);
				match(OPENPARENTHESIS);
				setState(115);
				expression(0);
				setState(116);
				match(CLOSEDPARENTHESIS);
				}
				break;
			case NUMBER:
				{
				_localctx = new NumberContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(118);
				match(NUMBER);
				}
				break;
			case IDENT:
				{
				_localctx = new IdentContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(119);
				match(IDENT);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(133);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(131);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
					case 1:
						{
						_localctx = new TimesContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(122);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(123);
						match(TIMES);
						setState(124);
						expression(6);
						}
						break;
					case 2:
						{
						_localctx = new PlusContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(125);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(126);
						match(PLUS);
						setState(127);
						expression(5);
						}
						break;
					case 3:
						{
						_localctx = new MinusContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(128);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(129);
						match(MINUS);
						setState(130);
						expression(4);
						}
						break;
					}
					} 
				}
				setState(135);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 11:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 5);
		case 1:
			return precpred(_ctx, 4);
		case 2:
			return precpred(_ctx, 3);
		}
		return true;
	}

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\3\37\u008b\4\2\t\2"+
		"\4\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13"+
		"\t\13\4\f\t\f\4\r\t\r\3\2\3\2\3\2\3\2\3\2\3\3\3\3\3\3\3\3\3\4\3\4\3\4"+
		"\3\4\5\4(\n\4\3\5\3\5\5\5,\n\5\3\6\3\6\3\6\3\6\5\6\62\n\6\3\7\3\7\3\7"+
		"\5\7\67\n\7\3\b\3\b\3\b\3\b\3\b\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3"+
		"\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\5\tO\n\t\3\n\3\n\3\n\3\13\3\13\3\13\3\13"+
		"\3\13\3\13\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f"+
		"\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\5\fr\n\f\3\r\3\r\3\r\3\r\3\r\3\r"+
		"\3\r\5\r{\n\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\7\r\u0086\n\r\f\r\16"+
		"\r\u0089\13\r\3\r\2\3\30\16\2\4\6\b\n\f\16\20\22\24\26\30\2\2\2\u008e"+
		"\2\32\3\2\2\2\4\37\3\2\2\2\6\'\3\2\2\2\b)\3\2\2\2\n\61\3\2\2\2\f\66\3"+
		"\2\2\2\168\3\2\2\2\20N\3\2\2\2\22P\3\2\2\2\24S\3\2\2\2\26q\3\2\2\2\30"+
		"z\3\2\2\2\32\33\7\3\2\2\33\34\5\4\3\2\34\35\5\b\5\2\35\36\7\2\2\3\36\3"+
		"\3\2\2\2\37 \7\4\2\2 !\5\6\4\2!\"\7\26\2\2\"\5\3\2\2\2#$\7\20\2\2$%\7"+
		"\25\2\2%(\5\6\4\2&(\7\20\2\2\'#\3\2\2\2\'&\3\2\2\2(\7\3\2\2\2)+\7\5\2"+
		"\2*,\5\n\6\2+*\3\2\2\2+,\3\2\2\2,\t\3\2\2\2-.\5\f\7\2./\5\n\6\2/\62\3"+
		"\2\2\2\60\62\5\f\7\2\61-\3\2\2\2\61\60\3\2\2\2\62\13\3\2\2\2\63\67\5\16"+
		"\b\2\64\67\5\20\t\2\65\67\5\24\13\2\66\63\3\2\2\2\66\64\3\2\2\2\66\65"+
		"\3\2\2\2\67\r\3\2\2\289\7\20\2\29:\7\22\2\2:;\5\30\r\2;<\7\26\2\2<\17"+
		"\3\2\2\2=>\7\6\2\2>?\7\23\2\2?@\5\26\f\2@A\7\24\2\2AB\7\7\2\2BC\5\n\6"+
		"\2CD\5\22\n\2DE\7\t\2\2EO\3\2\2\2FG\7\6\2\2GH\7\23\2\2HI\5\26\f\2IJ\7"+
		"\24\2\2JK\7\7\2\2KL\5\n\6\2LM\7\t\2\2MO\3\2\2\2N=\3\2\2\2NF\3\2\2\2O\21"+
		"\3\2\2\2PQ\7\b\2\2QR\5\n\6\2R\23\3\2\2\2ST\7\n\2\2TU\7\23\2\2UV\7\20\2"+
		"\2VW\7\24\2\2WX\7\26\2\2X\25\3\2\2\2YZ\5\30\r\2Z[\7\32\2\2[\\\5\30\r\2"+
		"\\r\3\2\2\2]^\5\30\r\2^_\7\33\2\2_`\5\30\r\2`r\3\2\2\2ab\5\30\r\2bc\7"+
		"\36\2\2cd\5\30\r\2dr\3\2\2\2ef\5\30\r\2fg\7\37\2\2gh\5\30\r\2hr\3\2\2"+
		"\2ij\5\30\r\2jk\7\34\2\2kl\5\30\r\2lr\3\2\2\2mn\5\30\r\2no\7\35\2\2op"+
		"\5\30\r\2pr\3\2\2\2qY\3\2\2\2q]\3\2\2\2qa\3\2\2\2qe\3\2\2\2qi\3\2\2\2"+
		"qm\3\2\2\2r\27\3\2\2\2st\b\r\1\2tu\7\23\2\2uv\5\30\r\2vw\7\24\2\2w{\3"+
		"\2\2\2x{\7\21\2\2y{\7\20\2\2zs\3\2\2\2zx\3\2\2\2zy\3\2\2\2{\u0087\3\2"+
		"\2\2|}\f\7\2\2}~\7\31\2\2~\u0086\5\30\r\b\177\u0080\f\6\2\2\u0080\u0081"+
		"\7\27\2\2\u0081\u0086\5\30\r\7\u0082\u0083\f\5\2\2\u0083\u0084\7\30\2"+
		"\2\u0084\u0086\5\30\r\6\u0085|\3\2\2\2\u0085\177\3\2\2\2\u0085\u0082\3"+
		"\2\2\2\u0086\u0089\3\2\2\2\u0087\u0085\3\2\2\2\u0087\u0088\3\2\2\2\u0088"+
		"\31\3\2\2\2\u0089\u0087\3\2\2\2\13\'+\61\66Nqz\u0085\u0087";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}