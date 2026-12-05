package br.com.cfp.mvp.view;

import br.com.cfp.classes.clExceptions;
import br.com.cfp.classes.clRenda;

public interface RendaView extends ViewContract {
    clRenda getRenda() throws clExceptions;
    clRenda limparCampos();
    clRenda apagarRenda(clRenda renda);
    int getCodRenda() throws clExceptions;
    void setRenda(clRenda renda) throws clExceptions;
    int getUserCode();
    void fecharJanela();
    void showMessage(String message, int type);
}
