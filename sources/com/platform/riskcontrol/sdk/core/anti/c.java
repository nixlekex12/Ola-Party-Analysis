package com.platform.riskcontrol.sdk.core.anti;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.yy.base.taskexecutor.hook.g;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static String a = "RiskImpl";
    private static Executor b;
    private static final Handler c = null;

    static {
        c = new Handler(Looper.getMainLooper());
    }

    private static byte[] a(byte[] r3, byte[] r4) throws Exception {
        SecretKeySpec r0 = new SecretKeySpec(r3, "AES");
        Cipher r5 = Cipher.getInstance("AES");
        r5.init(2, r0, new IvParameterSpec(new byte[r5.getBlockSize()]));
        return r5.doFinal(r4);
    }

    public static synchronized Executor b() {
        monitor-enter(c.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (b != null) goto L7;
        b = new g(1, 2, 5, TimeUnit.SECONDS, new LinkedBlockingQueue(), "\u200bcom.platform.riskcontrol.sdk.core.anti.AntiUtils", "com.platform.riskcontrol.sdk.core.anti.AntiUtils#getExecutor");     // Catch: Throwable -> L10
    L7:
        Executor r1 = b;     // Catch: Throwable -> L10
        monitor-exit(c.class);
        return r1;
    }

    protected static native String c(Context r0);

    private static String d(String r1, int r2, String r3) {
        int r0 = r1.length();
        if (r0 >= r2) goto L6;
    L4:
        if (r0 >= r2) goto L6;
        StringBuffer r4 = new StringBuffer();
        r4.append(r1);
        r4.append(r3);
        r1 = r4.toString();
        r0 = r1.length();
    L6:
        return r1;
    }

    private static String e(byte[] r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        StringBuffer r0 = new StringBuffer(r3.length * 2);
        int r1 = 0;
    L7:
        if (r1 >= r3.length) goto L10;
        r0.append((char) r3[r1]);
        r1 = r1 + 1;
        goto L7
    L10:
        return r0.toString();
    }
}
