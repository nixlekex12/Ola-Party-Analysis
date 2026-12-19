package com.bytedance.adsdk.lottie.Jd;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class pvs implements Jd {
    private final HttpURLConnection pvs;

    public pvs(HttpURLConnection r1) {
        this.pvs = r1;
    }

    private String pvs(HttpURLConnection r3) throws IOException {
        BufferedReader r0 = new BufferedReader(new InputStreamReader(r3.getErrorStream()));
        StringBuilder r4 = new StringBuilder();
    L17:
        String r1 = r0.readLine();     // Catch: Throwable -> L10
        if (r1 == null) goto L19;
        r4.append(r1);     // Catch: Throwable -> L10
        r4.append('\n');     // Catch: Throwable -> L10
        goto L17
    L19:
        r0.close();     // Catch: Exception -> L13
    L9:
        return r4.toString();
    L10:
        th = move-exception;
        r0.close();     // Catch: Exception -> L14
    L12:
        throw th;
    }

    @Override // com.bytedance.adsdk.lottie.Jd.Jd
    public String Jd() {
    L8:
        e = move-exception;
        return e.getMessage();
    L3:
        if (pvs() == false) goto L6;
        return null;
    L6:
        return "Unable to fetch " + this.pvs.getURL() + ". Failed with " + this.pvs.getResponseCode() + "\n" + pvs(this.pvs);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.pvs.disconnect();
    }

    @Override // com.bytedance.adsdk.lottie.Jd.Jd
    public InputStream icD() throws IOException {
        return this.pvs.getInputStream();
    }

    @Override // com.bytedance.adsdk.lottie.Jd.Jd
    public boolean pvs() {
        if ((this.pvs.getResponseCode() / 100) != 2) goto L11;
        return true;
    L11:
        return false;
    L12:
        return false;
    }

    @Override // com.bytedance.adsdk.lottie.Jd.Jd
    public String vG() {
        return this.pvs.getContentType();
    }
}
