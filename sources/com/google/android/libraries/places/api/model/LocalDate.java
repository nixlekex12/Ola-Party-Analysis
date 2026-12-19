package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.IntRange;
import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.internal.zziy;
import com.google.android.libraries.places.internal.zzjd;
import com.google.android.libraries.places.internal.zzkc;
import com.google.auto.value.AutoValue;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class LocalDate implements Parcelable, Comparable<LocalDate> {
    public LocalDate() {
    }

    @RecentlyNonNull
    public static LocalDate newInstance(int r8, @IntRange int r9, @IntRange int r10) {
        zzi r0 = new zzi();
        r0.zzc(r8);
        r0.zzb(r9);
        r0.zza(r10);
        LocalDate r11 = r0.zzd();
        int r12 = r11.getMonth();
        zzkc r1 = zzkc.zzb(1, 12);
        Integer r2 = Integer.valueOf(r12);
        zziy.zzg(r1.zzd(r2), "Month must not be out of range of 1 to 12, but was: %s.", r12);
        int r3 = r11.getDay();
        zzkc r4 = zzkc.zzb(1, 31);
        Integer r5 = Integer.valueOf(r3);
        zziy.zzg(r4.zzd(r5), "Day must not be out of range of 1 to 31, but was: %s.", r3);
        if (Arrays.asList(new Integer[]{4, 6, 9, 11}).contains(r2) == true) goto L5;
    L9:
        if (r12 != 2) goto L15;
        int r13 = r11.getYear();
        if ((r13 % 4) != 0) goto L13;
        int r14 = 29;
    L14:
        zziy.zzh(zzkc.zzb(1, Integer.valueOf(r14)).zzd(r5), "%s is not a valid day for month %s in year %s.", r5, 2, Integer.valueOf(r13));
        goto L15
    L13:
        r14 = 28;
    L15:
        return r11;
    L5:
        if (zzkc.zzb(1, 30).zzd(r5) == true) goto L9;
        throw new IllegalArgumentException(zzjd.zza("%s is not a valid day for month %s.", new Object[]{r5, r2}));
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@RecentlyNonNull LocalDate r3) {
        zziy.zzc(r3, "dateToCompare must not be null.");
        if (this != r3) goto L7;
        return 0;
    L7:
        if (getYear() == r3.getYear()) goto L12;
        int r0 = getYear();
        int r4 = r3.getYear();
    L10:
        return r0 - r4;
    L12:
        if (getMonth() == r3.getMonth()) goto L14;
        r0 = getMonth();
        r4 = r3.getMonth();
        goto L10
    L14:
        r0 = getDay();
        r4 = r3.getDay();
        goto L10
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@RecentlyNonNull LocalDate r1) {
        return compareTo2(r1);
    }

    @IntRange
    public abstract int getDay();

    @IntRange
    public abstract int getMonth();

    public abstract int getYear();

    @RecentlyNonNull
    public final String toString() {
        String r0 = String.format(Locale.getDefault(), "%02d", new Object[]{Integer.valueOf(getMonth())});
        String r2 = String.format(Locale.getDefault(), "%02d", new Object[]{Integer.valueOf(getDay())});
        return String.format(Locale.getDefault(), "%s-%s-%s", new Object[]{Integer.valueOf(getYear()), r0, r2});
    }
}
