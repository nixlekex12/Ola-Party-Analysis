package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzyn implements Comparable {
    private final boolean zza;
    private final boolean zzb;

    public zzyn(zzan r3, int r4) {
        boolean r0 = true;
        if (1 == (r3.zzf & 1)) goto L5;
        r0 = false;
    L5:
        this.zza = r0;
        this.zzb = zzze.zzo(r4, false);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return zza((zzyn) r1);
    }

    public final int zza(zzyn r4) {
        return zzgar.zzk().zze(this.zzb, r4.zzb).zze(this.zza, r4.zza).zza();
    }
}
