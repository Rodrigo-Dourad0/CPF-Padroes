package br.com.cfp.mvp.presenter;

import br.com.cfp.classes.Dao.UsuarioDAO;
import br.com.cfp.classes.clExceptions;
import br.com.cfp.classes.clLog;
import br.com.cfp.classes.clLogin;
import br.com.cfp.mvp.view.LoginView;

public class LoginPresenter {
    private final LoginView view;
    private final UsuarioDAO dao;

    public LoginPresenter(LoginView view) {
        this(view, new UsuarioDAO());
    }

    LoginPresenter(LoginView view, UsuarioDAO dao) {
        this.view = view;
        this.dao = dao;
    }

    public void login() {
        try {
            clLogin credentials = view.getCredentials();
            clLogin authenticated = dao.verificaLogin(credentials.getStrUsuario(), credentials.getStrSenha());
            if (authenticated != null) {
                view.setValid(true);
                view.setUserCode(authenticated.getiCod_Usuario());
                new clLog("Login Valido, Usuario: " + authenticated.getStrUsuario() + ", Liberando Acesso ao sistema.");
                try {
                    view.saveUsername();
                } catch (java.io.IOException ex) {
                    new clLog("Erro ao salvar usuario: " + ex.getMessage());
                }
                view.close();
            } else {
                view.setValid(false);
                new clLog("Login Inválido");
                view.showMessage("Login Inválido", 1);
            }
        } catch (clExceptions ex) {
            view.showMessage("Erro de conexão com banco \nErro: " + ex.getMessage(), 2);
            new clLog("Erro de conexão com banco Erro: " + ex.getMessage());
        }
    }

    public void cancelar() {
        new clLog("Encerrando Programa");
        view.setValid(false);
        view.close();
    }
}
