package com.yy.base.taskexecutor.monitor.loop;

import android.os.Handler;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements Callable<b> {

    @NotNull
    public static final C0833a c = null;
    private volatile boolean a;

    @NotNull
    private final c b;

    /* JADX INFO: renamed from: com.yy.base.taskexecutor.monitor.loop.a$a, reason: collision with other inner class name */
    public static final class C0833a {
        private C0833a() {
        }

        public /* synthetic */ C0833a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static abstract class b {

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.monitor.loop.a$b$a, reason: collision with other inner class name */
        public static final class C0834a extends b {

            @NotNull
            public static final C0834a a = null;

            static {
                a = new C0834a();
            }

            private C0834a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.monitor.loop.a$b$b, reason: collision with other inner class name */
        public static final class C0835b extends b {

            @NotNull
            public static final C0835b a = null;

            static {
                a = new C0835b();
            }

            private C0835b() {
                super(null);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements Runnable {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Intrinsics.c(this.a.call(), b.C0835b.a) == false) goto L6;
            return;
        L6:
            if (a.a(this.a) == false) goto L8;
            return;
        L8:
            this.a.b().removeCallbacks(this);
            this.a.b().postDelayed(this, this.a.c());
        }
    }

    static {
        c = new C0833a(null);
    }

    public a() {
        this.a = true;
        this.b = new c(this);
    }

    public static final /* synthetic */ boolean a(a r0) {
        return r0.a;
    }

    public static /* synthetic */ void e(a r0, boolean r1, boolean r2, long r3, int r5, Object r6) {
        if (r6 != null) goto L15;
        if ((r5 & 1) == 0) goto L7;
        r1 = true;
    L7:
        if ((r5 & 2) == 0) goto L10;
        r2 = false;
    L10:
        if ((r5 & 4) == 0) goto L12;
        r3 = 0;
    L12:
        r0.d(r1, r2, r3);
        return;
    L15:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startLoop");
    }

    @NotNull
    public Handler b() {
        return com.yy.base.taskexecutor.monitor.loop.b.a.a();
    }

    protected abstract long c();

    public void d(boolean r2, boolean r3, long r4) {
        if (r2 == false) goto L4;
        b().removeCallbacks(this.b);
    L4:
        Handler r5 = b();
        if (r3 == false) goto L7;
        r5.postAtFrontOfQueue(this.b);
    L8:
        this.a = false;
        return;
    L7:
        r5.postDelayed(this.b, r4);
        goto L8
    }
}
