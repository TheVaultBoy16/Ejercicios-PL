parser grammar Anasint;
options{
	tokenVocab=Analex;
}

programa : PROGRAMA variables instrucciones EOF ;

variables : VARIABLES (decl_vars)*;

tipo: LIST | INT;

decl_vars : tipo vars PUNTOYCOMA;

vars : IDENT COMA vars
     | IDENT
     ;

instrucciones : INSTRUCCIONES (lista_instrs)? ;

lista_instrs : instruccion (lista_instrs)? ;

instruccion : asignacion | impresion
            ;

asignacion : IDENT ASIG expresion PUNTOYCOMA;


impresion : MOSTRAR PARENTESISABIERTO vars PARENTESISCERRADO PUNTOYCOMA;


expresion: expresion_entera | expresion_lista;

expresion_entera: expresion_entera MAS expresion_entera    #Mas
     | expresion_entera MENOS expresion_entera  #Menos
     | IDENT              #Var
     | NUM              #Num
     ;

expresion_lista:  CORCHETEABIERTO (expresiones)? CORCHETECERRADO;

expresiones: expresion (COMA expresiones)?;

