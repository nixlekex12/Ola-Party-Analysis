package com.yy.base.metric;

import com.joyy.hagorpc.internal.m0;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends m0 implements h {

    @NotNull
    public static final a j = null;
    private int c;
    private int d;

    @Nullable
    private String e;

    @Nullable
    private String f;
    private long g;

    @Nullable
    private Throwable h;

    @Nullable
    private Map<String, String> i;

    public static final class a extends m0.a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Override // com.joyy.hagorpc.internal.m0.a
        @NotNull
        public Object b() {
            return c.j;
        }

        @JvmStatic
        @NotNull
        public final c e() {
            m0 r0 = a();
            if ((r0 instanceof c) == false) goto L6;
            return (c) r0;
        L6:
            return new c(null);
        }
    }

    static {
        j = new a(null);
    }

    private c() {
    }

    public /* synthetic */ c(DefaultConstructorMarker r1) {
        this();
    }

    @JvmStatic
    @NotNull
    public static final c l() {
        return j.e();
    }

    @Override // com.joyy.hagorpc.internal.m0
    @NotNull
    protected m0.a e() {
        return j;
    }

    @Override // com.joyy.hagorpc.internal.m0
    protected void f() {
        this.d = 0;
        this.e = null;
        this.f = null;
        this.i = null;
        this.h = null;
    }

    @Nullable
    public final Throwable i() {
        return this.h;
    }

    @Nullable
    public final String j() {
        return this.f;
    }

    public final int k() {
        return this.c;
    }

    public final void m(long r1) {
        this.g = r1;
    }

    public final void n(@Nullable Throwable r1) {
        this.h = r1;
    }

    public final void o(@Nullable String r1) {
        this.f = r1;
    }

    public final void p(@Nullable Map<String, String> r1) {
        this.i = r1;
    }

    public final void q(int r1) {
        this.d = r1;
    }

    public final void r(@Nullable String r1) {
        this.e = r1;
    }

    public final void s(int r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "HttpRequestStat(scene=" + this.c + ", index=" + this.d + ", originUrl=" + this.e + ", finalUrl=" + this.f + ", contentLength=" + this.g + ", exception=" + this.h + ", header=" + this.i + ')';
    }
}
