package br.com.cfp.eventos;

import br.com.cfp.mvp.presenter.PessoaPresenter;
import br.com.cfp.mvp.view.PessoaView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class clBotoesPessoa implements ActionListener {
    private final PessoaPresenter presenter;

    public clBotoesPessoa(PessoaView view) {
        this.presenter = new PessoaPresenter(view);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        String command = event.getActionCommand();
        if ("cadastrar".equals(command)) presenter.cadastrar();
        else if ("excluir".equals(command)) presenter.excluir();
        else if ("cancelar".equals(command)) presenter.cancelar();
        else if ("limpar".equals(command)) presenter.limpar();
        else if ("pesquisar".equals(command)) presenter.pesquisar();
    }
}
