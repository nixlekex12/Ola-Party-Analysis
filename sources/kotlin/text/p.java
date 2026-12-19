package kotlin.text;

import java.nio.ByteBuffer;
import java.nio.charset.CodingErrorAction;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.collections.g0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class p extends o {
    public p() {
    }

    public static /* synthetic */ boolean A(String r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return h.z(r0, r1, r2);
    }

    @NotNull
    public static Comparator<String> B(@NotNull d0 r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Comparator<String> r2 = String.CASE_INSENSITIVE_ORDER;
        Intrinsics.checkNotNullExpressionValue(r2, "CASE_INSENSITIVE_ORDER");
        return r2;
    }

    public static boolean C(@NotNull CharSequence r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (r4.length() == 0) goto L16;
        Iterable r0 = StringsKt__StringsKt.a0(r4);
        if ((r0 instanceof Collection) == true) goto L7;
    L9:
        Iterator r1 = r0.iterator();
    L11:
        if (r1.hasNext() == false) goto L8;
        if (CharsKt__CharJVMKt.b(r4.charAt(((g0) r1).nextInt())) == true) goto L11;
        boolean r5 = false;
    L15:
        if (r5 == true) goto L16;
        return false;
    L8:
        r5 = true;
        goto L15
    L7:
        if (((Collection) r0).isEmpty() == false) goto L9;
    L16:
        return true;
    }

    public static boolean D(@NotNull String r6, int r7, @NotNull String r8, int r9, int r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r8, "other");
        if (r11 == true) goto L6;
        return r6.regionMatches(r7, r8, r9, r10);
    L6:
        return r6.regionMatches(r11, r7, r8, r9, r10);
    }

    public static /* synthetic */ boolean E(String r6, int r7, String r8, int r9, int r10, boolean r11, int r12, Object r13) {
        if ((r12 & 16) == 0) goto L5;
        boolean r5 = false;
    L7:
        return h.D(r6, r7, r8, r9, r10, r5);
    L5:
        r5 = r11;
        goto L7
    }

    @NotNull
    public static String F(@NotNull CharSequence r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        int r0 = 0;
        if (r5 < 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L25;
        if (r5 == 0) goto L28;
        if (r5 == 1) goto L23;
        int r3 = r4.length();
        if (r3 == 0) goto L29;
        if (r3 == 1) goto L18;
        StringBuilder r1 = new StringBuilder(r4.length() * r5);
        g0 r6 = new IntRange(1, r5).g();
    L15:
        if (r6.hasNext() == false) goto L17;
        r6.nextInt();
        r1.append(r4);
        goto L15
    L17:
        String r7 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "{\n                    va…tring()\n                }");
        return r7;
    L18:
        char r8 = r4.charAt(0);
        char[] r9 = new char[r5];
    L19:
        if (r0 >= r5) goto L31;
        r9[r0] = r8;
        r0 = r0 + 1;
        goto L19
    L31:
        return new String(r9);
    L29:
        return "";
    L23:
        return r4.toString();
    L28:
        return "";
    L25:
        throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + r5 + '.').toString());
    L5:
        r2 = false;
        goto L6
    }

    @NotNull
    public static final String G(@NotNull String r4, char r5, char r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (r7 == true) goto L7;
        String r8 = r4.replace(r5, r6);
        String r9 = "this as java.lang.String…replace(oldChar, newChar)";
    L5:
        Intrinsics.checkNotNullExpressionValue(r8, r9);
        return r8;
    L7:
        StringBuilder r1 = new StringBuilder(r4.length());
        int r0 = 0;
    L9:
        if (r0 >= r4.length()) goto L14;
        char r2 = r4.charAt(r0);
        if (a.f(r2, r5, r7) == false) goto L13;
        r2 = r6;
    L13:
        r1.append(r2);
        r0 = r0 + 1;
        goto L9
    L14:
        r8 = r1.toString();
        r9 = "StringBuilder(capacity).…builderAction).toString()";
        goto L5
    }

    @NotNull
    public static String H(@NotNull String r6, @NotNull String r7, @NotNull String r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "oldValue");
        Intrinsics.checkNotNullParameter(r8, "newValue");
        int r0 = 0;
        int r1 = h.d0(r6, r7, 0, r9);
        if (r1 >= 0) goto L5;
        return r6;
    L5:
        int r2 = r7.length();
        int r3 = kotlin.ranges.l.c(r2, 1);
        int r4 = (r6.length() - r2) + r8.length();
        if (r4 < 0) goto L15;
        StringBuilder r5 = new StringBuilder(r4);
    L8:
        r5.append(r6, r0, r1);
        r5.append(r8);
        r0 = r1 + r2;
        if (r1 >= r6.length()) goto L12;
        r1 = h.d0(r6, r7, r1 + r3, r9);
        if (r1 > 0) goto L8;
    L12:
        r5.append(r6, r0, r6.length());
        String r10 = r5.toString();
        Intrinsics.checkNotNullExpressionValue(r10, "stringBuilder.append(this, i, length).toString()");
        return r10;
    L15:
        throw new OutOfMemoryError();
    }

    public static /* synthetic */ String I(String r0, char r1, char r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = false;
    L6:
        return G(r0, r1, r2, r3);
    }

    public static /* synthetic */ String J(String r0, String r1, String r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = false;
    L6:
        return h.H(r0, r1, r2, r3);
    }

    @NotNull
    public static final String K(@NotNull String r7, @NotNull String r8, @NotNull String r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "oldValue");
        Intrinsics.checkNotNullParameter(r9, "newValue");
        int r11 = h.h0(r7, r8, 0, r10, 2, null);
        if (r11 >= 0) goto L6;
        return r7;
    L6:
        return StringsKt__StringsKt.D0(r7, r11, r8.length() + r11, r9).toString();
    }

    public static /* synthetic */ String L(String r0, String r1, String r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = false;
    L6:
        return K(r0, r1, r2, r3);
    }

    public static boolean M(@NotNull String r6, @NotNull String r7, int r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "prefix");
        if (r9 == true) goto L7;
        return r6.startsWith(r7, r8);
    L7:
        return h.D(r6, r8, r7, 0, r7.length(), r9);
    }

    public static boolean N(@NotNull String r6, @NotNull String r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "prefix");
        if (r8 == true) goto L7;
        return r6.startsWith(r7);
    L7:
        return h.D(r6, 0, r7, 0, r7.length(), r8);
    }

    public static /* synthetic */ boolean O(String r0, String r1, int r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = false;
    L6:
        return h.M(r0, r1, r2, r3);
    }

    public static /* synthetic */ boolean P(String r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return h.N(r0, r1, r2);
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public static String r(@NotNull char[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new String(r1);
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public static String s(@NotNull char[] r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        kotlin.collections.b.Companion.a(r3, r4, r2.length);
        return new String(r2, r3, r4 - r3);
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public static String t(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new String(r2, b.b);
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public static final String u(@NotNull byte[] r2, int r3, int r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        kotlin.collections.b.Companion.a(r3, r4, r2.length);
        if (r5 == false) goto L5;
        String r6 = b.b.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(r2, r3, r4 - r3)).toString();
        Intrinsics.checkNotNullExpressionValue(r6, "decoder.decode(ByteBuffe…- startIndex)).toString()");
        return r6;
    L5:
        return new String(r2, r3, r4 - r3, b.b);
    }

    public static /* synthetic */ String v(byte[] r1, int r2, int r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = r1.length;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r4 = false;
    L12:
        return u(r1, r2, r3, r4);
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public static byte[] w(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        byte[] r2 = r1.getBytes(b.b);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).getBytes(charset)");
        return r2;
    }

    public static boolean x(@NotNull String r7, @NotNull String r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "suffix");
        if (r9 == true) goto L7;
        return r7.endsWith(r8);
    L7:
        return h.D(r7, r7.length() - r8.length(), r8, 0, r8.length(), true);
    }

    public static /* synthetic */ boolean y(String r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return h.x(r0, r1, r2);
    }

    public static boolean z(@Nullable String r0, @Nullable String r1, boolean r2) {
        if (r0 != null) goto L7;
        if (r1 != null) goto L5;
        return true;
    L5:
        return false;
    L7:
        if (r2 == true) goto L10;
        return r0.equals(r1);
    L10:
        return r0.equalsIgnoreCase(r1);
    }
}
