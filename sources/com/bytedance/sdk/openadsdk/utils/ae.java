package com.bytedance.sdk.openadsdk.utils;

import android.os.Looper;
import android.text.TextUtils;
import com.yy.base.taskexecutor.hook.g;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private static volatile com.bytedance.sdk.component.so.vG.sUS Jd;
    private static volatile com.bytedance.sdk.component.so.vG.sUS Mxy;
    private static volatile com.bytedance.sdk.component.so.vG.sUS NB;
    private static volatile com.bytedance.sdk.component.so.vG.sUS Wyp;
    private static volatile boolean icD;
    private static volatile ThreadPoolExecutor pvs;
    private static volatile com.bytedance.sdk.component.so.vG.sUS sUS;
    private static volatile com.bytedance.sdk.component.so.vG.sUS so;
    private static volatile com.bytedance.sdk.component.so.vG.sUS vG;
    private static volatile com.bytedance.sdk.component.so.vG.sUS yiw;

    static {
        com.bytedance.sdk.component.so.vG.vG.pvs(new AnonymousClass1());
        com.bytedance.sdk.component.so.vG.vG.pvs(new AnonymousClass3());
        pvs = null;
        icD = false;
    }

    public ae() {
    }

    private static com.bytedance.sdk.component.so.vG.sUS IP() {
        com.bytedance.sdk.component.so.vG.sUS r0 = Jd;
        if (pvs(r0) == true) goto L5;
        return r0;
    L5:
        monitor-enter(ae.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (pvs(Jd) == true) goto L21;
    L12:
        com.bytedance.sdk.component.so.vG.sUS r1 = Jd;     // Catch: Throwable -> L15
        monitor-exit(ae.class);     // Catch: Throwable -> L15
        return r1;
    L21:
        Jd = pvs("log", Jd);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        th.getMessage();     // Catch: Throwable -> L15
        goto L12
    }

    public static ExecutorService Jd() {
        if (Wyp() == false) goto L7;
        return Ju();
    L7:
        return com.bytedance.sdk.component.so.sUS.icD();
    }

    public static void Jd(final com.bytedance.sdk.component.so.so r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (dX.pvs == false) goto L8;
        return;
    L8:
        if (Wyp() == false) goto L11;
        ThreadPoolExecutor r0 = kj();
        final String r2 = r3.getName();
        r0.execute(new AnonymousClass9(r2, r3));
        return;
    L11:
        com.bytedance.sdk.component.so.sUS.NB(r3);
    }

    private static com.bytedance.sdk.component.so.vG.sUS Ju() {
        com.bytedance.sdk.component.so.vG.sUS r0 = sUS;
        if (pvs(r0) == true) goto L5;
        return r0;
    L5:
        monitor-enter(ae.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (pvs(sUS) == true) goto L21;
    L12:
        com.bytedance.sdk.component.so.vG.sUS r1 = sUS;     // Catch: Throwable -> L15
        monitor-exit(ae.class);     // Catch: Throwable -> L15
        return r1;
    L21:
        sUS = pvs("cache", sUS);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        th.getMessage();     // Catch: Throwable -> L15
        goto L12
    }

    public static com.bytedance.sdk.component.so.vG.sUS Mxy() {
        com.bytedance.sdk.component.so.vG.sUS r0 = Wyp;
        if (pvs(r0) == true) goto L5;
        return r0;
    L5:
        monitor-enter(ae.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (pvs(Wyp) == true) goto L21;
    L12:
        com.bytedance.sdk.component.so.vG.sUS r1 = Wyp;     // Catch: Throwable -> L15
        monitor-exit(ae.class);     // Catch: Throwable -> L15
        return r1;
    L21:
        Wyp = pvs("net", Wyp);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        th.getMessage();     // Catch: Throwable -> L15
        goto L12
    }

    public static void NB(final com.bytedance.sdk.component.so.so r3) {
        if (dX.pvs == false) goto L6;
        return;
    L6:
        if (Wyp() == false) goto L9;
        ThreadPoolExecutor r0 = kj();
        final String r2 = r3.getName();
        r0.execute(new AnonymousClass2(r2, r3, r3));
        return;
    L9:
        ThreadPoolExecutor r1 = qh();
        r1.execute(r3);
        if (icD == false) goto L12;
        return;
    L12:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.BiC() == false) goto L16;
        icD = true;
        r1.setCorePoolSize(com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().UYh());
        return;
    }

    public static boolean NB() {
        if (Looper.getMainLooper() != Looper.myLooper()) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean Wyp() {
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.BiC() == true) goto L5;
        return true;
    L5:
        return com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().wjr();
    }

    private static com.bytedance.sdk.component.so.vG.sUS bNS() {
        com.bytedance.sdk.component.so.vG.sUS r0 = NB;
        if (pvs(r0) == true) goto L5;
        return r0;
    L5:
        monitor-enter(ae.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (pvs(NB) == true) goto L21;
    L12:
        com.bytedance.sdk.component.so.vG.sUS r1 = NB;     // Catch: Throwable -> L15
        monitor-exit(ae.class);     // Catch: Throwable -> L15
        return r1;
    L21:
        NB = pvs("aidl", NB);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        th.getMessage();     // Catch: Throwable -> L15
        goto L12
    }

    private static com.bytedance.sdk.component.so.vG.sUS.pvs icD(String r14) {
        if (TextUtils.isEmpty(r14) == false) goto L5;
        r14 = "unknown";
    L5:
        com.bytedance.sdk.component.so.vG.sUS.pvs r0 = new com.bytedance.sdk.component.so.vG.sUS.pvs();
        r14.hashCode();
        switch(r14.hashCode()) {
            case -1308979344: goto L37;
            case 3107: goto L33;
            case 3366: goto L29;
            case 107332: goto L25;
            case 108957: goto L21;
            case 2993840: goto L17;
            case 94416770: goto L13;
            case 100313435: goto L9;
            default: goto L7;
        };
    L7:
        byte r1 = -1;
    L40:
        com.bytedance.sdk.component.so.vG.sUS.pvs r15 = r0.pvs(r14);
        switch(r1) {
            case 0: goto L45;
            case 1: goto L51;
            case 2: goto L50;
            case 3: goto L48;
            case 4: goto L47;
            case 5: goto L45;
            case 6: goto L44;
            case 7: goto L43;
            default: goto L42;
        };
    L42:
        com.bytedance.sdk.component.so.vG.sUS.pvs r16 = r15.pvs(8).icD(16);
    L49:
        com.bytedance.sdk.component.so.vG.sUS.pvs r17 = r16.vG(2);
    L53:
        com.bytedance.sdk.component.so.vG.sUS.pvs r18 = r17.pvs(20000);
    L54:
        com.bytedance.sdk.component.so.vG.sUS.pvs r19 = r18.pvs(true).NB(-1).Jd(10);
    L56:
        return r19.icD(false);
    L43:
        com.bytedance.sdk.component.so.vG.sUS.pvs r110 = r15.pvs(3).icD(3);
    L52:
        r17 = r110.vG(0);
        goto L53
    L44:
        r19 = r15.pvs(0).icD(0).vG(0).pvs(5000).pvs(true).NB(-1).Jd(20);
        goto L56
    L45:
        com.bytedance.sdk.component.so.vG.sUS.pvs r111 = r15.pvs(2).icD(4);
    L46:
        r18 = r111.vG(0).pvs(10000);
        goto L54
    L47:
        r111 = r15.pvs(10).icD(10);
        goto L46
    L48:
        r16 = r15.pvs(4).icD(6);
        goto L49
    L50:
        r110 = r15.pvs(4).icD(10);
        goto L52
    L51:
        r110 = r15.pvs(4).icD(4);
        goto L52
    L9:
        if (r14.equals("image") == false) goto L7;
        r1 = 7;
        goto L40
    L13:
        if (r14.equals("cache") == false) goto L7;
        r1 = 6;
        goto L40
    L17:
        if (r14.equals("aidl") == false) goto L7;
        r1 = 5;
        goto L40
    L21:
        if (r14.equals("net") == false) goto L7;
        r1 = 4;
        goto L40
    L25:
        if (r14.equals("log") == false) goto L7;
        r1 = 3;
        goto L40
    L29:
        if (r14.equals("io") == false) goto L7;
        r1 = 2;
        goto L40
    L33:
        if (r14.equals("ad") == false) goto L7;
        r1 = 1;
        goto L40
    L37:
        if (r14.equals("express") == false) goto L7;
        r1 = 0;
        goto L40
    }

    public static ExecutorService icD() {
        if (Wyp() == false) goto L7;
        return mnm();
    L7:
        return com.bytedance.sdk.component.so.sUS.Wyp();
    }

    public static void icD(final com.bytedance.sdk.component.so.so r3) {
        if (dX.pvs == false) goto L6;
        return;
    L6:
        if (Wyp() == false) goto L9;
        com.bytedance.sdk.component.so.vG.sUS r0 = vA();
        final String r2 = r3.getName();
        r0.execute(new AnonymousClass5(r2, r3));
        return;
    L9:
        com.bytedance.sdk.component.so.sUS.icD(r3);
    }

    public static void icD(final com.bytedance.sdk.component.so.so r2, int r3) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (dX.pvs == false) goto L8;
        return;
    L8:
        if (Wyp() == false) goto L11;
        final String r1 = r2.getName();
        com.bytedance.sdk.component.so.vG.icD r0 = new AnonymousClass8(r1, r2);
        r0.pvs(r3);
        IP().execute(r0);
        return;
    L11:
        com.bytedance.sdk.component.so.sUS.icD(r2, r3);
    }

    private static ThreadPoolExecutor kj() {
        com.bytedance.sdk.component.so.vG.sUS r0 = vG;
        if (pvs(r0) == true) goto L5;
        return r0;
    L5:
        monitor-enter(ae.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (pvs(vG) == true) goto L21;
    L12:
        com.bytedance.sdk.component.so.vG.sUS r1 = vG;     // Catch: Throwable -> L15
        monitor-exit(ae.class);     // Catch: Throwable -> L15
        return r1;
    L21:
        vG = pvs("ad", vG);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        th.getMessage();     // Catch: Throwable -> L15
        goto L12
    }

    private static com.bytedance.sdk.component.so.vG.sUS mnm() {
        com.bytedance.sdk.component.so.vG.sUS r0 = so;
        if (pvs(r0) == true) goto L5;
        return r0;
    L5:
        monitor-enter(ae.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (pvs(so) == true) goto L21;
    L12:
        com.bytedance.sdk.component.so.vG.sUS r1 = so;     // Catch: Throwable -> L15
        monitor-exit(ae.class);     // Catch: Throwable -> L15
        return r1;
    L21:
        so = pvs("image", so);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        th.getMessage();     // Catch: Throwable -> L15
        goto L12
    }

    private static com.bytedance.sdk.component.so.vG.sUS.pvs pvs(String r11) {
        com.bytedance.sdk.component.so.vG.sUS.pvs r7 = icD(r11);
    L31:
        th = move-exception;
        th.getMessage();
    L33:
        return r7;
    L4:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.BiC() == false) goto L33;
        r7.icD(true);     // Catch: Throwable -> L31
        JSONObject r9 = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().FN();     // Catch: Throwable -> L31
        JSONObject r10 = null;
        if (r9 == null) goto L8;
        r10 = r9.optJSONObject(r11);     // Catch: Throwable -> L31
    L8:
        if (r10 == null) goto L33;
        r7.icD(true);     // Catch: Throwable -> L31
        if (r10.has("coreSize") == false) goto L13;
        r7.pvs(r10.optInt("coreSize"));     // Catch: Throwable -> L31
    L13:
        if (r10.has("maxSize") == false) goto L16;
        r7.icD(r10.optInt("maxSize"));     // Catch: Throwable -> L31
    L16:
        if (r10.has("createSize") == false) goto L19;
        r7.vG(r10.optInt("createSize"));     // Catch: Throwable -> L31
    L19:
        if (r10.has("keepAlive") == false) goto L22;
        r7.pvs(r10.optInt("keepAlive"));     // Catch: Throwable -> L31
    L22:
        if (r10.has("allowCoreTimeOut") == false) goto L25;
        r7.pvs(r10.optBoolean("allowCoreTimeOut"));     // Catch: Throwable -> L31
    L25:
        if (r10.has("reportLogThreshold") == false) goto L28;
        r7.NB(r10.optInt("reportLogThreshold"));     // Catch: Throwable -> L31
    L28:
        if (r10.has("logTaskCount") == false) goto L33;
        r7.Jd(r10.optInt("logTaskCount"));     // Catch: Throwable -> L31
        goto L33
    }

    private static com.bytedance.sdk.component.so.vG.sUS pvs(String r0, com.bytedance.sdk.component.so.vG.sUS r1) {
        com.bytedance.sdk.component.so.vG.sUS.pvs r2 = pvs(r0);
        if (r1 == null) goto L5;
        r1.pvs(r2);
        return r1;
    L5:
        return r2.pvs();
    }

    public static ScheduledExecutorService pvs() {
        return com.bytedance.sdk.component.so.sUS.sUS();
    }

    public static void pvs(final com.bytedance.sdk.component.so.so r3) {
        if (dX.pvs == false) goto L6;
        return;
    L6:
        if (Wyp() == false) goto L9;
        com.bytedance.sdk.component.so.vG.sUS r0 = Ju();
        final String r2 = r3.getName();
        r0.execute(new AnonymousClass4(r2, r3));
        return;
    L9:
        com.bytedance.sdk.component.so.sUS.pvs(r3);
    }

    public static void pvs(final com.bytedance.sdk.component.so.so r2, int r3) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (dX.pvs == false) goto L8;
        return;
    L8:
        if (Wyp() == false) goto L11;
        final String r1 = r2.getName();
        com.bytedance.sdk.component.so.vG.icD r0 = new AnonymousClass6(r1, r2);
        r0.pvs(r3);
        vA().execute(r0);
        return;
    L11:
        com.bytedance.sdk.component.so.sUS.pvs(r2, 5, r3);
    }

    public static void pvs(com.bytedance.sdk.component.so.vG.icD r1) {
        Mxy().execute(r1);
    }

    public static void pvs(Runnable r1) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (dX.pvs == false) goto L8;
        return;
    L8:
        if (NB() == false) goto L11;
        r1.run();
        return;
    L11:
        com.bytedance.sdk.openadsdk.core.Ju.vG().post(r1);
    }

    private static boolean pvs(com.bytedance.sdk.component.so.vG.sUS r0) {
        if (r0 != null) goto L4;
        return true;
    L4:
        if (r0.vG() == false) goto L6;
        return false;
    L6:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.BiC() == true) goto L13;
        return false;
    L13:
        return true;
    }

    private static ThreadPoolExecutor qh() {
        if (pvs != null) goto L19;
        monitor-enter(ae.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (pvs == null) goto L9;
    L13:
        monitor-exit(ae.class);     // Catch: Throwable -> L15
        goto L19
    L9:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.BiC() == false) goto L11;
        int r1 = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().UYh();     // Catch: Throwable -> L15
        icD = true;     // Catch: Throwable -> L15
        int r3 = r1;
    L12:
        pvs = new g(r3, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), "\u200bcom.bytedance.sdk.openadsdk.utils.ae", "com.bytedance.sdk.openadsdk.utils.ae#qh");     // Catch: Throwable -> L15
        goto L13
    L11:
        r3 = 4;
    L19:
        return pvs;
    }

    public static boolean sUS() {
        if (Wyp() == false) goto L5;
        String r0 = "pag_log";
    L6:
        String r1 = Thread.currentThread().getName();
        if (TextUtils.isEmpty(r1) == false) goto L11;
        return false;
    L11:
        return r1.startsWith(r0);
    L5:
        r0 = "csj_log";
        goto L6
    }

    public static com.bytedance.sdk.component.so.vG.sUS so() {
        com.bytedance.sdk.component.so.vG.sUS r0 = Mxy;
        if (pvs(r0) == true) goto L5;
        return r0;
    L5:
        monitor-enter(ae.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (pvs(Mxy) == true) goto L21;
    L12:
        com.bytedance.sdk.component.so.vG.sUS r1 = Mxy;     // Catch: Throwable -> L15
        monitor-exit(ae.class);     // Catch: Throwable -> L15
        return r1;
    L21:
        Mxy = pvs("express", Mxy);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        th.getMessage();     // Catch: Throwable -> L15
        goto L12
    }

    private static com.bytedance.sdk.component.so.vG.sUS vA() {
        com.bytedance.sdk.component.so.vG.sUS r0 = yiw;
        if (pvs(r0) == true) goto L5;
        return r0;
    L5:
        monitor-enter(ae.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (pvs(yiw) == true) goto L21;
    L12:
        com.bytedance.sdk.component.so.vG.sUS r1 = yiw;     // Catch: Throwable -> L15
        monitor-exit(ae.class);     // Catch: Throwable -> L15
        return r1;
    L21:
        yiw = pvs("io", yiw);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        th.getMessage();     // Catch: Throwable -> L15
        goto L12
    }

    public static ExecutorService vG() {
        if (Wyp() == false) goto L7;
        return IP();
    L7:
        return com.bytedance.sdk.component.so.sUS.Jd();
    }

    public static void vG(final com.bytedance.sdk.component.so.so r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (dX.pvs == false) goto L8;
        return;
    L8:
        if (Wyp() == false) goto L11;
        com.bytedance.sdk.component.so.vG.sUS r0 = IP();
        final String r2 = r3.getName();
        r0.execute(new AnonymousClass7(r2, r3));
        return;
    L11:
        com.bytedance.sdk.component.so.sUS.vG(r3);
    }

    public static void vG(final com.bytedance.sdk.component.so.so r2, int r3) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (dX.pvs == false) goto L8;
        return;
    L8:
        if (Wyp() == false) goto L11;
        com.bytedance.sdk.component.so.vG.sUS r4 = bNS();
        final String r1 = r2.getName();
        r4.execute(new AnonymousClass10(r1, r2));
        return;
    L11:
        com.bytedance.sdk.component.so.sUS.vG(r2, r3);
    }

    public static ExecutorService yiw() {
        if (Wyp() == false) goto L7;
        return vA();
    L7:
        return com.bytedance.sdk.component.so.sUS.vG();
    }
}
