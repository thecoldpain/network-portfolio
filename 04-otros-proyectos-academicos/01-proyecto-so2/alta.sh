#!/bin/bash

LCOMBOS=lista_de_combos.txt


while true
do	
read -p "ingrese el telefono del cliente: " CEL
if echo $CEL | egrep -x "09[0-9]{7}" 
then
echo telefono de cliente ingresado
break
else
echo " ERROR ingrese un numero de 9 cifras"
fi
done

	
while true
do 
read -p "ingrese el codigo del combo: " COMB 
if grep -q "^#$COMB " lista_de_combos.txt
then
echo codigo de combo ingresado
PRECIO=$(grep "^#$COMB " lista_de_combos.txt | cut -c76-78)
break
else 
echo ingrese un codigo valido de combo de 3 cifras ejemplo : "200"
fi
done


while true
do
read -p "ingrese cantidad: " CANT
if echo $CANT | egrep -x "[1-9]|[12][0-9]"
then
echo ha sido registrado su pedido
break
else
echo "la variable no puede quedar vacia"
fi
done

COD=$(cat num.txt)
grep  $COMB lista_de_combos.txt | cut -c76-78  
TOTAL=$[$CANT*$PRECIO]
echo $COD:$DIA:$(date +%H:%M-%d/%m/%y):$USER:$CEL:$COMB:$CANT:$TOTAL >>  lista_de_pedidos.txt
COD=$[$COD+1]
echo $COD > num.txt
