package br.com.cfp.mvp.view;

import br.com.cfp.classes.clExceptions;
import br.com.cfp.classes.clPessoa;

public interface PessoaView extends ViewContract {
    clPessoa getPessoa() throws clExceptions;
    clPessoa limparCampos();
    clPessoa apagarPessoa(clPessoa pessoa);
    int getCodPessoa() throws clExceptions;
    void setPessoa(clPessoa pessoa) throws clExceptions;
    int getUserCode();
    void fecharJanela();
    void showMessage(String message, int type);
}
