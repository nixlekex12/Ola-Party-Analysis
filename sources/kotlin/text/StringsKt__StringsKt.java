package kotlin.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.g0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class StringsKt__StringsKt extends p {

    public static final class a extends kotlin.collections.q {
        private int a;
        final /* synthetic */ CharSequence b;

        a(CharSequence r1) {
            this.b = r1;
        }

        @Override // kotlin.collections.q
        public char a() {
            CharSequence r0 = this.b;
            int r1 = this.a;
            this.a = r1 + 1;
            return r0.charAt(r1);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a >= this.b.length()) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public StringsKt__StringsKt() {
    }

    @NotNull
    public static String A0(@NotNull String r3, @NotNull CharSequence r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "suffix");
        if (Y(r3, r4, false, 2, null) == false) goto L6;
        String r5 = r3.substring(0, r3.length() - r4.length());
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String…ing(startIndex, endIndex)");
        return r5;
    L6:
        return r3;
    }

    @NotNull
    public static String B0(@NotNull String r1, @NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "delimiter");
        return C0(r1, r2, r2);
    }

    @NotNull
    public static final String C0(@NotNull String r4, @NotNull CharSequence r5, @NotNull CharSequence r6) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "prefix");
        Intrinsics.checkNotNullParameter(r6, "suffix");
        if (r4.length() >= (r5.length() + r6.length())) goto L5;
        return r4;
    L5:
        if (h.P0(r4, r5, false, 2, null) == true) goto L7;
        return r4;
    L7:
        if (Y(r4, r6, false, 2, null) == false) goto L12;
        String r7 = r4.substring(r5.length(), r4.length() - r6.length());
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String…ing(startIndex, endIndex)");
        return r7;
    L12:
        return r4;
    }

    @NotNull
    public static final CharSequence D0(@NotNull CharSequence r2, int r3, int r4, @NotNull CharSequence r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r5, "replacement");
        if (r4 < r3) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append(r2, 0, r3);
        Intrinsics.checkNotNullExpressionValue(r0, "this.append(value, startIndex, endIndex)");
        r0.append(r5);
        r0.append(r2, r4, r2.length());
        Intrinsics.checkNotNullExpressionValue(r0, "this.append(value, startIndex, endIndex)");
        return r0;
    L7:
        throw new IndexOutOfBoundsException("End index (" + r4 + ") is less than start index (" + r3 + ").");
    }

    public static final void E0(int r2) {
        if (r2 < 0) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == false) goto L8;
        return;
    L8:
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + r2).toString());
    L4:
        r0 = false;
        goto L5
    }

    @NotNull
    public static final List<String> F0(@NotNull CharSequence r7, @NotNull char[] r8, boolean r9, int r10) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "delimiters");
        if (r8.length == 1) goto L5;
        Iterable r11 = kotlin.sequences.k.l(v0(r7, r8, 0, r9, r10, 2, null));
        ArrayList r12 = new ArrayList(kotlin.collections.r.w(r11, 10));
        Iterator r13 = r11.iterator();
    L8:
        if (r13.hasNext() == false) goto L10;
        r12.add(Q0(r7, (IntRange) r13.next()));
        goto L8
    L10:
        return r12;
    L5:
        return H0(r7, String.valueOf(r8[0]), r9, r10);
    }

    @NotNull
    public static final List<String> G0(@NotNull CharSequence r7, @NotNull String[] r8, boolean r9, int r10) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "delimiters");
        boolean r1 = true;
        if (r8.length != 1) goto L11;
        String r2 = r8[0];
        if (r2.length() == 0) goto L8;
        r1 = false;
    L8:
        if (r1 == true) goto L11;
        return H0(r7, r2, r9, r10);
    L11:
        Iterable r11 = kotlin.sequences.k.l(w0(r7, r8, 0, r9, r10, 2, null));
        ArrayList r12 = new ArrayList(kotlin.collections.r.w(r11, 10));
        Iterator r13 = r11.iterator();
    L13:
        if (r13.hasNext() == false) goto L15;
        r12.add(Q0(r7, (IntRange) r13.next()));
        goto L13
    L15:
        return r12;
    }

    private static final List<String> H0(CharSequence r7, String r8, boolean r9, int r10) {
        E0(r10);
        int r0 = 0;
        int r1 = h.d0(r7, r8, 0, r9);
        if (r1 == (-1)) goto L23;
        if (r10 == 1) goto L23;
        if (r10 <= 0) goto L9;
        boolean r4 = true;
    L10:
        int r6 = 10;
        if (r4 == false) goto L13;
        r6 = kotlin.ranges.l.f(r10, 10);
    L13:
        ArrayList r5 = new ArrayList(r6);
    L14:
        r5.add(r7.subSequence(r0, r1).toString());
        r0 = r8.length() + r1;
        if (r4 == true) goto L17;
    L18:
        r1 = h.d0(r7, r8, r0, r9);
        if (r1 != (-1)) goto L14;
    L20:
        r5.add(r7.subSequence(r0, r7.length()).toString());
        return r5;
    L17:
        if (r5.size() == (r10 - 1)) goto L20;
    L9:
        r4 = false;
    L23:
        return kotlin.collections.r.e(r7.toString());
    }

    public static /* synthetic */ List I0(CharSequence r1, char[] r2, boolean r3, int r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = false;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r4 = 0;
    L9:
        return F0(r1, r2, r3, r4);
    }

    public static /* synthetic */ List J0(CharSequence r1, String[] r2, boolean r3, int r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = false;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r4 = 0;
    L9:
        return G0(r1, r2, r3, r4);
    }

    @NotNull
    public static final Sequence<String> K0(@NotNull final CharSequence r8, @NotNull String[] r9, boolean r10, int r11) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "delimiters");
        return kotlin.sequences.k.x(w0(r8, r9, 0, r10, r11, 2, null), new StringsKt__StringsKt$splitToSequence$1(r8));
    }

    public static /* synthetic */ Sequence L0(CharSequence r1, String[] r2, boolean r3, int r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = false;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r4 = 0;
    L9:
        return K0(r1, r2, r3, r4);
    }

    public static final boolean M0(@NotNull CharSequence r2, char r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r2.length() > 0) goto L5;
        return false;
    L5:
        if (kotlin.text.a.f(r2.charAt(0), r3, r4) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public static final boolean N0(@NotNull CharSequence r6, @NotNull CharSequence r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "prefix");
        if (r8 == true) goto L11;
        if ((r6 instanceof String) == false) goto L11;
        if ((r7 instanceof String) == false) goto L11;
        return h.P((String) r6, (String) r7, false, 2, null);
    L11:
        return x0(r6, 0, r7, 0, r7.length(), r8);
    }

    public static /* synthetic */ boolean O0(CharSequence r0, char r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return M0(r0, r1, r2);
    }

    public static /* synthetic */ boolean P0(CharSequence r0, CharSequence r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return N0(r0, r1, r2);
    }

    public static final /* synthetic */ Pair Q(CharSequence r0, Collection r1, int r2, boolean r3, boolean r4) {
        return Z(r0, r1, r2, r3, r4);
    }

    @NotNull
    public static final String Q0(@NotNull CharSequence r1, @NotNull IntRange r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "range");
        return r1.subSequence(r2.k().intValue(), r2.j().intValue() + 1).toString();
    }

    public static final boolean R(@NotNull CharSequence r7, char r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        if (h.g0(r7, r8, 0, r9, 2, null) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public static final String R0(@NotNull String r7, char r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r9, "missingDelimiterValue");
        int r10 = h.g0(r7, r8, 0, false, 6, null);
        if (r10 == (-1)) goto L7;
        String r11 = r7.substring(r10 + 1, r7.length());
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String…ing(startIndex, endIndex)");
        return r11;
    L7:
        return r9;
    }

    public static boolean S(@NotNull CharSequence r11, @NotNull CharSequence r12, boolean r13) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r12, "other");
        if ((r12 instanceof String) == false) goto L8;
        if (h.h0(r11, (String) r12, 0, r13, 2, null) >= 0) goto L12;
    L10:
        return false;
    L12:
        return true;
    L8:
        if (f0(r11, r12, 0, r11.length(), r13, false, 16, null) < 0) goto L10;
        return true;
    }

    @NotNull
    public static String S0(@NotNull String r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "delimiter");
        Intrinsics.checkNotNullParameter(r9, "missingDelimiterValue");
        int r0 = h.h0(r7, r8, 0, false, 6, null);
        if (r0 == (-1)) goto L7;
        String r10 = r7.substring(r0 + r8.length(), r7.length());
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String…ing(startIndex, endIndex)");
        return r10;
    L7:
        return r9;
    }

    public static /* synthetic */ boolean T(CharSequence r0, char r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return R(r0, r1, r2);
    }

    public static /* synthetic */ String T0(String r0, char r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = r0;
    L6:
        return R0(r0, r1, r2);
    }

    public static /* synthetic */ boolean U(CharSequence r0, CharSequence r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return h.S(r0, r1, r2);
    }

    public static /* synthetic */ String U0(String r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = r0;
    L6:
        return h.S0(r0, r1, r2);
    }

    public static final boolean V(@NotNull CharSequence r1, char r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.length() > 0) goto L5;
    L7:
        return false;
    L5:
        if (kotlin.text.a.f(r1.charAt(h.b0(r1)), r2, r3) == false) goto L7;
        return true;
    }

    @NotNull
    public static String V0(@NotNull String r7, char r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r9, "missingDelimiterValue");
        int r10 = h.m0(r7, r8, 0, false, 6, null);
        if (r10 == (-1)) goto L7;
        String r11 = r7.substring(r10 + 1, r7.length());
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String…ing(startIndex, endIndex)");
        return r11;
    L7:
        return r9;
    }

    public static final boolean W(@NotNull CharSequence r8, @NotNull CharSequence r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "suffix");
        if (r10 == true) goto L11;
        if ((r8 instanceof String) == false) goto L11;
        if ((r9 instanceof String) == false) goto L11;
        return h.y((String) r8, (String) r9, false, 2, null);
    L11:
        return x0(r8, r8.length() - r9.length(), r9, 0, r9.length(), r10);
    }

    public static /* synthetic */ String W0(String r0, char r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = r0;
    L6:
        return h.V0(r0, r1, r2);
    }

    public static /* synthetic */ boolean X(CharSequence r0, char r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return V(r0, r1, r2);
    }

    @NotNull
    public static final String X0(@NotNull String r7, char r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r9, "missingDelimiterValue");
        int r10 = h.g0(r7, r8, 0, false, 6, null);
        if (r10 == (-1)) goto L7;
        String r11 = r7.substring(0, r10);
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String…ing(startIndex, endIndex)");
        return r11;
    L7:
        return r9;
    }

    public static /* synthetic */ boolean Y(CharSequence r0, CharSequence r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return W(r0, r1, r2);
    }

    @NotNull
    public static String Y0(@NotNull String r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "delimiter");
        Intrinsics.checkNotNullParameter(r9, "missingDelimiterValue");
        int r10 = h.h0(r7, r8, 0, false, 6, null);
        if (r10 == (-1)) goto L7;
        String r11 = r7.substring(0, r10);
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String…ing(startIndex, endIndex)");
        return r11;
    L7:
        return r9;
    }

    private static final Pair<Integer, String> Z(CharSequence r10, Collection<String> r11, int r12, boolean r13, boolean r14) {
        if (r13 == true) goto L15;
        if (r11.size() != 1) goto L15;
        String r15 = (String) kotlin.collections.r.E0(r11);
        if (r14 == true) goto L9;
        int r16 = h.h0(r10, r15, r12, false, 4, null);
    L10:
        if (r16 >= 0) goto L13;
        return null;
    L13:
        return kotlin.o.a(Integer.valueOf(r16), r15);
    L9:
        r16 = h.n0(r10, r15, r12, false, 4, null);
    L15:
        if (r14 == true) goto L17;
        kotlin.ranges.g r17 = new IntRange(kotlin.ranges.l.c(r12, 0), r10.length());
    L19:
        if ((r10 instanceof String) == false) goto L38;
        int r18 = r17.d();
        int r1 = r17.e();
        int r19 = r17.f();
        if (r19 <= 0) goto L23;
        if (r18 > r1) goto L23;
    L25:
        Iterator<T> r8 = r11.iterator();
    L27:
        if (r8.hasNext() == false) goto L31;
        Object r9 = r8.next();
        String r2 = (String) r9;
        if (h.D(r2, 0, (String) r10, r18, r2.length(), r13) == false) goto L27;
    L32:
        String r20 = (String) r9;
        if (r20 != null) goto L35;
        if (r18 == r1) goto L55;
        r18 = r18 + r19;
    L55:
        return null;
    L35:
        return kotlin.o.a(Integer.valueOf(r18), r20);
    L31:
        r9 = null;
    L23:
        if (r19 >= 0) goto L55;
        if (r1 > r18) goto L55;
    L38:
        r18 = r17.d();
        int r3 = r17.e();
        int r110 = r17.f();
        if (r110 <= 0) goto L41;
        if (r18 > r3) goto L41;
    L43:
        Iterator<T> r21 = r11.iterator();
    L45:
        if (r21.hasNext() == false) goto L49;
        Object r22 = r21.next();
        String r4 = (String) r22;
        if (x0(r4, 0, r10, r18, r4.length(), r13) == false) goto L45;
    L50:
        r20 = (String) r22;
        if (r20 != null) goto L35;
        if (r18 == r3) goto L55;
        r18 = r18 + r110;
        goto L43
    L49:
        r22 = null;
    L41:
        if (r110 >= 0) goto L55;
        if (r3 > r18) goto L55;
    L17:
        r17 = kotlin.ranges.l.k(kotlin.ranges.l.f(r12, h.b0(r10)), 0);
        goto L19
    }

    public static /* synthetic */ String Z0(String r0, char r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = r0;
    L6:
        return X0(r0, r1, r2);
    }

    @NotNull
    public static final IntRange a0(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new IntRange(0, r2.length() - 1);
    }

    public static /* synthetic */ String a1(String r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = r0;
    L6:
        return h.Y0(r0, r1, r2);
    }

    public static int b0(@NotNull CharSequence r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r1.length() - 1;
    }

    @NotNull
    public static final String b1(@NotNull String r7, char r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r9, "missingDelimiterValue");
        int r10 = h.m0(r7, r8, 0, false, 6, null);
        if (r10 == (-1)) goto L7;
        String r11 = r7.substring(0, r10);
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String…ing(startIndex, endIndex)");
        return r11;
    L7:
        return r9;
    }

    public static final int c0(@NotNull CharSequence r2, char r3, int r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r5 == true) goto L9;
        if ((r2 instanceof String) == false) goto L9;
        return ((String) r2).indexOf(r3, r4);
    L9:
        return i0(r2, new char[]{r3}, r4, r5);
    }

    @NotNull
    public static final String c1(@NotNull String r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "delimiter");
        Intrinsics.checkNotNullParameter(r9, "missingDelimiterValue");
        int r10 = h.n0(r7, r8, 0, false, 6, null);
        if (r10 == (-1)) goto L7;
        String r11 = r7.substring(0, r10);
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String…ing(startIndex, endIndex)");
        return r11;
    L7:
        return r9;
    }

    public static int d0(@NotNull CharSequence r8, @NotNull String r9, int r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "string");
        if (r11 == true) goto L9;
        if ((r8 instanceof String) == false) goto L9;
        return ((String) r8).indexOf(r9, r10);
    L9:
        return f0(r8, r9, r10, r8.length(), r11, false, 16, null);
    }

    public static /* synthetic */ String d1(String r0, char r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = r0;
    L6:
        return b1(r0, r1, r2);
    }

    private static final int e0(CharSequence r6, CharSequence r7, int r8, int r9, boolean r10, boolean r11) {
        if (r11 == true) goto L5;
        kotlin.ranges.g r12 = new IntRange(kotlin.ranges.l.c(r8, 0), kotlin.ranges.l.f(r9, r6.length()));
    L7:
        if ((r6 instanceof String) == true) goto L9;
    L20:
        int r13 = r12.d();
        int r14 = r12.e();
        int r15 = r12.f();
        if (r15 <= 0) goto L23;
        if (r13 > r14) goto L23;
    L25:
        int r3 = r13;
        if (x0(r7, 0, r6, r3, r7.length(), r10) == true) goto L27;
        if (r13 == r14) goto L42;
        r13 = r13 + r15;
        goto L25
    L42:
        return -1;
    L27:
        return r13;
    L23:
        if (r15 >= 0) goto L39;
        if (r14 <= r13) goto L25;
        return -1;
    L39:
        return -1;
    L9:
        if ((r7 instanceof String) == false) goto L20;
        int r16 = r12.d();
        int r17 = r12.e();
        int r18 = r12.f();
        if (r18 <= 0) goto L13;
        if (r16 > r17) goto L13;
    L15:
        int r4 = r16;
        if (h.D((String) r7, 0, (String) r6, r4, r7.length(), r10) == true) goto L17;
        if (r16 == r17) goto L41;
        r16 = r16 + r18;
        goto L15
    L41:
        return -1;
    L17:
        return r16;
    L13:
        if (r18 >= 0) goto L30;
        if (r17 <= r16) goto L15;
        return -1;
    L30:
        return -1;
    L5:
        r12 = kotlin.ranges.l.k(kotlin.ranges.l.f(r8, h.b0(r6)), kotlin.ranges.l.c(r9, 0));
        goto L7
    }

    public static /* synthetic */ String e1(String r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = r0;
    L6:
        return c1(r0, r1, r2);
    }

    static /* synthetic */ int f0(CharSequence r6, CharSequence r7, int r8, int r9, boolean r10, boolean r11, int r12, Object r13) {
        if ((r12 & 16) == 0) goto L5;
        boolean r5 = false;
    L7:
        return e0(r6, r7, r8, r9, r10, r5);
    L5:
        r5 = r11;
        goto L7
    }

    @NotNull
    public static CharSequence f1(@NotNull CharSequence r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        int r0 = r5.length() - 1;
        int r2 = 0;
        boolean r3 = false;
    L3:
        if (r2 > r0) goto L16;
        if (r3 == true) goto L6;
        int r4 = r2;
    L7:
        boolean r6 = CharsKt__CharJVMKt.b(r5.charAt(r4));
        if (r3 == false) goto L9;
        if (r6 == false) goto L16;
        r0 = r0 - 1;
        goto L3
    L9:
        if (r6 == false) goto L10;
        r2 = r2 + 1;
        goto L3
    L10:
        r3 = true;
        goto L3
    L6:
        r4 = r0;
    L16:
        return r5.subSequence(r2, r0 + 1);
    }

    public static /* synthetic */ int g0(CharSequence r1, char r2, int r3, boolean r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r4 = false;
    L9:
        return c0(r1, r2, r3, r4);
    }

    @NotNull
    public static String g1(@NotNull String r5, @NotNull char... r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "chars");
        int r0 = r5.length() - 1;
        int r2 = 0;
        boolean r3 = false;
    L3:
        if (r2 > r0) goto L16;
        if (r3 == true) goto L6;
        int r4 = r2;
    L7:
        boolean r7 = kotlin.collections.j.y(r6, r5.charAt(r4));
        if (r3 == false) goto L9;
        if (r7 == false) goto L16;
        r0 = r0 - 1;
        goto L3
    L9:
        if (r7 == false) goto L10;
        r2 = r2 + 1;
        goto L3
    L10:
        r3 = true;
        goto L3
    L6:
        r4 = r0;
    L16:
        return r5.subSequence(r2, r0 + 1).toString();
    }

    public static /* synthetic */ int h0(CharSequence r1, String r2, int r3, boolean r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r4 = false;
    L9:
        return h.d0(r1, r2, r3, r4);
    }

    @NotNull
    public static String h1(@NotNull String r3, @NotNull char... r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "chars");
        int r0 = r3.length() - 1;
        if (r0 < 0) goto L10;
    L4:
        int r1 = r0 - 1;
        if (kotlin.collections.j.y(r4, r3.charAt(r0)) == false) goto L6;
        if (r1 < 0) goto L10;
        r0 = r1;
        goto L4
    L6:
        CharSequence r5 = r3.subSequence(0, r0 + 1);
    L12:
        return r5.toString();
    L10:
        r5 = "";
        goto L12
    }

    public static final int i0(@NotNull CharSequence r7, @NotNull char[] r8, int r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "chars");
        if (r10 == false) goto L5;
    L10:
        g0 r11 = new IntRange(kotlin.ranges.l.c(r9, 0), h.b0(r7)).g();
    L12:
        if (r11.hasNext() == false) goto L22;
        int r1 = r11.nextInt();
        char r3 = r7.charAt(r1);
        int r4 = r8.length;
        int r5 = 0;
    L14:
        if (r5 >= r4) goto L19;
        if (kotlin.text.a.f(r8[r5], r3, r10) == true) goto L17;
        r5 = r5 + 1;
        goto L14
    L17:
        boolean r6 = true;
    L20:
        if (r6 == false) goto L12;
        return r1;
    L19:
        r6 = false;
        goto L20
    L22:
        return -1;
    L5:
        if (r8.length != 1) goto L10;
        if ((r7 instanceof String) == false) goto L10;
        String r12 = (String) r7;
        return r12.indexOf(kotlin.collections.j.Y(r8), r9);
    }

    @NotNull
    public static CharSequence i1(@NotNull CharSequence r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int r0 = r3.length();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (CharsKt__CharJVMKt.b(r3.charAt(r1)) == false) goto L12;
        r1 = r1 + 1;
        goto L3
    L12:
        return r3.subSequence(r1, r3.length());
    L8:
        return "";
    }

    @NotNull
    public static final kotlin.collections.q j0(@NotNull CharSequence r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new a(r1);
    }

    @NotNull
    public static String j1(@NotNull String r3, @NotNull char... r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "chars");
        int r0 = r3.length();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (kotlin.collections.j.y(r4, r3.charAt(r1)) == false) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        CharSequence r5 = r3.subSequence(r1, r3.length());
    L10:
        return r5.toString();
    L8:
        r5 = "";
        goto L10
    }

    public static final int k0(@NotNull CharSequence r2, char r3, int r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r5 == true) goto L9;
        if ((r2 instanceof String) == false) goto L9;
        return ((String) r2).lastIndexOf(r3, r4);
    L9:
        return o0(r2, new char[]{r3}, r4, r5);
    }

    public static final int l0(@NotNull CharSequence r6, @NotNull String r7, int r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "string");
        if (r9 == true) goto L9;
        if ((r6 instanceof String) == false) goto L9;
        return ((String) r6).lastIndexOf(r7, r8);
    L9:
        return e0(r6, r7, r8, 0, r9, true);
    }

    public static /* synthetic */ int m0(CharSequence r0, char r1, int r2, boolean r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = h.b0(r0);
    L6:
        if ((r4 & 4) == 0) goto L9;
        r3 = false;
    L9:
        return k0(r0, r1, r2, r3);
    }

    public static /* synthetic */ int n0(CharSequence r0, String r1, int r2, boolean r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = h.b0(r0);
    L6:
        if ((r4 & 4) == 0) goto L9;
        r3 = false;
    L9:
        return l0(r0, r1, r2, r3);
    }

    public static final int o0(@NotNull CharSequence r6, @NotNull char[] r7, int r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "chars");
        if (r9 == false) goto L5;
    L10:
        int r10 = kotlin.ranges.l.f(r8, h.b0(r6));
    L12:
        if ((-1) >= r10) goto L22;
        char r1 = r6.charAt(r10);
        int r2 = r7.length;
        boolean r3 = false;
        int r4 = 0;
    L14:
        if (r4 >= r2) goto L19;
        if (kotlin.text.a.f(r7[r4], r1, r9) == true) goto L17;
        r4 = r4 + 1;
        goto L14
    L17:
        r3 = true;
    L19:
        if (r3 == true) goto L20;
        r10 = r10 - 1;
        goto L12
    L20:
        return r10;
    L22:
        return -1;
    L5:
        if (r7.length != 1) goto L10;
        if ((r6 instanceof String) == false) goto L10;
        return ((String) r6).lastIndexOf(kotlin.collections.j.Y(r7), r8);
    }

    @NotNull
    public static final Sequence<String> p0(@NotNull CharSequence r9) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        return L0(r9, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    @NotNull
    public static final List<String> q0(@NotNull CharSequence r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return kotlin.sequences.k.C(p0(r1));
    }

    @NotNull
    public static final CharSequence r0(@NotNull CharSequence r4, int r5, char r6) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (r5 < 0) goto L15;
        if (r5 <= r4.length()) goto L7;
        StringBuilder r0 = new StringBuilder(r5);
        g0 r7 = new IntRange(1, r5 - r4.length()).g();
    L10:
        if (r7.hasNext() == false) goto L12;
        r7.nextInt();
        r0.append(r6);
        goto L10
    L12:
        r0.append(r4);
        return r0;
    L7:
        return r4.subSequence(0, r4.length());
    L15:
        throw new IllegalArgumentException("Desired length " + r5 + " is less than zero.");
    }

    @NotNull
    public static String s0(@NotNull String r1, int r2, char r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r0(r1, r2, r3).toString();
    }

    private static final Sequence<IntRange> t0(CharSequence r2, final char[] r3, int r4, final boolean r5, int r6) {
        E0(r6);
        return new c(r2, r4, r6, new StringsKt__StringsKt$rangesDelimitedBy$1(r3, r5));
    }

    private static final Sequence<IntRange> u0(CharSequence r2, String[] r3, int r4, final boolean r5, int r6) {
        E0(r6);
        final List r7 = kotlin.collections.j.d(r3);
        return new c(r2, r4, r6, new StringsKt__StringsKt$rangesDelimitedBy$2(r7, r5));
    }

    static /* synthetic */ Sequence v0(CharSequence r1, char[] r2, int r3, boolean r4, int r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = false;
    L9:
        if ((r6 & 8) == 0) goto L12;
        r5 = 0;
    L12:
        return t0(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ Sequence w0(CharSequence r1, String[] r2, int r3, boolean r4, int r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = false;
    L9:
        if ((r6 & 8) == 0) goto L12;
        r5 = 0;
    L12:
        return u0(r1, r2, r3, r4, r5);
    }

    public static final boolean x0(@NotNull CharSequence r4, int r5, @NotNull CharSequence r6, int r7, int r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r6, "other");
        if (r7 < 0) goto L18;
        if (r5 < 0) goto L18;
        if (r5 > (r4.length() - r8)) goto L18;
        if (r7 > (r6.length() - r8)) goto L18;
        int r1 = 0;
    L11:
        if (r1 >= r8) goto L16;
        if (kotlin.text.a.f(r4.charAt(r5 + r1), r6.charAt(r7 + r1), r9) == false) goto L14;
        r1 = r1 + 1;
        goto L11
    L14:
        return false;
    L16:
        return true;
    L18:
        return false;
    }

    @NotNull
    public static String y0(@NotNull String r3, @NotNull CharSequence r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "prefix");
        if (h.P0(r3, r4, false, 2, null) == false) goto L6;
        String r5 = r3.substring(r4.length());
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).substring(startIndex)");
        return r5;
    L6:
        return r3;
    }

    @NotNull
    public static CharSequence z0(@NotNull CharSequence r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (r6 < r5) goto L11;
        if (r6 == r5) goto L7;
        StringBuilder r1 = new StringBuilder(r4.length() - (r6 - r5));
        r1.append(r4, 0, r5);
        Intrinsics.checkNotNullExpressionValue(r1, "this.append(value, startIndex, endIndex)");
        r1.append(r4, r6, r4.length());
        Intrinsics.checkNotNullExpressionValue(r1, "this.append(value, startIndex, endIndex)");
        return r1;
    L7:
        return r4.subSequence(0, r4.length());
    L11:
        throw new IndexOutOfBoundsException("End index (" + r6 + ") is less than start index (" + r5 + ").");
    }
}
