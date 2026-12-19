package com.huawei.secure.android.common.ssl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import com.huawei.secure.android.common.ssl.util.BksUtil;
import com.huawei.secure.android.common.ssl.util.e;
import com.huawei.secure.android.common.ssl.util.g;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: classes4.dex */
public class SSFSecureX509SingleInstance {
    private static volatile SecureX509TrustManager b;

    static {
    }

    private SSFSecureX509SingleInstance() {
    }

    @SuppressLint({"NewApi"})
    public static SecureX509TrustManager getInstance(Context r5) throws CertificateException, NoSuchAlgorithmException, KeyStoreException, IOException {
        if (r5 == null) goto L22;
        com.huawei.secure.android.common.ssl.util.c.a(r5);
        if (b != null) goto L20;
        monitor-enter(SSFSecureX509SingleInstance.class);
    L16:
        th = move-exception;
        throw th;
    L8:
        if (b != null) goto L14;
        InputStream r1 = BksUtil.getFilesBksIS(r5);     // Catch: Throwable -> L16
        if (r1 != null) goto L12;
        g.c("SSFSecureX509SingleInstance", "get assets bks");     // Catch: Throwable -> L16
        r1 = r5.getAssets().open("hmsrootcas.bks");     // Catch: Throwable -> L16
    L13:
        b = new SecureX509TrustManager(r1, "", true);     // Catch: Throwable -> L16
        new e().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Context[]{r5});     // Catch: Throwable -> L16
        goto L14
    L12:
        g.c("SSFSecureX509SingleInstance", "get files bks");     // Catch: Throwable -> L16
    L14:
        monitor-exit(SSFSecureX509SingleInstance.class);     // Catch: Throwable -> L16
    L20:
        return b;
    L22:
        throw new NullPointerException("context is null");
    }

    public static void updateBks(InputStream r7) {
        g.c("SSFSecureX509SingleInstance", "update bks");
        long r1 = System.currentTimeMillis();
        if (r7 != null) goto L5;
    L7:
        g.a("SSFSecureX509SingleInstance", "update bks cost : " + (System.currentTimeMillis() - r1) + " ms");
        return;
    L5:
        if (b == null) goto L7;
        b = new SecureX509TrustManager(r7, "", true);
        g.a("SSFSecureX509SingleInstance", "updateBks: new SecureX509TrustManager cost : " + (System.currentTimeMillis() - r1) + " ms");
        SSFCompatiableSystemCA.a(b);
        SASFCompatiableSystemCA.a(b);
        goto L7
    }
}
