package br.com.cfp.mvp.view;

import br.com.cfp.classes.clDivida;
import br.com.cfp.classes.clExceptions;

public interface DividaView extends ViewContract {
    clDivida getDivida() throws clExceptions;
    clDivida limparCampos();
    clDivida apagarDivida(clDivida divida);
    int getCodDivida() throws clExceptions;
    void setDivida(clDivida divida) throws clExceptions;
    int getUserCode();
    void fecharJanela();
    void showMessage(String message, int type);
}
