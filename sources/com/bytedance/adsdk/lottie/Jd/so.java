package com.bytedance.adsdk.lottie.Jd;

import android.content.Context;
import android.util.Pair;
import com.bytedance.adsdk.lottie.qh;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class so {
    private final sUS icD;
    private final yiw pvs;

    public so(yiw r1, sUS r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    @WorkerThread
    private com.bytedance.adsdk.lottie.sUS icD(Context r4, String r5, String r6) {
        if (r6 == null) goto L18;
        yiw r1 = this.pvs;
        if (r1 == null) goto L18;
        Pair<vG, InputStream> r7 = r1.pvs(r5);
        if (r7 != null) goto L10;
        return null;
    L10:
        vG r2 = (vG) r7.first;
        InputStream r8 = (InputStream) r7.second;
        if (r2 != vG.icD) goto L13;
        qh<com.bytedance.adsdk.lottie.sUS> r9 = com.bytedance.adsdk.lottie.yiw.pvs(r4, new ZipInputStream(r8), r6);
    L15:
        if (r9.pvs() == null) goto L18;
        return r9.pvs();
    L13:
        r9 = com.bytedance.adsdk.lottie.yiw.icD(r8, r6);
    L18:
        return null;
    }

    private qh<com.bytedance.adsdk.lottie.sUS> pvs(Context r2, String r3, InputStream r4, String r5) throws IOException {
        if (r5 == null) goto L9;
        yiw r6 = this.pvs;
        if (r6 == null) goto L9;
        return com.bytedance.adsdk.lottie.yiw.pvs(r2, new ZipInputStream(new FileInputStream(r6.pvs(r3, r4, vG.icD))), r3);
    L9:
        return com.bytedance.adsdk.lottie.yiw.pvs(r2, new ZipInputStream(r4), null);
    }

    private qh<com.bytedance.adsdk.lottie.sUS> pvs(Context r2, String r3, InputStream r4, String r5, String r6) throws IOException {
        if (r5 != null) goto L5;
        r5 = "application/json";
    L5:
        if (r5.contains("application/zip") == false) goto L7;
    L14:
        vG r7 = vG.icD;
        qh<com.bytedance.adsdk.lottie.sUS> r8 = pvs(r2, r3, r4, r6);
        vG r9 = r7;
    L15:
        if (r6 != null) goto L17;
    L21:
        return r8;
    L17:
        if (r8.pvs() == null) goto L21;
        yiw r10 = this.pvs;
        if (r10 == null) goto L21;
        r10.pvs(r3, r9);
        goto L21
    L7:
        if (r5.contains("application/x-zip") == true) goto L14;
        if (r5.contains("application/x-zip-compressed") == true) goto L14;
        if (r3.split("\\?")[0].endsWith(".lottie") == true) goto L14;
        r9 = vG.pvs;
        r8 = pvs(r3, r4, r6);
        goto L15
    }

    private qh<com.bytedance.adsdk.lottie.sUS> pvs(String r2, InputStream r3, String r4) throws IOException {
        if (r4 == null) goto L9;
        yiw r5 = this.pvs;
        if (r5 == null) goto L9;
        return com.bytedance.adsdk.lottie.yiw.icD(new FileInputStream(r5.pvs(r2, r3, vG.pvs).getAbsolutePath()), r2);
    L9:
        return com.bytedance.adsdk.lottie.yiw.icD(r3, null);
    }

    @WorkerThread
    private qh<com.bytedance.adsdk.lottie.sUS> vG(Context r9, String r10, String r11) {
        Closeable r0 = null;
        Jd r1 = this.icD.pvs(r10);     // Catch: Throwable -> L11 Exception -> L13
        if (r1.pvs() == false) goto L8;
        qh<com.bytedance.adsdk.lottie.sUS> r12 = pvs(r9, r10, r1.icD(), r1.vG(), r11);     // Catch: Throwable -> L11 Exception -> L13
        r12.pvs();     // Catch: Throwable -> L11 Exception -> L13
        r1.close();     // Catch: IOException -> L21
    L7:
        return r12;
    L8:
        qh<com.bytedance.adsdk.lottie.sUS> r13 = new qh(new IllegalArgumentException(r1.Jd()));     // Catch: Throwable -> L11 Exception -> L13
        r1.close();     // Catch: IOException -> L22
    L10:
        return r13;
    L13:
        e = move-exception;
        qh<com.bytedance.adsdk.lottie.sUS> r14 = new qh(e);     // Catch: Throwable -> L11
        if (0 != 0) goto L29;
    L17:
        return r14;
    L29:
        r0.close();     // Catch: IOException -> L24
    L11:
        th = move-exception;
        if (0 != 0) goto L25;
    L20:
        throw th;
    L25:
        r0.close();     // Catch: IOException -> L23
        goto L20
    }

    @WorkerThread
    public qh<com.bytedance.adsdk.lottie.sUS> pvs(Context r2, String r3, String r4) {
        com.bytedance.adsdk.lottie.sUS r0 = icD(r2, r3, r4);
        if (r0 == null) goto L7;
        return new qh(r0);
    L7:
        return vG(r2, r3, r4);
    }
}
