package com.yy.appbase.widget;

import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements Runnable {

    @NotNull
    private static final a f = null;

    @Nullable
    private b a;
    private long b;
    private final int c;
    private boolean d;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a();

        void b(int r1);
    }

    static {
        f = new a(null);
    }

    public d(int r1) {
        this.c = r1;
    }

    public final void a() {
        this.d = false;
        u.Z(this);
    }

    public final void b() {
        this.d = false;
        u.Z(this);
    }

    public final void c() {
        int r0 = this.c;
        if (r0 != 0) goto L6;
        return;
    L6:
        if ((r0 - ((int) ((System.currentTimeMillis() - this.b) / ((long) 1000)))) > 0) goto L8;
        return;
    L8:
        u.Z(this);
        this.d = true;
        u.W(this);
    }

    public final void d(@Nullable b r1) {
        this.a = r1;
    }

    public final void e() {
        if (this.c != 0) goto L5;
        return;
    L5:
        this.d = true;
        this.b = System.currentTimeMillis();
        u.W(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.d == true) goto L5;
        return;
    L5:
        int r0 = this.c - ((int) ((System.currentTimeMillis() - this.b) / ((long) 1000)));
        if (r0 > 0) goto L12;
        b r1 = this.a;
        if (r1 == null) goto L10;
        r1.a();
    L10:
        this.d = false;
        return;
    L12:
        b r2 = this.a;
        if (r2 == null) goto L15;
        r2.b(r0);
    L15:
        u.X(this, 1000);
    }
}
