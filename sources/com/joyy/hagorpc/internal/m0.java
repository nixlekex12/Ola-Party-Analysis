package com.joyy.hagorpc.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class m0 {
    private boolean a;

    @Nullable
    private m0 b;

    @Metadata
    public static abstract class a {
        private int a;

        @Nullable
        private m0 b;

        public a() {
        }

        @Nullable
        public final m0 a() {
            Object r0 = b();
            monitor-enter(r0);
            m0 r1 = this.b;     // Catch: Throwable -> L17
            if (r1 != null) goto L7;
        L14:
            Unit r2 = Unit.a;     // Catch: Throwable -> L17
            monitor-exit(r0);
            return null;
        L7:
            if (this.a <= 0) goto L14;
            if (r1 != null) goto L11;
            monitor-exit(r0);
            return null;
        L11:
            r1.f();     // Catch: Throwable -> L17
            this.b = m0.b(r1);     // Catch: Throwable -> L17
            m0.c(r1, null);     // Catch: Throwable -> L17
            m0.d(r1, false);     // Catch: Throwable -> L17
            this.a--;     // Catch: Throwable -> L17
            monitor-exit(r0);
            return r1;
        L17:
            th = move-exception;
            throw th;
        }

        @NotNull
        public abstract Object b();

        protected int c() {
            return 10;
        }

        public final void d(@NotNull m0 r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            Object r0 = b();
            monitor-enter(r0);
            r5.f();     // Catch: Throwable -> L10
            m0.d(r5, true);     // Catch: Throwable -> L10
            if (this.a >= c()) goto L7;
            m0.c(r5, this.b);     // Catch: Throwable -> L10
            this.b = r5;     // Catch: Throwable -> L10
            this.a++;     // Catch: Throwable -> L10
        L7:
            Unit r6 = Unit.a;     // Catch: Throwable -> L10
            monitor-exit(r0);
            return;
        L10:
            th = move-exception;
            throw th;
        }
    }

    public m0() {
    }

    public static final /* synthetic */ m0 b(m0 r0) {
        return r0.b;
    }

    public static final /* synthetic */ void c(m0 r0, m0 r1) {
        r0.g(r1);
    }

    public static final /* synthetic */ void d(m0 r0, boolean r1) {
        r0.h(r1);
    }

    private final synchronized void g(m0 r1) {
        monitor-enter(this);
        this.b = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private final synchronized void h(boolean r1) {
        monitor-enter(this);
        this.a = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void a() {
        e().d(this);
    }

    @NotNull
    protected abstract a e();

    protected abstract void f();
}
