lexer grammar Analex;

ESQUEMA:'ESQUEMA';
FUENTE:'FUENTE';
DESTINO:'DESTINO';
DATOS:'DATOS';
RESTRICCIONES:'RESTRICCIONES';
IMPLICA:'implica';
VAR:'VAR';

fragment NL: '\r'?'\n';
fragment DIGITO : [0-9];
fragment LETRA : [a-zA-Z];

BTF: (' '|'\t'|NL) ->skip;
NUMERO : (DIGITO)+  ;
IDENT : LETRA(LETRA|DIGITO)*;
PA : '(';
PC : ')';
PyC : ';';
COMA : ',';

COM: '//' (.)*? NL ->skip;