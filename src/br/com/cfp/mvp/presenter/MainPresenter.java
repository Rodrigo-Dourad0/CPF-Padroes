package br.com.cfp.mvp.presenter;

import br.com.cfp.mvp.view.MainView;
import br.com.cfp.views.CadastroDivida;
import br.com.cfp.views.CadastroPessoa;
import br.com.cfp.views.CadastroRenda;
import br.com.cfp.views.CadastroUsuario;
import br.com.cfp.views.Sobre;

public class MainPresenter {
    private final MainView view;

    public MainPresenter(MainView view) {
        this.view = view;
    }

    public CadastroPessoa abrirPessoa() { return view.abrirJanelaCadastroPessoa(); }
    public CadastroRenda abrirRenda() { return view.abrirJanelaRenda(); }
    public CadastroDivida abrirDivida() { return view.abrirJanelaCadastroDivida(); }
    public CadastroUsuario abrirUsuario() { return view.abrirJanelaCadastroUsuario(); }
    public Sobre abrirSobre() { return view.abrirJanelaSobre(); }
    public void sair() { view.sair(); }
}
