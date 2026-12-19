package com.duowan.sword.plugin;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Printer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class SwordExecutor implements Executor {

    @NotNull
    public static final SwordExecutor a = null;
    private static boolean b;

    @NotNull
    private static final Runnable c = null;

    @NotNull
    private static final kotlin.j d = null;

    @NotNull
    private static final kotlin.j f = null;

    @NotNull
    private static final HashSet<HandlerThread> g = null;

    @NotNull
    private static final kotlin.j h = null;

    @NotNull
    private static ExecutorService i;

    @Metadata
    public static final class a implements Printer, h {

        @NotNull
        private final ConcurrentHashMap<String, C0298a> a;
        private boolean b;

        /* JADX INFO: renamed from: com.duowan.sword.plugin.SwordExecutor$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0298a {

            @Nullable
            private String a;
            private int b;

            public C0298a() {
            }

            public final int a() {
                return this.b;
            }

            public final void b(int r1) {
                this.b = r1;
            }

            public final void c(@Nullable String r1) {
                this.a = r1;
            }

            @NotNull
            public String toString() {
                return this.a + ":" + this.b;
            }
        }

        public a() {
            this.a = new ConcurrentHashMap();
            d r0 = t.f;
            if (r0 == null) goto L6;
            r0.c(this);
            this.b = r0.d();
            return;
        }

        public static /* synthetic */ int b(C0298a r0, C0298a r1) {
            return c(r0, r1);
        }

        private static final int c(C0298a r0, C0298a r1) {
            return r1.a() - r0.a();
        }

        @Override // com.duowan.sword.plugin.h
        public void a(@Nullable Context r7, boolean r8) {
            this.b = r8;
            if (r8 == false) goto L13;
            long r9 = System.currentTimeMillis();
            LinkedList r0 = new LinkedList();
            Iterator<C0298a> r1 = this.a.values().iterator();
        L6:
            if (r1.hasNext() == false) goto L10;
            C0298a r2 = r1.next();
            if (r2.a() <= 1) goto L6;
            r0.add(r2);
            goto L6
        L10:
            kotlin.collections.r.z(r0, new r());
            this.a.clear();
            if (r0.isEmpty() == true) goto L20;
            s.f("SwordExecutor", "sword default thread has exec in background! %s cost:%s", new Object[]{r0, Long.valueOf(System.currentTimeMillis() - r9)});
            return;
        L20:
            return;
        L13:
            this.a.clear();
        }

        @Override // android.util.Printer
        public void println(@Nullable String r15) {
            if (this.b == false) goto L5;
            return;
        L5:
            if (com.duowan.sword.utils.a.a.i() == true) goto L21;
            Intrinsics.e(r15);
            if (r15.charAt(0) != '>') goto L19;
            int r0 = kotlin.text.h.h0(r15, "} ", 0, false, 6, null);
            int r1 = kotlin.text.h.h0(r15, "@", r0, false, 4, null);
            if (r0 < 0) goto L20;
            if (r1 < 0) goto L22;
            String r16 = r15.substring(r0, r1);
            Intrinsics.checkNotNullExpressionValue(r16, "this as java.lang.String…ing(startIndex, endIndex)");
            C0298a r2 = this.a.get(r16);
            if (r2 != null) goto L16;
            r2 = new C0298a();
            r2.c(r16);
            this.a.put(r16, r2);
        L16:
            r2.b(r2.a() + 1);
            r2.a();
            return;
        L22:
            return;
        L20:
            return;
        L19:
            return;
        }
    }

    static {
        a = new SwordExecutor();
        c = new n();
        d = kotlin.k.b(SwordExecutor$mainHandler$2.INSTANCE);
        f = kotlin.k.b(SwordExecutor$defaultHandler$2.INSTANCE);
        g = new HashSet();
        h = kotlin.k.b(SwordExecutor$executorService$2.INSTANCE);
        ExecutorService r0 = com.yy.base.taskexecutor.hook.a.d(4, "\u200bcom.duowan.sword.plugin.SwordExecutor", "com.duowan.sword.plugin.SwordExecutor#<clinit>");
        Intrinsics.checkNotNullExpressionValue(r0, "newFixedThreadPool(4)");
        i = r0;
    }

    private SwordExecutor() {
    }

    public static /* synthetic */ void a(Function0 r0) {
        g(r0);
    }

    public static /* synthetic */ void b(Function0 r0) {
        h(r0);
    }

    public static /* synthetic */ void c(Function0 r0) {
        i(r0);
    }

    public static /* synthetic */ void d() {
        j();
    }

    public static /* synthetic */ void f(SwordExecutor r0, long r1, Function0 r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        r0.e(r1, r3);
    }

    private static final void g(final Function0 r9) {
        Intrinsics.checkNotNullParameter(r9, "$block");
        if (i.submit(new q(r9)) != null) goto L6;
        kotlin.concurrent.a.b(false, false, null, null, 0, new SwordExecutor$async$1$1(r9), 31, null);
        return;
    }

    private static final void h(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void i(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void j() {
    }

    private final Handler n() {
        return (Handler) d.getValue();
    }

    public final void e(long r9, @NotNull final Function0<Unit> r11) {
        Intrinsics.checkNotNullParameter(r11, "block");
        if (r9 == 0) goto L6;
        n().postDelayed(new o(r11), r9);
        return;
    L6:
        if (i.submit(new p(r11)) != null) goto L10;
        kotlin.concurrent.a.b(false, false, null, null, 0, new SwordExecutor$async$2(r11), 31, null);
        return;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable r5) {
        Intrinsics.checkNotNullParameter(r5, "runnable");
        Handler r0 = m();
        Object r6 = Result.m826constructorimpl(r5);     // Catch: Throwable -> L5
    L7:
        Throwable r1 = Result.m829exceptionOrNullimpl(r6);
        if (r1 != null) goto L10;
    L13:
        Runnable r2 = c;
        if (Result.m832isFailureimpl(r6) == false) goto L16;
        r6 = r2;
    L16:
        r0.post((Runnable) r6);
        return;
    L10:
        if (t.f() == true) goto L12;
        s.b("SwordExecutor", "execute fail: " + r1.getMessage(), new Object[0]);
        goto L13
    L12:
        throw r1;
    L5:
        th = move-exception;
        Result.a r3 = Result.Companion;
        r6 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L7
    }

    public final void execute(@NotNull Runnable r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "runnable");
        Handler r0 = m();
        Object r7 = Result.m826constructorimpl(r5);     // Catch: Throwable -> L5
    L7:
        Throwable r1 = Result.m829exceptionOrNullimpl(r7);
        if (r1 != null) goto L10;
    L13:
        Runnable r2 = c;
        if (Result.m832isFailureimpl(r7) == false) goto L16;
        r7 = r2;
    L16:
        r0.postDelayed((Runnable) r7, r6);
        return;
    L10:
        if (t.f() == true) goto L12;
        s.b("SwordExecutor", "execute fail: " + r1.getMessage(), new Object[0]);
        goto L13
    L12:
        throw r1;
    L5:
        th = move-exception;
        Result.a r3 = Result.Companion;
        r7 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L7
    }

    public final void k(@NotNull Runnable r7) {
        Intrinsics.checkNotNullParameter(r7, "runnable");
        if (Intrinsics.c(Looper.myLooper(), Looper.getMainLooper()) == true) goto L32;
        s.a("SwordExecutor", "executeInMain in Thread[%s] but not in mainThread!", new Object[]{Long.valueOf(Thread.currentThread().getId())});
        Handler r0 = n();
        Object r8 = Result.m826constructorimpl(r7);     // Catch: Throwable -> L17
    L19:
        Throwable r4 = Result.m829exceptionOrNullimpl(r8);
        if (r4 != null) goto L22;
    L25:
        Runnable r1 = c;
        if (Result.m832isFailureimpl(r8) == false) goto L28;
        r8 = r1;
    L28:
        r0.post((Runnable) r8);
        return;
    L22:
        if (t.f() == true) goto L24;
        s.b("SwordExecutor", "executeInMain fail: " + r4.getMessage(), new Object[0]);
        goto L25
    L24:
        throw r4;
    L17:
        th = move-exception;
        Result.a r5 = Result.Companion;
        r8 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L19
    L32:
        Result.a r2 = Result.Companion;     // Catch: Throwable -> L6
        r7.run();     // Catch: Throwable -> L6
        Object r9 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L6
    L8:
        Throwable r10 = Result.m829exceptionOrNullimpl(r9);
        if (r10 != null) goto L11;
        return;
    L11:
        if (t.f() == true) goto L13;
        s.b("SwordExecutor", "executeInMain fail: " + r10.getMessage(), new Object[0]);
        return;
    L13:
        throw r10;
    L6:
        th = move-exception;
        Result.a r3 = Result.Companion;
        r9 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L8
    }

    public final void l(@NotNull Runnable r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "runnable");
        Handler r0 = n();
        Object r7 = Result.m826constructorimpl(r5);     // Catch: Throwable -> L5
    L7:
        Throwable r1 = Result.m829exceptionOrNullimpl(r7);
        if (r1 != null) goto L10;
    L13:
        Runnable r2 = c;
        if (Result.m832isFailureimpl(r7) == false) goto L16;
        r7 = r2;
    L16:
        r0.postDelayed((Runnable) r7, r6);
        return;
    L10:
        if (t.f() == true) goto L12;
        s.b("SwordExecutor", "executeInMain fail: " + r1.getMessage(), new Object[0]);
        goto L13
    L12:
        throw r1;
    L5:
        th = move-exception;
        Result.a r3 = Result.Companion;
        r7 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L7
    }

    @NotNull
    public final Handler m() {
        return (Handler) f.getValue();
    }

    @NotNull
    public final HandlerThread o(@Nullable String r7, int r8) {
        Iterator<HandlerThread> r0 = g.iterator();
        Intrinsics.checkNotNullExpressionValue(r0, "handlerThreads.iterator()");
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r0.next().isAlive() == true) goto L4;
        r0.remove();
        s.i("SwordExecutor", "warning: remove dead handler thread with name %s", new Object[]{r7});
        goto L4
    L8:
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b(r7, r8, "\u200bcom.duowan.sword.plugin.SwordExecutor", "com.duowan.sword.plugin.SwordExecutor#getNewHandlerThread");
        com.yy.base.taskexecutor.hook.f.h(r1, "\u200bcom.duowan.sword.plugin.SwordExecutor").start();
        HashSet<HandlerThread> r9 = g;
        r9.add(r1);
        s.i("SwordExecutor", "warning: create new handler thread with name %s, alive thread size:%d", new Object[]{r7, Integer.valueOf(r9.size())});
        return r1;
    }

    public final boolean p() {
        return b;
    }

    @Nullable
    public final Unit q(@Nullable ExecutorService r1) {
        if (r1 == null) goto L4;
        i = r1;
        return Unit.a;
    L4:
        return null;
    }
}
