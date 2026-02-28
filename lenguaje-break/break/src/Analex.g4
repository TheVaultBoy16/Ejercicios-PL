lexer grammar Analex;

OR : 'or';
AND: 'and';
TRUE : 'true';
FALSE : 'false';
BREAK : 'break';
WHILE : 'while';
IF : 'if';

fragment FINLINEA : '\r'?'\n'  ;
fragment LETRA : 'a'..'z'|'A'..'Z'      ;
fragment DIGITO : '0'..'9'              ;
BLANCO_TABULADOR_FINLINEA : (' '|'\t'|FINLINEA)->skip ;

IDENT : (LETRA)(LETRA|DIGITO)* ;
NUMERO : (DIGITO)+ ;
PA : '(' ;
PC : ')' ;
LLA : '{' ;
LLC : '}' ;
ASIG : '=' ;
MAS : '+';
MENOS : '-';
POR: '*';
DIV : '/';
IGUAL : '==';
MAYOR : '>';
MAYORIGUAL : '>=';
DISTINTO : '<>';
MENOR : '<';
MENORIGUAL : '<=';
PyC: ';';

COM: '//' (.)*? FINLINEA ->skip;