package com.sistema.denuncias.application.injector;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.application.auth.AuthSessionImpl;

public class AuthInjector {

    private static AuthSession authSession;


    private AuthInjector() {}

    public static AuthSession provideAuthSession() {
        if (authSession == null) {
            authSession = new AuthSessionImpl();
        }
        return authSession;
    }
}
