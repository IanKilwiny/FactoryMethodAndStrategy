public class FactoryLampada extends FactoryDispositivo {
    @Override
    public Dispositivo montarEquipamento() {
        return new Lampada();
    }
}
