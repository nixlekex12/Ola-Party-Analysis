package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzgao extends zzgar {
    zzgao() {
        super(null);
    }

    static final zzgar zzg(int r0) {
        if (r0 < 0) goto L8;
        if (r0 <= 0) goto L7;
        return zzgar.zzi();
    L7:
        return zzgar.zzh();
    L8:
        return zzgar.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final zzgar zzb(int r1, int r2) {
        if (r1 >= r2) goto L4;
        int r3 = -1;
    L8:
        return zzg(r3);
    L4:
        if (r1 <= r2) goto L6;
        r3 = 1;
        goto L8
    L6:
        r3 = 0;
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final zzgar zzc(long r2, long r4) {
        if (r2 >= r4) goto L5;
        int r3 = -1;
    L9:
        return zzg(r3);
    L5:
        if (r2 <= r4) goto L7;
        r3 = 1;
        goto L9
    L7:
        r3 = 0;
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final zzgar zzd(Object r1, Object r2, Comparator r3) {
        return zzg(r3.compare(r1, r2));
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final zzgar zze(boolean r1, boolean r2) {
        return zzg(zzgdw.zza(r1, r2));
    }

    @Override // com.google.android.gms.internal.ads.zzgar
    public final zzgar zzf(boolean r1, boolean r2) {
        return zzg(zzgdw.zza(r2, r1));
    }
}
