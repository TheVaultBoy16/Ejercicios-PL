// Generated from C:/Users/profesor/IdeaProjects/Lenguaje ExprEntera/src/Analex2.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class Analex2 extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		BLANCO=1, TABULADOR=2, SALTO_LINEA=3, NUMERO=4, VARIABLE=5, PARENTESISABIERTO=6, 
		PARENTESISCERRADO=7, MAS=8, MENOS=9, POR=10, DIV=11, PYC=12, IGUAL=13, 
		COMENTARIO_BLOQUE=14, COMENTARIO_LINEA=15;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"BLANCO", "TABULADOR", "SALTO_LINEA", "DIGITO", "LETRA", "NUMERO", "VARIABLE", 
			"PARENTESISABIERTO", "PARENTESISCERRADO", "MAS", "MENOS", "POR", "DIV", 
			"PYC", "IGUAL", "COMENTARIO_BLOQUE", "COMENTARIO_LINEA"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "' '", "'\\t'", null, null, null, "'('", "')'", "'+'", "'-'", "'*'", 
			"'/'", "';'", "'='"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "BLANCO", "TABULADOR", "SALTO_LINEA", "NUMERO", "VARIABLE", "PARENTESISABIERTO", 
			"PARENTESISCERRADO", "MAS", "MENOS", "POR", "DIV", "PYC", "IGUAL", "COMENTARIO_BLOQUE", 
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


	public Analex2(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Analex2.g4"; }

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
		"\u0004\u0000\u000fq\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002"+
		"\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0002\u0003\u0002-\b\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0003"+
		"\u00058\b\u0005\u0001\u0005\u0004\u0005;\b\u0005\u000b\u0005\f\u0005<"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006B\b\u0006\n\u0006\f\u0006"+
		"E\t\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001"+
		"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001"+
		"\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0005"+
		"\u000f[\b\u000f\n\u000f\f\u000f^\t\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0005\u0010i\b\u0010\n\u0010\f\u0010l\t\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0002\\j\u0000\u0011\u0001\u0001\u0003"+
		"\u0002\u0005\u0003\u0007\u0000\t\u0000\u000b\u0004\r\u0005\u000f\u0006"+
		"\u0011\u0007\u0013\b\u0015\t\u0017\n\u0019\u000b\u001b\f\u001d\r\u001f"+
		"\u000e!\u000f\u0001\u0000\u0002\u0001\u000009\u0002\u0000AZazu\u0000\u0001"+
		"\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005"+
		"\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001"+
		"\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000\u0000\u0000\u0011\u0001"+
		"\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015\u0001"+
		"\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000\u0000\u0000\u0019\u0001"+
		"\u0000\u0000\u0000\u0000\u001b\u0001\u0000\u0000\u0000\u0000\u001d\u0001"+
		"\u0000\u0000\u0000\u0000\u001f\u0001\u0000\u0000\u0000\u0000!\u0001\u0000"+
		"\u0000\u0000\u0001#\u0001\u0000\u0000\u0000\u0003\'\u0001\u0000\u0000"+
		"\u0000\u0005,\u0001\u0000\u0000\u0000\u00072\u0001\u0000\u0000\u0000\t"+
		"4\u0001\u0000\u0000\u0000\u000b7\u0001\u0000\u0000\u0000\r>\u0001\u0000"+
		"\u0000\u0000\u000fF\u0001\u0000\u0000\u0000\u0011H\u0001\u0000\u0000\u0000"+
		"\u0013J\u0001\u0000\u0000\u0000\u0015L\u0001\u0000\u0000\u0000\u0017N"+
		"\u0001\u0000\u0000\u0000\u0019P\u0001\u0000\u0000\u0000\u001bR\u0001\u0000"+
		"\u0000\u0000\u001dT\u0001\u0000\u0000\u0000\u001fV\u0001\u0000\u0000\u0000"+
		"!d\u0001\u0000\u0000\u0000#$\u0005 \u0000\u0000$%\u0001\u0000\u0000\u0000"+
		"%&\u0006\u0000\u0000\u0000&\u0002\u0001\u0000\u0000\u0000\'(\u0005\t\u0000"+
		"\u0000()\u0001\u0000\u0000\u0000)*\u0006\u0001\u0000\u0000*\u0004\u0001"+
		"\u0000\u0000\u0000+-\u0005\r\u0000\u0000,+\u0001\u0000\u0000\u0000,-\u0001"+
		"\u0000\u0000\u0000-.\u0001\u0000\u0000\u0000./\u0005\n\u0000\u0000/0\u0001"+
		"\u0000\u0000\u000001\u0006\u0002\u0000\u00001\u0006\u0001\u0000\u0000"+
		"\u000023\u0007\u0000\u0000\u00003\b\u0001\u0000\u0000\u000045\u0007\u0001"+
		"\u0000\u00005\n\u0001\u0000\u0000\u000068\u0005-\u0000\u000076\u0001\u0000"+
		"\u0000\u000078\u0001\u0000\u0000\u00008:\u0001\u0000\u0000\u00009;\u0003"+
		"\u0007\u0003\u0000:9\u0001\u0000\u0000\u0000;<\u0001\u0000\u0000\u0000"+
		"<:\u0001\u0000\u0000\u0000<=\u0001\u0000\u0000\u0000=\f\u0001\u0000\u0000"+
		"\u0000>C\u0003\t\u0004\u0000?B\u0003\t\u0004\u0000@B\u0003\u000b\u0005"+
		"\u0000A?\u0001\u0000\u0000\u0000A@\u0001\u0000\u0000\u0000BE\u0001\u0000"+
		"\u0000\u0000CA\u0001\u0000\u0000\u0000CD\u0001\u0000\u0000\u0000D\u000e"+
		"\u0001\u0000\u0000\u0000EC\u0001\u0000\u0000\u0000FG\u0005(\u0000\u0000"+
		"G\u0010\u0001\u0000\u0000\u0000HI\u0005)\u0000\u0000I\u0012\u0001\u0000"+
		"\u0000\u0000JK\u0005+\u0000\u0000K\u0014\u0001\u0000\u0000\u0000LM\u0005"+
		"-\u0000\u0000M\u0016\u0001\u0000\u0000\u0000NO\u0005*\u0000\u0000O\u0018"+
		"\u0001\u0000\u0000\u0000PQ\u0005/\u0000\u0000Q\u001a\u0001\u0000\u0000"+
		"\u0000RS\u0005;\u0000\u0000S\u001c\u0001\u0000\u0000\u0000TU\u0005=\u0000"+
		"\u0000U\u001e\u0001\u0000\u0000\u0000VW\u0005/\u0000\u0000WX\u0005*\u0000"+
		"\u0000X\\\u0001\u0000\u0000\u0000Y[\t\u0000\u0000\u0000ZY\u0001\u0000"+
		"\u0000\u0000[^\u0001\u0000\u0000\u0000\\]\u0001\u0000\u0000\u0000\\Z\u0001"+
		"\u0000\u0000\u0000]_\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000\u0000"+
		"_`\u0005*\u0000\u0000`a\u0005/\u0000\u0000ab\u0001\u0000\u0000\u0000b"+
		"c\u0006\u000f\u0000\u0000c \u0001\u0000\u0000\u0000de\u0005/\u0000\u0000"+
		"ef\u0005/\u0000\u0000fj\u0001\u0000\u0000\u0000gi\t\u0000\u0000\u0000"+
		"hg\u0001\u0000\u0000\u0000il\u0001\u0000\u0000\u0000jk\u0001\u0000\u0000"+
		"\u0000jh\u0001\u0000\u0000\u0000km\u0001\u0000\u0000\u0000lj\u0001\u0000"+
		"\u0000\u0000mn\u0003\u0005\u0002\u0000no\u0001\u0000\u0000\u0000op\u0006"+
		"\u0010\u0000\u0000p\"\u0001\u0000\u0000\u0000\b\u0000,7<AC\\j\u0001\u0006"+
		"\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}