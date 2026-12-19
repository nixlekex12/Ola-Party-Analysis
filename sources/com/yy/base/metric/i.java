package com.yy.base.metric;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.s;
import com.joyy.hagorpc.internal.m0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends m0 implements h {

    @NotNull
    public static final a n = null;
    private int c;

    @Nullable
    private String d;
    private int e;
    private boolean f;
    private int g;
    private int h;
    private long i;
    private boolean j;

    @Nullable
    private DataSource k;

    @Nullable
    private s l;

    @Nullable
    private Throwable m;

    public static final class a extends m0.a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Override // com.joyy.hagorpc.internal.m0.a
        @NotNull
        public Object b() {
            return i.n;
        }

        @JvmStatic
        @NotNull
        public final i e() {
            m0 r0 = a();
            if ((r0 instanceof i) == false) goto L6;
            return (i) r0;
        L6:
            return new i(null);
        }
    }

    static {
        n = new a(null);
    }

    private i() {
    }

    public /* synthetic */ i(DefaultConstructorMarker r1) {
        this();
    }

    @JvmStatic
    @NotNull
    public static final i l() {
        return n.e();
    }

    @Override // com.joyy.hagorpc.internal.m0
    @NotNull
    protected m0.a e() {
        return n;
    }

    @Override // com.joyy.hagorpc.internal.m0
    protected void f() {
        this.c = 0;
        this.d = null;
        this.e = 0;
        this.f = false;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.k = null;
        this.l = null;
        this.m = null;
    }

    @Nullable
    public final Throwable i() {
        return this.m;
    }

    public final int j() {
        return this.c;
    }

    @Nullable
    public final String k() {
        return this.d;
    }

    public final void m(@Nullable Throwable r1) {
        this.m = r1;
    }

    public final void n(int r1) {
        this.e = r1;
    }

    public final void o(int r1) {
        this.c = r1;
    }

    public final void p(@Nullable String r1) {
        this.d = r1;
    }

    @NotNull
    public String toString() {
        return "ImageRequestStat(scene=" + this.c + ", url=" + this.d + ", id=" + this.e + ", loadImg=" + this.f + ", width=" + this.g + ", height=" + this.h + ", size=" + this.i + ", isFirstResource=" + this.j + ", dataSource=" + this.k + ", performanceData=" + this.l + ", exception=" + this.m + ')';
    }
}
