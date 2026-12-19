package com.hiyo.netquality.diagno.model.resource.localproxy;

import androidx.annotation.NonNull;
import com.hiyo.netquality.diagno.tester.BaseTestResult;

/* JADX INFO: loaded from: classes2.dex */
public class a implements com.hiyo.netquality.diagno.tester.a<LocalProxyBean> {
    public a() {
    }

    @NonNull
    public LocalProxyBean a(@NonNull String r3) {
        String r4 = System.getProperty("http.proxyHost");
        String r0 = System.getProperty("http.proxyPort");
        if (r0 != null) goto L6;
        r0 = "-1";
    L6:
        int r1 = Integer.parseInt(r0);
        LocalProxyBean r2 = new LocalProxyBean();
        r2.proxyAddress = r4;
        r2.proxyPort = r1;
        return r2;
    }

    @Override // com.hiyo.netquality.diagno.tester.a
    @NonNull
    public /* bridge */ /* synthetic */ BaseTestResult executeTest(@NonNull String r1) {
        return a(r1);
    }
}
