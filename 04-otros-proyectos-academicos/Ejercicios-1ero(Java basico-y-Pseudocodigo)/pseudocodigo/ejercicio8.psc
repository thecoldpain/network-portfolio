Algoritmo ejercicio8
	definir nombre Como Caracter
	definir sexo Como Caracter
	definir edad Como Entero
	escribir " bienvenido cual es su nombre ?"
	Leer nombre
	Escribir  "cual es su sexo?, masculino o femenino?"
	leer sexo
	Si sexo = "masculino" Entonces
		Escribir "cual es su edad?"
		leer edad
		si edad >= 18 Entonces
			Escribir " debe realizar servicio militar"
		SiNo
			escribir " no debe realizar servicio militar" 
		fin si
	SiNo
		escribir " no debe realizar servicio militar"
	Fin Si 
FinAlgoritmo
