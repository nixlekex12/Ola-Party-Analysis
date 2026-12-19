package com.huawei.hms.framework.network.grs.h.g;

import android.content.Context;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactoryNew;
import com.huawei.secure.android.common.ssl.SecureX509TrustManager;
import com.huawei.secure.android.common.ssl.hostname.StrictHostnameVerifier;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static final HostnameVerifier a = null;

    static {
        a = new StrictHostnameVerifier();
    }

    public static HostnameVerifier a() {
        return a;
    }

    public static SSLSocketFactory a(Context r3) {
        return new SecureSSLSocketFactoryNew(new SecureX509TrustManager(r3.getAssets().open(GrsApp.getInstance().getBrand("/") + "grs_sp.bks"), ""));
    L8:
        e = move-exception;
        throw new AssertionError(e);
    }
}
