package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaoo implements zzaoc {
    private final zzfu zza;
    private zzafa zzb;
    private boolean zzc;
    private long zzd;
    private int zze;
    private int zzf;

    public zzaoo() {
        this.zza = new zzfu(10);
        this.zzd = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu r8) {
        zzeq.zzb(this.zzb);
        if (this.zzc == true) goto L5;
        return;
    L5:
        int r0 = r8.zzb();
        int r1 = this.zzf;
        if (r1 >= 10) goto L19;
        int r2 = Math.min(r0, 10 - r1);
        System.arraycopy(r8.zzM(), r8.zzd(), this.zza.zzM(), this.zzf, r2);
        if ((this.zzf + r2) != 10) goto L19;
        this.zza.zzK(0);
        if (this.zza.zzm() == 73) goto L12;
    L17:
        zzfk.zzf("Id3Reader", "Discarding invalid ID3 tag");
        this.zzc = false;
        return;
    L12:
        if (this.zza.zzm() != 68) goto L17;
        if (this.zza.zzm() != 51) goto L17;
        this.zza.zzL(3);
        this.zze = this.zza.zzl() + 10;
    L19:
        int r3 = Math.min(r0, this.zze - this.zzf);
        this.zzb.zzq(r8, r3);
        this.zzf += r3;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx r3, zzapo r4) {
        r4.zzc();
        zzafa r5 = r3.zzw(r4.zza(), 5);
        this.zzb = r5;
        zzal r0 = new zzal();
        r0.zzK(r4.zzb());
        r0.zzX("application/id3");
        r5.zzl(r0.zzad());
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzc() {
        zzeq.zzb(this.zzb);
        if (this.zzc == false) goto L15;
        int r0 = this.zze;
        if (r0 != 0) goto L7;
        return;
    L7:
        if (this.zzf == r0) goto L10;
        return;
    L10:
        if (this.zzd == (-9223372036854775807L)) goto L12;
        boolean r1 = true;
    L13:
        zzeq.zzf(r1);
        this.zzb.zzs(this.zzd, 1, this.zze, 0, null);
        this.zzc = false;
        return;
    L12:
        r1 = false;
        goto L13
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzd(long r1, int r3) {
        if ((r3 & 4) != 0) goto L5;
        return;
    L5:
        this.zzc = true;
        this.zzd = r1;
        this.zze = 0;
        this.zzf = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zze() {
        this.zzc = false;
        this.zzd = -9223372036854775807L;
    }
}
