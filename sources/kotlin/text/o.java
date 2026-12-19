package kotlin.text;

import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class o extends n {
    public o() {
    }

    @NotNull
    public static final Void m(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "input");
        throw new NumberFormatException("Invalid number format: '" + r3 + '\'');
    }

    @SinceKotlin
    @Nullable
    public static Integer n(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return o(r1, 10);
    }

    @SinceKotlin
    @Nullable
    public static final Integer o(@NotNull String r10, int r11) {
        Intrinsics.checkNotNullParameter(r10, "<this>");
        CharsKt.checkRadix(r11);
        int r0 = r10.length();
        if (r0 != 0) goto L5;
        return null;
    L5:
        int r2 = 0;
        char r3 = r10.charAt(0);
        int r5 = -2147483647;
        int r6 = 1;
        if (Intrinsics.h(r3, 48) >= 0) goto L16;
        if (r0 != 1) goto L10;
        return null;
    L10:
        if (r3 != '-') goto L13;
        r5 = Integer.MIN_VALUE;
        boolean r4 = true;
    L17:
        int r7 = -59652323;
    L18:
        if (r6 >= r0) goto L31;
        int r8 = CharsKt__CharJVMKt.a(r10.charAt(r6), r11);
        if (r8 < 0) goto L21;
        if (r2 >= r7) goto L27;
        if (r7 != (-59652323)) goto L26;
        r7 = r5 / r11;
        if (r2 >= r7) goto L27;
    L26:
        return null;
    L27:
        int r9 = r2 * r11;
        if (r9 < (r5 + r8)) goto L29;
        r2 = r9 - r8;
        r6 = r6 + 1;
        goto L18
    L29:
        return null;
    L21:
        return null;
    L31:
        if (r4 == false) goto L34;
        return Integer.valueOf(r2);
    L34:
        return Integer.valueOf(-r2);
    L13:
        if (r3 != '+') goto L15;
        r4 = false;
        goto L17
    L15:
        return null;
    L16:
        r4 = false;
        r6 = 0;
        goto L17
    }

    @SinceKotlin
    @Nullable
    public static Long p(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return q(r1, 10);
    }

    @SinceKotlin
    @Nullable
    public static final Long q(@NotNull String r18, int r19) {
        Intrinsics.checkNotNullParameter(r18, "<this>");
        CharsKt.checkRadix(r19);
        int r2 = r18.length();
        if (r2 != 0) goto L5;
        return null;
    L5:
        int r4 = 0;
        char r5 = r18.charAt(0);
        long r7 = -9223372036854775807L;
        boolean r9 = true;
        if (Intrinsics.h(r5, 48) >= 0) goto L16;
        if (r2 != 1) goto L10;
        return null;
    L10:
        if (r5 != '-') goto L13;
        r7 = Long.MIN_VALUE;
        r4 = 1;
    L17:
        long r6 = -256204778801521550L;
        long r10 = 0;
        long r12 = -256204778801521550L;
    L18:
        if (r4 >= r2) goto L33;
        int r14 = CharsKt__CharJVMKt.a(r18.charAt(r4), r19);
        if (r14 < 0) goto L21;
        if (r10 < r12) goto L25;
    L29:
        long r11 = r10 * ((long) r19);
        long r8 = r14;
        if (r11 < (r7 + r8)) goto L31;
        r10 = r11 - r8;
        r4 = r4 + 1;
        r6 = -256204778801521550L;
        goto L18
    L31:
        return null;
    L25:
        if (r12 != r6) goto L28;
        r12 = r7 / ((long) r19);
        if (r10 >= r12) goto L29;
    L28:
        return null;
    L21:
        return null;
    L33:
        if (r9 == false) goto L36;
        return Long.valueOf(r10);
    L36:
        return Long.valueOf(-r10);
    L13:
        if (r5 != '+') goto L15;
        r4 = 1;
        goto L16
    L15:
        return null;
    L16:
        r9 = false;
        goto L17
    }
}
