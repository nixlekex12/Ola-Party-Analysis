package com.yy.base.metric;

import com.joyy.hagorpc.internal.m0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends m0 implements h {

    @NotNull
    public static final a i = null;

    @Nullable
    private String c;

    @Nullable
    private String d;
    private long e;

    @Nullable
    private String f;

    @Nullable
    private String g;

    @Nullable
    private String h;

    public static final class a extends m0.a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Override // com.joyy.hagorpc.internal.m0.a
        @NotNull
        public Object b() {
            return b.i;
        }

        @Override // com.joyy.hagorpc.internal.m0.a
        protected int c() {
            return 20;
        }

        @JvmStatic
        @NotNull
        public final b e() {
            m0 r0 = a();
            if ((r0 instanceof b) == false) goto L6;
            return (b) r0;
        L6:
            return new b(null);
        }
    }

    static {
        i = new a(null);
    }

    private b() {
    }

    public /* synthetic */ b(DefaultConstructorMarker r1) {
        this();
    }

    @Override // com.joyy.hagorpc.internal.m0
    @NotNull
    protected m0.a e() {
        return i;
    }

    @Override // com.joyy.hagorpc.internal.m0
    protected void f() {
        this.c = null;
        this.d = null;
        this.e = 0;
        this.f = null;
        this.g = null;
    }

    @Nullable
    public final String i() {
        return this.g;
    }

    @Nullable
    public final String j() {
        return this.f;
    }

    @Nullable
    public final String k() {
        return this.d;
    }

    @Nullable
    public final String l() {
        return this.h;
    }

    public final long m() {
        return this.e;
    }

    @Nullable
    public final String n() {
        return this.c;
    }

    public final void o(@Nullable String r1) {
        this.g = r1;
    }

    public final void p(@Nullable String r1) {
        this.f = r1;
    }

    public final void q(@Nullable String r1) {
        this.d = r1;
    }

    public final void r(@Nullable String r1) {
        this.h = r1;
    }

    public final void s(long r1) {
        this.e = r1;
    }

    public final void t(@Nullable String r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "CDNStat(url=" + this.c + ", ip=" + this.d + ", time=" + this.e + ", code=" + this.f + ", bizType=" + this.g + ')';
    }
}
