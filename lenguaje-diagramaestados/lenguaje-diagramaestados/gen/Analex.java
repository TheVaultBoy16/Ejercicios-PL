// Generated from C:/Users/manue/OneDrive - UNIVERSIDAD DE SEVILLA/0_PL/Laboratorio/Tema4/lenguaje-diagramaestados - corregidoporFrancisco\Analex.g4 by ANTLR 4.10.1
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
		DIAGRAMA=1, VARIABLES=2, ESTADOS=3, INICIAL=4, TRANSICIONES=5, SEPARADORES=6, 
		COM=7, IDENT=8, NUMERO=9, Y=10, O=11, MAYOR=12, MENOR=13, MAYORIGUAL=14, 
		MENORIGUAL=15, NO=16, IGUAL=17, ASIG=18, DISTINTO=19, PARENTESISABIERTO=20, 
		PARENTESISCERRADO=21, PUNTOYCOMA=22;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"DIAGRAMA", "VARIABLES", "ESTADOS", "INICIAL", "TRANSICIONES", "NUEVALINEA", 
			"DIGITO", "LETRA", "SEPARADORES", "COM", "IDENT", "NUMERO", "Y", "O", 
			"MAYOR", "MENOR", "MAYORIGUAL", "MENORIGUAL", "NO", "IGUAL", "ASIG", 
			"DISTINTO", "PARENTESISABIERTO", "PARENTESISCERRADO", "PUNTOYCOMA"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'DIAGRAMA'", "'VARIABLES'", "'ESTADOS'", "'INICIAL'", "'TRANSICIONES'", 
			null, null, null, null, "'&&'", "'||'", "'>'", "'<'", "'>='", "'<='", 
			"'!'", "'=='", "'='", "'!='", "'('", "')'", "';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "DIAGRAMA", "VARIABLES", "ESTADOS", "INICIAL", "TRANSICIONES", 
			"SEPARADORES", "COM", "IDENT", "NUMERO", "Y", "O", "MAYOR", "MENOR", 
			"MAYORIGUAL", "MENORIGUAL", "NO", "IGUAL", "ASIG", "DISTINTO", "PARENTESISABIERTO", 
			"PARENTESISCERRADO", "PUNTOYCOMA"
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
		"\u0004\u0000\u0016\u00ac\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014"+
		"\u0002\u0015\u0007\u0015\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017"+
		"\u0002\u0018\u0007\u0018\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0005\u0003\u0005e\b\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001"+
		"\b\u0003\bo\b\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0005"+
		"\tw\b\t\n\t\f\tz\t\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0005\n\u0083\b\n\n\n\f\n\u0086\t\n\u0001\u000b\u0004\u000b\u0089\b"+
		"\u000b\u000b\u000b\f\u000b\u008a\u0001\f\u0001\f\u0001\f\u0001\r\u0001"+
		"\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0012"+
		"\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0017"+
		"\u0001\u0017\u0001\u0018\u0001\u0018\u0001x\u0000\u0019\u0001\u0001\u0003"+
		"\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0000\r\u0000\u000f\u0000"+
		"\u0011\u0006\u0013\u0007\u0015\b\u0017\t\u0019\n\u001b\u000b\u001d\f\u001f"+
		"\r!\u000e#\u000f%\u0010\'\u0011)\u0012+\u0013-\u0014/\u00151\u0016\u0001"+
		"\u0000\u0003\u0001\u000009\u0002\u0000AZaz\u0002\u0000\t\t  \u00ae\u0000"+
		"\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000"+
		"\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000"+
		"\t\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013"+
		"\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017"+
		"\u0001\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b"+
		"\u0001\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f"+
		"\u0001\u0000\u0000\u0000\u0000!\u0001\u0000\u0000\u0000\u0000#\u0001\u0000"+
		"\u0000\u0000\u0000%\u0001\u0000\u0000\u0000\u0000\'\u0001\u0000\u0000"+
		"\u0000\u0000)\u0001\u0000\u0000\u0000\u0000+\u0001\u0000\u0000\u0000\u0000"+
		"-\u0001\u0000\u0000\u0000\u0000/\u0001\u0000\u0000\u0000\u00001\u0001"+
		"\u0000\u0000\u0000\u00013\u0001\u0000\u0000\u0000\u0003<\u0001\u0000\u0000"+
		"\u0000\u0005F\u0001\u0000\u0000\u0000\u0007N\u0001\u0000\u0000\u0000\t"+
		"V\u0001\u0000\u0000\u0000\u000bd\u0001\u0000\u0000\u0000\rh\u0001\u0000"+
		"\u0000\u0000\u000fj\u0001\u0000\u0000\u0000\u0011n\u0001\u0000\u0000\u0000"+
		"\u0013r\u0001\u0000\u0000\u0000\u0015\u007f\u0001\u0000\u0000\u0000\u0017"+
		"\u0088\u0001\u0000\u0000\u0000\u0019\u008c\u0001\u0000\u0000\u0000\u001b"+
		"\u008f\u0001\u0000\u0000\u0000\u001d\u0092\u0001\u0000\u0000\u0000\u001f"+
		"\u0094\u0001\u0000\u0000\u0000!\u0096\u0001\u0000\u0000\u0000#\u0099\u0001"+
		"\u0000\u0000\u0000%\u009c\u0001\u0000\u0000\u0000\'\u009e\u0001\u0000"+
		"\u0000\u0000)\u00a1\u0001\u0000\u0000\u0000+\u00a3\u0001\u0000\u0000\u0000"+
		"-\u00a6\u0001\u0000\u0000\u0000/\u00a8\u0001\u0000\u0000\u00001\u00aa"+
		"\u0001\u0000\u0000\u000034\u0005D\u0000\u000045\u0005I\u0000\u000056\u0005"+
		"A\u0000\u000067\u0005G\u0000\u000078\u0005R\u0000\u000089\u0005A\u0000"+
		"\u00009:\u0005M\u0000\u0000:;\u0005A\u0000\u0000;\u0002\u0001\u0000\u0000"+
		"\u0000<=\u0005V\u0000\u0000=>\u0005A\u0000\u0000>?\u0005R\u0000\u0000"+
		"?@\u0005I\u0000\u0000@A\u0005A\u0000\u0000AB\u0005B\u0000\u0000BC\u0005"+
		"L\u0000\u0000CD\u0005E\u0000\u0000DE\u0005S\u0000\u0000E\u0004\u0001\u0000"+
		"\u0000\u0000FG\u0005E\u0000\u0000GH\u0005S\u0000\u0000HI\u0005T\u0000"+
		"\u0000IJ\u0005A\u0000\u0000JK\u0005D\u0000\u0000KL\u0005O\u0000\u0000"+
		"LM\u0005S\u0000\u0000M\u0006\u0001\u0000\u0000\u0000NO\u0005I\u0000\u0000"+
		"OP\u0005N\u0000\u0000PQ\u0005I\u0000\u0000QR\u0005C\u0000\u0000RS\u0005"+
		"I\u0000\u0000ST\u0005A\u0000\u0000TU\u0005L\u0000\u0000U\b\u0001\u0000"+
		"\u0000\u0000VW\u0005T\u0000\u0000WX\u0005R\u0000\u0000XY\u0005A\u0000"+
		"\u0000YZ\u0005N\u0000\u0000Z[\u0005S\u0000\u0000[\\\u0005I\u0000\u0000"+
		"\\]\u0005C\u0000\u0000]^\u0005I\u0000\u0000^_\u0005O\u0000\u0000_`\u0005"+
		"N\u0000\u0000`a\u0005E\u0000\u0000ab\u0005S\u0000\u0000b\n\u0001\u0000"+
		"\u0000\u0000ce\u0005\r\u0000\u0000dc\u0001\u0000\u0000\u0000de\u0001\u0000"+
		"\u0000\u0000ef\u0001\u0000\u0000\u0000fg\u0005\n\u0000\u0000g\f\u0001"+
		"\u0000\u0000\u0000hi\u0007\u0000\u0000\u0000i\u000e\u0001\u0000\u0000"+
		"\u0000jk\u0007\u0001\u0000\u0000k\u0010\u0001\u0000\u0000\u0000lo\u0007"+
		"\u0002\u0000\u0000mo\u0003\u000b\u0005\u0000nl\u0001\u0000\u0000\u0000"+
		"nm\u0001\u0000\u0000\u0000op\u0001\u0000\u0000\u0000pq\u0006\b\u0000\u0000"+
		"q\u0012\u0001\u0000\u0000\u0000rs\u0005/\u0000\u0000st\u0005/\u0000\u0000"+
		"tx\u0001\u0000\u0000\u0000uw\t\u0000\u0000\u0000vu\u0001\u0000\u0000\u0000"+
		"wz\u0001\u0000\u0000\u0000xy\u0001\u0000\u0000\u0000xv\u0001\u0000\u0000"+
		"\u0000y{\u0001\u0000\u0000\u0000zx\u0001\u0000\u0000\u0000{|\u0003\u000b"+
		"\u0005\u0000|}\u0001\u0000\u0000\u0000}~\u0006\t\u0000\u0000~\u0014\u0001"+
		"\u0000\u0000\u0000\u007f\u0084\u0003\u000f\u0007\u0000\u0080\u0083\u0003"+
		"\u000f\u0007\u0000\u0081\u0083\u0003\r\u0006\u0000\u0082\u0080\u0001\u0000"+
		"\u0000\u0000\u0082\u0081\u0001\u0000\u0000\u0000\u0083\u0086\u0001\u0000"+
		"\u0000\u0000\u0084\u0082\u0001\u0000\u0000\u0000\u0084\u0085\u0001\u0000"+
		"\u0000\u0000\u0085\u0016\u0001\u0000\u0000\u0000\u0086\u0084\u0001\u0000"+
		"\u0000\u0000\u0087\u0089\u0003\r\u0006\u0000\u0088\u0087\u0001\u0000\u0000"+
		"\u0000\u0089\u008a\u0001\u0000\u0000\u0000\u008a\u0088\u0001\u0000\u0000"+
		"\u0000\u008a\u008b\u0001\u0000\u0000\u0000\u008b\u0018\u0001\u0000\u0000"+
		"\u0000\u008c\u008d\u0005&\u0000\u0000\u008d\u008e\u0005&\u0000\u0000\u008e"+
		"\u001a\u0001\u0000\u0000\u0000\u008f\u0090\u0005|\u0000\u0000\u0090\u0091"+
		"\u0005|\u0000\u0000\u0091\u001c\u0001\u0000\u0000\u0000\u0092\u0093\u0005"+
		">\u0000\u0000\u0093\u001e\u0001\u0000\u0000\u0000\u0094\u0095\u0005<\u0000"+
		"\u0000\u0095 \u0001\u0000\u0000\u0000\u0096\u0097\u0005>\u0000\u0000\u0097"+
		"\u0098\u0005=\u0000\u0000\u0098\"\u0001\u0000\u0000\u0000\u0099\u009a"+
		"\u0005<\u0000\u0000\u009a\u009b\u0005=\u0000\u0000\u009b$\u0001\u0000"+
		"\u0000\u0000\u009c\u009d\u0005!\u0000\u0000\u009d&\u0001\u0000\u0000\u0000"+
		"\u009e\u009f\u0005=\u0000\u0000\u009f\u00a0\u0005=\u0000\u0000\u00a0("+
		"\u0001\u0000\u0000\u0000\u00a1\u00a2\u0005=\u0000\u0000\u00a2*\u0001\u0000"+
		"\u0000\u0000\u00a3\u00a4\u0005!\u0000\u0000\u00a4\u00a5\u0005=\u0000\u0000"+
		"\u00a5,\u0001\u0000\u0000\u0000\u00a6\u00a7\u0005(\u0000\u0000\u00a7."+
		"\u0001\u0000\u0000\u0000\u00a8\u00a9\u0005)\u0000\u0000\u00a90\u0001\u0000"+
		"\u0000\u0000\u00aa\u00ab\u0005;\u0000\u0000\u00ab2\u0001\u0000\u0000\u0000"+
		"\u0007\u0000dnx\u0082\u0084\u008a\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}