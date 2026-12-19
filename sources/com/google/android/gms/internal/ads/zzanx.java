package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzanx implements zzadu {
    public static final zzaea zza = null;
    private final zzany zzb;
    private final zzfu zzc;
    private final zzfu zzd;
    private final zzft zze;
    private zzadx zzf;
    private long zzg;
    private long zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        zza = new zzanw();
    }

    public zzanx() {
        throw null;
    }

    public zzanx(int r4) {
        this.zzb = new zzany(true, null, 0);
        this.zzc = new zzfu(2048);
        this.zzh = -1;
        zzfu r5 = new zzfu(10);
        this.zzd = r5;
        byte[] r6 = r5.zzM();
        this.zze = new zzft(r6, r6.length);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r8, zzaeq r9) throws IOException {
        zzeq.zzb(this.zzf);
        int r10 = r8.zza(this.zzc.zzM(), 0, 2048);
        if (this.zzj == true) goto L6;
        this.zzf.zzO(new zzaes(-9223372036854775807L, 0));
        this.zzj = true;
    L6:
        if (r10 != (-1)) goto L8;
        return -1;
    L8:
        this.zzc.zzK(0);
        this.zzc.zzJ(r10);
        if (this.zzi == true) goto L11;
        this.zzb.zzd(this.zzg, 4);
        this.zzi = true;
    L11:
        this.zzb.zza(this.zzc);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r5) {
        this.zzf = r5;
        zzapo r0 = new zzapo(Integer.MIN_VALUE, 0, 1);
        this.zzb.zzb(r5, r0);
        r5.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r1, long r3) {
        this.zzi = false;
        this.zzb.zze();
        this.zzg = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r10) throws IOException {
        int r1 = 0;
    L3:
        zzadi r3 = (zzadi) r10;
        r3.zzm(this.zzd.zzM(), 0, 10, false);
        this.zzd.zzK(0);
        if (this.zzd.zzo() != 4801587) goto L5;
        this.zzd.zzL(3);
        int r2 = this.zzd.zzl();
        r1 = r1 + (r2 + 10);
        r3.zzl(r2, false);
        goto L3
    L5:
        r10.zzj();
        zzadi r4 = (zzadi) r10;
        r4.zzl(r1, false);
        if (this.zzh != (-1)) goto L8;
        this.zzh = r1;
    L8:
        int r5 = r1;
        int r6 = 0;
        int r7 = 0;
    L9:
        r4.zzm(this.zzd.zzM(), 0, 2, false);
        this.zzd.zzK(0);
        if (zzany.zzf(this.zzd.zzq()) == true) goto L12;
    L11:
        r5 = r5 + 1;
        r10.zzj();
        r4.zzl(r5, false);
        r6 = 0;
        r7 = 0;
    L23:
        if ((r5 - r1) < 8192) goto L9;
        return false;
    L12:
        r6 = r6 + 1;
        if (r6 >= 4) goto L15;
    L18:
        r4.zzm(this.zzd.zzM(), 0, 4, false);
        this.zze.zzk(14);
        int r8 = this.zze.zzd(13);
        if (r8 <= 6) goto L11;
        r4.zzl(r8 - 6, false);
        r7 = r7 + r8;
        goto L23
    L15:
        if (r7 <= 188) goto L18;
        return true;
    }
}
