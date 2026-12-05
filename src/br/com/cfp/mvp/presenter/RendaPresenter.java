package br.com.cfp.mvp.presenter;

import br.com.cfp.classes.Dao.RendaDAO;
import br.com.cfp.classes.clExceptions;
import br.com.cfp.classes.clLog;
import br.com.cfp.classes.clRenda;
import br.com.cfp.mvp.view.RendaView;

public class RendaPresenter {
    private final RendaView view;
    private final RendaDAO dao;

    public RendaPresenter(RendaView view) {
        this.view = view;
        this.dao = new RendaDAO();
    }

    public void cadastrar() {
        try {
            clRenda renda = view.getRenda();
            if (dao.verificaRenda(renda.getiCodigoRenda(), view.getUserCode())) {
                dao.atualizar(renda);
                view.showMessage("Renda atualizada com sucesso", 1);
                new clLog("Cadastro atualizado com sucesso");
            } else if (!dao.verificaCodRenda(renda.getiCodigoRenda())) {
                dao.insert(renda);
                view.showMessage("Renda Cadastrada com sucesso", 1);
                new clLog("Cadastro de Renda feito com sucesso");
            } else {
                view.showMessage("Codigo da renda pertence a outro usuario", 1);
                new clLog("Permissão negada em cadastrar codigo de renda pois pertence a outro usuario");
            }
        } catch (clExceptions ex) {
            view.showMessage(ex.getMessage(), 2);
            new clLog(ex.getMessage());
        }
    }

    public void pesquisar() {
        try {
            clRenda renda = dao.getclRenda(view.getCodRenda(), view.getUserCode());
            view.setRenda(renda);
            view.showMessage("Renda encontrada", 1);
            new clLog("Renda encontrada no banco de dados");
        } catch (clExceptions ex) {
            view.showMessage(ex.getMessage(), 2);
            new clLog(ex.getMessage());
        }
    }

    public void excluir() {
        try {
            clRenda renda = view.getRenda();
            dao.delete(renda.getiCodigoRenda(), view.getUserCode());
            view.apagarRenda(renda);
            view.showMessage("Cadastro de Renda deletado com sucesso", 1);
            new clLog("Cadastro de Renda deletado");
        } catch (clExceptions ex) {
            view.showMessage(ex.getMessage(), 2);
            new clLog(ex.getMessage());
        }
    }

    public void limpar() {
        view.limparCampos();
        new clLog("Os campos de Renda foram limpos");
    }

    public void cancelar() {
        new clLog("Saiu da tela de Renda");
        view.fecharJanela();
    }
}
