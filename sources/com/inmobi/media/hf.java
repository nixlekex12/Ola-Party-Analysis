package com.inmobi.media;

import android.content.Context;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class hf {

    @NotNull
    public static final hf a = null;

    @NotNull
    public static final ConcurrentHashMap<String, FutureTask<gc<Object>>> b = null;

    @NotNull
    public static final AdConfig.WebAssetCacheConfig c = null;

    @Nullable
    public static gf d;

    static {
        a = new hf();
        b = new ConcurrentHashMap();
        gf r3 = null;
        AdConfig.WebAssetCacheConfig r0 = ((AdConfig) u2.a.a("ads", vc.b(), null)).getWebAssetCache();
        c = r0;
        Context r1 = vc.d();
        if (r1 == null) goto L6;
        r3 = new gf(r1, r0);
    L6:
        d = r3;
    }

    public hf() {
    }

    public static final gc a(hf r8, String r9, l5 r10) {
        Intrinsics.checkNotNullParameter(r8, "$this_run");
        Intrinsics.checkNotNullParameter(r9, "$url");
        r8.getClass();
        if (r10 == null) goto L6;
        r10.a("WebResourceHandler", Intrinsics.o("downloadResourceFile(): ", r9));
    L6:
        cc.b r1 = cc.b.a;
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r1, "method");
        cc.a r3 = new cc.a(r9, r1);
        AdConfig.WebAssetCacheConfig r2 = c;
        r3.h = Integer.valueOf(r2.getTimeout());
        r3.i = Integer.valueOf(r2.getTimeout());
        cc.d r4 = new cc.d(r2.getMaxRetries(), 500, 1.0d);
        Intrinsics.checkNotNullParameter(r4, "retryPolicy");
        r3.g = r4;
        gc<Object> r5 = new cc(r3).a();
        if (r8.a(r5) == false) goto L37;
        if (r10 == null) goto L11;
        r10.a("WebResourceHandler", Intrinsics.o("onSuccessfulResponse: ", r9));
    L11:
        gf r11 = d;
        if (r11 == null) goto L37;
        String r0 = da.a(r5.c);
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r0, RemoteMessageConst.DATA);
        if (r11.a() == true) goto L38;
        if (r10 == null) goto L37;
        String r12 = Intrinsics.o("Disk Cache Failed to Initialize. Failed writeToCache: ", r9);
    L19:
        r10.c("WebAssetLRUCacheHelper", r12);
        goto L37
    L38:
        String r6 = String.valueOf(r9.hashCode());     // Catch: Exception -> L33
        v3 r13 = r11.a;     // Catch: Exception -> L33
        if (r13 != null) goto L23;
        Intrinsics.x("diskLruCache");     // Catch: Exception -> L33
        r13 = null;
    L23:
        v3.c r14 = r13.a(r6);     // Catch: Exception -> L33
        if (r14 != null) goto L28;
        if (r10 == null) goto L37;
        r10.c("WebAssetLRUCacheHelper", Intrinsics.o("Failed to write to cache diskLruCache with: diskLruCache.editor is null for ", r9));     // Catch: Exception -> L33
        goto L37
    L28:
        r14.a(0, r9);     // Catch: Exception -> L33
        r14.a(1, r0);     // Catch: Exception -> L33
        if (r14.c == false) goto L31;
        v3.a(r14.d, r14, false);     // Catch: Exception -> L33
        r14.d.d(r14.a.a);     // Catch: Exception -> L33
        goto L37
    L31:
        v3.a(r14.d, r14, true);     // Catch: Exception -> L33
    L33:
        e = move-exception;
        if (r10 == null) goto L37;
        r12 = "Failed to write to cache diskLruCache with: " + e.getMessage() + " for " + r9;
    L37:
        return r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    @WorkerThread
    @Nullable
    public final WebResourceResponse a(@NotNull final String r20, @Nullable l5 r21) {
        final l5 r1 = r21;
        Intrinsics.checkNotNullParameter(r20, RemoteMessageConst.Notification.URL);
        gf r6 = d;
        boolean r7 = false;
        ?? r8 = 1;
        if (r6 != null) goto L6;
    L8:
        boolean r9 = false;
    L10:
        if (r9 == true) goto L15;
        if (r1 == null) goto L14;
        r1.b("WebResourceHandler", "WebAsset Cache Helper was not Initialized. " + d + " for URL: " + r20);
    L14:
        return null;
    L15:
        LinkedHashMap r10 = new LinkedHashMap();
        r10.put(RemoteMessageConst.Notification.URL, r20);
        long r11 = System.currentTimeMillis();
        String r14 = MimeTypeMap.getFileExtensionFromUrl(r20);     // Catch: Exception -> L101 TimeoutException -> L106
        if (r2.a(r14) == true) goto L120;
        String r15 = null;
    L21:
        if (r15 != null) goto L23;
    L24:
        r7 = true;
    L25:
        if (r7 == false) goto L27;
        r15 = "text/html";
    L27:
        if (r1 == null) goto L30;
        r1.c("WebResourceHandler", "mimeType is " + r15 + " for " + r20);     // Catch: Exception -> L101 TimeoutException -> L106
    L30:
        gf r12 = d;     // Catch: Exception -> L101 TimeoutException -> L106
        if (r12 == null) goto L36;
        InputStream r13 = r12.a(r20, r1);     // Catch: Exception -> L101 TimeoutException -> L106
        if (r13 == null) goto L36;
        if (r1 == null) goto L99;
        r1.c("WebResourceHandler", Intrinsics.o("Found in cache: ", r20));     // Catch: Exception -> L101 TimeoutException -> L115
    L99:
        LinkedHashMap r0 = new LinkedHashMap();     // Catch: Exception -> L101 TimeoutException -> L115
        r0.put(RemoteMessageConst.Notification.URL, r20);     // Catch: Exception -> L101 TimeoutException -> L115
        fd.a("ResourceCacheHit", r0, null, 4);     // Catch: Exception -> L101 TimeoutException -> L115
        return r2.a(r13, r15);
    L36:
        ConcurrentHashMap<String, FutureTask<gc<Object>>> r16 = b;     // Catch: Exception -> L101 TimeoutException -> L106
        FutureTask<gc<Object>> r17 = r16.get(r20);     // Catch: Exception -> L101 TimeoutException -> L106
        if (r17 != null) goto L39;
        Pair r18 = null;
    L40:
        if (r18 != null) goto L52;
        goto L19
    L43:
        FutureTask<gc<Object>> r19 = new FutureTask(new ug(this, r20, r1));     // Catch: TimeoutException -> L116 Exception -> L101
        FutureTask<gc<Object>> r110 = r16.putIfAbsent(r20, r19);     // Catch: TimeoutException -> L116 Exception -> L101
        if (r110 != null) goto L46;
        r18 = kotlin.o.a(Boolean.FALSE, r19);     // Catch: TimeoutException -> L116 Exception -> L101
        goto L52
    L46:
        r18 = kotlin.o.a(Boolean.TRUE, r110);     // Catch: TimeoutException -> L116 Exception -> L101
    L48:
        e = e;
    L102:
        r10.put("errorCode", (short) 2195);
        if (r1 == null) goto L113;
        String r2 = Intrinsics.o("Unhandled exception occurred: ", e.getMessage());
    L112:
        r1.b("WebResourceHandler", r2);
    L113:
        r10.put("latency", Long.valueOf(System.currentTimeMillis() - r11));
        fd.a("ResourceCacheMiss", r10, null, 4);
        return null;
    L19:
        ?? r22 = r20;
    L108:
        r10.put("errorCode", (short) 2193);
        if (r1 == null) goto L113;
        r2 = Intrinsics.o("Timeout exception occurred for url: ", r22);
    L52:
        boolean r111 = ((Boolean) r18.component1()).booleanValue();     // Catch: Exception -> L101 TimeoutException -> L106
        FutureTask r112 = (FutureTask) r18.component2();     // Catch: Exception -> L101 TimeoutException -> L106
        if (r111 == false) goto L58;
        if (r1 == null) goto L67;
        r1.a("WebResourceHandler", Intrinsics.o("waiting for existing request for ", r20));     // Catch: TimeoutException -> L116 Exception -> L101
    L67:
        AdConfig.WebAssetCacheConfig r5 = c;     // Catch: Exception -> L84 TimeoutException -> L86
        gc<Object> r3 = (gc) r112.get(((long) r5.getTimeout()) * ((long) Math.max(1, r5.getMaxRetries())), TimeUnit.MILLISECONDS);     // Catch: Exception -> L84 TimeoutException -> L86
        hf r4 = a;     // Catch: Exception -> L84 TimeoutException -> L86
        Intrinsics.checkNotNullExpressionValue(r3, "it");     // Catch: Exception -> L84 TimeoutException -> L86
        if (r4.a(r3) == false) goto L75;
        r10.put("latency", Long.valueOf(System.currentTimeMillis() - r11));     // Catch: Exception -> L84 TimeoutException -> L86
        byte[] r23 = r3.c;     // Catch: Exception -> L84 TimeoutException -> L86
        if (r23 != null) goto L72;
        long r24 = 0;
    L73:
        r10.put("size", Long.valueOf(r24));     // Catch: Exception -> L84 TimeoutException -> L86
        fd.a("ResourceCacheMiss", r10, null, 4);     // Catch: Exception -> L84 TimeoutException -> L86
        return r2.a(new ByteArrayInputStream(r3.c), r15);
    L72:
        r24 = ((long) r23.length) / 1024;     // Catch: Exception -> L84 TimeoutException -> L86
        goto L73
    L75:
        ca r25 = r3.a;     // Catch: Exception -> L84 TimeoutException -> L86
        if (r25 == null) goto L80;
        g4 r26 = r25.a;     // Catch: Exception -> L84 TimeoutException -> L86
        if (r26 == null) goto L80;
        Object r27 = Integer.valueOf(r26.a);     // Catch: Exception -> L84 TimeoutException -> L86
    L82:
        r10.put("errorCode", r27);     // Catch: Exception -> L84 TimeoutException -> L86
    L80:
        r27 = (short) 2194;     // Catch: Exception -> L84 TimeoutException -> L86
        goto L82
    L58:
        gf r113 = d;     // Catch: Exception -> L101 TimeoutException -> L106
        if (r113 == null) goto L63;
        InputStream r114 = r113.a(r20, r1);     // Catch: Exception -> L101 TimeoutException -> L106
        if (r114 == null) goto L63;
        if (r1 != null) goto L90;
        String r28 = r20;
    L92:
        r16.remove(r28);     // Catch: Exception -> L101 TimeoutException -> L115
        LinkedHashMap r29 = new LinkedHashMap();     // Catch: Exception -> L101 TimeoutException -> L115
        r29.put(RemoteMessageConst.Notification.URL, r28);     // Catch: Exception -> L101 TimeoutException -> L115
        fd.a("ResourceCacheHit", r29, null, 4);     // Catch: Exception -> L101 TimeoutException -> L115
        return r2.a(r114, r15);
    L90:
        r28 = r20;
        r1.c("WebResourceHandler", Intrinsics.o("Found in cache in After FutureTask created: ", r28));     // Catch: Exception -> L101 TimeoutException -> L115
    L63:
        if (r1 != null) goto L122;
    L66:
        r112.run();     // Catch: Exception -> L84 TimeoutException -> L86
        r16.remove(r20);     // Catch: Exception -> L84 TimeoutException -> L86
        r10.put("networkType", u3.q());     // Catch: Exception -> L84 TimeoutException -> L86
        goto L67
    L122:
        r1.a("WebResourceHandler", Intrinsics.o("request for ", r20));     // Catch: Exception -> L84 TimeoutException -> L86
    L86:
        r22 = r20;
        r1 = r21;
    L84:
        e = e;
        r1 = r21;
        goto L102
    L39:
        r18 = kotlin.o.a(Boolean.TRUE, r17);     // Catch: Exception -> L101 TimeoutException -> L106
    L107:
        r22 = r8;
        goto L108
    L23:
        if (r15.length() != 0) goto L25;
    L120:
        r15 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(r14);     // Catch: TimeoutException -> L116 Exception -> L101
    L106:
        r8 = r20;
    L101:
        e = e;
        goto L102
    L6:
        if (r6.a() != true) goto L8;
        r9 = true;
        goto L10
    }

    @VisibleForTesting
    public final boolean a(@NotNull gc<Object> r5) {
        Intrinsics.checkNotNullParameter(r5, "response");
        byte[] r0 = r5.c;
        Integer r6 = r5.d;
        if (r6 != null) goto L6;
    L8:
        boolean r7 = false;
    L9:
        if (r7 == false) goto L19;
        if (r0 != null) goto L12;
        return false;
    L12:
        if (r0.length != 0) goto L14;
        boolean r8 = true;
    L16:
        if ((!r8) == false) goto L21;
        return true;
    L21:
        return false;
    L14:
        r8 = false;
        goto L16
    L19:
        return false;
    L6:
        if (r6.intValue() != 200) goto L8;
        r7 = true;
        goto L9
    }
}
