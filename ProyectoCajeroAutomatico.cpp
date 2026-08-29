#include <stdio.h>
#include <string.h>
#include <conio.h>
#include <stdlib.h>
#include <ctype.h>

//--------------Arrancamos con los arreglos, todo unificado---------------------------------
char ids [5][10] = {"0001", "0002", "0003","0004","0005"}; //Ids de los clientes del banco
char pines [5][10] = {"1111", "2222", "3333","4444","5555"}; //Pin de los clientes del banco
char nombres [5][20] = {"William", "Edgar", "Paula","Juan","Ana"}; //Nombre de los clientes del banco
float saldos [5] = {1000.0, 21000.0, 3054154.0,2000.0,500.0}; //Saldo que tienen los clientes en la cuenta
float infoRetiros[50]; //Arreglo que almacena la cantidad de depositos realizada 
float infoDepositos [50]; //Arreglo que almacena la cantidad de retiros realizada 
float saldoCajero = 1000000.0; //Saldo total que tiene el cajero 
float limiteRetiro = 500000; //Monto maximo de retiro que puede realizar un usuario
int guardar1 = 0; //Variable que recorre el arreglo de los depositos
int guardar2 = 0;//Variable que recorre el arreglo de los retiros

//-----------Prototipos de las funciones-----------------------------------------
	void menuCliente(float *saldo); //Se necesita para que funcione el menú del cliente
	void menuAdministrador(); //Se necesita para que funcion el menú del ADMINISTRADOR




//---------------------Esta es la funcion para el control del clietne---------------------------------
void menuCliente(float *saldo)
{
int intentos = 3; //Se define la variable que controla la cantidad de intentos
char opcionTexto [10];
int opcion; //Declaración de opcion del menú como entero
float monto; //Declaración del monto como flotante


do // Inicio del ciclo
{
intentos = 3; //Variable que vuelve a darle los 3 intentos al usuario
system("cls");
//Menú que va a observar el cliennte
printf("Bienvenido, digite la opcion que desea ejecutar: \n\n");
//opcines que tiene y puede que digitar el cliente
		printf("1. Consulta de saldo\n");
        printf("2. Deposito de efectivo\n");
        printf("3. Retiro de efectivo\n");
        printf("4. Cerrar sesion\n\n");
        printf("Seleccione una opcion: ");
        scanf("%9s", opcionTexto);
 //Ciclo para verificar que tome una opcion del 1 al 4       
 if(strlen(opcionTexto) != 1 || !isdigit(opcionTexto[0])) //Esto lo que hace es mostrar un error si el usuario ingresa alguna letra o simbolo ("#,$,%,&)
        {
            printf("\nError: solo puede ingresar numeros del 1 al 4.");
            printf("\n\nPresione ENTER para continuar...");
            getch();
            continue; //Se salta el resto del codigo y vuelve a ejecutar el Do
        }


        opcion = opcionTexto[0] - '0';  //Esta operacion devuelve un numero entero, puede ser 1,2,3 o 4. Ya que '0' equivale a 48, '1' --> 49, '2' --> 50, '3' --> 51 y '4' --> 52


        if(opcion < 1 || opcion > 4) //Esto lo que hace es limitar al ususario a que ingrese un numero que este entre las opciones osea 1,2,3 o 4
        {
            printf("\nOpcion invalida.");
            printf("\n\nPresione ENTER para continuar...");
            getch();
            continue; //Se salta el resto del codigo y vuelve a ejecutar el Do
        }

//Este Switch ejecuta la opcion que el usuario digito
        switch(opcion)
        {
// Si la opcion es 1 le imprime el saldo actual
            case 1:
				
                system("cls");
                printf("Su saldo actual es: %.2f\n", *saldo);
                printf("\n\nPresione ENTER para continuar...");
                getch();

                break;


// Si la opcion es 2 le imprime el monto a depositar 
            case 2:
            	//Este do-while lo que hace es controlar el numero de intentos erroneos durante un deposito.Posibles errores: 1.Si se ingresa una letra o simbolo. 2.Si ingresa un # < 0  o # = 0
					do {
					    system("cls");
					    printf("Ingrese el monto a depositar: "); //Solicita al ususario que ingrese el monto a depositar
					
					    if (scanf("%f", &monto) != 1) { //Esta parte del código sirve para validar que el usuario ingrese un número decimal (float). el scanf devuelve un 1 si el valor es correcto y un cero si es incorrecto
					        printf("\nError: Debe ingresar solo numeros.");
					        intentos--;  //Decrementa el valor de la variable intentos
					
					        while (getchar() != '\n'); // Limpiar el búfer
					
					        printf("\nIntento %d de 3", intentos);
					        printf("\n\nPresione ENTER para continuar..."); 
					        getch();
					    }
					    else if (monto <= 0) {
					        printf("\nError: El monto debe ser mayor que 0.\n");
					        intentos--;
					        printf("Intento %d de 3", intentos);
					        printf("\n\nPresione ENTER para continuar..."); 
					        getch();
					    }
					
					} while ((monto <= 0 || getchar() != '\n') && intentos > 0);  //La condicion para que siga preguntando que ingrese el monto a depositar si el usuario se equivoco. La cantidad de veces que pregunta es segun la cantidad de intentos
					
					if(intentos > 0){
						infoDepositos[guardar1] = monto; //guarda los depositos de los clientes en un arreglo
						guardar1++; //Aumenta la variable guardar1 para recorrer las posiciones del arreglo y asi se puedan ir guardando los dineros depositados
						*saldo += monto; 
						saldoCajero += monto;
						printf("\nDeposito realizado correctamente.\n"); 
						printf("Nuevo saldo: %.2f\n", *saldo); 
						printf("\n\nPresione ENTER para continuar..."); 
						getch();
					}

				
            break;



// Si la opcion es 3 puede retirar dinero
            case 3:
            	do{
				
					    system("cls");
					    printf("Ingrese el monto a retirar: ");
					
					    if (scanf("%f", &monto) != 1) {
					        printf("\nError: Debe ingresar solo numeros.");
					        intentos--;
					
					        while (getchar() != '\n'); // Limpiar el búfer
					
					        printf("\nIntento %d de 3", intentos);
					        printf("\n\nPresione ENTER para continuar..."); 
					        getch();
					        continue;
					    }
					    else if (monto <= 0) {
							        printf("\nError: El monto debe ser mayor que 0.\n");
							        intentos--;
							        printf("Intento %d de 3", intentos);
							        printf("\n\nPresione ENTER para continuar..."); 
							        getch();
					      
					    }else  if(monto > *saldo){
                   			 		printf("\nFondos insuficientes.\n");
					      		    intentos--;
					                printf("Intento %d de 3", intentos);
                   			 		printf("\n\nPresione enter para continuar..."); 
                   			 		getch();
                   			 		
               			 }else if(monto > limiteRetiro){
                   			 		printf("\nEl maximo de retiros es de 500 000.\n");
					      		    intentos--;
					                printf("Intento %d de 3", intentos);
                   			 		printf("\n\nPresione ENTER para continuar..."); 
                   			 		getch();
									               			 		               			 	
						}else if(monto > saldoCajero){
									intentos--;
									printf("\nError cajero sin fondos.\n");
									printf("Intento %d de 3", intentos);
									printf("\n\nPresione ENTER para continuar..."); 
									getch();									
						}

				} while ((monto > saldoCajero || monto > limiteRetiro || monto <= 0 || monto > *saldo || getchar() != '\n') && intentos > 0);
				
					if(intentos > 0){
						infoRetiros[guardar2] = monto; //guarda los depositos de los clientes en un arreglo
						guardar2++; //Aumenta la variable guardar2 para recorrer las posiciones del arreglo y asi se puedan ir guardando los montos retirados
						*saldo -= monto; 
						saldoCajero -= monto;
						printf("\nRetiro realizado correctamente.\n"); 
						printf("Nuevo saldo: %.2f\n", *saldo); 
						printf("\n\nPresione ENTER para continuar..."); 
						getch();						
					}   
            break;

// Si la opcion es 4 cierra la sesión
            case 4:

                printf("\nSesion cerrada.");
				printf("\n\nPresione ENTER para continuar...");
                getch();

            break;


        }


    }while(opcion != 4);
}
//-----------------------ACA TERMINA LA FUNCION DEL CLIENTE------------------------------------------





//---------------------Esta es la funcion principal---------------------------------
int main()
{

    char pinIngresado[20]; //Declaración del Pin
    char IDIngresado[20]; //Declaración del Id
    int cliente; //Declaración de cliente como entero
	int i;

    while(1)
    {
    	cliente = -1;

        system("cls");

//Menú principal, este es el primer menú que observara el usuario
        printf("----------- CAJERO AUTOMATICO ATM ---------\n\n");


        printf("Ingrese su numero de ID: ");

        scanf("%19s", IDIngresado);

        printf("Ingrese su PIN: ");

        scanf("%19s", pinIngresado);
        if(strcmp(IDIngresado, "admin") == 0 && //Id para ingresar como Administrador
   strcmp(pinIngresado, "1234") == 0) //Pin administrador
{
    menuAdministrador();
    continue;
}
        
        for(i = 0; i < 5; i++)
        {
        	if(strcmp(IDIngresado, ids[i])== 0 &&
			   strcmp(pinIngresado, pines[i])== 0)
			   {
			   	cliente = i;
			   	break; // Se sale del bucle for para que no siga haciendo iteraciones
			   }
		}
		if(cliente != -1)
		{
			printf("\nBienvenido %s\n", nombres[cliente]);
			printf("\nPresione ENTER para continuar...");
			getch();
			
			menuCliente(&saldos[cliente]);
		}
		else
		{
			printf("\nID o Pin Incorrectos \n");
			printf("\nPresione ENTER para continuar...");
			getch(); 
		}
    }


    return 0; 
}

//-----------------------ACA TERMINA LA FUNCION PRINCIPAL------------------------------------------




//---------------------Esta es la funcion para el control del administrador---------------------------------
void menuAdministrador(){

	float sumaDepositos = 0; //Variable que almacena el valor total de depositos realizados
	float sumaRetiros = 0;  //Variable que almacena el valor total de retiros realizados
    int opcion; //Variable que controla el Switch
    int i;
    char opcionTexto[10];

    do
    {
        system("cls");
//Este es el menú que solo el administrador puede observar 
        printf("----- MENU ADMINISTRADOR -----\n\n");
        printf("1. Ver todos los clientes\n");
        printf("2. Cerrar sesion\n\n");
        printf("Seleccione una opcion: ");

        scanf("%9s", opcionTexto);

        if(strlen(opcionTexto) != 1 || !isdigit(opcionTexto[0])) //Esto lo que hace es mostrar un error si el usuario ingresa alguna letra o simbolo ("#,$,%,&)
        {
            printf("\nError: solo puede ingresar numeros.");
            printf("\n\nPresione ENTER para continuar...");
            getch();
            continue;
        }

        opcion = opcionTexto[0] - '0'; //Esta operacion devuelve un numero entero, puede ser 1 o 2

        if(opcion < 1 || opcion > 2) //Esto lo que hace es limitar al ususario a que ingrese un numero que este entre las opciones osea 1 y 2
        {
            printf("\nOpcion invalida.");
            printf("\n\nPresione ENTER para continuar...");
            getch();
            continue;
        }
//Switch que evalua la opcion que digita el administrador
        switch(opcion){
		        
		        case 1:
					system("cls");
					printf("\n******** LISTA DE LOS CLIENTES ********\n\n");
					printf("+------+----------------+---------------+\n");
					printf("| ID   | Nombre         | Saldo         |\n");
					printf("+------+----------------+---------------+\n");
					
					sumaDepositos = 0;
					sumaRetiros = 0;
					
					for(i = 0; i < 5; i++){		
					        printf("| %-4s | %-14s | %13.2f |\n",
					               ids[i],
					               nombres[i],
					               saldos[i]);
					}
					for(i = 0; i < guardar1; i++){
					       	sumaDepositos += infoDepositos[i];
					}
					for(i = 0; i < guardar2; i++){
					        
					        sumaRetiros += infoRetiros[i];
					}
					       
					printf("+------+----------------+---------------+\n");
					printf("\n******** RESUMEN DEL CAJERO ********\n");
					printf("+--------------------------------------+-----------------+\n");
					printf("| Concepto                             | Monto           |\n");
					printf("+--------------------------------------+-----------------+\n");
					printf("| Total Depositos                      | %15.2f |\n", sumaDepositos);
					printf("| Total Retiros                        | %15.2f |\n", sumaRetiros);
					printf("| Saldo Actual del Cajero              | %15.2f |\n", saldoCajero);
					printf("+--------------------------------------+-----------------+\n");
					printf("\nPresione ENTER para continuar...");
					getch();
				
				break;
		    
            	case 2 :
            		printf("");
                	printf("Sesion cerrada.\n");
                	printf("\nPresione ENTER para continuar...");
                	getch();
                break;
        }

    } while(opcion != 2);
}
//-----------------------ACA TERMINA LA FUNCION DEL ADMINISTRADOR------------------------------------------
	
    