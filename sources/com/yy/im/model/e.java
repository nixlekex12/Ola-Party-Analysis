package com.yy.im.model;

import android.text.SpannableString;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final Map<String, b> b = null;

    @NotNull
    private static final Object c = null;

    @NotNull
    private static final AtomicInteger d = null;

    @NotNull
    private static final AtomicInteger e = null;

    @NotNull
    private static final Map<String, b> f = null;

    @NotNull
    private static final Runnable g = null;

    static {
        a = new e();
        b = new LinkedHashMap();
        c = new Object();
        d = new AtomicInteger(0);
        e = new AtomicInteger(0);
        f = new LinkedHashMap();
        g = new c();
    }

    private e() {
    }

    public static /* synthetic */ void a() {
        d();
    }

    public static /* synthetic */ void b(b r0, String r1) {
        h(r0, r1);
    }

    private static final void d() {
        Object r0 = c;
        monitor-enter(r0);
        int r1 = e.get();     // Catch: Throwable -> L23
        int r2 = d.get();     // Catch: Throwable -> L23
        if (r1 == 0) goto L20;
        if (r1 != r2) goto L20;
        Iterator<Map.Entry<String, b>> r3 = f.entrySet().iterator();     // Catch: Throwable -> L23
    L10:
        if (r3.hasNext() == false) goto L17;
        Map.Entry<String, b> r4 = r3.next();     // Catch: Throwable -> L23
        CharSequence r5 = r4.getValue().b();     // Catch: Throwable -> L23
        if (r5 == null) goto L16;
        g r6 = r4.getValue().a();     // Catch: Throwable -> L23
        if (r6 == null) goto L16;
        r6.a(r5);     // Catch: Throwable -> L23
    L16:
        r4.getValue().d(null);     // Catch: Throwable -> L23
        goto L10
    L17:
        int r7 = -r1;
        int r8 = e.addAndGet(r7);     // Catch: Throwable -> L23
        int r9 = d.addAndGet(r7);     // Catch: Throwable -> L23
        f.clear();     // Catch: Throwable -> L23
        com.yy.hiyo.mvp.base.a.a("ExpressionStringHelper", "consumeTasks finishNum:" + r1 + ", andAdd:" + r8 + ", andAdd1:" + r9);     // Catch: Throwable -> L23
        Unit r10 = Unit.a;     // Catch: Throwable -> L23
        monitor-exit(r0);
        return;
    L20:
        m.d("ExpressionStringHelper", "consumeTasks return!!! finishNum:" + r1 + ", pendingNum:" + r2 + ", finished:" + f.size(), new Object[0]);     // Catch: Throwable -> L23
        monitor-exit(r0);
        return;
    L23:
        th = move-exception;
        throw th;
    }

    private final void e() {
        Runnable r0 = g;
        u.Y(r0);
        u.W(r0);
    }

    private final void g(final String r4, final b r5) {
        com.yy.hiyo.mvp.base.a.a("ExpressionStringHelper", "translateTask before:" + d.incrementAndGet());
        u.q(new d(r5, r4));
    }

    private static final void h(b r5, String r6) {
        Intrinsics.checkNotNullParameter(r5, "$expressStringTask");
        Intrinsics.checkNotNullParameter(r6, "$id");
        Object r0 = c;
        monitor-enter(r0);
        SpannableString r1 = EmojiManager.INSTANCE.getExpressionString(r5.c(), w0.d(10.0f));     // Catch: Throwable -> L10
        Intrinsics.checkNotNullExpressionValue(r1, "INSTANCE.getExpressionSt…olutionUtils.dip2Px(10f))");     // Catch: Throwable -> L10
        r5.e(r1);     // Catch: Throwable -> L10
        int r2 = e.incrementAndGet();     // Catch: Throwable -> L10
        int r3 = d.get();     // Catch: Throwable -> L10
        Map<String, b> r4 = f;     // Catch: Throwable -> L10
        r4.put(r6, r5);     // Catch: Throwable -> L10
        com.yy.hiyo.mvp.base.a.a("ExpressionStringHelper", "translateTask after: finish" + r2 + ", pendingNum:" + r3 + ", finishedsize:" + r4.size());     // Catch: Throwable -> L10
        if (r2 != r3) goto L7;
        a.e();     // Catch: Throwable -> L10
    L7:
        Unit r7 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(r0);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final void c(@NotNull String r5, @NotNull String r6, @NotNull g r7) {
        Intrinsics.checkNotNullParameter(r5, "id");
        Intrinsics.checkNotNullParameter(r6, "tips");
        Intrinsics.checkNotNullParameter(r7, "afterTask");
        Object r0 = c;
        monitor-enter(r0);
        m.l("ExpressionStringHelper", "addParseTask id:" + r5 + ", tips:" + r6, new Object[0]);     // Catch: Throwable -> L14
        Map<String, b> r1 = b;     // Catch: Throwable -> L14
        b r2 = r1.get(r5);     // Catch: Throwable -> L14
        if (r2 != null) goto L9;
        r2 = new b(r6, r7);     // Catch: Throwable -> L14
        r1.put(r5, r2);     // Catch: Throwable -> L14
        e r8 = a;     // Catch: Throwable -> L14
    L7:
        r8.g(r5, r2);     // Catch: Throwable -> L14
    L11:
        Unit r9 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r0);
        return;
    L9:
        if (Intrinsics.c(r2.c(), r6) == true) goto L11;
        r2.f(r6);     // Catch: Throwable -> L14
        r2.e(null);     // Catch: Throwable -> L14
        r2.d(r7);     // Catch: Throwable -> L14
        r8 = a;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final CharSequence f(@NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "id");
        Intrinsics.checkNotNullParameter(r7, "tips");
        Object r0 = c;
        monitor-enter(r0);
        b r1 = b.get(r6);     // Catch: Throwable -> L14
        CharSequence r2 = null;
        if (r1 == null) goto L7;
        String r3 = r1.c();     // Catch: Throwable -> L14
    L9:
        if (Intrinsics.c(r3, r7) == false) goto L11;
        r2 = r1.b();     // Catch: Throwable -> L14
    L11:
        com.yy.hiyo.mvp.base.a.a("ExpressionStringHelper", "getCacheString id:" + r6 + ", tips:" + r7 + ", targetExpressString:" + r2);     // Catch: Throwable -> L14
        monitor-exit(r0);
        return r2;
    L7:
        r3 = null;
    L14:
        th = move-exception;
        throw th;
    }
}
