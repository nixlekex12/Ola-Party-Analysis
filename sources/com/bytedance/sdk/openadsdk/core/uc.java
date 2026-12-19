package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class uc {
    private static final AtomicInteger Jd = null;
    private static final AtomicInteger icD = null;
    private static final AtomicInteger pvs = null;
    private static final AtomicInteger vG = null;

    static {
        AtomicInteger r0 = new AtomicInteger();
        pvs = r0;
        AtomicInteger r1 = new AtomicInteger();
        icD = r1;
        AtomicInteger r2 = new AtomicInteger();
        vG = r2;
        AtomicInteger r3 = new AtomicInteger();
        Jd = r3;
        r0.addAndGet(com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("encrypt_statistics_file", "encrypt_success_count", 0));
        r1.addAndGet(com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("encrypt_statistics_file", "encrypt_fail_count", 0));
        r2.addAndGet(com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("encrypt_statistics_file", "decrypt_success_count", 0));
        r3.addAndGet(com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("encrypt_statistics_file", "decrypt_fail_count", 0));
    }

    public uc() {
    }

    private static void icD() {
        final int r0 = pvs.get();
        final int r1 = icD.get();
        final int r2 = vG.get();
        final int r3 = Jd.get();
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("crypt_v4_statistics", false, new AnonymousClass1(r0, r1, r2, r3));
    }

    public static synchronized void icD(boolean r3) {
        monitor-enter(uc.class);
        if (r3 == false) goto L8;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("encrypt_statistics_file", "encrypt_success_count", Integer.valueOf(pvs.incrementAndGet()));     // Catch: Throwable -> L11
        monitor-exit(uc.class);
        return;
    L8:
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("encrypt_statistics_file", "encrypt_fail_count", Integer.valueOf(icD.incrementAndGet()));     // Catch: Throwable -> L11
        monitor-exit(uc.class);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public static void pvs() {
        long r0 = com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("encrypt_statistics_file", "upload_time_key", 0);     // Catch: Throwable -> L19
        if (r0 > 0) goto L5;
    L14:
        if (r0 > 0) goto L16;
    L17:
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L19
        return;
    L16:
        if (r0 > System.currentTimeMillis()) goto L17;
        return;
    L5:
        if ((System.currentTimeMillis() - r0) < 86400000) goto L14;
        icD();     // Catch: Throwable -> L19
        monitor-enter(uc.class);     // Catch: Throwable -> L19
        pvs.set(0);     // Catch: Throwable -> L11
        icD.set(0);     // Catch: Throwable -> L11
        vG.set(0);     // Catch: Throwable -> L11
        Jd.set(0);     // Catch: Throwable -> L11
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("encrypt_statistics_file");     // Catch: Throwable -> L11
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L11
        monitor-exit(uc.class);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    }

    public static void pvs(final int r1, final PangleEncryptConstant.CryptDataScene r2, final int r3) {
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("crypt_v4_fail", false, new AnonymousClass2(r1, r2, r3));
    }

    public static void pvs(JSONObject r1) {
        if (r1 != null) goto L4;
    L6:
        boolean r2 = false;
    L7:
        icD(r2);
        return;
    L4:
        if (r1.optInt("cypher") != 4) goto L6;
        r2 = true;
        goto L7
    }

    public static synchronized void pvs(boolean r3) {
        monitor-enter(uc.class);
        if (r3 == false) goto L8;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("encrypt_statistics_file", "decrypt_success_count", Integer.valueOf(vG.incrementAndGet()));     // Catch: Throwable -> L11
        monitor-exit(uc.class);
        return;
    L8:
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("encrypt_statistics_file", "decrypt_fail_count", Integer.valueOf(vG.incrementAndGet()));     // Catch: Throwable -> L11
        monitor-exit(uc.class);
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
