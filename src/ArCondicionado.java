public class ArCondicionado implements Dispositivo {
    private ModoDispositivo modoDispositivo;

    @Override
    public void adicionarModo(ModoDispositivo modoDispositivo) {
        this.modoDispositivo = modoDispositivo;
    }

    @Override
    public void getDispositivo() {
        IO.println("ArCondicionado");
    }


    @Override
    public void getModo() {
        this.modoDispositivo.ativarModoEquipamento();
    }
}
