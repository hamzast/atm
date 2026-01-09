package org.yourcompany.yourproject;

public class compte {
            private  String num;
            private  double saldo;
            private  String titular;
            private  double Interesanual;

            

            public compte() {
               
            }

            public String getNum() {
                return num;
            }
            public double getSaldo() {
                return saldo;
            }
            public String getTitular() {
                return titular;
            }
            public double getInteresanual() {
                return Interesanual;
            }
            public void setNum(String num) {
                this.num = num;
            }
            public void setSaldo(double saldo) {
                this.saldo = saldo;
            }
            public void setTitular(String titular) {
                this.titular = titular;
            }
            public void setInteresanual(double interesanual) {
                Interesanual = interesanual;
            }

public void interesf() {
    System.out.println("interes anual");
    double inter =( this.saldo * this.Interesanual /100);
    this.saldo = this.saldo + inter;
    System.out.println("el interes anual es de: " + inter+ " y el saldo final es de: " + this.saldo);
    System.out.println();
}

public void ingresar(double quantitat) {System.out.println();
    System.out.println("ingreso de dinero");
    saldo = saldo + quantitat;
    System.out.println("el ingreso es de: " + quantitat + " y el saldo final es de: " + this.saldo);
    System.out.println();

}
public void retirar(double quantitat) {
    if(quantitat>saldo){
        System.out.println("no hay saldo suficiente");
    }
    
    else{
    System.out.println("retirar de dinero");
    saldo = saldo - quantitat;
    System.out.println("el retiro es de: " + quantitat + " y el saldo final es de: " + this.saldo);
    System.out.println();
    }
}

public void transferencia(double quantitat,compte desti ){

if(quantitat<=0){System.out.println("no hay fondos suficientes");}
else{
    this.saldo = this.saldo - quantitat;
    desti.saldo = desti.saldo + quantitat;
    System.out.println("la transferencia es de: " + quantitat + " y el saldo final es de: " + this.saldo);
    System.out.println();


}

}
}