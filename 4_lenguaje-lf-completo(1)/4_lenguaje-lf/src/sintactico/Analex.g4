// Analizador léxico de programa LF
lexer grammar Analex;

BLANCO: ' ' ->skip;
TABULADOR: '\t'->skip;
FIN_LINEA: '\r'?'\n' ->skip;

fragment DIGITO: [0-9];
fragment LETRA:[a-z];

VARIABLES: 'VARIABLES';
INSTRUCCIONES: 'INSTRUCCIONES';
EVAL: 'EVAL';
DEF: 'DEF';

NUMERO : ('-')?DIGITO+;
VAR : LETRA(LETRA|DIGITO)*;
PA : '(';
PC : ')';
PyC : ';';
COMA : ',';
MAS : '+';
MENOS : '-';
POR : '*';

COMENTARIO_BLOQUE : '/*' .*? '*/' -> skip ;
COMENTARIO_LINEA : '//' .*? FIN_LINEA -> skip ;