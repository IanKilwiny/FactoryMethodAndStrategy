public class FactoryArCondicionado extends FactoryDispositivo {
    @Override
    public Dispositivo montarEquipamento() {
        return new ArCondicionado();
    }

}
