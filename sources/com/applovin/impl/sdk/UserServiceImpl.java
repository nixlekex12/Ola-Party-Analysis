package com.applovin.impl.sdk;

import android.app.Activity;
import com.applovin.sdk.AppLovinUserService;

/* JADX INFO: loaded from: classes.dex */
public class UserServiceImpl implements AppLovinUserService {
    private final k a;

    UserServiceImpl(k r1) {
        this.a = r1;
    }

    @Override // com.applovin.sdk.AppLovinUserService
    public void preloadConsentDialog() {
        this.a.s().g();
    }

    @Override // com.applovin.sdk.AppLovinUserService
    public void showConsentDialog(Activity r2, AppLovinUserService.OnConsentDialogDismissListener r3) {
        this.a.s().a(r2, r3);
    }

    public String toString() {
        return "UserService{}";
    }
}
