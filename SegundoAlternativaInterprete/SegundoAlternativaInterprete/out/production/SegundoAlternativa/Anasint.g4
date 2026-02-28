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
          | expresion_entera IGUAL expresion_entera         #Igual
          | expresion_entera DISTINTO expresion_entera      #Distinto
          | expresion_entera MAYORIGUAL expresion_entera    #MayorIgual
          | expresion_entera MENORIGUAL expresion_entera    #MenorIgual
          ;


expresion: expresion_entera | expresion_lista;

expresion_entera: expresion_entera MAS expresion_entera    #Mas
     | expresion_entera MENOS expresion_entera  #Menos
     | expresion_entera POR expresion_entera    #Por
     | IDENT              #Var
     | NUM              #Num
     | PARENTESISABIERTO expresion_entera PARENTESISCERRADO  #ParExp
     | IDENT CORCHETEABIERTO expresion_entera CORCHETECERRADO #ElementoLista
     ;

expresion_lista:  CORCHETEABIERTO (expresiones)? CORCHETECERRADO
| PARENTESISABIERTO expresion_lista PARENTESISCERRADO
| IDENT;

expresiones: expresion_entera (COMA expresiones)?;
