// Analizador léxico de programa LF
lexer grammar Analex;

BLANCO: ' ' ->skip;
TABULADOR: '\t'->skip;
FIN_LINEA: '\r'?'\n' ->skip;

fragment DIGITO: [0-9];
fragment LETRA:[a-zA-Z];

NUMERO : DIGITO+;
IDENT : LETRA+;
PARENTESISABIERTO : '(';
PARENTESISCERRADO : ')';
PUNTOYCOMA : ';';
COMA : ',';
MAS : '+';
MENOS : '-';
POR : '*';
ASIG: '=';

COMENTARIO_BLOQUE : '/*' .*? '*/' -> skip ;
COMENTARIO_LINEA : '//' .*? FIN_LINEA -> skip ;