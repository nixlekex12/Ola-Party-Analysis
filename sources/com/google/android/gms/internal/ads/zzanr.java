package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzanr implements zzadu {
    public static final zzaea zza = null;
    private final zzans zzb;
    private final zzfu zzc;
    private boolean zzd;

    static {
        zza = new zzanq();
    }

    public zzanr() {
        this.zzb = new zzans(null, 0);
        this.zzc = new zzfu(2786);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r4, zzaeq r5) throws IOException {
        int r6 = r4.zza(this.zzc.zzM(), 0, 2786);
        if (r6 != (-1)) goto L5;
        return -1;
    L5:
        this.zzc.zzK(0);
        this.zzc.zzJ(r6);
        if (this.zzd == true) goto L8;
        this.zzb.zzd(0, 4);
        this.zzd = true;
    L8:
        this.zzb.zza(this.zzc);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r6) {
        zzapo r0 = new zzapo(Integer.MIN_VALUE, 0, 1);
        this.zzb.zzb(r6, r0);
        r6.zzD();
        r6.zzO(new zzaes(-9223372036854775807L, 0));
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r1, long r3) {
        this.zzd = false;
        this.zzb.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r9) throws IOException {
        zzfu r0 = new zzfu(10);
        int r3 = 0;
    L3:
        zzadi r5 = (zzadi) r9;
        r5.zzm(r0.zzM(), 0, 10, false);
        r0.zzK(0);
        if (r0.zzo() != 4801587) goto L5;
        r0.zzL(3);
        int r4 = r0.zzl();
        r3 = r3 + (r4 + 10);
        r5.zzl(r4, false);
        goto L3
    L5:
        r9.zzj();
        zzadi r6 = (zzadi) r9;
        r6.zzl(r3, false);
        int r7 = r3;
    L6:
        int r1 = 0;
    L7:
        r6.zzm(r0.zzM(), 0, 6, false);
        r0.zzK(0);
        if (r0.zzq() != 2935) goto L9;
        r1 = r1 + 1;
        if (r1 >= 4) goto L15;
        int r8 = zzact.zzb(r0.zzM());
        if (r8 == (-1)) goto L18;
        r6.zzl(r8 - 6, false);
        goto L7
    L18:
        return false;
    L15:
        return true;
    L9:
        r9.zzj();
        r7 = r7 + 1;
        if ((r7 - r3) >= 8192) goto L12;
        r6.zzl(r7, false);
        goto L6
    L12:
        return false;
    }
}
