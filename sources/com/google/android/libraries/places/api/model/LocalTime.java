package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.IntRange;
import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.internal.zziy;
import com.google.android.libraries.places.internal.zzkc;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class LocalTime implements Parcelable, Comparable<LocalTime> {
    public LocalTime() {
    }

    @RecentlyNonNull
    public static LocalTime newInstance(@IntRange int r3, @IntRange int r4) {
        zzk r0 = new zzk();     // Catch: IllegalStateException -> L4
        r0.zza(r3);     // Catch: IllegalStateException -> L4
        r0.zzb(r4);     // Catch: IllegalStateException -> L4
        LocalTime r5 = r0.zzc();     // Catch: IllegalStateException -> L4
        int r6 = r5.getHours();     // Catch: IllegalStateException -> L4
        zziy.zzl(zzkc.zzb(0, 23).zzd(Integer.valueOf(r6)), "Hours must not be out-of-range: 0 to 23, but was: %s.", r6);     // Catch: IllegalStateException -> L4
        int r7 = r5.getMinutes();     // Catch: IllegalStateException -> L4
        zziy.zzl(zzkc.zzb(0, 59).zzd(Integer.valueOf(r7)), "Minutes must not be out-of-range: 0 to 59, but was: %s.", r7);     // Catch: IllegalStateException -> L4
        return r5;
    L4:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@RecentlyNonNull LocalTime r3) {
        zziy.zzc(r3, "compare must not be null.");
        if (this != r3) goto L7;
        return 0;
    L7:
        if (getHours() != r3.getHours()) goto L11;
        int r0 = getMinutes();
        int r4 = r3.getMinutes();
    L10:
        return r0 - r4;
    L11:
        r0 = getHours();
        r4 = r3.getHours();
        goto L10
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@RecentlyNonNull LocalTime r1) {
        return compareTo2(r1);
    }

    @IntRange
    public abstract int getHours();

    @IntRange
    public abstract int getMinutes();
}
