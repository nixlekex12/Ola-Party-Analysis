package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
final class zzaqa implements zzaet {
    private final zzapx zza;
    private final int zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;

    public zzaqa(zzapx r1, int r2, long r3, long r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        long r6 = r5 - r3;
        long r7 = r6 / ((long) r1.zzd);
        this.zzd = r7;
        this.zze = zzb(r7);
    }

    private final long zzb(long r9) {
        return zzgd.zzt(r9 * ((long) this.zzb), 1000000, this.zza.zzc, RoundingMode.FLOOR);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r11) {
        long r2 = Math.max(0, Math.min((((long) this.zza.zzc) * r11) / (this.zzb * 1000000), this.zzd - 1));
        long r4 = ((long) this.zza.zzd) * r2;
        long r6 = zzb(r2);
        zzaeu r5 = new zzaeu(r6, this.zzc + r4);
        if (r6 >= r11) goto L10;
        if (r2 == (this.zzd - 1)) goto L10;
        long r3 = r2 + 1;
        return new zzaer(r5, new zzaeu(zzb(r3), this.zzc + (r3 * ((long) this.zza.zzd))));
    L10:
        return new zzaer(r5, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        return true;
    }
}
