public abstract class FactoryDispositivo {

    public abstract Dispositivo montarEquipamento();

    public void ativarEquipamento(ModoDispositivo modoDispositivo){
       Dispositivo dispositivo = this.montarEquipamento();
       dispositivo.adicionarModo(modoDispositivo);

       dispositivo.getDispositivo();
       dispositivo.getModo();
    }
}
