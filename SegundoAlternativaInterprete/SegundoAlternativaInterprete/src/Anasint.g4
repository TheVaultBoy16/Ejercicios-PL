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
   
instruccion : asignacion
            | condicional
            | impresion
            ;

asignacion : IDENT (indice)? ASIG expresion PUNTOYCOMA;

indice: CORCHETEABIERTO expresion_entera CORCHETECERRADO;

condicional :  SI PARENTESISABIERTO condicion PARENTESISCERRADO ENTONCES
                  lista_instrs
               FINSI;

impresion : MOSTRAR PARENTESISABIERTO vars PARENTESISCERRADO PUNTOYCOMA ;

   
condicion : expresion_entera MAYOR expresion_entera         #Mayor
          | expresion_entera MENOR expresion_entera         #Menor
          ;


expresion: expresion_entera | expresion_lista;

expresion_entera: expresion_entera MAS expresion_entera    #Mas
     | expresion_entera MENOS expresion_entera  #Menos
     | IDENT              #Var
     | NUM              #Num
     | IDENT CORCHETEABIERTO expresion_entera CORCHETECERRADO #ElemLista
     ;

expresion_lista:  CORCHETEABIERTO (expresiones)? CORCHETECERRADO;

expresiones: expresion_entera (COMA expresiones)?;
