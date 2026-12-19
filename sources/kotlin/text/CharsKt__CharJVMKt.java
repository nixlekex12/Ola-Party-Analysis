package kotlin.text;

import java.util.Locale;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class CharsKt__CharJVMKt {
    public CharsKt__CharJVMKt() {
    }

    public static final int a(char r0, int r1) {
        return Character.digit(r0, r1);
    }

    public static final boolean b(char r1) {
        if (Character.isWhitespace(r1) == false) goto L5;
    L8:
        return true;
    L5:
        if (Character.isSpaceChar(r1) == true) goto L8;
        return false;
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public static String c(char r3, @NotNull Locale r4) {
        Intrinsics.checkNotNullParameter(r4, "locale");
        String r5 = d(r3, r4);
        if (r5.length() > 1) goto L5;
        String r0 = String.valueOf(r3);
        Intrinsics.f(r0, "null cannot be cast to non-null type java.lang.String");
        String r1 = r0.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        if (Intrinsics.c(r5, r1) == true) goto L13;
        return r5;
    L13:
        return String.valueOf(Character.toTitleCase(r3));
    L5:
        if (r3 == 329) goto L14;
        char r6 = r5.charAt(0);
        Intrinsics.f(r5, "null cannot be cast to non-null type java.lang.String");
        String r7 = r5.substring(1);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).substring(startIndex)");
        Intrinsics.f(r7, "null cannot be cast to non-null type java.lang.String");
        String r8 = r7.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return r6 + r8;
    L14:
        return r5;
    }

    @PublishedApi
    public static int checkRadix(int r5) {
        if (new IntRange(2, 36).i(r5) == false) goto L6;
        return r5;
    L6:
        throw new IllegalArgumentException("radix " + r5 + " was not in valid range " + new IntRange(2, 36));
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public static final String d(char r1, @NotNull Locale r2) {
        Intrinsics.checkNotNullParameter(r2, "locale");
        String r3 = String.valueOf(r1);
        Intrinsics.f(r3, "null cannot be cast to non-null type java.lang.String");
        String r4 = r3.toUpperCase(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toUpperCase(locale)");
        return r4;
    }
}
