package androidx.core.util;

import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class h {
    public static void a(boolean r0) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void b(boolean r0, @NonNull Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r1));
    }

    public static int c(int r5, int r6, int r7, @NonNull String r8) {
        if (r5 < r6) goto L9;
        if (r5 > r7) goto L7;
        return r5;
    L7:
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", new Object[]{r8, Integer.valueOf(r6), Integer.valueOf(r7)}));
    L9:
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", new Object[]{r8, Integer.valueOf(r6), Integer.valueOf(r7)}));
    }

    @IntRange
    public static int d(int r0) {
        if (r0 < 0) goto L5;
        return r0;
    L5:
        throw new IllegalArgumentException();
    }

    @IntRange
    public static int e(int r0, @Nullable String r1) {
        if (r0 < 0) goto L5;
        return r0;
    L5:
        throw new IllegalArgumentException(r1);
    }

    public static int f(int r3, int r4) {
        if ((r3 & r4) != r3) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(r3) + ", but only 0x" + Integer.toHexString(r4) + " are allowed");
    }

    @NonNull
    public static <T> T g(@Nullable T r0) {
        r0.getClass();
        return r0;
    }

    @NonNull
    public static <T> T h(@Nullable T r0, @NonNull Object r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(String.valueOf(r1));
    }

    public static void i(boolean r0, @Nullable String r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(r1);
    }

    @NonNull
    public static <T extends CharSequence> T j(@Nullable T r1, @NonNull Object r2) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        return r1;
    L6:
        throw new IllegalArgumentException(String.valueOf(r2));
    }
}
