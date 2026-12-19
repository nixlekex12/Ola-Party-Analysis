package kotlin.text;

import java.util.Comparator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class h extends r {
    public static /* bridge */ /* synthetic */ boolean A(String r0, String r1, boolean r2, int r3, Object r4) {
        return p.A(r0, r1, r2, r3, r4);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String A0(@NotNull String r0, @NotNull CharSequence r1) {
        return StringsKt__StringsKt.A0(r0, r1);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ Comparator B(@NotNull d0 r0) {
        return p.B(r0);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String B0(@NotNull String r0, @NotNull CharSequence r1) {
        return StringsKt__StringsKt.B0(r0, r1);
    }

    public static /* bridge */ /* synthetic */ boolean C(@NotNull CharSequence r0) {
        return p.C(r0);
    }

    public static /* bridge */ /* synthetic */ boolean D(@NotNull String r0, int r1, @NotNull String r2, int r3, int r4, boolean r5) {
        return p.D(r0, r1, r2, r3, r4, r5);
    }

    public static /* bridge */ /* synthetic */ boolean E(String r0, int r1, String r2, int r3, int r4, boolean r5, int r6, Object r7) {
        return p.E(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String F(@NotNull CharSequence r0, int r1) {
        return p.F(r0, r1);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String H(@NotNull String r0, @NotNull String r1, @NotNull String r2, boolean r3) {
        return p.H(r0, r1, r2, r3);
    }

    public static /* bridge */ /* synthetic */ String I(String r0, char r1, char r2, boolean r3, int r4, Object r5) {
        return p.I(r0, r1, r2, r3, r4, r5);
    }

    public static /* bridge */ /* synthetic */ List I0(CharSequence r0, char[] r1, boolean r2, int r3, int r4, Object r5) {
        return StringsKt__StringsKt.I0(r0, r1, r2, r3, r4, r5);
    }

    public static /* bridge */ /* synthetic */ String J(String r0, String r1, String r2, boolean r3, int r4, Object r5) {
        return p.J(r0, r1, r2, r3, r4, r5);
    }

    public static /* bridge */ /* synthetic */ List J0(CharSequence r0, String[] r1, boolean r2, int r3, int r4, Object r5) {
        return StringsKt__StringsKt.J0(r0, r1, r2, r3, r4, r5);
    }

    public static /* bridge */ /* synthetic */ String L(String r0, String r1, String r2, boolean r3, int r4, Object r5) {
        return p.L(r0, r1, r2, r3, r4, r5);
    }

    public static /* bridge */ /* synthetic */ boolean M(@NotNull String r0, @NotNull String r1, int r2, boolean r3) {
        return p.M(r0, r1, r2, r3);
    }

    public static /* bridge */ /* synthetic */ boolean N(@NotNull String r0, @NotNull String r1, boolean r2) {
        return p.N(r0, r1, r2);
    }

    public static /* bridge */ /* synthetic */ boolean O(String r0, String r1, int r2, boolean r3, int r4, Object r5) {
        return p.O(r0, r1, r2, r3, r4, r5);
    }

    public static /* bridge */ /* synthetic */ boolean O0(CharSequence r0, char r1, boolean r2, int r3, Object r4) {
        return StringsKt__StringsKt.O0(r0, r1, r2, r3, r4);
    }

    public static /* bridge */ /* synthetic */ boolean P(String r0, String r1, boolean r2, int r3, Object r4) {
        return p.P(r0, r1, r2, r3, r4);
    }

    public static /* bridge */ /* synthetic */ boolean P0(CharSequence r0, CharSequence r1, boolean r2, int r3, Object r4) {
        return StringsKt__StringsKt.P0(r0, r1, r2, r3, r4);
    }

    public static /* bridge */ /* synthetic */ boolean S(@NotNull CharSequence r0, @NotNull CharSequence r1, boolean r2) {
        return StringsKt__StringsKt.S(r0, r1, r2);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String S0(@NotNull String r0, @NotNull String r1, @NotNull String r2) {
        return StringsKt__StringsKt.S0(r0, r1, r2);
    }

    public static /* bridge */ /* synthetic */ boolean T(CharSequence r0, char r1, boolean r2, int r3, Object r4) {
        return StringsKt__StringsKt.T(r0, r1, r2, r3, r4);
    }

    public static /* bridge */ /* synthetic */ String T0(String r0, char r1, String r2, int r3, Object r4) {
        return StringsKt__StringsKt.T0(r0, r1, r2, r3, r4);
    }

    public static /* bridge */ /* synthetic */ boolean U(CharSequence r0, CharSequence r1, boolean r2, int r3, Object r4) {
        return StringsKt__StringsKt.U(r0, r1, r2, r3, r4);
    }

    public static /* bridge */ /* synthetic */ String U0(String r0, String r1, String r2, int r3, Object r4) {
        return StringsKt__StringsKt.U0(r0, r1, r2, r3, r4);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String V0(@NotNull String r0, char r1, @NotNull String r2) {
        return StringsKt__StringsKt.V0(r0, r1, r2);
    }

    public static /* bridge */ /* synthetic */ String W0(String r0, char r1, String r2, int r3, Object r4) {
        return StringsKt__StringsKt.W0(r0, r1, r2, r3, r4);
    }

    public static /* bridge */ /* synthetic */ boolean X(CharSequence r0, char r1, boolean r2, int r3, Object r4) {
        return StringsKt__StringsKt.X(r0, r1, r2, r3, r4);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String Y0(@NotNull String r0, @NotNull String r1, @NotNull String r2) {
        return StringsKt__StringsKt.Y0(r0, r1, r2);
    }

    public static /* bridge */ /* synthetic */ String Z0(String r0, char r1, String r2, int r3, Object r4) {
        return StringsKt__StringsKt.Z0(r0, r1, r2, r3, r4);
    }

    public static /* bridge */ /* synthetic */ void a(@NotNull Appendable r0, Object r1, @Nullable Function1 r2) {
        i.a(r0, r1, r2);
    }

    public static /* bridge */ /* synthetic */ String a1(String r0, String r1, String r2, int r3, Object r4) {
        return StringsKt__StringsKt.a1(r0, r1, r2, r3, r4);
    }

    public static /* bridge */ /* synthetic */ int b0(@NotNull CharSequence r0) {
        return StringsKt__StringsKt.b0(r0);
    }

    public static /* bridge */ /* synthetic */ int d0(@NotNull CharSequence r0, @NotNull String r1, int r2, boolean r3) {
        return StringsKt__StringsKt.d0(r0, r1, r2, r3);
    }

    public static /* bridge */ /* synthetic */ String d1(String r0, char r1, String r2, int r3, Object r4) {
        return StringsKt__StringsKt.d1(r0, r1, r2, r3, r4);
    }

    public static /* bridge */ /* synthetic */ String e1(String r0, String r1, String r2, int r3, Object r4) {
        return StringsKt__StringsKt.e1(r0, r1, r2, r3, r4);
    }

    @IntrinsicConstEvaluation
    @NotNull
    public static /* bridge */ /* synthetic */ String f(@NotNull String r0) {
        return StringsKt__IndentKt.f(r0);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ CharSequence f1(@NotNull CharSequence r0) {
        return StringsKt__StringsKt.f1(r0);
    }

    public static /* bridge */ /* synthetic */ int g0(CharSequence r0, char r1, int r2, boolean r3, int r4, Object r5) {
        return StringsKt__StringsKt.g0(r0, r1, r2, r3, r4, r5);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String g1(@NotNull String r0, @NotNull char... r1) {
        return StringsKt__StringsKt.g1(r0, r1);
    }

    public static /* bridge */ /* synthetic */ String h(String r0, String r1, int r2, Object r3) {
        return StringsKt__IndentKt.h(r0, r1, r2, r3);
    }

    public static /* bridge */ /* synthetic */ int h0(CharSequence r0, String r1, int r2, boolean r3, int r4, Object r5) {
        return StringsKt__StringsKt.h0(r0, r1, r2, r3, r4, r5);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String h1(@NotNull String r0, @NotNull char... r1) {
        return StringsKt__StringsKt.h1(r0, r1);
    }

    @Deprecated
    @NotNull
    public static /* bridge */ /* synthetic */ StringBuilder i(@NotNull StringBuilder r0) {
        return l.i(r0);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ CharSequence i1(@NotNull CharSequence r0) {
        return StringsKt__StringsKt.i1(r0);
    }

    @SinceKotlin
    @NotNull
    public static /* bridge */ /* synthetic */ StringBuilder j(@NotNull StringBuilder r0) {
        return l.j(r0);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String j1(@NotNull String r0, @NotNull char... r1) {
        return StringsKt__StringsKt.j1(r0, r1);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ StringBuilder k(@NotNull StringBuilder r0, @NotNull String... r1) {
        return m.k(r0, r1);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ Iterable k1(@NotNull CharSequence r0) {
        return r.k1(r0);
    }

    @SinceKotlin
    @Nullable
    public static /* bridge */ /* synthetic */ Double l(@NotNull String r0) {
        return n.l(r0);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String l1(@NotNull String r0, int r1) {
        return r.l1(r0, r1);
    }

    public static /* bridge */ /* synthetic */ int m0(CharSequence r0, char r1, int r2, boolean r3, int r4, Object r5) {
        return StringsKt__StringsKt.m0(r0, r1, r2, r3, r4, r5);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String m1(@NotNull String r0, int r1) {
        return r.m1(r0, r1);
    }

    @SinceKotlin
    @Nullable
    public static /* bridge */ /* synthetic */ Integer n(@NotNull String r0) {
        return o.n(r0);
    }

    public static /* bridge */ /* synthetic */ int n0(CharSequence r0, String r1, int r2, boolean r3, int r4, Object r5) {
        return StringsKt__StringsKt.n0(r0, r1, r2, r3, r4, r5);
    }

    @Nullable
    public static /* bridge */ /* synthetic */ Character n1(@NotNull CharSequence r0) {
        return r.n1(r0);
    }

    @Nullable
    public static /* bridge */ /* synthetic */ Character o1(@NotNull CharSequence r0, int r1) {
        return r.o1(r0, r1);
    }

    @SinceKotlin
    @Nullable
    public static /* bridge */ /* synthetic */ Long p(@NotNull String r0) {
        return o.p(r0);
    }

    public static /* bridge */ /* synthetic */ char p1(@NotNull CharSequence r0) {
        return r.p1(r0);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ CharSequence q1(@NotNull CharSequence r0) {
        return r.q1(r0);
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public static /* bridge */ /* synthetic */ String r(@NotNull char[] r0) {
        return p.r(r0);
    }

    public static /* bridge */ /* synthetic */ char r1(@NotNull CharSequence r0) {
        return r.r1(r0);
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public static /* bridge */ /* synthetic */ String s(@NotNull char[] r0, int r1, int r2) {
        return p.s(r0, r1, r2);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String s0(@NotNull String r0, int r1, char r2) {
        return StringsKt__StringsKt.s0(r0, r1, r2);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String s1(@NotNull String r0, int r1) {
        return r.s1(r0, r1);
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public static /* bridge */ /* synthetic */ String t(@NotNull byte[] r0) {
        return p.t(r0);
    }

    public static /* bridge */ /* synthetic */ String v(byte[] r0, int r1, int r2, boolean r3, int r4, Object r5) {
        return p.v(r0, r1, r2, r3, r4, r5);
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public static /* bridge */ /* synthetic */ byte[] w(@NotNull String r0) {
        return p.w(r0);
    }

    public static /* bridge */ /* synthetic */ boolean x(@NotNull String r0, @NotNull String r1, boolean r2) {
        return p.x(r0, r1, r2);
    }

    public static /* bridge */ /* synthetic */ boolean y(String r0, String r1, boolean r2, int r3, Object r4) {
        return p.y(r0, r1, r2, r3, r4);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ String y0(@NotNull String r0, @NotNull CharSequence r1) {
        return StringsKt__StringsKt.y0(r0, r1);
    }

    public static /* bridge */ /* synthetic */ boolean z(@Nullable String r0, @Nullable String r1, boolean r2) {
        return p.z(r0, r1, r2);
    }

    @NotNull
    public static /* bridge */ /* synthetic */ CharSequence z0(@NotNull CharSequence r0, int r1, int r2) {
        return StringsKt__StringsKt.z0(r0, r1, r2);
    }
}
