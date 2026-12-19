package com.google.android.gms.common.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.FormatMethod;
import com.google.errorprone.annotations.FormatString;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class Preconditions {
    private Preconditions() {
        throw new AssertionError("Uninstantiable");
    }

    @KeepForSdk
    public static void checkArgument(boolean r0) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    @KeepForSdk
    public static void checkArgument(boolean r0, @NonNull Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r1));
    }

    @KeepForSdk
    public static void checkArgument(boolean r0, @NonNull String r1, @NonNull Object... r2) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.format(r1, r2));
    }

    @KeepForSdk
    public static double checkArgumentInRange(double r5, double r7, double r9, @NonNull String r11) {
        if (r5 < r7) goto L10;
        if (r5 > r9) goto L8;
        return r5;
    L8:
        throw new IllegalArgumentException(zza("%s is out of range of [%f, %f] (too high)", new Object[]{r11, Double.valueOf(r7), Double.valueOf(r9)}));
    L10:
        throw new IllegalArgumentException(zza("%s is out of range of [%f, %f] (too low)", new Object[]{r11, Double.valueOf(r7), Double.valueOf(r9)}));
    }

    @KeepForSdk
    public static float checkArgumentInRange(float r5, float r6, float r7, @NonNull String r8) {
        if (r5 < r6) goto L10;
        if (r5 > r7) goto L8;
        return r5;
    L8:
        throw new IllegalArgumentException(zza("%s is out of range of [%f, %f] (too high)", new Object[]{r8, Float.valueOf(r6), Float.valueOf(r7)}));
    L10:
        throw new IllegalArgumentException(zza("%s is out of range of [%f, %f] (too low)", new Object[]{r8, Float.valueOf(r6), Float.valueOf(r7)}));
    }

    @CanIgnoreReturnValue
    @KeepForSdk
    public static int checkArgumentInRange(int r4, int r5, int r6, @NonNull String r7) {
        if (r4 < r5) goto L9;
        if (r4 > r6) goto L7;
        return r4;
    L7:
        throw new IllegalArgumentException(zza("%s is out of range of [%d, %d] (too high)", new Object[]{r7, Integer.valueOf(r5), Integer.valueOf(r6)}));
    L9:
        throw new IllegalArgumentException(zza("%s is out of range of [%d, %d] (too low)", new Object[]{r7, Integer.valueOf(r5), Integer.valueOf(r6)}));
    }

    @KeepForSdk
    public static long checkArgumentInRange(long r5, long r7, long r9, @NonNull String r11) {
        if (r5 < r7) goto L10;
        if (r5 > r9) goto L8;
        return r5;
    L8:
        throw new IllegalArgumentException(zza("%s is out of range of [%d, %d] (too high)", new Object[]{r11, Long.valueOf(r7), Long.valueOf(r9)}));
    L10:
        throw new IllegalArgumentException(zza("%s is out of range of [%d, %d] (too low)", new Object[]{r11, Long.valueOf(r7), Long.valueOf(r9)}));
    }

    @KeepForSdk
    public static void checkHandlerThread(@NonNull Handler r4) {
        Looper r0 = Looper.myLooper();
        if (r0 == r4.getLooper()) goto L9;
        if (r0 == null) goto L6;
        String r1 = r0.getThread().getName();
    L8:
        throw new IllegalStateException("Must be called on " + r4.getLooper().getThread().getName() + " thread, but got " + r1 + ".");
    L6:
        r1 = "null current looper";
        goto L8
    }

    @KeepForSdk
    public static void checkHandlerThread(@NonNull Handler r1, @NonNull String r2) {
        if (Looper.myLooper() != r1.getLooper()) goto L6;
        return;
    L6:
        throw new IllegalStateException(r2);
    }

    @KeepForSdk
    public static void checkMainThread() {
        checkMainThread("Must be called on the main application thread");
    }

    @KeepForSdk
    public static void checkMainThread(@NonNull String r1) {
        if (com.google.android.gms.common.util.zzb.zza() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException(r1);
    }

    @NonNull
    @EnsuresNonNull
    @CanIgnoreReturnValue
    @KeepForSdk
    public static String checkNotEmpty(@Nullable String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        return r1;
    L6:
        throw new IllegalArgumentException("Given String is empty or null");
    }

    @NonNull
    @EnsuresNonNull
    @CanIgnoreReturnValue
    @KeepForSdk
    public static String checkNotEmpty(@Nullable String r1, @NonNull Object r2) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        return r1;
    L6:
        throw new IllegalArgumentException(String.valueOf(r2));
    }

    @KeepForSdk
    public static void checkNotGoogleApiHandlerThread() {
        checkNotGoogleApiHandlerThread("Must not be called on GoogleApiHandler thread.");
    }

    @KeepForSdk
    public static void checkNotGoogleApiHandlerThread(@NonNull String r2) {
        Looper r0 = Looper.myLooper();
        if (r0 == null) goto L12;
        String r1 = r0.getThread().getName();
        if (r1 == "GoogleApiHandler") goto L11;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.equals("GoogleApiHandler") == true) goto L11;
        return;
    L11:
        throw new IllegalStateException(r2);
    }

    @KeepForSdk
    public static void checkNotMainThread() {
        checkNotMainThread("Must not be called on the main application thread");
    }

    @KeepForSdk
    public static void checkNotMainThread(@NonNull String r1) {
        if (com.google.android.gms.common.util.zzb.zza() == true) goto L6;
        return;
    L6:
        throw new IllegalStateException(r1);
    }

    @NonNull
    @EnsuresNonNull
    @CanIgnoreReturnValue
    @KeepForSdk
    public static <T> T checkNotNull(@Nullable T r1) {
        if (r1 == null) goto L5;
        return r1;
    L5:
        throw new NullPointerException("null reference");
    }

    @NonNull
    @EnsuresNonNull
    @CanIgnoreReturnValue
    @KeepForSdk
    public static <T> T checkNotNull(@NonNull T r0, @NonNull Object r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(String.valueOf(r1));
    }

    @CanIgnoreReturnValue
    @KeepForSdk
    public static int checkNotZero(int r1) {
        if (r1 == 0) goto L5;
        return r1;
    L5:
        throw new IllegalArgumentException("Given Integer is zero");
    }

    @CanIgnoreReturnValue
    @KeepForSdk
    public static int checkNotZero(int r0, @NonNull Object r1) {
        if (r0 == 0) goto L5;
        return r0;
    L5:
        throw new IllegalArgumentException(String.valueOf(r1));
    }

    @CanIgnoreReturnValue
    @KeepForSdk
    public static long checkNotZero(long r3) {
        if (r3 == 0) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException("Given Long is zero");
    }

    @CanIgnoreReturnValue
    @KeepForSdk
    public static long checkNotZero(long r3, @NonNull Object r5) {
        if (r3 == 0) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException(String.valueOf(r5));
    }

    @KeepForSdk
    public static void checkState(boolean r0) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException();
    }

    @KeepForSdk
    public static void checkState(boolean r0, @NonNull Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r1));
    }

    @KeepForSdk
    @FormatMethod
    public static void checkState(boolean r0, @NonNull @FormatString String r1, @NonNull Object... r2) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.format(r1, r2));
    }

    static String zza(String r7, Object... r8) {
        StringBuilder r1 = new StringBuilder(r7.length() + 48);
        int r0 = 0;
        int r2 = 0;
    L4:
        if (r0 >= 3) goto L9;
        int r4 = r7.indexOf("%s", r2);
        if (r4 == (-1)) goto L9;
        r1.append(r7.substring(r2, r4));
        int r3 = r0 + 1;
        r1.append(r8[r0]);
        r2 = r4 + 2;
        r0 = r3;
    L9:
        r1.append(r7.substring(r2));
        if (r0 >= 3) goto L16;
        r1.append(" [");
        int r9 = r0 + 1;
        r1.append(r8[r0]);
    L12:
        if (r9 >= 3) goto L14;
        r1.append(", ");
        int r5 = r9 + 1;
        r1.append(r8[r9]);
        r9 = r5;
        goto L12
    L14:
        r1.append("]");
    L16:
        return r1.toString();
    }
}
