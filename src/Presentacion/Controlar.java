package Presentacion;


import Servicio.impl.AritmeticoServicioImpl;
import Servicio.impl.LogaritmicoServicioImpl;
import Servicio.impl.TrigonometricoServicioImpl;
import Servicio.interfaz.IAritmeticoServicio;
import Servicio.interfaz.ILogaritmicoServicio;
import Servicio.interfaz.ITrigonometricoServicio;

import java.util.Scanner;

public class Controlar {

    Menu m = new Menu();
    Scanner sc = new Scanner(System.in);

    public void ControlarPrincipal(){
        int opc;

        do{
            m.menuPrincipal();
            System.out.print("Seleccione una opcion: ");
            opc = sc.nextInt();

            switch(opc){
                case 1:
                    controlarAritmeticas();
                    break;
                case 2:
                    controlarLogaritmos();
                    break;
                case 3:
                    controlarTrigonometricas();
                    break;
                case -1:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }while(opc != -1);
    }

    public void controlarAritmeticas(){
        int opc;
        double n1,n2;

        do{
            m.menuAritmeticas();
            System.out.print("Seleccione una opcion: ");
            opc = sc.nextInt();

            if(opc != -1){
                System.out.print("Ingrese el primer numero: ");
                n1 = sc.nextDouble();
                System.out.print("Ingrese el segundo numero: ");
                n2 = sc.nextDouble();

                IAritmeticoServicio oa = new AritmeticoServicioImpl();

                switch(opc){
                    case 1:
                        System.out.println("Resultado: " + oa.suma(n1,n2));
                        break;
                    case 2:
                        System.out.println("Resultado: " + oa.resta(n1,n2));
                        break;
                    case 3:
                        System.out.println("Resultado: " + oa.multiplicar(n1,n2));
                        break;
                    case 4:
                        if(n2==0){
                            System.out.println("No se puede dividir entre 0");
                        }else {
                            System.out.println("Resultado: " + oa.dividir(n1, n2));
                        }
                        break;
                    default:
                        System.out.println("Opcion no valida");
                }
            }
        }while(opc != -1);
    }

    public void controlarLogaritmos(){
        int opc;
        double n,base;

        do{
            m.menuLogaritmos();
            System.out.print("Seleccione una opcion: ");
            opc = sc.nextInt();

            ILogaritmicoServicio ol = new LogaritmicoServicioImpl();

            if(opc != -1){
                System.out.print("Ingrese el numero: ");
                n = sc.nextDouble();

                switch(opc){
                    case 1:
                        System.out.println("Resultado: " + ol.LogBase10(n));
                        break;
                    case 2:
                        System.out.println("Resultado: " + ol.LogNatural(n));
                        break;
                    case 3:
                        System.out.print("Ingrese la base: ");
                        base = sc.nextDouble();
                        System.out.println("Resultado: " + ol.LogBaseN(n,base));
                        break;
                    default:
                        System.out.println("Opcion no valida");
                }
            }
        }while(opc != -1);
    }

    public void controlarTrigonometricas(){
        int opc;
        double angulo;

        do{
            m.menuTrigonometricas();
            System.out.print("Seleccione una opcion: ");
            opc = sc.nextInt();

            if(opc != -1){
                System.out.print("Ingrese el angulo en grados: ");
                angulo = sc.nextDouble();

                ITrigonometricoServicio ot = new TrigonometricoServicioImpl();

                switch(opc){
                    case 1:
                        System.out.println("Resultado: " + ot.Seno(angulo));
                        break;
                    case 2:
                        System.out.println("Resultado: " + ot.Coseno(angulo));
                        break;
                    case 3:
                        System.out.println("Resultado: " + ot.Tangente(angulo));
                        break;
                    case 4:
                        System.out.println("Resultado: " + ot.Secante(angulo));
                        break;
                    case 5:
                        System.out.println("Resultado: " + ot.Cotangente(angulo));
                        break;
                    default:
                        System.out.println("Opcion no valida");
                }
            }
        }while(opc != -1);
    }
}