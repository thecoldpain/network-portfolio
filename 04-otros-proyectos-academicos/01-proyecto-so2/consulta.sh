case $opc in
           1)  read -p "ventas de un combo concretadas en el MES:" MES 
		read -p "el combo de la venta es :" COMB
           cant_mes=$(grep /$MES/ lista_de_pedidos.txt/ egrep -c ":$COMB:[0-9]+:[0-9]+$")       

;;
		
		2) read -p "el telefono del cliente es:" CEL
			for T in $(egrep ":$CEL:$[0-9]+:[0-9]+:[0-9]+$" lista_de_pedidos.txt | cut -f7 -d:)
			do
			TOTAL=$(($TOTAL+$T))
			done
			echo el total es $TOTAL
;;

3) read -p "el telefono del cliente es:" CLIENTE
			 egrep :$CLIENTE:[0-9]+:[0-9]$ | column -tx -s:
				([0-9]+){3}$

;;

			4) read -p "ventas concretadas por el usuario: " USUARIO | read -p "en el MES:" MES 
           vent_mes=$(grep /$MES/ lista_de_pedidos.txt | egrep -c ":$USUARIO:[0-9]+:[0-9]+$")       

;;
			5) read -p "la ventas del usuario que se mostrara es:" USUARIO
		egrep -c ^[0-9]+:[0-9]+/[0-9]+/[0-9]+:$USUARIO: lista_de_pedidos.txt 
;;
esac
done		