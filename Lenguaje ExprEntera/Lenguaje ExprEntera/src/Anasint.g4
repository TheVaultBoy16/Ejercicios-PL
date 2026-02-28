parser grammar Anasint;
options{
    tokenVocab=Analex;
}

programa: expresiones EOF;

expresiones: expresion PYC
    | expresion PYC expresiones
    ;

expresion:  NUMERO
            | VARIABLE
            | expresion MAS expresion
            | expresion MENOS expresion
            | expresion POR expresion
            | expresion DIV expresion
            | PARENTESISABIERTO expresion PARENTESISCERRADO
            ;