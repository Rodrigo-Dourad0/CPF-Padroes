package br.com.cfp.mvp.view;

import br.com.cfp.classes.clLogin;

public interface LoginView extends ViewContract {
    clLogin getCredentials();
    void setValid(boolean valid);
    void setUserCode(int userCode);
    void close();
    void saveUsername() throws java.io.IOException;
    void showMessage(String message, int type);
}
