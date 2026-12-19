package com.hiyo.netquality.diagno.model.resource.vpn;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hiyo.grace.e0;
import com.hiyo.netquality.diagno.tester.BaseTestResult;

/* JADX INFO: loaded from: classes2.dex */
public class a implements com.hiyo.netquality.diagno.tester.a<VpnBean> {
    private final Context a;

    public a(Context r1) {
        this.a = r1;
    }

    @NonNull
    public VpnBean a(@NonNull String r4) {
        boolean r0 = true;
        VpnBean r5 = new VpnBean(true);
        Context r1 = this.a;
        if (r1 == null) goto L12;
        r5.setUseVpn(e0.a.m(r1));
    L12:
        if (TextUtils.isEmpty(System.getProperty("http.proxyHost")) == false) goto L9;
        r0 = false;
    L9:
        r5.setUseProxy(r0);     // Catch: Throwable -> L11
    L10:
        return r5;
    }

    @Override // com.hiyo.netquality.diagno.tester.a
    @NonNull
    public /* bridge */ /* synthetic */ BaseTestResult executeTest(@NonNull String r1) {
        return a(r1);
    }
}
