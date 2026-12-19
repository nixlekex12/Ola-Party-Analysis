package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeq {
    @Pure
    public static int zza(int r0, int r1, int r2) {
        if (r0 < 0) goto L6;
        if (r0 >= r2) goto L6;
        return r0;
    L6:
        throw new IndexOutOfBoundsException();
    }

    @EnsuresNonNull
    @Pure
    public static Object zzb(@Nullable Object r0) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new IllegalStateException();
    }

    @EnsuresNonNull
    @Pure
    public static String zzc(@Nullable String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        return r1;
    L6:
        throw new IllegalArgumentException();
    }

    @Pure
    public static void zzd(boolean r0) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    @Pure
    public static void zze(boolean r0, Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException((String) r1);
    }

    @Pure
    public static void zzf(boolean r0) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException();
    }

    @Pure
    public static void zzg(boolean r0, Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException((String) r1);
    }
}
