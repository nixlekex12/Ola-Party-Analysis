package com.google.android.gms.common.internal;

import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import javax.annotation.Nullable;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class Asserts {
    private Asserts() {
        throw new AssertionError("Uninstantiable");
    }

    @KeepForSdk
    public static void checkMainThread(@NonNull String r4) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) goto L5;
        return;
    L5:
        Log.e("Asserts", "checkMainThread: current thread " + String.valueOf(Thread.currentThread()) + " IS NOT the main thread " + String.valueOf(Looper.getMainLooper().getThread()) + "!");
        throw new IllegalStateException(r4);
    }

    @KeepForSdk
    public static void checkNotMainThread(@NonNull String r4) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) goto L5;
        return;
    L5:
        Log.e("Asserts", "checkNotMainThread: current thread " + String.valueOf(Thread.currentThread()) + " IS the main thread " + String.valueOf(Looper.getMainLooper().getThread()) + "!");
        throw new IllegalStateException(r4);
    }

    @EnsuresNonNull
    @KeepForSdk
    public static void checkNotNull(@Nullable Object r1) {
        if (r1 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("null reference");
    }

    @EnsuresNonNull
    @KeepForSdk
    public static void checkNotNull(@Nullable Object r0, @NonNull Object r1) {
        if (r0 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r1));
    }

    @KeepForSdk
    public static void checkNull(@Nullable Object r1) {
        if (r1 != null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("non-null reference");
    }

    @KeepForSdk
    public static void checkNull(@Nullable Object r0, @NonNull Object r1) {
        if (r0 != null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r1));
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
}
