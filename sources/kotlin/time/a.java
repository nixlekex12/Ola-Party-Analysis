package kotlin.time;

import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.k;
import kotlin.ranges.l;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@JvmInline
@WasExperimental
@SourceDebugExtension
public final class a implements Comparable<a> {

    @NotNull
    public static final C2795a b = null;
    private static final long c = 0;
    private static final long d = 0;
    private static final long f = 0;
    private final long a;

    /* JADX INFO: renamed from: kotlin.time.a$a, reason: collision with other inner class name */
    public static final class C2795a {
        private C2795a() {
        }

        public /* synthetic */ C2795a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a() {
            return a.a();
        }

        public final long b() {
            return a.b();
        }

        public final long c(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "value");
            return c.h(r5, true);
        L5:
            e = move-exception;
            throw new IllegalArgumentException("Invalid ISO duration string format: '" + r5 + "'.", e);
        }
    }

    static {
        b = new C2795a(null);
        c = h(0);
        d = c.b(4611686018427387903L);
        f = c.b(-4611686018427387903L);
    }

    private /* synthetic */ a(long r1) {
        this.a = r1;
    }

    public static int A(long r0) {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(r0);
    }

    public static final boolean B(long r0) {
        return !E(r0);
    }

    private static final boolean C(long r0) {
        if ((((int) r0) & 1) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    private static final boolean D(long r0) {
        if ((((int) r0) & 1) == 0) goto L7;
        return false;
    L7:
        return true;
    }

    public static final boolean E(long r3) {
        if (r3 != d) goto L5;
    L8:
        return true;
    L5:
        if (r3 == f) goto L8;
        return false;
    }

    public static final boolean F(long r3) {
        if (r3 >= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static final long G(long r7, long r9) {
        if (E(r7) == false) goto L13;
        if (B(r9) == false) goto L7;
    L11:
        return r7;
    L7:
        if ((r9 ^ r7) >= 0) goto L11;
        throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
    L13:
        if (E(r9) == false) goto L16;
        return r9;
    L16:
        if ((((int) r7) & 1) != (((int) r9) & 1)) goto L22;
        long r0 = z(r7) + z(r9);
        if (D(r7) == false) goto L27;
        return c.e(r0);
    L27:
        return c.c(r0);
    L22:
        if (C(r7) == false) goto L25;
        return c(r7, z(r7), z(r9));
    L25:
        return c(r7, z(r9), z(r7));
    }

    @NotNull
    public static final String H(long r11) {
        StringBuilder r8 = new StringBuilder();
        if (F(r11) == false) goto L5;
        r8.append('-');
    L5:
        r8.append("PT");
        long r0 = o(r11);
        long r2 = r(r0);
        int r4 = v(r0);
        int r5 = x(r0);
        int r6 = w(r0);
        if (E(r11) == false) goto L8;
        r2 = 9999999999999L;
    L8:
        boolean r7 = true;
        if (r2 == 0) goto L11;
        boolean r1 = true;
    L12:
        if (r5 != 0) goto L16;
        if (r6 != 0) goto L16;
        boolean r3 = false;
    L17:
        if (r4 != 0) goto L22;
        if (r3 == false) goto L21;
        if (r1 == true) goto L22;
    L21:
        r7 = false;
    L22:
        if (r1 == false) goto L24;
        r8.append(r2);
        r8.append('H');
    L24:
        if (r7 == false) goto L26;
        r8.append(r4);
        r8.append('M');
    L26:
        if (r3 == true) goto L29;
        if (r1 == true) goto L30;
        if (r7 == false) goto L29;
    L30:
        String r12 = r8.toString();
        Intrinsics.checkNotNullExpressionValue(r12, "StringBuilder().apply(builderAction).toString()");
        return r12;
    L29:
        d(r11, r8, r5, r6, 9, "S", true);
    L16:
        r3 = true;
        goto L17
    L11:
        r1 = false;
        goto L12
    }

    public static final long W(long r3, @NotNull DurationUnit r5) {
        Intrinsics.checkNotNullParameter(r5, "unit");
        if (r3 != d) goto L6;
        return Long.MAX_VALUE;
    L6:
        if (r3 != f) goto L9;
        return Long.MIN_VALUE;
    L9:
        return d.b(z(r3), y(r3), r5);
    }

    @NotNull
    public static String X(long r14) {
        if (r14 != 0) goto L6;
        return "0s";
    L6:
        if (r14 != d) goto L9;
        return "Infinity";
    L9:
        if (r14 != f) goto L11;
        return "-Infinity";
    L11:
        boolean r2 = F(r14);
        StringBuilder r11 = new StringBuilder();
        if (r2 == false) goto L14;
        r11.append('-');
    L14:
        long r3 = o(r14);
        long r5 = q(r3);
        int r7 = p(r3);
        int r8 = v(r3);
        int r9 = x(r3);
        int r10 = w(r3);
        int r4 = 0;
        if (r5 == 0) goto L17;
        boolean r0 = true;
    L18:
        if (r7 == 0) goto L20;
        boolean r1 = true;
    L21:
        if (r8 == 0) goto L23;
        boolean r6 = true;
    L24:
        if (r9 != 0) goto L28;
        if (r10 != 0) goto L28;
        boolean r13 = false;
    L29:
        if (r0 == false) goto L32;
        r11.append(r5);
        r11.append('d');
        r4 = 1;
    L32:
        if (r1 == true) goto L36;
        if (r0 == false) goto L40;
        if (r6 == true) goto L36;
        if (r13 == true) goto L36;
    L40:
        if (r6 == true) goto L44;
        if (r13 == false) goto L48;
        if (r1 == true) goto L44;
        if (r0 == true) goto L44;
    L48:
        if (r13 == false) goto L68;
        int r15 = r4 + 1;
        if (r4 <= 0) goto L52;
        r11.append(' ');
    L52:
        if (r9 != 0) goto L65;
        if (r0 == true) goto L65;
        if (r1 == true) goto L65;
        if (r6 == true) goto L65;
        if (r10 < 1000000) goto L62;
        int r12 = r10 / 1000000;
        int r16 = r10 % 1000000;
        int r17 = 6;
        boolean r18 = false;
        String r19 = "ms";
    L66:
        d(r14, r11, r12, r16, r17, r19, r18);
    L67:
        r4 = r15;
        goto L68
    L62:
        if (r10 < 1000) goto L64;
        r12 = r10 / 1000;
        r16 = r10 % 1000;
        r17 = 3;
        r18 = false;
        r19 = "us";
        goto L66
    L64:
        r11.append(r10);
        r11.append("ns");
    L65:
        r17 = 9;
        r12 = r9;
        r16 = r10;
        r19 = "s";
        r18 = false;
    L68:
        if (r2 == false) goto L71;
        if (r4 <= 1) goto L71;
        r11.insert(1, '(').append(')');
    L71:
        String r110 = r11.toString();
        Intrinsics.checkNotNullExpressionValue(r110, "StringBuilder().apply(builderAction).toString()");
        return r110;
    L44:
        int r20 = r4 + 1;
        if (r4 <= 0) goto L47;
        r11.append(' ');
    L47:
        r11.append(r8);
        r11.append('m');
        r4 = r20;
    L36:
        int r21 = r4 + 1;
        if (r4 <= 0) goto L39;
        r11.append(' ');
    L39:
        r11.append(r7);
        r11.append('h');
        r4 = r21;
    L28:
        r13 = true;
        goto L29
    L23:
        r6 = false;
        goto L24
    L20:
        r1 = false;
        goto L21
    L17:
        r0 = false;
        goto L18
    }

    public static final long Y(long r2) {
        return c.a(-z(r2), ((int) r2) & 1);
    }

    public static final /* synthetic */ long a() {
        return d;
    }

    public static final /* synthetic */ long b() {
        return c;
    }

    private static final long c(long r6, long r8, long r10) {
        long r7 = c.g(r10);
        long r0 = r8 + r7;
        if (new k(-4611686018426L, 4611686018426L).g(r0) == false) goto L6;
        long r11 = r10 - c.f(r7);
        return c.d(c.f(r0) + r11);
    L6:
        return c.b(l.j(r0, -4611686018427387903L, 4611686018427387903L));
    }

    private static final void d(long r3, StringBuilder r5, int r6, int r7, int r8, String r9, boolean r10) {
        r5.append(r6);
        if (r7 == 0) goto L21;
        r5.append('.');
        String r4 = h.s0(String.valueOf(r7), r8, '0');
        int r11 = -1;
        int r12 = r4.length() - 1;
        if (r12 < 0) goto L15;
    L6:
        int r1 = r12 - 1;
        if (r4.charAt(r12) == '0') goto L9;
        boolean r2 = true;
    L10:
        if (r2 == true) goto L11;
        if (r1 < 0) goto L15;
        r12 = r1;
        goto L6
    L11:
        r11 = r12;
        goto L15
    L9:
        r2 = false;
    L15:
        int r13 = r11 + 1;
        if (r10 == true) goto L19;
        if (r13 >= 3) goto L19;
    L20:
        r5.append(r4, 0, r13);
        Intrinsics.checkNotNullExpressionValue(r5, "this.append(value, startIndex, endIndex)");
    L19:
        r13 = ((r13 + 2) / 3) * 3;
    L21:
        r5.append(r9);
    }

    public static final /* synthetic */ a e(long r1) {
        return new a(r1);
    }

    public static int g(long r5, long r7) {
        long r0 = r5 ^ r7;
        if (r0 < 0) goto L12;
        if ((((int) r0) & 1) == 0) goto L12;
        int r1 = (((int) r5) & 1) - (((int) r7) & 1);
        if (F(r5) == true) goto L10;
        return r1;
    L10:
        return -r1;
    L12:
        return Intrinsics.i(r5, r7);
    }

    public static long h(long r5) {
        if (b.a() == true) goto L5;
    L20:
        return r5;
    L5:
        if (D(r5) == false) goto L12;
        if (new k(-4611686018426999999L, 4611686018426999999L).g(z(r5)) == true) goto L20;
        throw new AssertionError(z(r5) + " ns is out of nanoseconds range");
    L12:
        if (new k(-4611686018427387903L, 4611686018427387903L).g(z(r5)) == false) goto L19;
        if (new k(-4611686018426L, 4611686018426L).g(z(r5)) == false) goto L20;
        throw new AssertionError(z(r5) + " ms is denormalized");
    L19:
        throw new AssertionError(z(r5) + " ms is out of milliseconds range");
    }

    public static boolean i(long r4, Object r6) {
        if ((r6 instanceof a) == true) goto L6;
        return false;
    L6:
        if (r4 == ((a) r6).Z()) goto L8;
        return false;
    L8:
        return true;
    }

    public static final long o(long r1) {
        if (F(r1) == true) goto L5;
        return r1;
    L5:
        return Y(r1);
    }

    public static final int p(long r2) {
        if (E(r2) == false) goto L6;
        return 0;
    L6:
        return (int) (r(r2) % ((long) 24));
    }

    public static final long q(long r1) {
        return W(r1, DurationUnit.DAYS);
    }

    public static final long r(long r1) {
        return W(r1, DurationUnit.HOURS);
    }

    public static final long s(long r1) {
        if (C(r1) == false) goto L8;
        if (B(r1) == false) goto L8;
        return z(r1);
    L8:
        return W(r1, DurationUnit.MILLISECONDS);
    }

    public static final long t(long r1) {
        return W(r1, DurationUnit.MINUTES);
    }

    public static final long u(long r1) {
        return W(r1, DurationUnit.SECONDS);
    }

    public static final int v(long r2) {
        if (E(r2) == false) goto L6;
        return 0;
    L6:
        return (int) (t(r2) % ((long) 60));
    }

    public static final int w(long r2) {
        if (E(r2) == false) goto L5;
        return 0;
    L5:
        boolean r0 = C(r2);
        long r3 = z(r2);
        if (r0 == false) goto L8;
        long r4 = c.f(r3 % ((long) 1000));
    L10:
        return (int) r4;
    L8:
        r4 = r3 % ((long) 1000000000);
        goto L10
    }

    public static final int x(long r2) {
        if (E(r2) == false) goto L6;
        return 0;
    L6:
        return (int) (u(r2) % ((long) 60));
    }

    private static final DurationUnit y(long r0) {
        if (D(r0) == false) goto L6;
        return DurationUnit.NANOSECONDS;
    L6:
        return DurationUnit.MILLISECONDS;
    }

    private static final long z(long r1) {
        return r1 >> 1;
    }

    public final /* synthetic */ long Z() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(a r3) {
        return f(r3.Z());
    }

    public boolean equals(Object r3) {
        return i(this.a, r3);
    }

    public int f(long r3) {
        return g(this.a, r3);
    }

    public int hashCode() {
        return A(this.a);
    }

    @NotNull
    public String toString() {
        return X(this.a);
    }
}
