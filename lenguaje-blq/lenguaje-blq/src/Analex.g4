lexer grammar Analex;

BLOQUE:'BLOQUE';
FBLOQUE:'FBLOQUE';

fragment LETRA:[a-zA-Z];
fragment DIGITO:[0-9];

BLANCO:' ' -> skip;
TAB:'\t'-> skip;
NLINEA:'\r'?'\n' -> skip;

VAR: LETRA(LETRA|NUMERO)*;
NUMERO:(DIGITO);

ASIG:'=';

MAS:'+';
MENOS:'-';
POR:'*';
DIV:'/';


PA:'(';
PC:')';

PyC:';';
COMA:',';

COMENTARIO_BLOQUE : '/*' .*? '*/' -> skip ;
COMENTARIO_LINEA : '//' .*? NLINEA -> skip ;