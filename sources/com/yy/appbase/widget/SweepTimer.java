package com.yy.appbase.widget;

import com.yy.base.taskexecutor.u;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class SweepTimer {

    @NotNull
    private final Runnable a;
    private final long b;
    private final long c;

    @NotNull
    private final j d;

    public static final class a implements Runnable {

        @NotNull
        private final Runnable a;
        private final long b;

        public a(@NotNull Runnable r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "task");
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.run();
            u.X(this, this.b);
        }
    }

    public SweepTimer(@NotNull Runnable r2, long r3, long r5) {
        Intrinsics.checkNotNullParameter(r2, "task");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = k.a(LazyThreadSafetyMode.NONE, new SweepTimer$innerTask$2(this));
    }

    public static final /* synthetic */ long a(SweepTimer r2) {
        return r2.c;
    }

    public static final /* synthetic */ Runnable b(SweepTimer r0) {
        return r0.a;
    }

    private final a c() {
        return (a) this.d.getValue();
    }

    public final void d() {
        u.X(c(), this.b);
    }

    public final void e() {
        u.Y(c());
    }
}
