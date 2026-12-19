package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaem implements zzaet {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final boolean zzd;

    public zzaem(long[] r9, long[] r10, long r11) {
        int r0 = r9.length;
        int r1 = r10.length;
        if (r0 != r1) goto L5;
        boolean r2 = true;
    L6:
        zzeq.zzd(r2);
        if (r1 <= 0) goto L9;
        boolean r3 = true;
    L10:
        this.zzd = r3;
        if (r3 == true) goto L13;
    L15:
        this.zza = r9;
        this.zzb = r10;
    L16:
        this.zzc = r11;
        return;
    L13:
        if (r10[0] <= 0) goto L15;
        int r4 = r1 + 1;
        long[] r5 = new long[r4];
        this.zza = r5;
        long[] r6 = new long[r4];
        this.zzb = r6;
        System.arraycopy(r9, 0, r5, 1, r1);
        System.arraycopy(r10, 0, r6, 1, r1);
        goto L16
    L9:
        r3 = false;
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r9) {
        if (this.zzd == true) goto L6;
        zzaeu r10 = zzaeu.zza;
        return new zzaer(r10, r10);
    L6:
        int r0 = zzgd.zzc(this.zzb, r9, true, true);
        zzaeu r3 = new zzaeu(this.zzb[r0], this.zza[r0]);
        if (r3.zzb == r9) goto L14;
        long[] r11 = this.zzb;
        if (r0 == (r11.length - 1)) goto L14;
        int r1 = r0 + 1;
        return new zzaer(r3, new zzaeu(r11[r1], this.zza[r1]));
    L14:
        return new zzaer(r3, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        return this.zzd;
    }
}
