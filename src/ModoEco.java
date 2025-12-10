public class ModoEco implements ModoDispositivo {
    @Override
    public void ativarModoEquipamento() {
        IO.println("Lâmpada ligada com 50% de luminosidade.");
    }
}
