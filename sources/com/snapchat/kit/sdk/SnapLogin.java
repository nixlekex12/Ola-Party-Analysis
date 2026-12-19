package com.snapchat.kit.sdk;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.live.party.R;
import com.snapchat.kit.sdk.core.controller.LoginStateController;
import com.snapchat.kit.sdk.core.networking.AuthTokenManager;
import com.snapchat.kit.sdk.login.LoginComponent;
import com.snapchat.kit.sdk.login.networking.FetchUserDataCallback;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class SnapLogin {

    @VisibleForTesting
    static LoginComponent a;

    public SnapLogin() {
    }

    public static void fetchUserData(@NonNull Context r0, @NonNull String r1, @Nullable Map<String, Object> r2, @NonNull FetchUserDataCallback r3) {
        getComponent(r0).snapLoginClient().a(r1, r2, r3);
    }

    public static AuthTokenManager getAuthTokenManager(Context r0) {
        return SnapKit.getComponent(r0).authTokenManager();
    }

    public static View getButton(Context r3, ViewGroup r4) {
        View r0 = LayoutInflater.from(r3).inflate(R.layout.snap_connect_login_button, r4, false);
        getComponent(r3).loginButtonController().a(r0);
        r4.addView(r0);
        return r0;
    }

    static synchronized LoginComponent getComponent(@NonNull Context r3) {
        monitor-enter(SnapLogin.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        SnapKitComponent r4 = SnapKit.getComponent(r3);     // Catch: Throwable -> L10
        r4.kitEventBaseFactory().setLoginKitVersion("1.6.1");     // Catch: Throwable -> L10
        a = com.snapchat.kit.sdk.login.a.a().a(r4).a();     // Catch: Throwable -> L10
    L7:
        LoginComponent r5 = a;     // Catch: Throwable -> L10
        monitor-exit(SnapLogin.class);
        return r5;
    }

    public static LoginStateController getLoginStateController(Context r0) {
        return SnapKit.getComponent(r0).logoutController();
    }

    public static boolean isUserLoggedIn(Context r0) {
        return SnapKit.getComponent(r0).authTokenManager().isUserLoggedIn();
    }
}
