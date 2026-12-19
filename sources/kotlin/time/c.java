package kotlin.time;

import java.util.Collection;
import java.util.Iterator;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.collections.g0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.k;
import kotlin.ranges.l;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class c {
    public static final /* synthetic */ long a(long r0, int r2) {
        return i(r0, r2);
    }

    public static final /* synthetic */ long b(long r0) {
        return j(r0);
    }

    public static final /* synthetic */ long c(long r0) {
        return k(r0);
    }

    public static final /* synthetic */ long d(long r0) {
        return l(r0);
    }

    public static final /* synthetic */ long e(long r0) {
        return m(r0);
    }

    public static final /* synthetic */ long f(long r0) {
        return n(r0);
    }

    public static final /* synthetic */ long g(long r0) {
        return o(r0);
    }

    public static final /* synthetic */ long h(String r0, boolean r1) {
        return p(r0, r1);
    }

    private static final long i(long r2, int r4) {
        return a.h((r2 << 1) + ((long) r4));
    }

    private static final long j(long r2) {
        return a.h((r2 << 1) + 1);
    }

    private static final long k(long r6) {
        if (new k(-4611686018426L, 4611686018426L).g(r6) == false) goto L6;
        return l(n(r6));
    L6:
        return j(l.j(r6, -4611686018427387903L, 4611686018427387903L));
    }

    private static final long l(long r1) {
        return a.h(r1 << 1);
    }

    private static final long m(long r5) {
        if (new k(-4611686018426999999L, 4611686018426999999L).g(r5) == false) goto L6;
        return l(r5);
    L6:
        return j(o(r5));
    }

    private static final long n(long r2) {
        return r2 * ((long) 1000000);
    }

    private static final long o(long r2) {
        return r2 / ((long) 1000000);
    }

    private static final long p(String r27, boolean r28) {
        int r7 = r27.length();
        if (r7 == 0) goto L156;
        a.C2795a r8 = a.b;
        long r9 = r8.b();
        char r0 = r27.charAt(0);
        if (r0 != '+') goto L7;
    L6:
        int r13 = 1;
    L10:
        if (r13 <= 0) goto L12;
        boolean r14 = true;
    L14:
        if (r14 == true) goto L16;
    L18:
        boolean r16 = false;
    L20:
        if (r7 <= r13) goto L154;
        char r5 = '9';
        char r1 = '0';
        String r11 = "this as java.lang.String…ing(startIndex, endIndex)";
        if (r27.charAt(r13) != 'P') goto L78;
        int r15 = r13 + 1;
        if (r15 == r7) goto L76;
        boolean r2 = false;
        DurationUnit r3 = null;
    L26:
        if (r15 >= r7) goto L148;
        if (r27.charAt(r15) == 'T') goto L29;
        int r10 = r15;
    L37:
        if (r10 >= r27.length()) goto L48;
        char r17 = r27.charAt(r10);
        if (new kotlin.ranges.c(r1, r5).g(r17) == true) goto L44;
        int r18 = r7;
        if (h.T("+-.", r17, false, 2, null) == true) goto L45;
        boolean r12 = false;
    L46:
        if (r12 == false) goto L49;
        r10 = r10 + 1;
        r7 = r18;
        r1 = '0';
        r5 = '9';
    L49:
        Intrinsics.f(r27, "null cannot be cast to non-null type java.lang.String");
        String r19 = r27.substring(r15, r10);
        Intrinsics.checkNotNullExpressionValue(r19, "this as java.lang.String…ing(startIndex, endIndex)");
        if (r19.length() != 0) goto L52;
        boolean r20 = true;
    L53:
        if (r20 == true) goto L74;
        int r110 = r15 + r19.length();
        if (r110 < 0) goto L72;
        if (r110 > h.b0(r27)) goto L72;
        char r21 = r27.charAt(r110);
        r15 = r110 + 1;
        DurationUnit r22 = e.d(r21, r2);
        if (r3 != null) goto L61;
    L65:
        int r4 = h.g0(r19, '.', 0, false, 6, null);
        if (r22 != DurationUnit.SECONDS) goto L69;
        if (r4 <= 0) goto L69;
        Intrinsics.f(r19, "null cannot be cast to non-null type java.lang.String");
        String r111 = r19.substring(0, r4);
        Intrinsics.checkNotNullExpressionValue(r111, "this as java.lang.String…ing(startIndex, endIndex)");
        long r6 = a.G(r9, s(q(r111), r22));
        Intrinsics.f(r19, "null cannot be cast to non-null type java.lang.String");
        String r23 = r19.substring(r4);
        Intrinsics.checkNotNullExpressionValue(r23, "this as java.lang.String).substring(startIndex)");
        r9 = a.G(r6, r(Double.parseDouble(r23), r22));
    L70:
        r2 = r2;
        r3 = r22;
        r7 = r18;
        r1 = '0';
        r5 = '9';
    L69:
        r9 = a.G(r9, s(q(r19), r22));
        goto L70
    L61:
        if (r3.compareTo(r22) > 0) goto L65;
        throw new IllegalArgumentException("Unexpected order of duration components");
    L72:
        throw new IllegalArgumentException("Missing unit for value " + r19);
    L74:
        throw new IllegalArgumentException();
    L52:
        r20 = false;
    L45:
        r12 = true;
        goto L46
    L44:
        r18 = r7;
        goto L45
    L48:
        r18 = r7;
        goto L49
    L29:
        if (r2 == true) goto L34;
        r15 = r15 + 1;
        if (r15 == r7) goto L34;
        r2 = true;
    L34:
        throw new IllegalArgumentException();
    L148:
        if (r16 == true) goto L150;
        return r9;
    L150:
        return a.Y(r9);
    L76:
        throw new IllegalArgumentException();
    L78:
        if (r28 == true) goto L152;
        String r26 = "Unexpected order of duration components";
        DurationUnit r112 = null;
        if (h.D(r27, r13, "Infinity", 0, Math.max(r7 - r13, 8), true) == false) goto L82;
        r9 = r8.a();
        goto L148
    L82:
        boolean r24 = !r14;
        if (r14 == true) goto L85;
    L93:
        int r25 = r7;
    L94:
        boolean r29 = false;
    L95:
        if (r13 >= r25) goto L148;
        if (r29 == false) goto L106;
        if (r24 == false) goto L106;
    L99:
        if (r13 >= r27.length()) goto L106;
        if (r27.charAt(r13) != ' ') goto L103;
        boolean r30 = true;
    L104:
        if (r30 == false) goto L106;
        r13 = r13 + 1;
        goto L99
    L103:
        r30 = false;
    L106:
        int r31 = r13;
    L108:
        if (r31 >= r27.length()) goto L119;
        char r32 = r27.charAt(r31);
        if (new kotlin.ranges.c('0', '9').g(r32) == false) goto L112;
    L115:
        boolean r33 = true;
    L116:
        if (r33 == false) goto L119;
        r31 = r31 + 1;
        goto L108
    L112:
        if (r32 == '.') goto L115;
        r33 = false;
    L119:
        Intrinsics.f(r27, "null cannot be cast to non-null type java.lang.String");
        String r34 = r27.substring(r13, r31);
        Intrinsics.checkNotNullExpressionValue(r34, r11);
        if (r34.length() != 0) goto L122;
        boolean r35 = true;
    L123:
        if (r35 == true) goto L147;
        int r113 = r13 + r34.length();
        int r36 = r113;
    L126:
        if (r36 >= r27.length()) goto L130;
        if (new kotlin.ranges.c('a', 'z').g(r27.charAt(r36)) == false) goto L130;
        r36 = r36 + 1;
    L130:
        Intrinsics.f(r27, "null cannot be cast to non-null type java.lang.String");
        String r37 = r27.substring(r113, r36);
        Intrinsics.checkNotNullExpressionValue(r37, r11);
        r13 = r113 + r37.length();
        DurationUnit r38 = e.e(r37);
        if (r112 != null) goto L133;
    L137:
        String r39 = r26;
        int r40 = h.g0(r34, '.', 0, false, 6, null);
        if (r40 <= 0) goto L144;
        Intrinsics.f(r34, "null cannot be cast to non-null type java.lang.String");
        String r114 = r34.substring(0, r40);
        Intrinsics.checkNotNullExpressionValue(r114, r11);
        long r41 = a.G(r9, s(Long.parseLong(r114), r38));
        Intrinsics.f(r34, "null cannot be cast to non-null type java.lang.String");
        String r42 = r34.substring(r40);
        Intrinsics.checkNotNullExpressionValue(r42, "this as java.lang.String).substring(startIndex)");
        r9 = a.G(r41, r(Double.parseDouble(r42), r38));
        if (r13 >= r25) goto L145;
        throw new IllegalArgumentException("Fractional component must be last");
    L145:
        r26 = r39;
        r112 = r38;
        r11 = r11;
        r29 = true;
        goto L95
    L144:
        r9 = a.G(r9, s(Long.parseLong(r34), r38));
        goto L145
    L133:
        if (r112.compareTo(r38) > 0) goto L137;
        throw new IllegalArgumentException(r26);
    L147:
        throw new IllegalArgumentException();
    L122:
        r35 = false;
        goto L123
    L85:
        if (r27.charAt(r13) != '(') goto L93;
        if (h.p1(r27) != ')') goto L93;
        r13 = r13 + 1;
        int r43 = r7 - 1;
        if (r13 == r43) goto L92;
        r25 = r43;
        r24 = true;
        goto L94
    L92:
        throw new IllegalArgumentException("No components");
    L152:
        throw new IllegalArgumentException();
    L154:
        throw new IllegalArgumentException("No components");
    L16:
        if (h.O0(r27, '-', false, 2, null) == false) goto L18;
        r16 = true;
        goto L20
    L12:
        r14 = false;
        goto L14
    L7:
        if (r0 == '-') goto L6;
        r13 = 0;
        goto L10
    L156:
        throw new IllegalArgumentException("The string is empty");
    }

    private static final long q(String r9) {
        int r0 = r9.length();
        if (r0 > 0) goto L5;
    L7:
        int r5 = 0;
    L9:
        if ((r0 - r5) <= 16) goto L28;
        Iterable r1 = new IntRange(r5, h.b0(r9));
        if ((r1 instanceof Collection) == true) goto L13;
    L15:
        Iterator r2 = r1.iterator();
    L17:
        if (r2.hasNext() == false) goto L14;
        int r6 = ((g0) r2).nextInt();
        if (new kotlin.ranges.c('0', '9').g(r9.charAt(r6)) == true) goto L17;
        boolean r3 = false;
    L21:
        if (r3 == false) goto L28;
        if (r9.charAt(0) != '-') goto L25;
        return Long.MIN_VALUE;
    L25:
        return Long.MAX_VALUE;
    L14:
        r3 = true;
        goto L21
    L13:
        if (((Collection) r1).isEmpty() == false) goto L15;
    L28:
        if (h.P(r9, "+", false, 2, null) == false) goto L31;
        r9 = h.l1(r9, 1);
    L31:
        return Long.parseLong(r9);
    L5:
        if (h.T("+-", r9.charAt(0), false, 2, null) == false) goto L7;
        r5 = 1;
        goto L9
    }

    @SinceKotlin
    @WasExperimental
    public static final long r(double r7, @NotNull DurationUnit r9) {
        Intrinsics.checkNotNullParameter(r9, "unit");
        double r0 = d.a(r7, r9, DurationUnit.NANOSECONDS);
        if ((!Double.isNaN(r0)) == false) goto L10;
        long r1 = kotlin.math.a.c(r0);
        if (new k(-4611686018426999999L, 4611686018426999999L).g(r1) == false) goto L8;
        return l(r1);
    L8:
        return k(kotlin.math.a.c(d.a(r7, r9, DurationUnit.MILLISECONDS)));
    L10:
        throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
    }

    @SinceKotlin
    @WasExperimental
    public static final long s(long r7, @NotNull DurationUnit r9) {
        Intrinsics.checkNotNullParameter(r9, "unit");
        DurationUnit r0 = DurationUnit.NANOSECONDS;
        long r1 = d.c(4611686018426999999L, r0, r9);
        if (new k(-r1, r1).g(r7) == false) goto L7;
        return l(d.c(r7, r9, r0));
    L7:
        return j(l.j(d.b(r7, r9, DurationUnit.MILLISECONDS), -4611686018427387903L, 4611686018427387903L));
    }
}
