package com.hiyo.netquality.diagno.model.resource.wifiauth;

import androidx.annotation.NonNull;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: loaded from: classes2.dex */
public class a implements com.hiyo.netquality.diagno.tester.a<WifiAuthBean> {
    public a() {
    }

    @NonNull
    public WifiAuthBean a(@NonNull String r5) {
        WifiAuthBean r6 = new WifiAuthBean(true);
        HttpURLConnection r1 = (HttpURLConnection) new URL("https://clients3.google.com/generate_204").openConnection();     // Catch: IOException -> L7
        r1.setConnectTimeout(7000);     // Catch: IOException -> L7
        r1.setReadTimeout(7000);     // Catch: IOException -> L7
        r1.setDoInput(false);     // Catch: IOException -> L7
        r1.connect();     // Catch: IOException -> L7
        if (r1.getResponseCode() == 204) goto L17;
        r6.setResult(false);     // Catch: IOException -> L7
        return r6;
    L17:
        return r6;
    L7:
        e = move-exception;
        if ((e instanceof SSLHandshakeException) == false) goto L11;
    L18:
        r6.setResult(false);
        return r6;
    L11:
        if (e.toString().contains("CertPathValidatorException") == true) goto L18;
        if (e.toString().contains("Trust anchor for certification path not found") == true) goto L18;
        if (e.toString().contains("ERR_CERT_AUTHORITY_INVALID") == false) goto L17;
        goto L17
    }

    @Override // com.hiyo.netquality.diagno.tester.a
    @NonNull
    public /* bridge */ /* synthetic */ BaseTestResult executeTest(@NonNull String r1) {
        return a(r1);
    }
}
