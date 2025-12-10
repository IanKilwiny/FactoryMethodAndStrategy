public class Lampada implements Dispositivo {
    private ModoDispositivo modoDispositivo;

    @Override
    public void getDispositivo() {
        IO.println("Eu sou uma lâmpada");
    }


    @Override
    public void getModo() {
        this.modoDispositivo.ativarModoEquipamento();
    }

    @Override
    public void adicionarModo(ModoDispositivo modoDispositivo) {
        this.modoDispositivo = modoDispositivo;
    }
}
