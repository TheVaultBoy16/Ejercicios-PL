parser grammar Anasint2;
options{
    tokenVocab=Analex2;
}

programa: inicializacion_variables expresiones EOF;

inicializacion_variables:
    inicializacion_variable
    | inicializacion_variable inicializacion_variables;

inicializacion_variable:
    VARIABLE IGUAL NUMERO PYC;

expresiones:
    expresion PYC
    | expresion PYC expresiones;

//expresion:  NUMERO
//            | VARIABLE
//            | expresion MAS expresion
//            | expresion MENOS expresion
//            | expresion POR expresion
//            | expresion DIV expresion
//            | PARENTESISABIERTO expresion PARENTESISCERRADO
//            | MENOS expresion
//            ;


expresion: expresion1 (MAS|MENOS) expresion
    | expresion1;

expresion1: expresion2 (POR|DIV) expresion1
    | expresion2;

expresion2:
    NUMERO
    | VARIABLE
    | PARENTESISABIERTO expresion PARENTESISCERRADO
    | MENOS expresion;