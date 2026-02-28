// Generated from C:/Docencia/PL/PL2022-23/Laboratorio/Tema3/lenguaje-blq/src\Analex.g4 by ANTLR 4.8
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
		BLOQUE=1, FBLOQUE=2, BLANCO=3, TAB=4, NLINEA=5, VAR=6, NUMERO=7, ASIG=8, 
		MAS=9, MENOS=10, POR=11, DIV=12, PA=13, PC=14, PyC=15, COMA=16, COMENTARIO_BLOQUE=17, 
		COMENTARIO_LINEA=18;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"BLOQUE", "FBLOQUE", "LETRA", "DIGITO", "BLANCO", "TAB", "NLINEA", "VAR", 
			"NUMERO", "ASIG", "MAS", "MENOS", "POR", "DIV", "PA", "PC", "PyC", "COMA", 
			"COMENTARIO_BLOQUE", "COMENTARIO_LINEA"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'BLOQUE'", "'FBLOQUE'", "' '", "'\t'", null, null, null, "'='", 
			"'+'", "'-'", "'*'", "'/'", "'('", "')'", "';'", "','"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "BLOQUE", "FBLOQUE", "BLANCO", "TAB", "NLINEA", "VAR", "NUMERO", 
			"ASIG", "MAS", "MENOS", "POR", "DIV", "PA", "PC", "PyC", "COMA", "COMENTARIO_BLOQUE", 
			"COMENTARIO_LINEA"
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
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\2\24\u0084\b\1\4\2"+
		"\t\2\4\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4"+
		"\13\t\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22"+
		"\t\22\4\23\t\23\4\24\t\24\4\25\t\25\3\2\3\2\3\2\3\2\3\2\3\2\3\2\3\3\3"+
		"\3\3\3\3\3\3\3\3\3\3\3\3\3\3\4\3\4\3\5\3\5\3\6\3\6\3\6\3\6\3\7\3\7\3\7"+
		"\3\7\3\b\5\bH\n\b\3\b\3\b\3\b\3\b\3\t\3\t\3\t\7\tQ\n\t\f\t\16\tT\13\t"+
		"\3\n\3\n\3\13\3\13\3\f\3\f\3\r\3\r\3\16\3\16\3\17\3\17\3\20\3\20\3\21"+
		"\3\21\3\22\3\22\3\23\3\23\3\24\3\24\3\24\3\24\7\24n\n\24\f\24\16\24q\13"+
		"\24\3\24\3\24\3\24\3\24\3\24\3\25\3\25\3\25\3\25\7\25|\n\25\f\25\16\25"+
		"\177\13\25\3\25\3\25\3\25\3\25\4o}\2\26\3\3\5\4\7\2\t\2\13\5\r\6\17\7"+
		"\21\b\23\t\25\n\27\13\31\f\33\r\35\16\37\17!\20#\21%\22\'\23)\24\3\2\4"+
		"\4\2C\\c|\3\2\62;\2\u0086\2\3\3\2\2\2\2\5\3\2\2\2\2\13\3\2\2\2\2\r\3\2"+
		"\2\2\2\17\3\2\2\2\2\21\3\2\2\2\2\23\3\2\2\2\2\25\3\2\2\2\2\27\3\2\2\2"+
		"\2\31\3\2\2\2\2\33\3\2\2\2\2\35\3\2\2\2\2\37\3\2\2\2\2!\3\2\2\2\2#\3\2"+
		"\2\2\2%\3\2\2\2\2\'\3\2\2\2\2)\3\2\2\2\3+\3\2\2\2\5\62\3\2\2\2\7:\3\2"+
		"\2\2\t<\3\2\2\2\13>\3\2\2\2\rB\3\2\2\2\17G\3\2\2\2\21M\3\2\2\2\23U\3\2"+
		"\2\2\25W\3\2\2\2\27Y\3\2\2\2\31[\3\2\2\2\33]\3\2\2\2\35_\3\2\2\2\37a\3"+
		"\2\2\2!c\3\2\2\2#e\3\2\2\2%g\3\2\2\2\'i\3\2\2\2)w\3\2\2\2+,\7D\2\2,-\7"+
		"N\2\2-.\7Q\2\2./\7S\2\2/\60\7W\2\2\60\61\7G\2\2\61\4\3\2\2\2\62\63\7H"+
		"\2\2\63\64\7D\2\2\64\65\7N\2\2\65\66\7Q\2\2\66\67\7S\2\2\678\7W\2\289"+
		"\7G\2\29\6\3\2\2\2:;\t\2\2\2;\b\3\2\2\2<=\t\3\2\2=\n\3\2\2\2>?\7\"\2\2"+
		"?@\3\2\2\2@A\b\6\2\2A\f\3\2\2\2BC\7\13\2\2CD\3\2\2\2DE\b\7\2\2E\16\3\2"+
		"\2\2FH\7\17\2\2GF\3\2\2\2GH\3\2\2\2HI\3\2\2\2IJ\7\f\2\2JK\3\2\2\2KL\b"+
		"\b\2\2L\20\3\2\2\2MR\5\7\4\2NQ\5\7\4\2OQ\5\23\n\2PN\3\2\2\2PO\3\2\2\2"+
		"QT\3\2\2\2RP\3\2\2\2RS\3\2\2\2S\22\3\2\2\2TR\3\2\2\2UV\5\t\5\2V\24\3\2"+
		"\2\2WX\7?\2\2X\26\3\2\2\2YZ\7-\2\2Z\30\3\2\2\2[\\\7/\2\2\\\32\3\2\2\2"+
		"]^\7,\2\2^\34\3\2\2\2_`\7\61\2\2`\36\3\2\2\2ab\7*\2\2b \3\2\2\2cd\7+\2"+
		"\2d\"\3\2\2\2ef\7=\2\2f$\3\2\2\2gh\7.\2\2h&\3\2\2\2ij\7\61\2\2jk\7,\2"+
		"\2ko\3\2\2\2ln\13\2\2\2ml\3\2\2\2nq\3\2\2\2op\3\2\2\2om\3\2\2\2pr\3\2"+
		"\2\2qo\3\2\2\2rs\7,\2\2st\7\61\2\2tu\3\2\2\2uv\b\24\2\2v(\3\2\2\2wx\7"+
		"\61\2\2xy\7\61\2\2y}\3\2\2\2z|\13\2\2\2{z\3\2\2\2|\177\3\2\2\2}~\3\2\2"+
		"\2}{\3\2\2\2~\u0080\3\2\2\2\177}\3\2\2\2\u0080\u0081\5\17\b\2\u0081\u0082"+
		"\3\2\2\2\u0082\u0083\b\25\2\2\u0083*\3\2\2\2\b\2GPRo}\3\b\2\2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}