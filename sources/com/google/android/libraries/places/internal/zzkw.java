package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzkw extends Enum {
    public static final zzkw zza = null;
    public static final zzkw zzb = null;
    public static final zzkw zzc = null;
    public static final zzkw zzd = null;
    public static final zzkw zze = null;
    private static final /* synthetic */ zzkw[] zzf = null;

    static {
        zzkw r0 = new zzkw("SMALL", 0, 10);
        zza = r0;
        zzkw r1 = new zzkw("MEDIUM", 1, 20);
        zzb = r1;
        zzkw r3 = new zzkw("LARGE", 2, 50);
        zzc = r3;
        zzkw r5 = new zzkw("FULL", 3, -1);
        zzd = r5;
        zzkw r7 = new zzkw("NONE", 4, 0);
        zze = r7;
        zzf = new zzkw[]{r0, r1, r3, r5, r7};
    }

    private zzkw(String r1, int r2, int r3) {
        super(r1, r2);
    }

    public static zzkw[] values() {
        return (zzkw[]) zzf.clone();
    }
}
