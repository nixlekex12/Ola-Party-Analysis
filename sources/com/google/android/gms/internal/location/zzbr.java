package com.google.android.gms.internal.location;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbr {
    public static int zza(int r5, int r6, String r7) {
        if (r5 < 0) goto L7;
        if (r5 >= r6) goto L7;
        return r5;
    L7:
        if (r5 < 0) goto L12;
        if (r6 >= 0) goto L11;
        StringBuilder r8 = new StringBuilder(26);
        r8.append("negative size: ");
        r8.append(r6);
        throw new IllegalArgumentException(r8.toString());
    L11:
        String r9 = zzbs.zza("%s (%s) must be less than size (%s)", new Object[]{"index", Integer.valueOf(r5), Integer.valueOf(r6)});
    L14:
        throw new IndexOutOfBoundsException(r9);
    L12:
        r9 = zzbs.zza("%s (%s) must not be negative", new Object[]{"index", Integer.valueOf(r5)});
        goto L14
    }

    public static int zzb(int r1, int r2, String r3) {
        if (r1 < 0) goto L6;
        if (r1 > r2) goto L6;
        return r1;
    L6:
        throw new IndexOutOfBoundsException(zzd(r1, r2, "index"));
    }

    public static void zzc(int r2, int r3, int r4) {
        if (r2 < 0) goto L8;
        if (r3 < r2) goto L8;
        if (r3 > r4) goto L8;
        return;
    L8:
        if (r2 < 0) goto L15;
        if (r2 > r4) goto L15;
        if (r3 < 0) goto L14;
        if (r3 > r4) goto L14;
        String r5 = zzbs.zza("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(r3), Integer.valueOf(r2)});
    L17:
        throw new IndexOutOfBoundsException(r5);
    L14:
        r5 = zzd(r3, r4, "end index");
    L15:
        r5 = zzd(r2, r4, "start index");
        goto L17
    }

    private static String zzd(int r4, int r5, String r6) {
        if (r4 < 0) goto L5;
        if (r5 >= 0) goto L8;
        StringBuilder r7 = new StringBuilder(26);
        r7.append("negative size: ");
        r7.append(r5);
        throw new IllegalArgumentException(r7.toString());
    L8:
        return zzbs.zza("%s (%s) must not be greater than size (%s)", new Object[]{r6, Integer.valueOf(r4), Integer.valueOf(r5)});
    L5:
        return zzbs.zza("%s (%s) must not be negative", new Object[]{r6, Integer.valueOf(r4)});
    }
}
