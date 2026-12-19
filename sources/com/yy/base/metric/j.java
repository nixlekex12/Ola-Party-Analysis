package com.yy.base.metric;

import com.joyy.hagorpc.internal.m0;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends m0 implements h {

    @NotNull
    public static final a g = null;

    @Nullable
    private String c;
    private long d;

    @Nullable
    private String e;

    @Nullable
    private Map<String, String> f;

    public static final class a extends m0.a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Override // com.joyy.hagorpc.internal.m0.a
        @NotNull
        public Object b() {
            return j.g;
        }

        @JvmStatic
        @NotNull
        public final j e() {
            m0 r0 = a();
            if ((r0 instanceof j) == false) goto L6;
            return (j) r0;
        L6:
            return new j(null);
        }
    }

    static {
        g = new a(null);
    }

    private j() {
    }

    public /* synthetic */ j(DefaultConstructorMarker r1) {
        this();
    }

    @JvmStatic
    @NotNull
    public static final j m() {
        return g.e();
    }

    @Override // com.joyy.hagorpc.internal.m0
    @NotNull
    protected m0.a e() {
        return g;
    }

    @Override // com.joyy.hagorpc.internal.m0
    protected void f() {
        this.c = null;
        this.d = 0;
        this.e = null;
        this.f = null;
    }

    @Nullable
    public final String i() {
        return this.e;
    }

    @Nullable
    public final Map<String, String> j() {
        return this.f;
    }

    public final long k() {
        return this.d;
    }

    @Nullable
    public final String l() {
        return this.c;
    }

    public final void n(@Nullable String r1) {
        this.e = r1;
    }

    public final void o(@Nullable Map<String, String> r1) {
        this.f = r1;
    }

    public final void p(long r1) {
        this.d = r1;
    }

    public final void q(@Nullable String r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "ReturnCodeStat(uri=" + this.c + ", time=" + this.d + ", code=" + this.e + ", info=" + this.f + ')';
    }
}
