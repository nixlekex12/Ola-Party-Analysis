package com.snapchat.kit.sdk.login;

import com.snapchat.kit.sdk.SnapKitProvidingComponent;
import com.snapchat.kit.sdk.login.dagger.scope.LoginScope;
import com.snapchat.kit.sdk.login.networking.LoginClient;
import dagger.Component;

/* JADX INFO: loaded from: classes4.dex */
@Component
@LoginScope
public interface LoginComponent extends SnapKitProvidingComponent {
    com.snapchat.kit.sdk.login.b.a loginButtonController();

    LoginClient loginClient();

    com.snapchat.kit.sdk.login.networking.a snapLoginClient();
}
