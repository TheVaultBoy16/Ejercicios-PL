// Generated from C:/Users/manue/OneDrive - UNIVERSIDAD DE SEVILLA/0_PL/Teoría/4_lenguaje-lf/src/sintactico\Analex.g4 by ANTLR 4.10.1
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
	static { RuntimeMetaData.checkVersion("4.10.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		BLANCO=1, TABULADOR=2, FIN_LINEA=3, VARIABLES=4, INSTRUCCIONES=5, EVAL=6, 
		DEF=7, NUMERO=8, VAR=9, PA=10, PC=11, PyC=12, COMA=13, MAS=14, MENOS=15, 
		POR=16, COMENTARIO_BLOQUE=17, COMENTARIO_LINEA=18;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"BLANCO", "TABULADOR", "FIN_LINEA", "DIGITO", "LETRA", "VARIABLES", "INSTRUCCIONES", 
			"EVAL", "DEF", "NUMERO", "VAR", "PA", "PC", "PyC", "COMA", "MAS", "MENOS", 
			"POR", "COMENTARIO_BLOQUE", "COMENTARIO_LINEA"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "' '", "'\\t'", null, "'VARIABLES'", "'INSTRUCCIONES'", "'EVAL'", 
			"'DEF'", null, null, "'('", "')'", "';'", "','", "'+'", "'-'", "'*'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "BLANCO", "TABULADOR", "FIN_LINEA", "VARIABLES", "INSTRUCCIONES", 
			"EVAL", "DEF", "NUMERO", "VAR", "PA", "PC", "PyC", "COMA", "MAS", "MENOS", 
			"POR", "COMENTARIO_BLOQUE", "COMENTARIO_LINEA"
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
		"\u0004\u0000\u0012\u0096\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0002\u0003\u00023\b\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\t\u0003\t_\b\t\u0001\t\u0004\tb\b\t\u000b\t\f\tc\u0001"+
		"\n\u0001\n\u0001\n\u0005\ni\b\n\n\n\f\nl\t\n\u0001\u000b\u0001\u000b\u0001"+
		"\f\u0001\f\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f"+
		"\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0005\u0012\u0080\b\u0012\n\u0012\f\u0012\u0083"+
		"\t\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0005\u0013\u008e\b\u0013\n"+
		"\u0013\f\u0013\u0091\t\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0002\u0081\u008f\u0000\u0014\u0001\u0001\u0003\u0002\u0005\u0003"+
		"\u0007\u0000\t\u0000\u000b\u0004\r\u0005\u000f\u0006\u0011\u0007\u0013"+
		"\b\u0015\t\u0017\n\u0019\u000b\u001b\f\u001d\r\u001f\u000e!\u000f#\u0010"+
		"%\u0011\'\u0012\u0001\u0000\u0002\u0001\u000009\u0001\u0000az\u009a\u0000"+
		"\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000"+
		"\u0005\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000"+
		"\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000\u0000\u0000\u0011"+
		"\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015"+
		"\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000\u0000\u0000\u0019"+
		"\u0001\u0000\u0000\u0000\u0000\u001b\u0001\u0000\u0000\u0000\u0000\u001d"+
		"\u0001\u0000\u0000\u0000\u0000\u001f\u0001\u0000\u0000\u0000\u0000!\u0001"+
		"\u0000\u0000\u0000\u0000#\u0001\u0000\u0000\u0000\u0000%\u0001\u0000\u0000"+
		"\u0000\u0000\'\u0001\u0000\u0000\u0000\u0001)\u0001\u0000\u0000\u0000"+
		"\u0003-\u0001\u0000\u0000\u0000\u00052\u0001\u0000\u0000\u0000\u00078"+
		"\u0001\u0000\u0000\u0000\t:\u0001\u0000\u0000\u0000\u000b<\u0001\u0000"+
		"\u0000\u0000\rF\u0001\u0000\u0000\u0000\u000fT\u0001\u0000\u0000\u0000"+
		"\u0011Y\u0001\u0000\u0000\u0000\u0013^\u0001\u0000\u0000\u0000\u0015e"+
		"\u0001\u0000\u0000\u0000\u0017m\u0001\u0000\u0000\u0000\u0019o\u0001\u0000"+
		"\u0000\u0000\u001bq\u0001\u0000\u0000\u0000\u001ds\u0001\u0000\u0000\u0000"+
		"\u001fu\u0001\u0000\u0000\u0000!w\u0001\u0000\u0000\u0000#y\u0001\u0000"+
		"\u0000\u0000%{\u0001\u0000\u0000\u0000\'\u0089\u0001\u0000\u0000\u0000"+
		")*\u0005 \u0000\u0000*+\u0001\u0000\u0000\u0000+,\u0006\u0000\u0000\u0000"+
		",\u0002\u0001\u0000\u0000\u0000-.\u0005\t\u0000\u0000./\u0001\u0000\u0000"+
		"\u0000/0\u0006\u0001\u0000\u00000\u0004\u0001\u0000\u0000\u000013\u0005"+
		"\r\u0000\u000021\u0001\u0000\u0000\u000023\u0001\u0000\u0000\u000034\u0001"+
		"\u0000\u0000\u000045\u0005\n\u0000\u000056\u0001\u0000\u0000\u000067\u0006"+
		"\u0002\u0000\u00007\u0006\u0001\u0000\u0000\u000089\u0007\u0000\u0000"+
		"\u00009\b\u0001\u0000\u0000\u0000:;\u0007\u0001\u0000\u0000;\n\u0001\u0000"+
		"\u0000\u0000<=\u0005V\u0000\u0000=>\u0005A\u0000\u0000>?\u0005R\u0000"+
		"\u0000?@\u0005I\u0000\u0000@A\u0005A\u0000\u0000AB\u0005B\u0000\u0000"+
		"BC\u0005L\u0000\u0000CD\u0005E\u0000\u0000DE\u0005S\u0000\u0000E\f\u0001"+
		"\u0000\u0000\u0000FG\u0005I\u0000\u0000GH\u0005N\u0000\u0000HI\u0005S"+
		"\u0000\u0000IJ\u0005T\u0000\u0000JK\u0005R\u0000\u0000KL\u0005U\u0000"+
		"\u0000LM\u0005C\u0000\u0000MN\u0005C\u0000\u0000NO\u0005I\u0000\u0000"+
		"OP\u0005O\u0000\u0000PQ\u0005N\u0000\u0000QR\u0005E\u0000\u0000RS\u0005"+
		"S\u0000\u0000S\u000e\u0001\u0000\u0000\u0000TU\u0005E\u0000\u0000UV\u0005"+
		"V\u0000\u0000VW\u0005A\u0000\u0000WX\u0005L\u0000\u0000X\u0010\u0001\u0000"+
		"\u0000\u0000YZ\u0005D\u0000\u0000Z[\u0005E\u0000\u0000[\\\u0005F\u0000"+
		"\u0000\\\u0012\u0001\u0000\u0000\u0000]_\u0005-\u0000\u0000^]\u0001\u0000"+
		"\u0000\u0000^_\u0001\u0000\u0000\u0000_a\u0001\u0000\u0000\u0000`b\u0003"+
		"\u0007\u0003\u0000a`\u0001\u0000\u0000\u0000bc\u0001\u0000\u0000\u0000"+
		"ca\u0001\u0000\u0000\u0000cd\u0001\u0000\u0000\u0000d\u0014\u0001\u0000"+
		"\u0000\u0000ej\u0003\t\u0004\u0000fi\u0003\t\u0004\u0000gi\u0003\u0007"+
		"\u0003\u0000hf\u0001\u0000\u0000\u0000hg\u0001\u0000\u0000\u0000il\u0001"+
		"\u0000\u0000\u0000jh\u0001\u0000\u0000\u0000jk\u0001\u0000\u0000\u0000"+
		"k\u0016\u0001\u0000\u0000\u0000lj\u0001\u0000\u0000\u0000mn\u0005(\u0000"+
		"\u0000n\u0018\u0001\u0000\u0000\u0000op\u0005)\u0000\u0000p\u001a\u0001"+
		"\u0000\u0000\u0000qr\u0005;\u0000\u0000r\u001c\u0001\u0000\u0000\u0000"+
		"st\u0005,\u0000\u0000t\u001e\u0001\u0000\u0000\u0000uv\u0005+\u0000\u0000"+
		"v \u0001\u0000\u0000\u0000wx\u0005-\u0000\u0000x\"\u0001\u0000\u0000\u0000"+
		"yz\u0005*\u0000\u0000z$\u0001\u0000\u0000\u0000{|\u0005/\u0000\u0000|"+
		"}\u0005*\u0000\u0000}\u0081\u0001\u0000\u0000\u0000~\u0080\t\u0000\u0000"+
		"\u0000\u007f~\u0001\u0000\u0000\u0000\u0080\u0083\u0001\u0000\u0000\u0000"+
		"\u0081\u0082\u0001\u0000\u0000\u0000\u0081\u007f\u0001\u0000\u0000\u0000"+
		"\u0082\u0084\u0001\u0000\u0000\u0000\u0083\u0081\u0001\u0000\u0000\u0000"+
		"\u0084\u0085\u0005*\u0000\u0000\u0085\u0086\u0005/\u0000\u0000\u0086\u0087"+
		"\u0001\u0000\u0000\u0000\u0087\u0088\u0006\u0012\u0000\u0000\u0088&\u0001"+
		"\u0000\u0000\u0000\u0089\u008a\u0005/\u0000\u0000\u008a\u008b\u0005/\u0000"+
		"\u0000\u008b\u008f\u0001\u0000\u0000\u0000\u008c\u008e\t\u0000\u0000\u0000"+
		"\u008d\u008c\u0001\u0000\u0000\u0000\u008e\u0091\u0001\u0000\u0000\u0000"+
		"\u008f\u0090\u0001\u0000\u0000\u0000\u008f\u008d\u0001\u0000\u0000\u0000"+
		"\u0090\u0092\u0001\u0000\u0000\u0000\u0091\u008f\u0001\u0000\u0000\u0000"+
		"\u0092\u0093\u0003\u0005\u0002\u0000\u0093\u0094\u0001\u0000\u0000\u0000"+
		"\u0094\u0095\u0006\u0013\u0000\u0000\u0095(\u0001\u0000\u0000\u0000\b"+
		"\u00002^chj\u0081\u008f\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}