package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaob implements zzaoc {
    private final List zza;
    private final zzafa[] zzb;
    private boolean zzc;
    private int zzd;
    private int zze;
    private long zzf;

    public zzaob(List r3) {
        this.zza = r3;
        this.zzb = new zzafa[r3.size()];
        this.zzf = -9223372036854775807L;
    }

    private final boolean zzf(zzfu r3, int r4) {
        if (r3.zzb() != 0) goto L6;
        return false;
    L6:
        if (r3.zzm() == r4) goto L8;
        this.zzc = false;
    L8:
        this.zzd--;
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu r6) {
        if (this.zzc == true) goto L5;
        return;
    L5:
        if (this.zzd == 2) goto L7;
    L8:
        int r1 = 0;
        if (this.zzd == 1) goto L11;
    L12:
        int r0 = r6.zzd();
        int r2 = r6.zzb();
        zzafa[] r3 = this.zzb;
    L14:
        if (r1 >= r3.length) goto L16;
        zzafa r4 = r3[r1];
        r6.zzK(r0);
        r4.zzq(r6, r2);
        r1 = r1 + 1;
        goto L14
    L16:
        this.zze += r2;
        return;
    L11:
        if (zzf(r6, 0) == true) goto L12;
        return;
    L7:
        if (zzf(r6, 32) == true) goto L8;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx r6, zzapo r7) {
        int r0 = 0;
    L4:
        if (r0 >= this.zzb.length) goto L6;
        zzapl r1 = (zzapl) this.zza.get(r0);
        r7.zzc();
        zzafa r2 = r6.zzw(r7.zza(), 3);
        zzal r3 = new zzal();
        r3.zzK(r7.zzb());
        r3.zzX("application/dvbsubs");
        r3.zzL(Collections.singletonList(r1.zzb));
        r3.zzO(r1.zza);
        r2.zzl(r3.zzad());
        this.zzb[r0] = r2;
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzc() {
        if (this.zzc == true) goto L5;
        return;
    L5:
        if (this.zzf == (-9223372036854775807L)) goto L7;
        boolean r0 = true;
    L8:
        zzeq.zzf(r0);
        zzafa[] r1 = this.zzb;
        int r2 = 0;
    L10:
        if (r2 >= r1.length) goto L12;
        r1[r2].zzs(this.zzf, 1, this.zze, 0, null);
        r2 = r2 + 1;
        goto L10
    L12:
        this.zzc = false;
        return;
    L7:
        r0 = false;
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzd(long r1, int r3) {
        if ((r3 & 4) != 0) goto L5;
        return;
    L5:
        this.zzc = true;
        this.zzf = r1;
        this.zze = 0;
        this.zzd = 2;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zze() {
        this.zzc = false;
        this.zzf = -9223372036854775807L;
    }
}
