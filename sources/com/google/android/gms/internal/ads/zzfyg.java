package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfyg {
    public static int zza(int r5, int r6, String r7) {
        if (r5 < 0) goto L7;
        if (r5 >= r6) goto L7;
        return r5;
    L7:
        if (r5 < 0) goto L12;
        if (r6 < 0) goto L10;
        String r8 = zzfyv.zzb("%s (%s) must be less than size (%s)", new Object[]{"index", Integer.valueOf(r5), Integer.valueOf(r6)});
    L14:
        throw new IndexOutOfBoundsException(r8);
    L10:
        throw new IllegalArgumentException("negative size: " + r6);
    L12:
        r8 = zzfyv.zzb("%s (%s) must not be negative", new Object[]{"index", Integer.valueOf(r5)});
        goto L14
    }

    public static int zzb(int r1, int r2, String r3) {
        if (r1 < 0) goto L6;
        if (r1 > r2) goto L6;
        return r1;
    L6:
        throw new IndexOutOfBoundsException(zzl(r1, r2, "index"));
    }

    public static Object zzc(@CheckForNull Object r0, @CheckForNull Object r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException((String) r1);
    }

    public static Object zzd(@CheckForNull Object r2, String r3, @CheckForNull Object r4) {
        if (r2 == null) goto L5;
        return r2;
    L5:
        throw new NullPointerException(zzfyv.zzb(r3, new Object[]{r4}));
    }

    public static void zze(boolean r0) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void zzf(boolean r0, @CheckForNull Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException((String) r1);
    }

    public static void zzg(boolean r2, String r3, long r4) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(zzfyv.zzb(r3, new Object[]{Long.valueOf(r4)}));
    }

    public static void zzh(boolean r2, String r3, int r4, int r5) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(zzfyv.zzb(r3, new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)}));
    }

    public static void zzi(int r2, int r3, int r4) {
        if (r2 < 0) goto L8;
        if (r3 < r2) goto L8;
        if (r3 > r4) goto L8;
        return;
    L8:
        if (r2 < 0) goto L15;
        if (r2 > r4) goto L15;
        if (r3 < 0) goto L14;
        if (r3 > r4) goto L14;
        String r5 = zzfyv.zzb("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(r3), Integer.valueOf(r2)});
    L17:
        throw new IndexOutOfBoundsException(r5);
    L14:
        r5 = zzl(r3, r4, "end index");
    L15:
        r5 = zzl(r2, r4, "start index");
        goto L17
    }

    public static void zzj(boolean r0) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException();
    }

    public static void zzk(boolean r0, @CheckForNull Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException((String) r1);
    }

    private static String zzl(int r4, int r5, String r6) {
        if (r4 < 0) goto L5;
        if (r5 < 0) goto L10;
        return zzfyv.zzb("%s (%s) must not be greater than size (%s)", new Object[]{r6, Integer.valueOf(r4), Integer.valueOf(r5)});
    L10:
        throw new IllegalArgumentException("negative size: " + r5);
    L5:
        return zzfyv.zzb("%s (%s) must not be negative", new Object[]{r6, Integer.valueOf(r4)});
    }
}
