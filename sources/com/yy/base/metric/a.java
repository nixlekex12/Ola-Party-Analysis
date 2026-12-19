package com.yy.base.metric;

import com.joyy.hagorpc.internal.m0;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends m0 implements h {

    @NotNull
    public static final C0814a p = null;

    @Nullable
    private String c;

    @Nullable
    private Map<String, String> d;

    @Nullable
    private String e;

    @Nullable
    private Integer f;

    @Nullable
    private Integer g;

    @Nullable
    private Integer h;

    @Nullable
    private Integer i;

    @Nullable
    private Integer j;

    @Nullable
    private String k;

    @Nullable
    private String l;

    @Nullable
    private String m;

    @Nullable
    private String n;

    @Nullable
    private String o;

    /* JADX INFO: renamed from: com.yy.base.metric.a$a, reason: collision with other inner class name */
    public static final class C0814a extends m0.a {
        private C0814a() {
        }

        public /* synthetic */ C0814a(DefaultConstructorMarker r1) {
            this();
        }

        @Override // com.joyy.hagorpc.internal.m0.a
        @NotNull
        public Object b() {
            return a.p;
        }

        @Override // com.joyy.hagorpc.internal.m0.a
        protected int c() {
            return 20;
        }

        @JvmStatic
        @NotNull
        public final a e() {
            m0 r0 = a();
            if ((r0 instanceof a) == false) goto L6;
            return (a) r0;
        L6:
            return new a(null);
        }
    }

    static {
        p = new C0814a(null);
    }

    private a() {
    }

    public /* synthetic */ a(DefaultConstructorMarker r1) {
        this();
    }

    @JvmStatic
    @NotNull
    public static final a v() {
        return p.e();
    }

    public final void A(@Nullable Integer r1) {
        this.g = r1;
    }

    public final void B(@Nullable String r1) {
        this.e = r1;
    }

    public final void C(@Nullable String r1) {
        this.o = r1;
    }

    public final void D(@Nullable String r1) {
        this.n = r1;
    }

    public final void E(@Nullable String r1) {
        this.k = r1;
    }

    public final void F(@Nullable String r1) {
        this.m = r1;
    }

    public final void G(@Nullable String r1) {
        this.l = r1;
    }

    @Override // com.joyy.hagorpc.internal.m0
    @NotNull
    protected m0.a e() {
        return p;
    }

    @Override // com.joyy.hagorpc.internal.m0
    protected void f() {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = null;
    }

    @Nullable
    public final String i() {
        return this.c;
    }

    @Nullable
    public final Map<String, String> j() {
        return this.d;
    }

    @Nullable
    public final Integer k() {
        return this.j;
    }

    @Nullable
    public final Integer l() {
        return this.i;
    }

    @Nullable
    public final Integer m() {
        return this.f;
    }

    @Nullable
    public final Integer n() {
        return this.h;
    }

    @Nullable
    public final Integer o() {
        return this.g;
    }

    @Nullable
    public final String p() {
        return this.e;
    }

    @Nullable
    public final String q() {
        return this.o;
    }

    @Nullable
    public final String r() {
        return this.n;
    }

    @Nullable
    public final String s() {
        return this.k;
    }

    @Nullable
    public final String t() {
        return this.m;
    }

    @NotNull
    public String toString() {
        return "ActStat(act=" + this.c + ", info=" + this.d + ", perf=" + this.e + ", intOne=" + this.f + ", intTwo=" + this.g + ", intThree=" + this.h + ", intFour=" + this.i + ", intFive=" + this.j + ", strOne=" + this.k + ", strTwo=" + this.l + ", strThree=" + this.m + ", strFour=" + this.n + ", strFive=" + this.o + ')';
    }

    @Nullable
    public final String u() {
        return this.l;
    }

    public final void w(@Nullable String r1) {
        this.c = r1;
    }

    public final void x(@Nullable Map<String, String> r1) {
        this.d = r1;
    }

    public final void y(@Nullable Integer r1) {
        this.f = r1;
    }

    public final void z(@Nullable Integer r1) {
        this.h = r1;
    }
}
