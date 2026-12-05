package br.com.cfp.mvp.presenter;

import br.com.cfp.classes.Dao.UsuarioDAO;
import br.com.cfp.classes.clExceptions;
import br.com.cfp.classes.clLog;
import br.com.cfp.classes.clLogin;
import br.com.cfp.mvp.view.UsuarioView;

public class UsuarioPresenter {
    private final UsuarioView view;
    private final UsuarioDAO dao;

    public UsuarioPresenter(UsuarioView view) {
        this.view = view;
        this.dao = new UsuarioDAO();
    }

    public void cadastrar() {
        try {
            clLogin login = view.getUsuario();
            dao.insertUsuario(login);
            view.showMessage("Login Cadastrado com sucesso", 1);
            new clLog("Cadastro de Usuario feito com sucesso");
        } catch (clExceptions ex) {
            view.showMessage(ex.getMessage(), 2);
        }
    }

    public void cancelar() {
        new clLog("Saiu da tela de Cadastro de Usuario");
        view.fecharJanela();
    }

    public void limpar() {
        view.limparCampos();
        new clLog("Os campos foram limpos");
    }
}
