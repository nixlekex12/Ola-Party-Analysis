package com.inmobi.media;

import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.UiThread;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    @NotNull
    public static final m a = null;

    @NotNull
    public static final SparseArray<Queue<m1<?>>> b = null;

    @NotNull
    public static final ExecutorService c = null;

    static {
        a = new m();
        String r0 = m.class.getSimpleName();
        b = new SparseArray();
        AdConfig r1 = (AdConfig) u2.a.a("ads", vc.b(), null);
        com.yy.base.taskexecutor.hook.g r12 = new com.yy.base.taskexecutor.hook.g(r1.getMaxPoolSize(), r1.getMaxPoolSize(), 5, TimeUnit.SECONDS, new LinkedBlockingQueue(), new q5(Intrinsics.o(r0, "-AD")), "\u200bcom.inmobi.media.m", "com.inmobi.media.m#<clinit>");
        r12.allowCoreThreadTimeOut(true);
        c = r12;
    }

    public m() {
    }

    public static final void b(int r1, m1 r2) {
        Intrinsics.checkNotNullParameter(r2, "$task");
        a.c(r1, r2);
    }

    @UiThread
    public final void a(int r3) {
        SparseArray<Queue<m1<?>>> r0 = b;
        r0.remove(r3);
        Intrinsics.checkNotNullExpressionValue("m", "TAG");
        r0.size();
    }

    public final void a(final int r3, @NotNull final m1<?> r4) {
        Intrinsics.checkNotNullParameter(r4, "task");
        if (Intrinsics.c(Looper.myLooper(), Looper.getMainLooper()) == false) goto L5;
        c(r3, r4);
        return;
    L5:
        n4.a.a().execute(new lh(r3, r4));
    }

    @UiThread
    public final void c(int r3, m1<?> r4) {
        SparseArray<Queue<m1<?>>> r0 = b;     // Catch: Exception -> L13
        Queue<m1<?>> r1 = r0.get(r3);     // Catch: Exception -> L13
        if (r1 != null) goto L5;
        r1 = new LinkedList();     // Catch: Exception -> L13
        r0.put(r3, r1);     // Catch: Exception -> L13
    L5:
        r1.add(r4);     // Catch: Exception -> L13
        m1<?> r5 = r1.peek();     // Catch: Exception -> L13
        if (r1.size() != 1) goto L19;
        if (r5 == null) goto L20;
        ((ThreadPoolExecutor) c).execute(r5);     // Catch: OutOfMemoryError -> L11 Exception -> L13
    L21:
        return;
    L11:
        r5.c();     // Catch: Exception -> L13
        return;
    L20:
        return;
    L19:
        return;
    L13:
        e = move-exception;
        w5.a.a(new g2(e));
    }
}
