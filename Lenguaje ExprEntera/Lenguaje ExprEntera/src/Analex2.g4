lexer grammar Analex2;

BLANCO: ' ' -> skip;
TABULADOR: '\t' -> skip;
SALTO_LINEA: '\r'?'\n' -> skip;

fragment DIGITO: [0-9];
fragment LETRA: [a-zA-Z];

NUMERO: ('-')?DIGITO+;
VARIABLE: LETRA (LETRA|NUMERO)*;

PARENTESISABIERTO: '(';
PARENTESISCERRADO: ')';
MAS: '+';
MENOS: '-';
POR: '*';
DIV: '/';
PYC: ';';
IGUAL: '=';

COMENTARIO_BLOQUE: '/*' .*? '*/' -> skip;
COMENTARIO_LINEA: '//' .*? SALTO_LINEA -> skip;