package br.com.cfp.eventos;

import br.com.cfp.mvp.presenter.LoginPresenter;
import br.com.cfp.mvp.view.LoginView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class clBotoesLogin implements ActionListener {
    private final LoginPresenter presenter;

    public clBotoesLogin(LoginView view) {
        this.presenter = new LoginPresenter(view);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        if ("ok".equals(event.getActionCommand())) {
            presenter.login();
        } else if ("cancelar".equals(event.getActionCommand())) {
            presenter.cancelar();
        }
    }
}
