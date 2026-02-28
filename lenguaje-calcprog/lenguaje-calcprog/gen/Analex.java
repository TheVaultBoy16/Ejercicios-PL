// Generated from C:/Docencia/PL/PL2020-21/Laboratorio/Tema4/lenguaje-calcprog/src\Analex.g4 by ANTLR 4.8
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class Analex extends Lexer {
	static { RuntimeMetaData.checkVersion("4.8", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		BLANCO=1, TABULADOR=2, FIN_LINEA=3, NUMERO=4, IDENT=5, PARENTESISABIERTO=6, 
		PARENTESISCERRADO=7, PUNTOYCOMA=8, COMA=9, MAS=10, MENOS=11, POR=12, ASIG=13, 
		COMENTARIO_BLOQUE=14, COMENTARIO_LINEA=15;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"BLANCO", "TABULADOR", "FIN_LINEA", "DIGITO", "LETRA", "NUMERO", "IDENT", 
			"PARENTESISABIERTO", "PARENTESISCERRADO", "PUNTOYCOMA", "COMA", "MAS", 
			"MENOS", "POR", "ASIG", "COMENTARIO_BLOQUE", "COMENTARIO_LINEA"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "' '", "'\t'", null, null, null, "'('", "')'", "';'", "','", "'+'", 
			"'-'", "'*'", "'='"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "BLANCO", "TABULADOR", "FIN_LINEA", "NUMERO", "IDENT", "PARENTESISABIERTO", 
			"PARENTESISCERRADO", "PUNTOYCOMA", "COMA", "MAS", "MENOS", "POR", "ASIG", 
			"COMENTARIO_BLOQUE", "COMENTARIO_LINEA"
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


	public Analex(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Analex.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\2\21m\b\1\4\2\t\2\4"+
		"\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t"+
		"\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\3\2\3\2\3\2\3\2\3\3\3\3\3\3\3\3\3\4\5\4/\n\4\3\4\3\4\3\4\3\4\3\5\3\5"+
		"\3\6\3\6\3\7\6\7:\n\7\r\7\16\7;\3\b\6\b?\n\b\r\b\16\b@\3\t\3\t\3\n\3\n"+
		"\3\13\3\13\3\f\3\f\3\r\3\r\3\16\3\16\3\17\3\17\3\20\3\20\3\21\3\21\3\21"+
		"\3\21\7\21W\n\21\f\21\16\21Z\13\21\3\21\3\21\3\21\3\21\3\21\3\22\3\22"+
		"\3\22\3\22\7\22e\n\22\f\22\16\22h\13\22\3\22\3\22\3\22\3\22\4Xf\2\23\3"+
		"\3\5\4\7\5\t\2\13\2\r\6\17\7\21\b\23\t\25\n\27\13\31\f\33\r\35\16\37\17"+
		"!\20#\21\3\2\4\3\2\62;\4\2C\\c|\2o\2\3\3\2\2\2\2\5\3\2\2\2\2\7\3\2\2\2"+
		"\2\r\3\2\2\2\2\17\3\2\2\2\2\21\3\2\2\2\2\23\3\2\2\2\2\25\3\2\2\2\2\27"+
		"\3\2\2\2\2\31\3\2\2\2\2\33\3\2\2\2\2\35\3\2\2\2\2\37\3\2\2\2\2!\3\2\2"+
		"\2\2#\3\2\2\2\3%\3\2\2\2\5)\3\2\2\2\7.\3\2\2\2\t\64\3\2\2\2\13\66\3\2"+
		"\2\2\r9\3\2\2\2\17>\3\2\2\2\21B\3\2\2\2\23D\3\2\2\2\25F\3\2\2\2\27H\3"+
		"\2\2\2\31J\3\2\2\2\33L\3\2\2\2\35N\3\2\2\2\37P\3\2\2\2!R\3\2\2\2#`\3\2"+
		"\2\2%&\7\"\2\2&\'\3\2\2\2\'(\b\2\2\2(\4\3\2\2\2)*\7\13\2\2*+\3\2\2\2+"+
		",\b\3\2\2,\6\3\2\2\2-/\7\17\2\2.-\3\2\2\2./\3\2\2\2/\60\3\2\2\2\60\61"+
		"\7\f\2\2\61\62\3\2\2\2\62\63\b\4\2\2\63\b\3\2\2\2\64\65\t\2\2\2\65\n\3"+
		"\2\2\2\66\67\t\3\2\2\67\f\3\2\2\28:\5\t\5\298\3\2\2\2:;\3\2\2\2;9\3\2"+
		"\2\2;<\3\2\2\2<\16\3\2\2\2=?\5\13\6\2>=\3\2\2\2?@\3\2\2\2@>\3\2\2\2@A"+
		"\3\2\2\2A\20\3\2\2\2BC\7*\2\2C\22\3\2\2\2DE\7+\2\2E\24\3\2\2\2FG\7=\2"+
		"\2G\26\3\2\2\2HI\7.\2\2I\30\3\2\2\2JK\7-\2\2K\32\3\2\2\2LM\7/\2\2M\34"+
		"\3\2\2\2NO\7,\2\2O\36\3\2\2\2PQ\7?\2\2Q \3\2\2\2RS\7\61\2\2ST\7,\2\2T"+
		"X\3\2\2\2UW\13\2\2\2VU\3\2\2\2WZ\3\2\2\2XY\3\2\2\2XV\3\2\2\2Y[\3\2\2\2"+
		"ZX\3\2\2\2[\\\7,\2\2\\]\7\61\2\2]^\3\2\2\2^_\b\21\2\2_\"\3\2\2\2`a\7\61"+
		"\2\2ab\7\61\2\2bf\3\2\2\2ce\13\2\2\2dc\3\2\2\2eh\3\2\2\2fg\3\2\2\2fd\3"+
		"\2\2\2gi\3\2\2\2hf\3\2\2\2ij\5\7\4\2jk\3\2\2\2kl\b\22\2\2l$\3\2\2\2\b"+
		"\2.;@Xf\3\b\2\2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}