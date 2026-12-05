package br.com.cfp.mvp.view;

import br.com.cfp.views.CadastroDivida;
import br.com.cfp.views.CadastroPessoa;
import br.com.cfp.views.CadastroRenda;
import br.com.cfp.views.CadastroUsuario;
import br.com.cfp.views.Sobre;

public interface MainView {
    CadastroPessoa abrirJanelaCadastroPessoa();
    CadastroRenda abrirJanelaRenda();
    CadastroDivida abrirJanelaCadastroDivida();
    CadastroUsuario abrirJanelaCadastroUsuario();
    Sobre abrirJanelaSobre();
    void sair();
}
