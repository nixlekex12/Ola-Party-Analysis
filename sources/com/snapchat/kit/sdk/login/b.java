package com.snapchat.kit.sdk.login;

import com.snapchat.kit.sdk.core.networking.ClientFactory;
import com.snapchat.kit.sdk.login.dagger.scope.LoginScope;
import com.snapchat.kit.sdk.login.networking.LoginClient;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: classes4.dex */
@Module
public class b {
    public b() {
    }

    @Provides
    @LoginScope
    LoginClient a(ClientFactory r2) {
        return (LoginClient) r2.generateClient(LoginClient.class);
    }
}
