package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public class dX implements Thread.UncaughtExceptionHandler {
    public static volatile boolean pvs;
    private final Thread.UncaughtExceptionHandler icD;
    private String vG;

    private dX() {
        this.icD = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        icD();
    }

    private void icD() {
        Context r0 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
        if (r0 != null) goto L8;
        return;
    L8:
        File r1 = new File(r0.getFilesDir(), "TTCache");     // Catch: Throwable -> L7
        r1.mkdirs();     // Catch: Throwable -> L7
        this.vG = r1.getPath();     // Catch: Throwable -> L7
        return;
    }

    public static dX pvs() {
        return new dX();
    }

    private void pvs(Thread r19, Throwable r20) {
        FileInputStream r4 = null;
        FileOutputStream r5 = null;
        r5 = null;
        r5 = null;
        FileInputStream r6 = null;
        r4 = null;
    L58:
        th = th;
        FileOutputStream r2 = null;
    L92:
        com.bytedance.sdk.component.utils.Ju.pvs("TTCrashHandler", "crash count error", th);     // Catch: Throwable -> L68
        if (r4 != null) goto L79;
    L65:
        if (r2 == null) goto L104;
        r2.close();     // Catch: Throwable -> L76
        return;
    L105:
        return;
    L104:
        return;
    L79:
        r4.close();     // Catch: Throwable -> L64
    L68:
        th = move-exception;
        if (r4 != null) goto L98;
    L73:
        if (r2 == null) goto L106;
        r2.close();     // Catch: Throwable -> L78
        throw th;
    L107:
        throw th;
    L106:
        throw th;
    L98:
        r4.close();     // Catch: Throwable -> L72
        goto L73
    L4:
        if (TextUtils.isEmpty(this.vG) == false) goto L7;
        icD();     // Catch: Throwable -> L58
    L7:
        if (TextUtils.isEmpty(this.vG) == false) goto L9;
        return;
    L9:
        File r7 = new File(this.vG, "tt_crash_count.properties");     // Catch: Throwable -> L58
        if (r7.exists() == true) goto L13;
    L47:
        Properties r0 = new Properties();     // Catch: Throwable -> L58
        r0.setProperty("crash_count", "1");     // Catch: Throwable -> L58
        r0.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L58
        r2 = new FileOutputStream(r7);     // Catch: Throwable -> L58
        r0.store(r2, "tt_crash_info");     // Catch: Throwable -> L56
        com.bytedance.sdk.component.utils.Ju.pvs("TTCrashHandler", "==first");     // Catch: Throwable -> L56
    L49:
        if (r6 != null) goto L94;
    L53:
        if (r2 == null) goto L103;
        r2.close();     // Catch: Throwable -> L77
        return;
    L102:
        return;
    L103:
        return;
    L94:
        r6.close();     // Catch: Throwable -> L52
    L56:
        th = th;
        goto L92
    L13:
        if (r7.isFile() == false) goto L47;
        if (r7.canRead() == false) goto L47;
        Properties r8 = new Properties();     // Catch: Throwable -> L58
        FileInputStream r10 = new FileInputStream(r7);     // Catch: Throwable -> L58
        r8.load(r10);     // Catch: Throwable -> L44
        String r11 = r8.getProperty("crash_count", "0");     // Catch: Throwable -> L44
        String r3 = r8.getProperty("crash_last_time", "0");     // Catch: Throwable -> L44
        int r12 = Integer.valueOf(r11).intValue();     // Catch: Throwable -> L44
        long r13 = Long.valueOf(r3).longValue();     // Catch: Throwable -> L44
        int r9 = 0;
        if ((System.currentTimeMillis() - r13) >= 300000) goto L20;
        int r14 = r12 + 1;     // Catch: Throwable -> L44
        boolean r15 = false;
    L22:
        if (r14 < 3) goto L24;
        boolean r16 = true;
    L25:
        if (r16 == true) goto L28;
        r9 = r14;
    L28:
        com.bytedance.sdk.component.utils.Ju.pvs("TTCrashHandler", "==" + r9 + ", " + r16 + ", " + r15);     // Catch: Throwable -> L44
        if (r16 == true) goto L88;
        r8.setProperty("crash_count", String.valueOf(r9));     // Catch: Throwable -> L44
        if (r15 == false) goto L36;
        r8.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L44
    L36:
        r2 = new FileOutputStream(r7);     // Catch: Throwable -> L44
        r8.store(r2, "tt_crash_info");     // Catch: Throwable -> L42
        r5 = r2;
    L39:
        if (r16 == false) goto L41;
        vG();     // Catch: Throwable -> L44
    L41:
        r2 = r5;
        r6 = r10;
    L42:
        th = th;
    L46:
        r4 = r10;
        goto L92
    L88:
        r7.delete();     // Catch: Throwable -> L32
        goto L39
    L24:
        r16 = false;
        goto L25
    L20:
        r14 = 1;
        r15 = true;
    L44:
        th = th;
        r2 = r5;
        goto L46
    }

    private void vG() {
        Method r4 = com.bytedance.sdk.component.utils.ZhG.pvs("com.bytedance.sdk.openadsdk.TTC2Proxy", "a", new Class[]{Context.class});     // Catch: Throwable -> L12
        if (r4 == null) goto L18;
        r4.invoke(null, new Object[]{com.bytedance.sdk.openadsdk.core.mnm.pvs()});     // Catch: Throwable -> L12
    L18:
        Method r0 = com.bytedance.sdk.component.utils.ZhG.pvs("com.bytedance.sdk.openadsdk.TTC3Proxy", "a", new Class[]{Context.class});     // Catch: Throwable -> L13
        if (r0 == null) goto L20;
        r0.invoke(null, new Object[]{com.bytedance.sdk.openadsdk.core.mnm.pvs()});     // Catch: Throwable -> L13
    L20:
        com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().pvs();     // Catch: Throwable -> L14
    L16:
        com.bytedance.sdk.component.adexpress.pvs.icD.icD.icD();     // Catch: Throwable -> L15
        return;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread r4, Throwable r5) {
        pvs = true;
        boolean r0 = false;
        com.bytedance.sdk.component.so.sUS.pvs(false);
        StringWriter r1 = new StringWriter();     // Catch: Throwable -> L7
        r5.printStackTrace(new PrintWriter(r1));     // Catch: Throwable -> L7
        String r2 = r1.toString();     // Catch: Throwable -> L7
        if (r2 == null) goto L8;
        r0 = r2.contains(AdSlot.class.getPackage().getName());     // Catch: Throwable -> L7
    L8:
        if (r0 == false) goto L10;
        pvs(r4, r5);
    L10:
        Thread.UncaughtExceptionHandler r3 = this.icD;
        if (r3 == null) goto L17;
        if (r3 == this) goto L18;
        r3.uncaughtException(r4, r5);
        return;
    L18:
        return;
    }
}
