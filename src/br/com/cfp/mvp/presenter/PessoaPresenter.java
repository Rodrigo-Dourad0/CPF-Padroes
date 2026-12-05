package br.com.cfp.mvp.presenter;

import br.com.cfp.classes.Dao.PessoaDAO;
import br.com.cfp.classes.clExceptions;
import br.com.cfp.classes.clLog;
import br.com.cfp.classes.clPessoa;
import br.com.cfp.mvp.view.PessoaView;

public class PessoaPresenter {
    private final PessoaView view;
    private final PessoaDAO dao;

    public PessoaPresenter(PessoaView view) {
        this.view = view;
        this.dao = new PessoaDAO();
    }

    public void cadastrar() {
        try {
            clPessoa pessoa = view.getPessoa();
            if (dao.verificaPessoa(pessoa.getiCodPessoa(), view.getUserCode())) {
                dao.atualizar(pessoa);
                view.showMessage("Cadastro atualizado com sucesso", 1);
                new clLog("Cadastro atualizado com sucesso");
            } else if (!dao.verificaCodPessoa(pessoa.getiCodPessoa())) {
                dao.insert(pessoa);
                view.showMessage("Cadastro feito com sucesso", 1);
                new clLog("Cadastro feito com sucesso");
            } else {
                view.showMessage("Codigo da pessoa pertence a outro usuario", 1);
                new clLog("Permissão negada em cadastrar codigo de pessoa pois pertence a outro usuario");
            }
        } catch (clExceptions ex) {
            view.showMessage(ex.getMessage(), 2);
        }
    }

    public void pesquisar() {
        try {
            clPessoa pessoa = dao.getPessoa(view.getCodPessoa(), view.getUserCode());
            view.setPessoa(pessoa);
            view.showMessage("Pessoa encontrada", 1);
            new clLog("Pessoa encontrada no banco de dados");
        } catch (clExceptions ex) {
            new clLog("Erro na busca da pessoa: " + ex.getMessage());
            view.showMessage(ex.getMessage(), 2);
        }
    }

    public void excluir() {
        try {
            clPessoa pessoa = view.getPessoa();
            dao.delete(pessoa.getiCodPessoa(), view.getUserCode());
            view.apagarPessoa(pessoa);
            view.showMessage("Cadastro apagado com sucesso", 1);
            new clLog("Cadastro apagado Apagada");
        } catch (clExceptions ex) {
            view.showMessage(ex.getMessage(), 2);
        }
    }

    public void limpar() {
        view.limparCampos();
        new clLog("Limpado Campos do Cadastro de Pessoas");
    }

    public void cancelar() {
        new clLog("Saindo do Cadastro de Pessoa");
        view.fecharJanela();
    }
}
