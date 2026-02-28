// Generated from C:/Users/manue/OneDrive - UNIVERSIDAD DE SEVILLA/0_PL/Laboratorio/Tema3/lenguaje-lexchange/src\Analex.g4 by ANTLR 4.10.1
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
		ESQUEMA=1, FUENTE=2, DESTINO=3, DATOS=4, RESTRICCIONES=5, IMPLICA=6, VAR=7, 
		BTF=8, NUMERO=9, IDENT=10, PA=11, PC=12, PyC=13, COMA=14, COM=15;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"ESQUEMA", "FUENTE", "DESTINO", "DATOS", "RESTRICCIONES", "IMPLICA", 
			"VAR", "NL", "DIGITO", "LETRA", "BTF", "NUMERO", "IDENT", "PA", "PC", 
			"PyC", "COMA", "COM"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'ESQUEMA'", "'FUENTE'", "'DESTINO'", "'DATOS'", "'RESTRICCIONES'", 
			"'implica'", "'VAR'", null, null, null, "'('", "')'", "';'", "','"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "ESQUEMA", "FUENTE", "DESTINO", "DATOS", "RESTRICCIONES", "IMPLICA", 
			"VAR", "BTF", "NUMERO", "IDENT", "PA", "PC", "PyC", "COMA", "COM"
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
		"\u0004\u0000\u000f\u008d\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0007\u0003\u0007^\b\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\b\u0001\b\u0001\t\u0001\t\u0001\n\u0001\n\u0003\nh\b\n\u0001\n"+
		"\u0001\n\u0001\u000b\u0004\u000bm\b\u000b\u000b\u000b\f\u000bn\u0001\f"+
		"\u0001\f\u0001\f\u0005\ft\b\f\n\f\f\fw\t\f\u0001\r\u0001\r\u0001\u000e"+
		"\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0005\u0011\u0085\b\u0011\n\u0011"+
		"\f\u0011\u0088\t\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0086\u0000\u0012\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004"+
		"\t\u0005\u000b\u0006\r\u0007\u000f\u0000\u0011\u0000\u0013\u0000\u0015"+
		"\b\u0017\t\u0019\n\u001b\u000b\u001d\f\u001f\r!\u000e#\u000f\u0001\u0000"+
		"\u0003\u0001\u000009\u0002\u0000AZaz\u0002\u0000\t\t  \u008f\u0000\u0001"+
		"\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005"+
		"\u0001\u0000\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001"+
		"\u0000\u0000\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000"+
		"\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000"+
		"\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b\u0001\u0000"+
		"\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f\u0001\u0000"+
		"\u0000\u0000\u0000!\u0001\u0000\u0000\u0000\u0000#\u0001\u0000\u0000\u0000"+
		"\u0001%\u0001\u0000\u0000\u0000\u0003-\u0001\u0000\u0000\u0000\u00054"+
		"\u0001\u0000\u0000\u0000\u0007<\u0001\u0000\u0000\u0000\tB\u0001\u0000"+
		"\u0000\u0000\u000bP\u0001\u0000\u0000\u0000\rX\u0001\u0000\u0000\u0000"+
		"\u000f]\u0001\u0000\u0000\u0000\u0011a\u0001\u0000\u0000\u0000\u0013c"+
		"\u0001\u0000\u0000\u0000\u0015g\u0001\u0000\u0000\u0000\u0017l\u0001\u0000"+
		"\u0000\u0000\u0019p\u0001\u0000\u0000\u0000\u001bx\u0001\u0000\u0000\u0000"+
		"\u001dz\u0001\u0000\u0000\u0000\u001f|\u0001\u0000\u0000\u0000!~\u0001"+
		"\u0000\u0000\u0000#\u0080\u0001\u0000\u0000\u0000%&\u0005E\u0000\u0000"+
		"&\'\u0005S\u0000\u0000\'(\u0005Q\u0000\u0000()\u0005U\u0000\u0000)*\u0005"+
		"E\u0000\u0000*+\u0005M\u0000\u0000+,\u0005A\u0000\u0000,\u0002\u0001\u0000"+
		"\u0000\u0000-.\u0005F\u0000\u0000./\u0005U\u0000\u0000/0\u0005E\u0000"+
		"\u000001\u0005N\u0000\u000012\u0005T\u0000\u000023\u0005E\u0000\u0000"+
		"3\u0004\u0001\u0000\u0000\u000045\u0005D\u0000\u000056\u0005E\u0000\u0000"+
		"67\u0005S\u0000\u000078\u0005T\u0000\u000089\u0005I\u0000\u00009:\u0005"+
		"N\u0000\u0000:;\u0005O\u0000\u0000;\u0006\u0001\u0000\u0000\u0000<=\u0005"+
		"D\u0000\u0000=>\u0005A\u0000\u0000>?\u0005T\u0000\u0000?@\u0005O\u0000"+
		"\u0000@A\u0005S\u0000\u0000A\b\u0001\u0000\u0000\u0000BC\u0005R\u0000"+
		"\u0000CD\u0005E\u0000\u0000DE\u0005S\u0000\u0000EF\u0005T\u0000\u0000"+
		"FG\u0005R\u0000\u0000GH\u0005I\u0000\u0000HI\u0005C\u0000\u0000IJ\u0005"+
		"C\u0000\u0000JK\u0005I\u0000\u0000KL\u0005O\u0000\u0000LM\u0005N\u0000"+
		"\u0000MN\u0005E\u0000\u0000NO\u0005S\u0000\u0000O\n\u0001\u0000\u0000"+
		"\u0000PQ\u0005i\u0000\u0000QR\u0005m\u0000\u0000RS\u0005p\u0000\u0000"+
		"ST\u0005l\u0000\u0000TU\u0005i\u0000\u0000UV\u0005c\u0000\u0000VW\u0005"+
		"a\u0000\u0000W\f\u0001\u0000\u0000\u0000XY\u0005V\u0000\u0000YZ\u0005"+
		"A\u0000\u0000Z[\u0005R\u0000\u0000[\u000e\u0001\u0000\u0000\u0000\\^\u0005"+
		"\r\u0000\u0000]\\\u0001\u0000\u0000\u0000]^\u0001\u0000\u0000\u0000^_"+
		"\u0001\u0000\u0000\u0000_`\u0005\n\u0000\u0000`\u0010\u0001\u0000\u0000"+
		"\u0000ab\u0007\u0000\u0000\u0000b\u0012\u0001\u0000\u0000\u0000cd\u0007"+
		"\u0001\u0000\u0000d\u0014\u0001\u0000\u0000\u0000eh\u0007\u0002\u0000"+
		"\u0000fh\u0003\u000f\u0007\u0000ge\u0001\u0000\u0000\u0000gf\u0001\u0000"+
		"\u0000\u0000hi\u0001\u0000\u0000\u0000ij\u0006\n\u0000\u0000j\u0016\u0001"+
		"\u0000\u0000\u0000km\u0003\u0011\b\u0000lk\u0001\u0000\u0000\u0000mn\u0001"+
		"\u0000\u0000\u0000nl\u0001\u0000\u0000\u0000no\u0001\u0000\u0000\u0000"+
		"o\u0018\u0001\u0000\u0000\u0000pu\u0003\u0013\t\u0000qt\u0003\u0013\t"+
		"\u0000rt\u0003\u0011\b\u0000sq\u0001\u0000\u0000\u0000sr\u0001\u0000\u0000"+
		"\u0000tw\u0001\u0000\u0000\u0000us\u0001\u0000\u0000\u0000uv\u0001\u0000"+
		"\u0000\u0000v\u001a\u0001\u0000\u0000\u0000wu\u0001\u0000\u0000\u0000"+
		"xy\u0005(\u0000\u0000y\u001c\u0001\u0000\u0000\u0000z{\u0005)\u0000\u0000"+
		"{\u001e\u0001\u0000\u0000\u0000|}\u0005;\u0000\u0000} \u0001\u0000\u0000"+
		"\u0000~\u007f\u0005,\u0000\u0000\u007f\"\u0001\u0000\u0000\u0000\u0080"+
		"\u0081\u0005/\u0000\u0000\u0081\u0082\u0005/\u0000\u0000\u0082\u0086\u0001"+
		"\u0000\u0000\u0000\u0083\u0085\t\u0000\u0000\u0000\u0084\u0083\u0001\u0000"+
		"\u0000\u0000\u0085\u0088\u0001\u0000\u0000\u0000\u0086\u0087\u0001\u0000"+
		"\u0000\u0000\u0086\u0084\u0001\u0000\u0000\u0000\u0087\u0089\u0001\u0000"+
		"\u0000\u0000\u0088\u0086\u0001\u0000\u0000\u0000\u0089\u008a\u0003\u000f"+
		"\u0007\u0000\u008a\u008b\u0001\u0000\u0000\u0000\u008b\u008c\u0006\u0011"+
		"\u0000\u0000\u008c$\u0001\u0000\u0000\u0000\u0007\u0000]gnsu\u0086\u0001"+
		"\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}