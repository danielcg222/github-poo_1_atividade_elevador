public class Main  {
    public static void main(String[] args) {
        Elevador elevador = new Elevador();

        elevador.abrirPorta();
        elevador.verificarPorta();

        elevador.fecharPorta();

        elevador.subirAndar();
        elevador.subirAndar();

        elevador.mostrarAndarAtual();

        elevador.descerAndar();

        elevador.verificarPorta();




    }
}