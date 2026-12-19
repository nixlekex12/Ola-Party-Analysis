package com.huawei.secure.android.common.ssl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import com.huawei.secure.android.common.ssl.util.BksUtil;
import com.huawei.secure.android.common.ssl.util.d;
import com.huawei.secure.android.common.ssl.util.g;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: classes4.dex */
public class SecureX509SingleInstance {
    private static volatile SecureX509TrustManager b;

    static {
    }

    private SecureX509SingleInstance() {
    }

    @SuppressLint({"NewApi"})
    public static SecureX509TrustManager getInstance(Context r7) throws CertificateException, NoSuchAlgorithmException, KeyStoreException, IOException {
        long r0 = System.currentTimeMillis();
        if (r7 == null) goto L23;
        com.huawei.secure.android.common.ssl.util.c.a(r7);
        if (b == null) goto L7;
    L20:
        g.a("SecureX509SingleInstance", "SecureX509TrustManager getInstance: cost : " + (System.currentTimeMillis() - r0) + " ms");
        return b;
    L7:
        monitor-enter(SecureX509SingleInstance.class);
    L17:
        th = move-exception;
        throw th;
    L9:
        if (b != null) goto L15;
        InputStream r3 = BksUtil.getFilesBksIS(r7);     // Catch: Throwable -> L17
        if (r3 != null) goto L13;
        g.c("SecureX509SingleInstance", "get assets bks");     // Catch: Throwable -> L17
        r3 = r7.getAssets().open("hmsrootcas.bks");     // Catch: Throwable -> L17
    L14:
        b = new SecureX509TrustManager(r3, "");     // Catch: Throwable -> L17
        new d().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Context[]{r7});     // Catch: Throwable -> L17
        goto L15
    L13:
        g.c("SecureX509SingleInstance", "get files bks");     // Catch: Throwable -> L17
    L15:
        monitor-exit(SecureX509SingleInstance.class);     // Catch: Throwable -> L17
        goto L20
    L23:
        throw new NullPointerException("context is null");
    }

    public static void updateBks(InputStream r5) {
        g.c("SecureX509SingleInstance", "update bks");
        long r1 = System.currentTimeMillis();
        if (r5 != null) goto L5;
    L7:
        g.c("SecureX509SingleInstance", "SecureX509TrustManager update bks cost : " + (System.currentTimeMillis() - r1) + " ms");
        return;
    L5:
        if (b == null) goto L7;
        b = new SecureX509TrustManager(r5, "");
        SecureSSLSocketFactory.a(b);
        SecureApacheSSLSocketFactory.a(b);
        goto L7
    }
}
