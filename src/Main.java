//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    FactoryDispositivo factoryDispositivo = new FactoryArCondicionado();

    ModoDispositivo modoDispositivo = new ModoEco();

    factoryDispositivo.ativarEquipamento(modoDispositivo);

    /*---------------------------------------------*/

    factoryDispositivo = new FactoryLampada();
    modoDispositivo = new ModoPerfomance();
    factoryDispositivo.ativarEquipamento(modoDispositivo);

}
