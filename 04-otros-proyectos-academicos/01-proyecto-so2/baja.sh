#!/bin/bash
read COD
if grep -q "^$COD:" lista_de_pedidos.txt
then
grep -v "^$COD:" lista_de_pedidos.txt > tmp
echo se borro el registro $COD
mv tmp lista_de_pedidos.txt
else
echo error
fi

