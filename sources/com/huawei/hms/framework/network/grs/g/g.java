package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public class g extends a implements Callable<d> {
    private static final String i = "g";

    public g(String r1, int r2, c r3, Context r4, String r5, GrsBaseInfo r6, com.huawei.hms.framework.network.grs.e.c r7) {
        super(r1, r2, r3, r4, r5, r6, r7);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x012e: MOVE (r6 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:62:0x012e */
    @Override // java.util.concurrent.Callable
    public d call() {
        String r0 = i;
        Logger.i(r0, "Post call execute");
        long r4 = 0;
        HttpURLConnection r6 = null;
        InputStream r7 = null;
        byte[] r8 = null;
        long r9 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L43 IOException -> L45
        r4 = System.currentTimeMillis();     // Catch: IOException -> L40 Throwable -> L43
        HttpsURLConnection r10 = com.huawei.hms.framework.network.grs.h.f.a.a(c(), a(), e());     // Catch: IOException -> L40 Throwable -> L43
    L78:
        if (r10 != null) goto L13;
        Logger.w(r0, "create HttpsURLConnection instance by url return null.");     // Catch: IOException -> L38 Throwable -> L61
        if (r10 != null) goto L85;
    L12:
        return null;
    L85:
        r10.disconnect();     // Catch: Throwable -> L10 RuntimeException -> L11
    L11:
        Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException");
    L10:
        Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch Throwable");
        goto L12
    L13:
        r10.setRequestProperty("Content-Type", "application/json; charset=UTF-8");     // Catch: IOException -> L38 Throwable -> L61
        r10.setRequestMethod("POST");     // Catch: IOException -> L38 Throwable -> L61
        r10.setDoOutput(true);     // Catch: IOException -> L38 Throwable -> L61
        r10.setDoInput(true);     // Catch: IOException -> L38 Throwable -> L61
        if (b() == null) goto L18;
        String r1 = b().a();     // Catch: IOException -> L38 Throwable -> L61
    L21:
        if (TextUtils.isEmpty(r1) == false) goto L23;
        r1 = ContainerUtils.FIELD_DELIMITER;
    L23:
        r10.setRequestProperty("If-None-Match", r1);     // Catch: IOException -> L38 Throwable -> L61
        r10.connect();     // Catch: IOException -> L38 Throwable -> L61
        com.huawei.hms.framework.network.grs.h.f.a.a(r10, f().a("services", ""));     // Catch: IOException -> L38 Throwable -> L61
        int r11 = r10.getResponseCode();     // Catch: IOException -> L38 Throwable -> L61
        if (r11 == 200) goto L76;
    L31:
        Map<String, List<String>> r12 = r10.getHeaderFields();     // Catch: IOException -> L38 Throwable -> L61
        r10.disconnect();     // Catch: IOException -> L38 Throwable -> L61
        long r13 = SystemClock.elapsedRealtime();     // Catch: IOException -> L38 Throwable -> L61
        long r16 = System.currentTimeMillis();     // Catch: IOException -> L38 Throwable -> L61
        if (r8 != null) goto L34;
        byte[] r2 = new byte[0];     // Catch: IOException -> L38 Throwable -> L61
    L35:
        this.a = new d(r11, r12, r2, r13 - r9);     // Catch: IOException -> L38 Throwable -> L61
        r10.disconnect();     // Catch: Throwable -> L69 RuntimeException -> L70
    L56:
        this.a.b(c());
        this.a.a(d());
        this.a.b(r4);
        this.a.a(r16);
        if (b() == null) goto L60;
        b().a(this.a);
    L60:
        return this.a;
    L54:
        Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException");
    L52:
        Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch Throwable");
        goto L56
    L34:
        r2 = r8;
        goto L35
    L76:
        r7 = r10.getInputStream();     // Catch: Throwable -> L28
        byte[] r3 = IoUtils.toByteArray(r7);     // Catch: Throwable -> L28
        IoUtils.closeSecure(r7);     // Catch: IOException -> L38 Throwable -> L61
        r8 = r3;
    L28:
        th = move-exception;
        IoUtils.closeSecure(r7);     // Catch: IOException -> L38 Throwable -> L61
        throw th;     // Catch: IOException -> L38 Throwable -> L61
    L18:
        r1 = "";
    L38:
        e = e;
    L42:
        long r18 = r4;
        r4 = r9;
        long r14 = r18;
    L47:
        long r15 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L61
        r16 = System.currentTimeMillis();     // Catch: Throwable -> L61
        Logger.w(i, "RequestCallableV2 run task catch IOException", e);     // Catch: Throwable -> L61
        this.a = new d(e, r15 - r4);     // Catch: Throwable -> L61
        if (r10 != null) goto L81;
    L55:
        r4 = r14;
        goto L56
    L81:
        r10.disconnect();     // Catch: Throwable -> L51 RuntimeException -> L53
    L53:
        r4 = r14;
    L51:
        r4 = r14;
    L40:
        e = e;
        r10 = null;
    L43:
        th = th;
    L63:
        if (r6 != null) goto L83;
    L68:
        throw th;
    L83:
        r6.disconnect();     // Catch: Throwable -> L66 RuntimeException -> L67
    L67:
        Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException");
    L66:
        Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch Throwable");
    L45:
        e = e;
        r10 = null;
        r14 = 0;
    L61:
        th = th;
        r6 = r9;
        goto L63
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ d call() {
        return call();
    }
}
