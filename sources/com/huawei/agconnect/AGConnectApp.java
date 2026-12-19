package com.huawei.agconnect;

import android.content.Context;
import com.huawei.agconnect.config.impl.a;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class AGConnectApp {
    public AGConnectApp() {
    }

    public static AGConnectApp getInstance() {
        return a.a();
    }

    private static AGConnectApp getInstance(String r0) {
        return a.a(r0);
    }

    public static AGConnectApp initialize(Context r0) {
        return a.a(r0);
    }

    private static AGConnectApp initialize(Context r0, String r1) {
        return a.a(r0, r1);
    }

    public abstract void setApiKey(String r1);

    public abstract void setAppId(String r1);

    public abstract void setClientId(String r1);

    public abstract void setClientSecret(String r1);

    public abstract void setCpId(String r1);

    public abstract void setCustomAuthProvider(CustomAuthProvider r1);

    public abstract void setCustomCredentialsProvider(CustomCredentialsProvider r1);

    public abstract void setParam(String r1, String r2);

    public abstract void setProductId(String r1);
}
