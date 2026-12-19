package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m1<T> implements Runnable {
    public final String a;

    @NotNull
    public WeakReference<T> b;

    @NotNull
    public final Handler c;

    public m1(T r1, byte r2) {
        this.a = m1.class.getSimpleName();
        this.b = new WeakReference(r1);
        this.c = new Handler(Looper.getMainLooper());
    }

    public static final void a(m1 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        T r4 = r3.b.get();
        if (r4 == null) goto L24;
        m r0 = m.a;
        int r5 = r4.hashCode();
        Queue<m1<?>> r1 = m.b.get(r5);     // Catch: Exception -> L17
        if (r1 == null) goto L25;
        r1.poll();     // Catch: Exception -> L17
        m1<?> r2 = r1.peek();     // Catch: Exception -> L17
        if (r1.size() <= 0) goto L14;
        if (r2 == null) goto L14;
        ((ThreadPoolExecutor) m.c).execute(r2);     // Catch: OutOfMemoryError -> L12 Exception -> L17
    L12:
        r2.c();     // Catch: Exception -> L17
    L14:
        if (r1.size() != 0) goto L26;
        m.b.remove(r5);     // Catch: Exception -> L17
        return;
    L26:
        return;
    L25:
        return;
    L17:
        e = move-exception;
        w5.a.a(new g2(e));
        return;
    }

    public abstract void a();

    @WorkerThread
    public final void b() {
        this.c.post(new mh(this));
    }

    @CallSuper
    @UiThread
    public void c() {
        String r0 = this.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        p7.a((byte) 1, r0, "Could not execute runnable due to OutOfMemory.");
        T r1 = this.b.get();
        if (r1 == null) goto L6;
        m.a.a(r1.hashCode());
        return;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public void run() {
        a();
        b();
    }
}
