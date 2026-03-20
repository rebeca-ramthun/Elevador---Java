public class Main {
  public static void main(String[] args) {

    Elevador elevador = new Elevador(5);

    elevador.abrirPorta();
    elevador.subir();

    elevador.fecharPorta();
    elevador.subir();
    elevador.subir();

    System.out.println("Andar atual: " + elevador.getAndarAtual());
    System.out.println("Porta: " + elevador.estadoPorta());

    elevador.abrirPorta();
  }
}