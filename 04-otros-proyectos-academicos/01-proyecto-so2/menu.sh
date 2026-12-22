#!bin/bash
opc=0
while [ $opc -ne 5 ] ; do

clear	

echo "1.ingresar un nuevo pedido"
echo "2.dar de baja un pedido"
echo "3.consulatar un pedido"
echo "4.modificar un pedido"
echo "5.salir"
echo
read -p "seleccione una opcion: " opc

case $opc in 
	1)clear
		bash alta.sh  
                sleep 1
		;;

	2)clear
		bash baja.sh
			sleep 1
			;;		
		3)clear
			bash consulta.sh
			sleep 1
			;;
  		4)clear
			bash modificacion.sh
				sleep 1
				;;	
esac

done

