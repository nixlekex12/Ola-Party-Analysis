package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgw {
    public static zznf zza(zzaam r2) {
        zznd r0 = zznf.zza();
        r0.zzb(1);
        r0.zza(r2);
        return (zznf) r0.zzq();
    }

    public static zzaah zzb(zzgr r5) {
        if ((r5.zzc() - 1) == 1) goto L5;
        int r0 = 2;
    L6:
        zzaah r2 = zzaam.zza();
        zznh r3 = zznm.zza();
        r3.zza(r5.zzb());
        r3.zzb(r5.zza());
        r2.zzb((zznm) r3.zzq());
        r2.zzf(true);
        r2.zzk(r0);
        r2.zzi("3.1.0");
        return r2;
    L5:
        r0 = 4;
        goto L6
    }
}
