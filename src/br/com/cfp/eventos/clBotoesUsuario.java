package br.com.cfp.eventos;

import br.com.cfp.mvp.presenter.UsuarioPresenter;
import br.com.cfp.mvp.view.UsuarioView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class clBotoesUsuario implements ActionListener {
    private final UsuarioPresenter presenter;

    public clBotoesUsuario(UsuarioView view) {
        this.presenter = new UsuarioPresenter(view);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        if ("cadastrar".equals(event.getActionCommand())) presenter.cadastrar();
        else if ("cancelar".equals(event.getActionCommand())) presenter.cancelar();
        else if ("limpar".equals(event.getActionCommand())) presenter.limpar();
    }
}
