package br.com.cfp.mvp.presenter;

import br.com.cfp.classes.Dao.DividaDAO;
import br.com.cfp.classes.clDivida;
import br.com.cfp.classes.clExceptions;
import br.com.cfp.classes.clLog;
import br.com.cfp.mvp.view.DividaView;

public class DividaPresenter {
    private final DividaView view;
    private final DividaDAO dao;

    public DividaPresenter(DividaView view) {
        this.view = view;
        this.dao = new DividaDAO();
    }

    public void cadastrar() {
        try {
            clDivida divida = view.getDivida();
            if (dao.verificaDivida(divida.getiCod_divida(), view.getUserCode())) {
                dao.atualizar(divida);
                view.showMessage("Divida Atualizada Com Sucesso", 1);
                new clLog("Dívida Atualizada");
            } else if (!dao.verificaCodDivida(divida.getiCod_divida())) {
                dao.insert(divida);
                view.showMessage("Divida Cadastrada Com Sucesso", 1);
                new clLog("Dívida Cadastrada");
            } else {
                view.showMessage("Codigo da Divida pertence a outro usuario", 1);
                new clLog("Permissão negada em cadastrar codigo de divida pois pertence a outro usuario");
            }
        } catch (clExceptions ex) {
            view.showMessage(ex.getMessage(), 2);
        }
    }

    public void pesquisar() {
        try {
            clDivida divida = dao.getDivida(view.getCodDivida(), view.getUserCode());
            view.setDivida(divida);
            view.showMessage("Divida encontrada", 1);
            new clLog("Divida encontrada no banco de dados");
        } catch (clExceptions ex) {
            new clLog("Erro na busca de divida: " + ex.getMessage());
            view.showMessage(ex.getMessage(), 2);
        }
    }

    public void excluir() {
        try {
            clDivida divida = view.getDivida();
            dao.delete(divida.getiCod_divida(), view.getUserCode());
            view.apagarDivida(divida);
            view.showMessage("Divida Apagada com Sucesso", 1);
            new clLog("Dívida Apagada");
        } catch (clExceptions ex) {
            view.showMessage(ex.getMessage(), 1);
            new clLog("Tentativa de apagar dividas, erro: " + ex.getMessage());
        }
    }

    public void limpar() {
        view.limparCampos();
        new clLog("Dívida foi limpa");
    }

    public void cancelar() {
        new clLog("Saindo da tela de Dívida");
        view.fecharJanela();
    }
}
