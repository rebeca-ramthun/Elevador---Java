public class Elevador {

    private int andarAtual;
    private int totalAndares;
    private boolean portaAberta;

    public Elevador(int totalAndares) {
        this.totalAndares = totalAndares;
        this.andarAtual = 0;
        this.portaAberta = false;
    }

    public void subir() {
        if (portaAberta) {
            System.out.println("não é possível subir com a porta aberta.");
        } else if (andarAtual < totalAndares) {
            andarAtual++;
            System.out.println("subiu para o andar " + andarAtual);
        } else {
            System.out.println("já está no último andar.");
        }
    }

    public void descer() {
        if (portaAberta) {
            System.out.println("não é possível descer com a porta aberta.");
        } else if (andarAtual > 0) {
            andarAtual--;
            System.out.println("desceu para o andar " + andarAtual);
        } else {
            System.out.println("já está no térreo.");
        }
    }

    public void abrirPorta() {
        portaAberta = true;
        System.out.println("Porta aberta.");
    }

    public void fecharPorta() {
        portaAberta = false;
        System.out.println("Porta fechada.");
    }

    public String estadoPorta() {
        return portaAberta ? "Aberta" : "Fechada";
    }

    public int getAndarAtual() {
        return andarAtual;
    }
}
