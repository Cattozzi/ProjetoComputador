public class ComputadorTeste {
    public static void main(String[] args) {
        Computador computador1 = new Computador();
        computador1.marca="HP";
        computador1.cor="Cinza";
        computador1.modelo="Pavilion";
        computador1.numeroSerie=98751;
        computador1.preco=5600;
        computador1.imprimir();
        computador1.calcularValor();
        computador1.imprimir();

        Computador computador2 = new Computador();
        computador2.marca="IBM";
        computador2.cor="Preto";
        computador2.modelo="Antigo";
        computador2.numeroSerie=654789;
        computador2.preco=4200;
        computador2.imprimir();
        computador2.calcularValor();
        computador2.imprimir();

        boolean alterou = computador2.alterarValor(3200.0);
        if(alterou){
            System.out.println("Alterado com sucesso. ");
        }else{
            System.out.println("Valor Inválido");
        }
        computador2.imprimir();
    }
}
