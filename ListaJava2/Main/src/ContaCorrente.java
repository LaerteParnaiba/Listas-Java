public class ContaCorrente {
    private int numero;
    private String titular;
    private float saldo;


    public ContaCorrente(int numero, String titular, float saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }



    public void  sacar(float valor){

        if( saldo>0 && valor>0 && valor<=10000 && valor<=saldo ){
            saldo -= valor;
        }
        else{
            System.out.println("Valor inválido");
        }

    }

    public void depositar(float valor){
        if(valor>0 && valor<=10000){
            saldo += valor;
        }
        else{
            System.out.println("Valor inválido");
        }
    }

    public float consultar_saldo(){
        return saldo;
    }


}


