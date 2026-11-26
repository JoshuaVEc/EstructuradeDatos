package E;

public class E02_CalculadordeInteresMensual {
    //La recursividad se necesita variando los meses hasta que meses =0 y retorna el total del saldo
    //cada llamada agrega al saldo el interes de ese mes al valor del interes del anterior mes.
    // Recursividad Lineal

    static double saldo(int meses, double deposito, double tasa){
       if(meses<1){
           return deposito;
       }
       //100
        deposito+= deposito*tasa;
       return saldo(meses-1, deposito, tasa);
    }}


    // Saldo(3,100,0.01)    saldo = 100 + 100*0.01 = 101      meses=3
        //retorna saldo(3,101,0.01)     saldo = 101 + 101*0.01 = 102.01   meses = 2
            //retorna saldo(3, 102.01, 0.01)  saldo = 102.01 + 102.01*0.01 = 103.3 meses = 1
                    //retorna 103.03    meses=0 o fin de plazo de interes.
