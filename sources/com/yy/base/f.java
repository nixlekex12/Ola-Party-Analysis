package com.yy.base;

import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JvmName
public final class f {

    @Nullable
    private static volatile ExecutorService a;

    @Nullable
    private static volatile ExecutorService b;

    @NotNull
    private static final Handler c = null;

    static {
        c = new Handler(Looper.getMainLooper());
    }

    public static /* synthetic */ void a(Runnable r0) {
        f(r0);
    }

    public static /* synthetic */ boolean b(Runnable r0) {
        return m(r0);
    }

    public static /* synthetic */ void c(Runnable r0) {
        n(r0);
    }

    public static final void d(long r1, @Nullable final Runnable r3) {
        if (r3 == null) goto L4;
        h(r1, new e(r3));
        return;
    L4:
        if (a.d == true) goto L7;
        return;
    L7:
        throw new IllegalArgumentException("command is null");
    }

    public static final void e(@Nullable Runnable r2) {
        if (r2 == null) goto L4;
    L13:
        a.f("FrameworkExecutor", " HgRouterThreadPool rejected execute runnable");
        return;
    L9:
        if (a != null) goto L11;
        a = com.yy.base.taskexecutor.hook.a.b("\u200bcom.yy.base.FrameworkExecutor", "com.yy.base.FrameworkExecutor#execute");     // Catch: Exception -> L13
    L11:
        ExecutorService r0 = a;     // Catch: Exception -> L13
        Intrinsics.e(r0);     // Catch: Exception -> L13
        r0.execute(r2);     // Catch: Exception -> L13
        return;
    L4:
        if (a.d == true) goto L7;
        return;
    L7:
        throw new IllegalArgumentException("command is null");
    }

    private static final void f(Runnable r0) {
        e(r0);
    }

    public static final void g(@Nullable Runnable r2) {
        if (r2 == null) goto L4;
    L17:
        a.f("FrameworkExecutor", " HgRouterThreadPool rejected execute runnable");
        return;
    L9:
        if (b == null) goto L11;
    L15:
        ExecutorService r0 = b;     // Catch: Exception -> L17
        Intrinsics.e(r0);     // Catch: Exception -> L17
        r0.execute(r2);     // Catch: Exception -> L17
        return;
    L11:
        if (a == null) goto L13;
        ExecutorService r1 = a;     // Catch: Exception -> L17
    L14:
        b = r1;     // Catch: Exception -> L17
        goto L15
    L13:
        r1 = com.yy.base.taskexecutor.hook.a.b("\u200bcom.yy.base.FrameworkExecutor", "com.yy.base.FrameworkExecutor#executeHighPriority");     // Catch: Exception -> L17
        goto L14
    L4:
        if (a.d == true) goto L7;
        return;
    L7:
        throw new IllegalArgumentException("command is null");
    }

    public static final boolean h(long r3, @Nullable Runnable r5) {
        if (r5 != null) goto L10;
        if (a.d == true) goto L8;
        return false;
    L8:
        throw new IllegalArgumentException("command is null");
    L10:
        if (r3 <= 0) goto L12;
        c.postDelayed(r5, r3);
        return true;
    L12:
        return i(r5);
    }

    public static final boolean i(@Nullable Runnable r1) {
        if (r1 != null) goto L10;
        if (a.d == true) goto L8;
        return false;
    L8:
        throw new IllegalArgumentException("command is null");
    L10:
        if (o() == false) goto L12;
        r1.run();
        return true;
    L12:
        c.post(r1);
        return true;
    }

    @Deprecated
    public static final boolean j(@Nullable Runnable r3, long r4) {
        if (r3 != null) goto L10;
        if (a.d == true) goto L8;
        return false;
    L8:
        throw new IllegalArgumentException("command is null");
    L10:
        if (r4 <= 0) goto L12;
        c.postDelayed(r3, r4);
        return true;
    L12:
        return i(r3);
    }

    public static final void k(@Nullable final Runnable r1) {
        if (r1 == null) goto L4;
        MessageQueue.IdleHandler r0 = new d(r1);
        Looper.myQueue().addIdleHandler(r0);
        return;
    L4:
        if (a.d == true) goto L7;
        return;
    L7:
        throw new IllegalArgumentException("command is null");
    }

    public static final void l(@Nullable final Runnable r1, long r2) {
        if (r1 == null) goto L4;
        h(r2, new c(r1));
        return;
    L4:
        if (a.d == true) goto L7;
        return;
    L7:
        throw new IllegalArgumentException("command is null");
    }

    private static final boolean m(Runnable r0) {
        r0.run();
        return false;
    }

    private static final void n(Runnable r0) {
        k(r0);
    }

    public static final boolean o() {
        return Intrinsics.c(Looper.myLooper(), Looper.getMainLooper());
    }

    public static final boolean p(@Nullable Runnable r1) {
        if (r1 == null) goto L4;
        c.post(r1);
        return true;
    L4:
        if (a.d == true) goto L8;
        return false;
    L8:
        throw new IllegalArgumentException("command is null");
    }

    @Nullable
    public static final Unit q(@Nullable ExecutorService r0) {
        if (r0 == null) goto L4;
        b = r0;
        return Unit.a;
    L4:
        return null;
    }

    @Nullable
    public static final Unit r(@Nullable ExecutorService r0) {
        if (r0 == null) goto L4;
        a = r0;
        return Unit.a;
    L4:
        return null;
    }
}
