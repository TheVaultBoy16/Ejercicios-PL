lexer grammar Analex;

VARIABLES: 'VARIABLES';
INSTRUCCIONES:'INSTRUCCIONES';
IDENT: ('a'..'z'|'A'..'Z')+;
NUMERO:('0'..'9')+;
ASIG: '=';
MAS: '+';
MENOS: '-';
POR: '*';
DIV: '/';
COMA:',';
PUNTOYCOMA:';';
PARENTESISABIERTO:'(';
PARENTESISCERRADO:')';
BT:('\t'|' ') ->skip;
FL:'\r'?'\n' ->skip;
COM: '//' (.)*? FL ->skip;