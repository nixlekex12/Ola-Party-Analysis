package com.snapchat.kit.sdk.login.b;

import android.view.View;
import com.live.party.R;
import com.snapchat.kit.sdk.core.controller.LoginStateController;
import com.snapchat.kit.sdk.core.networking.AuthTokenManager;
import com.snapchat.kit.sdk.login.dagger.scope.LoginScope;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
@LoginScope
public class a implements View.OnClickListener, LoginStateController.OnLoginStartListener, LoginStateController.OnLoginStateChangedListener {
    private final AuthTokenManager a;
    private final LoginStateController b;
    private final com.snapchat.kit.sdk.login.a.a c;
    private View d;
    private View e;
    private View f;

    @Inject
    a(AuthTokenManager r1, LoginStateController r2, com.snapchat.kit.sdk.login.a.a r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    private void a(boolean r4) {
        View r0 = this.f;
        int r1 = 0;
        if (r4 == false) goto L5;
        int r2 = 8;
    L6:
        r0.setVisibility(r2);
        View r3 = this.e;
        if (r4 == true) goto L10;
        r1 = 4;
    L10:
        r3.setVisibility(r1);
        this.d.setEnabled(r4);
        return;
    L5:
        r2 = 0;
        goto L6
    }

    public void a(View r4) {
        this.d = r4;
        this.e = r4.findViewById(R.id.snap_connect_login_text_button);
        this.f = r4.findViewById(R.id.snap_connect_login_loading_icon);
        this.b.addOnLoginStateChangedListener(this);
        this.b.addOnLoginStartListener(this);
        this.c.a("loginButton", 1);
        this.d.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r1) {
        this.a.startTokenGrant();
    }

    @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStateChangedListener
    public void onLoginFailed() {
        a(true);
    }

    @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStartListener
    public void onLoginStart() {
        a(false);
    }

    @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStateChangedListener
    public void onLoginSucceeded() {
    }

    @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStateChangedListener
    public void onLogout() {
        a(true);
    }
}
