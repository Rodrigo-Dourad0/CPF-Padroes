package br.com.cfp.mvp.view;

import br.com.cfp.classes.clExceptions;
import br.com.cfp.classes.clLogin;

public interface UsuarioView extends ViewContract {
    clLogin getUsuario() throws clExceptions;
    clLogin limparCampos();
    void fecharJanela();
    void showMessage(String message, int type);
}
