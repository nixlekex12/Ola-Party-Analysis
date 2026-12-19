package com.yy.framework.core.ui.svga.request;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opensource.svgaplayer.SVGAParser;
import com.yy.base.taskexecutor.u;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final b a = null;

    @NotNull
    private static final ConcurrentHashMap<String, d> b = null;

    static {
        a = new b();
        b = new ConcurrentHashMap();
    }

    private b() {
    }

    public static /* synthetic */ void a(String r0) {
        e(r0);
    }

    private final String b(String r2, SVGAParser r3) {
        return r2 + '_' + r3.getClass().getName();
    }

    private static final void e(String r1) {
        Intrinsics.checkNotNullParameter(r1, "$cacheKey");
        b.remove(r1);
    }

    @NotNull
    public final synchronized d c(@NotNull String r5, @NotNull SVGAParser r6, @NotNull Function1<? super d, Unit> r7) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);     // Catch: Throwable -> L10
        Intrinsics.checkNotNullParameter(r6, "parser");     // Catch: Throwable -> L10
        Intrinsics.checkNotNullParameter(r7, "onTaskCreate");     // Catch: Throwable -> L10
        String r0 = b(r5, r6);     // Catch: Throwable -> L10
        ConcurrentHashMap<String, d> r1 = b;     // Catch: Throwable -> L10
        d r2 = r1.get(r0);     // Catch: Throwable -> L10
        if (r2 != null) goto L6;
    L7:
        r2 = new d(r5, r6);     // Catch: Throwable -> L10
        r7.invoke(r2);     // Catch: Throwable -> L10
        r1.put(r0, r2);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return r2;
    L6:
        if (r2.n() == false) goto L8;
    L10:
        th = move-exception;
        throw th;
    }

    public final void d(@NotNull d r6) {
        Intrinsics.checkNotNullParameter(r6, "task");
        long r0 = r6.u();
        final String r7 = b(r6.v(), r6.s());
        if (r0 <= 0) goto L5;
        u.r(new a(r7), r0);
        return;
    L5:
        b.remove(r7);
    }
}
