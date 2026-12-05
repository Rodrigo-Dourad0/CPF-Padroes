package br.com.cfp.eventos;

import br.com.cfp.mvp.presenter.MainPresenter;
import br.com.cfp.mvp.view.MainView;
import br.com.cfp.views.CadastroDivida;
import br.com.cfp.views.CadastroPessoa;
import br.com.cfp.views.CadastroRenda;
import br.com.cfp.views.CadastroUsuario;
import br.com.cfp.views.Sobre;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class clBotoesTelaPrincipal implements ActionListener {
    private final MainPresenter presenter;
    private CadastroPessoa pessoa;
    private CadastroRenda renda;
    private CadastroDivida divida;
    private CadastroUsuario usuario;
    private Sobre sobre;

    public clBotoesTelaPrincipal(MainView view) {
        this.presenter = new MainPresenter(view);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        String command = event.getActionCommand();
        if ("cadastro_pessoa".equals(command)) {
            if (pessoa == null || !pessoa.isVisible()) pessoa = presenter.abrirPessoa();
        } else if ("cadastro_renda".equals(command)) {
            if (renda == null || !renda.isVisible()) renda = presenter.abrirRenda();
        } else if ("cadastro_dividas".equals(command)) {
            if (divida == null || !divida.isVisible()) divida = presenter.abrirDivida();
        } else if ("cadastro_usuario".equals(command)) {
            if (usuario == null || !usuario.isVisible()) usuario = presenter.abrirUsuario();
        } else if ("sair".equals(command)) {
            presenter.sair();
        } else if ("sobre".equals(command)) {
            if (sobre == null || !sobre.isVisible()) sobre = presenter.abrirSobre();
        }
    }
}
