package br.com.cfp.eventos;

import br.com.cfp.mvp.presenter.RendaPresenter;
import br.com.cfp.mvp.view.RendaView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class clBotoesRenda implements ActionListener {
    private final RendaPresenter presenter;

    public clBotoesRenda(RendaView view) {
        this.presenter = new RendaPresenter(view);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        String command = event.getActionCommand();
        if ("cadastrar".equals(command)) presenter.cadastrar();
        else if ("cancelar".equals(command)) presenter.cancelar();
        else if ("limpar".equals(command)) presenter.limpar();
        else if ("excluir".equals(command)) presenter.excluir();
        else if ("pesquisar".equals(command)) presenter.pesquisar();
    }
}
