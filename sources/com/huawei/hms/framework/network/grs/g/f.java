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
public class f extends a implements Callable<d> {
    private static final String i = "f";

    public f(String r9, int r10, c r11, Context r12, String r13, GrsBaseInfo r14) {
        super(r9, r10, r11, r12, r13, r14, null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0112: MOVE (r6 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:61:0x0112 */
    @Override // java.util.concurrent.Callable
    public d call() {
        String r0 = i;
        Logger.i(r0, "Get call execute");
        long r4 = 0;
        HttpURLConnection r6 = null;
        InputStream r7 = null;
        byte[] r8 = null;
        long r9 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L42 IOException -> L44
        r4 = System.currentTimeMillis();     // Catch: IOException -> L39 Throwable -> L42
        HttpsURLConnection r10 = com.huawei.hms.framework.network.grs.h.f.a.a(c(), a(), e());     // Catch: IOException -> L39 Throwable -> L42
    L75:
        if (r10 != null) goto L13;
        Logger.w(r0, "create HttpsURLConnection instance by url return null.");     // Catch: IOException -> L37 Throwable -> L60
        if (r10 != null) goto L82;
    L12:
        return null;
    L82:
        r10.disconnect();     // Catch: Throwable -> L10 RuntimeException -> L11
    L11:
        Logger.w(i, "RequestCallableV1 disconnect HttpsURLConnection catch RuntimeException");
    L10:
        Logger.w(i, "RequestCallableV1 disconnect HttpsURLConnection catch Throwable");
        goto L12
    L13:
        r10.setRequestMethod("GET");     // Catch: IOException -> L37 Throwable -> L60
        if (b() == null) goto L17;
        String r1 = b().a();     // Catch: IOException -> L37 Throwable -> L60
    L20:
        if (TextUtils.isEmpty(r1) == false) goto L22;
        r1 = ContainerUtils.FIELD_DELIMITER;
    L22:
        r10.setRequestProperty("If-None-Match", r1);     // Catch: IOException -> L37 Throwable -> L60
        r10.connect();     // Catch: IOException -> L37 Throwable -> L60
        int r12 = r10.getResponseCode();     // Catch: IOException -> L37 Throwable -> L60
        if (r12 == 200) goto L76;
    L30:
        Map<String, List<String>> r13 = r10.getHeaderFields();     // Catch: IOException -> L37 Throwable -> L60
        r10.disconnect();     // Catch: IOException -> L37 Throwable -> L60
        long r11 = SystemClock.elapsedRealtime();     // Catch: IOException -> L37 Throwable -> L60
        long r17 = System.currentTimeMillis();     // Catch: IOException -> L37 Throwable -> L60
        if (r8 != null) goto L33;
        byte[] r14 = new byte[0];     // Catch: IOException -> L37 Throwable -> L60
    L34:
        this.a = new d(r12, r13, r14, r11 - r9);     // Catch: IOException -> L37 Throwable -> L60
        r10.disconnect();     // Catch: Throwable -> L68 RuntimeException -> L69
    L55:
        this.a.b(c());
        this.a.a(d());
        this.a.b(r4);
        this.a.a(r17);
        if (b() == null) goto L59;
        b().a(this.a);
    L59:
        return this.a;
    L53:
        Logger.w(i, "RequestCallableV1 disconnect HttpsURLConnection catch RuntimeException");
    L51:
        Logger.w(i, "RequestCallableV1 disconnect HttpsURLConnection catch Throwable");
        goto L55
    L33:
        r14 = r8;
        goto L34
    L76:
        r7 = r10.getInputStream();     // Catch: Throwable -> L27
        byte[] r2 = IoUtils.toByteArray(r7);     // Catch: Throwable -> L27
        IoUtils.closeSecure(r7);     // Catch: IOException -> L37 Throwable -> L60
        r8 = r2;
    L27:
        th = move-exception;
        IoUtils.closeSecure(r7);     // Catch: IOException -> L37 Throwable -> L60
        throw th;     // Catch: IOException -> L37 Throwable -> L60
    L17:
        r1 = "";
    L37:
        e = e;
    L41:
        long r19 = r4;
        r4 = r9;
        long r15 = r19;
    L46:
        long r16 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L60
        r17 = System.currentTimeMillis();     // Catch: Throwable -> L60
        Logger.w(i, "RequestCallable run task catch IOException", e);     // Catch: Throwable -> L60
        this.a = new d(e, r16 - r4);     // Catch: Throwable -> L60
        if (r10 != null) goto L78;
    L54:
        r4 = r15;
        goto L55
    L78:
        r10.disconnect();     // Catch: Throwable -> L50 RuntimeException -> L52
    L52:
        r4 = r15;
    L50:
        r4 = r15;
    L39:
        e = e;
        r10 = null;
    L44:
        e = e;
        r10 = null;
        r15 = 0;
    L42:
        th = th;
    L62:
        if (r6 != null) goto L84;
    L67:
        throw th;
    L84:
        r6.disconnect();     // Catch: Throwable -> L65 RuntimeException -> L66
    L66:
        Logger.w(i, "RequestCallableV1 disconnect HttpsURLConnection catch RuntimeException");
    L65:
        Logger.w(i, "RequestCallableV1 disconnect HttpsURLConnection catch Throwable");
    L60:
        th = th;
        r6 = r9;
        goto L62
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ d call() {
        return call();
    }
}
