package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaev implements zzadu {
    private final int zza;
    private final int zzb;
    private final String zzc;
    private int zzd;
    private int zze;
    private zzadx zzf;
    private zzafa zzg;

    public zzaev(int r1, int r2, String r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r10, zzaeq r11) throws IOException {
        int r12 = this.zze;
        if (r12 == 1) goto L8;
        if (r12 != 2) goto L7;
        return -1;
    L7:
        throw new IllegalStateException();
    L8:
        zzafa r13 = this.zzg;
        r13.getClass();
        int r14 = zzaey.zza(r13, r10, Segment.SHARE_MINIMUM, true);
        if (r14 != (-1)) goto L11;
        this.zze = 2;
        this.zzg.zzs(0, 1, this.zzd, 0, null);
        this.zzd = 0;
    L12:
        return 0;
    L11:
        this.zzd += r14;
        goto L12
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r4) {
        this.zzf = r4;
        zzafa r5 = r4.zzw(Segment.SHARE_MINIMUM, 4);
        this.zzg = r5;
        zzal r0 = new zzal();
        r0.zzX(this.zzc);
        r5.zzl(r0.zzad());
        this.zzf.zzD();
        this.zzf.zzO(new zzaew(-9223372036854775807L));
        this.zze = 1;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r3, long r5) {
        if (r3 != 0) goto L5;
    L8:
        this.zze = 1;
        this.zzd = 0;
        return;
    L5:
        if (this.zze == 1) goto L8;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r6) throws IOException {
        if (this.zza != (-1)) goto L5;
    L7:
        boolean r0 = false;
    L8:
        zzeq.zzf(r0);
        zzfu r2 = new zzfu(this.zzb);
        zzadi r7 = (zzadi) r6;
        r7.zzm(r2.zzM(), 0, this.zzb, false);
        if (r2.zzq() != this.zza) goto L11;
        return true;
    L11:
        return false;
    L5:
        if (this.zzb == (-1)) goto L7;
        r0 = true;
        goto L8
    }
}
