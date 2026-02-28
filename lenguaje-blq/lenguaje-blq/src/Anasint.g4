parser grammar Anasint;
options{
	tokenVocab=Analex;
}

programa: bloque EOF ;

bloque: BLOQUE variables instrucciones FBLOQUE ;
      
variables: vars PyC ;
         
vars: VAR COMA vars
    | VAR
    ;
             
instrucciones: (asignacion | bloque)*   ;
             
asignacion: VAR ASIG expr PyC ;
                       
expr: expr (MAS|MENOS|POR|DIV) expr
     | NUMERO
     | VAR
     | PA expr PC
     ; 