package com.yy.base.taskexecutor.monitor;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class m<T> {
    private final int a;
    private final int b;

    @Nullable
    private a<T> c;

    @Nullable
    private a<T> d;
    private int e;

    public static final class a<T> {
        private final T a;
        private final long b;

        @Nullable
        private a<T> c;

        public a(T r3) {
            this.a = r3;
            this.b = SystemClock.uptimeMillis();
        }

        @Nullable
        public final a<T> a() {
            return this.c;
        }

        public final long b() {
            return this.b;
        }

        public final T c() {
            return this.a;
        }

        public final void d(@Nullable a<T> r1) {
            this.c = r1;
        }
    }

    public m(int r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    public final void a() {
        this.c = null;
        this.d = null;
        this.e = 0;
    }

    @NotNull
    public final List<T> b() {
        ArrayList r0 = new ArrayList(this.e);
        a<T> r1 = this.d;
    L3:
        if (r1 == null) goto L5;
        r0.add(r1.c());
        r1 = r1.a();
        goto L3
    L5:
        return r0;
    }

    public final int c() {
        return this.e;
    }

    public final void d(T r3) {
        a<T> r0 = new a(r3);
        if (this.d != null) goto L5;
        this.d = r0;
    L5:
        a<T> r4 = this.c;
        if (r4 == null) goto L9;
        r4.d(r0);
    L9:
        this.c = r0;
        this.e++;
        f(r0.b());
    }

    public final long e() {
        a<T> r0 = this.c;
        long r1 = 0;
        if (r0 == null) goto L5;
        long r3 = r0.b();
    L6:
        a<T> r2 = this.d;
        if (r2 == null) goto L10;
        r1 = r2.b();
    L10:
        return r3 - r1;
    L5:
        r3 = 0;
        goto L6
    }

    public final void f(long r7) {
        a<T> r0 = this.d;
    L3:
        if (r0 == null) goto L9;
        if (this.e > this.a) goto L8;
        if ((r7 - r0.b()) <= this.b) goto L9;
    L8:
        a<T> r1 = r0.a();
        r0.d(null);
        this.e--;
        r0 = r1;
    L9:
        this.d = r0;
    }
}
