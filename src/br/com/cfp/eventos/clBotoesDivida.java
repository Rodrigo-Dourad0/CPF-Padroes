package br.com.cfp.eventos;

import br.com.cfp.mvp.presenter.DividaPresenter;
import br.com.cfp.mvp.view.DividaView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class clBotoesDivida implements ActionListener {
    private final DividaPresenter presenter;

    public clBotoesDivida(DividaView view) {
        this.presenter = new DividaPresenter(view);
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
