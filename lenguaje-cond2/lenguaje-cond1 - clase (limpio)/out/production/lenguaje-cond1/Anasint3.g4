(global) memoria de variables


programa : PROGRAMA variables instrucciones EOF ;
   
variables : VARIABLES (lista_vars)? PUNTOYCOMA;
   
lista_vars : VAR COMA lista_vars {añadir a memoria (VAR,0)}
           | VAR  {añadir a memoria (VAR,0)}
           ;

instrucciones : INSTRUCCIONES {cent=SI INTERPRETAR}(lista_instrs[cent])? ;
   
lista_instrs[cent] : cent_nuevo=instruccion[cent] (lista_instrs[cent_nuevo])? ;
   
instruccion[cent] dev cent_nuevo : asignacion[cent] {cent_nuevo=cent}
            | condicional[cent] {cent_nuevo=cent}
            | ruptura {cent_nuevo=NO INTERPRETAR}
            | impresion[cent] {cent_nuevo=cent}
            ;

asignacion[cent] : VAR ASIG v=expr PUNTOYCOMA;
                {   si cent==SI INTERPRETAR entonces
                        actualizar en memoria VAR con valor v
                    fsi
                }

ruptura : RUPTURA PUNTOYCOMA ;

impresion[cent] : MOSTRAR PARENTESISABIERTO vs=vars PARENTESISCERRADO PUNTOYCOMA ;
                {   si cent==SI INTERPRETAR entonces
                        imprimo por pantalla cada variable de vs con su valor
                        (consultando en memoria)
                    fsi
                }

vars dev vs: VAR COMA vs2=vars {añadir VAR y vs2 a vs}
    | VAR {añadir VAR a vs}
    ;


condicional[cent] :  SI PARENTESISABIERTO v=condicion PARENTESISCERRADO ENTONCES
                  {   si cent==NO INTERPRETAR entonces
                         cent_si=NO INTERPRETAR
                         cent_sino=NO INTERPRETAR
                      sino
                         si v==cierto entonces
                            cent_si=SÍ INTERPRETAR
                            cent_sino=NO INTERPRETAR
                         sino
                            cent_si=NO INTERPRETAR
                            cent_sino=SÍ INTERPRETAR
                         fsi
                      fsi
                  }
                  lista_instrs[cent_si] (alternativa[cent_sino])?
               FINSI;
   
alternativa[cent] : SINO lista_instrs[cent] ;

condicion dev v: v1=expr MAYOR v2=expr {v=v1>v2}         #Mayor
          | v1=expr MENOR v2=expr    {v=v1<v2}     #Menor
          | v1=expr IGUAL v2=expr     {v=v1==v2}    #Igual
          | v1=expr DISTINTO v2=expr   {v=v1!=v2}   #Distinto
          | v1=expr MAYORIGUAL v2=expr {v=v1>=v2}   #MayorIgual
          | v1=expr MENORIGUAL v2=expr  {v=v1<=v2}  #MenorIgual
          ;

expr dev v: v1=expr MAS v2=expr  {v=v1+v2}  #Mas
     | v1=expr MENOS v2=expr {v=v1-v2} #Menos
     | v1=expr POR v2=expr   {v=v1*v2} #Por
     | VAR  {v=valor de VAR en memoria}           #Var
     | NUM  {v=interpretar NUM}          #Num
     | PARENTESISABIERTO v=expr PARENTESISCERRADO  #ParExp
     ;