package com.yy.appbase.http;

import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.hiyo.netlibbase.NetLibDef;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class PreDownLoadUtils {

    @NotNull
    public static final PreDownLoadUtils INSTANCE = null;

    @NotNull
    private static final Map<String, Long> cacheMap = null;

    static {
        INSTANCE = new PreDownLoadUtils();
        cacheMap = new LinkedHashMap();
    }

    private PreDownLoadUtils() {
    }

    public static /* synthetic */ void a(String r0, com.yy.base.callback.a r1) {
        getRequestContentLength$lambda$2(r0, r1);
    }

    public static /* synthetic */ void b(com.yy.base.callback.a r0) {
        getRequestContentLength$lambda$2$lambda$1(r0);
    }

    public static /* synthetic */ void c(String r0, long r1, com.yy.base.callback.a r3) {
        getRequestContentLength$lambda$2$lambda$0(r0, r1, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.hiyo.grace.g] */
    private static final void getRequestContentLength$lambda$2(final String r9, final com.yy.base.callback.a r10) {
        Intrinsics.checkNotNullParameter(r9, "$url");
        ?? r3 = new Object[0];
        m.l("PreDownLoadUtils", "url:" + r9 + " start getRequestContentLength", r3);
        r1 r0 = null;
        com.hiyo.grace.g r4 = com.yy.base.okhttp.g.r().S(new PreDownLoadUtils$getRequestContentLength$1$1().url(r9).network(NetLibDef.CRONET.getNetLibName()).build());     // Catch: Throwable -> L23 Exception -> L25 IOException -> L34
        if (r4 != null) goto L54;
    L10:
        if (r0 == null) goto L14;
        s1 r5 = (s1) r0.c();     // Catch: Exception -> L6 IOException -> L8 Throwable -> L45
        if (r5 == null) goto L14;
        final long r6 = r5.d();     // Catch: Exception -> L6 IOException -> L8 Throwable -> L45
    L15:
        m.l("PreDownLoadUtils", "url:" + r9 + " getRequestContentLength length:" + r6, new Object[0]);     // Catch: Exception -> L6 IOException -> L8 Throwable -> L45
        u.W(new h(r9, r6, r10));     // Catch: Exception -> L6 IOException -> L8 Throwable -> L45
        if (r0 == null) goto L20;
        s1 r11 = (s1) r0.c();
        if (r11 == null) goto L20;
        r11.close();
    L20:
        if (r4 == null) goto L57;
        r4.disconnect();
        return;
    L57:
        return;
    L8:
        e = e;
    L36:
        m.d("PreDownLoadUtils", "url:" + r9 + " getRequestContentLength IOException", new Object[0]);     // Catch: Throwable -> L45
        e.printStackTrace();     // Catch: Throwable -> L45
        if (r0 == null) goto L41;
        s1 r12 = (s1) r0.c();
        if (r12 == null) goto L41;
        r12.close();
    L41:
        if (r4 != null) goto L33;
    L43:
        u.W(new i(r10));
        return;
    L33:
        r4.disconnect();
    L6:
        e = e;
    L27:
        m.d("PreDownLoadUtils", "url:" + r9 + " getRequestContentLength Exception", new Object[0]);     // Catch: Throwable -> L45
        e.printStackTrace();     // Catch: Throwable -> L45
        if (r0 == null) goto L32;
        s1 r13 = (s1) r0.c();
        if (r13 == null) goto L32;
        r13.close();
    L32:
        if (r4 == null) goto L43;
    L14:
        r6 = 0;
        goto L15
    L54:
        r0 = r4.execute();     // Catch: Exception -> L6 IOException -> L8 Throwable -> L45
        goto L10
    L45:
        th = th;
    L46:
        if (0 == 0) goto L50;
        s1 r14 = (s1) r0.c();
        if (r14 == null) goto L50;
        r14.close();
    L50:
        if (r3 == 0) goto L52;
        r3.disconnect();
    L52:
        throw th;
    L34:
        e = e;
        r4 = null;
    L25:
        e = e;
        r4 = null;
    L23:
        th = th;
        r3 = 0;
        goto L46
    }

    private static final void getRequestContentLength$lambda$2$lambda$0(String r2, long r3, com.yy.base.callback.a r5) {
        Intrinsics.checkNotNullParameter(r2, "$url");
        Long r0 = Long.valueOf(r3);
        cacheMap.put(r2, r0);
        if (r5 == null) goto L6;
        r5.onResponse(Long.valueOf(r3));
        return;
    }

    private static final void getRequestContentLength$lambda$2$lambda$1(com.yy.base.callback.a r2) {
        if (r2 == null) goto L5;
        r2.onResponse(0L);
        return;
    }

    @NotNull
    public final Map<String, Long> getCacheMap() {
        return cacheMap;
    }

    public final void getRequestContentLength(@NotNull final String r7, @Nullable final com.yy.base.callback.a<Long> r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
        Map<String, Long> r0 = cacheMap;
        if (r0.containsKey(r7) == true) goto L5;
    L14:
        u.q(new g(r7, r8));
        return;
    L5:
        if (r0.get(r7) == null) goto L14;
        Long r1 = r0.get(r7);
        if (r1 != null) goto L10;
    L11:
        if (r8 == null) goto L16;
        r8.onResponse(r0.get(r7));
        return;
    L16:
        return;
    L10:
        if (r1.longValue() == 0) goto L14;
        goto L11
    }
}
