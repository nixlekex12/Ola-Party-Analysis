package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaoq implements zzaoc {
    private final zzfu zza;
    private final zzaen zzb;

    @Nullable
    private final String zzc;
    private final int zzd;
    private zzafa zze;
    private String zzf;
    private int zzg;
    private int zzh;
    private boolean zzi;
    private boolean zzj;
    private long zzk;
    private int zzl;
    private long zzm;

    public zzaoq() {
        throw null;
    }

    public zzaoq(@Nullable String r4, int r5) {
        zzfu r0 = new zzfu(4);
        this.zza = r0;
        r0.zzM()[0] = -1;
        this.zzb = new zzaen();
        this.zzm = -9223372036854775807L;
        this.zzc = r4;
        this.zzd = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu r12) {
        zzeq.zzb(this.zze);
    L4:
        if (r12.zzb() <= 0) goto L42;
        int r0 = this.zzg;
        boolean r2 = true;
        if (r0 != 0) goto L7;
        byte[] r1 = r12.zzM();
        int r4 = r12.zzd();
        int r5 = r12.zze();
    L26:
        if (r4 >= r5) goto L41;
        int r6 = r4 + 1;
        byte r7 = r1[r4];
        if ((r7 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 255) goto L30;
        boolean r8 = true;
    L32:
        if (this.zzj == true) goto L34;
    L36:
        boolean r9 = false;
    L37:
        this.zzj = r8;
        if (r9 == true) goto L39;
        r4 = r6;
        goto L26
    L39:
        r12.zzK(r6);
        this.zzj = false;
        this.zza.zzM()[1] = r1[r4];
        this.zzh = 2;
    L20:
        this.zzg = 1;
        goto L4
    L34:
        if ((r7 & 224) != 224) goto L36;
        r9 = true;
        goto L37
    L30:
        r8 = false;
        goto L32
    L41:
        r12.zzK(r5);
        goto L4
    L7:
        if (r0 != 1) goto L8;
        int r3 = Math.min(r12.zzb(), 4 - this.zzh);
        r12.zzG(this.zza.zzM(), this.zzh, r3);
        int r10 = this.zzh + r3;
        this.zzh = r10;
        if (r10 < 4) goto L4;
        this.zza.zzK(0);
        if (this.zzb.zza(this.zza.zzg()) == false) goto L19;
        zzaen r11 = this.zzb;
        this.zzl = r11.zzc;
        if (this.zzi == true) goto L24;
        this.zzk = (r11.zzg * 1000000) / ((long) r11.zzd);
        zzal r13 = new zzal();
        r13.zzK(this.zzf);
        r13.zzX(this.zzb.zzb);
        r13.zzP(4096);
        r13.zzy(this.zzb.zze);
        r13.zzY(this.zzb.zzd);
        r13.zzO(this.zzc);
        r13.zzV(this.zzd);
        this.zze.zzl(r13.zzad());
        this.zzi = true;
    L24:
        this.zza.zzK(0);
        this.zze.zzq(this.zza, 4);
        this.zzg = 2;
        goto L4
    L19:
        this.zzh = 0;
        goto L20
    L8:
        int r14 = Math.min(r12.zzb(), this.zzl - this.zzh);
        this.zze.zzq(r12, r14);
        int r15 = this.zzh + r14;
        this.zzh = r15;
        if (r15 < this.zzl) goto L4;
        if (this.zzm != (-9223372036854775807L)) goto L14;
        r2 = false;
    L14:
        zzeq.zzf(r2);
        this.zze.zzs(this.zzm, 1, this.zzl, 0, null);
        this.zzm += this.zzk;
        this.zzh = 0;
        this.zzg = 0;
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx r2, zzapo r3) {
        r3.zzc();
        this.zzf = r3.zzb();
        this.zze = r2.zzw(r3.zza(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzd(long r1, int r3) {
        this.zzm = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zze() {
        this.zzg = 0;
        this.zzh = 0;
        this.zzj = false;
        this.zzm = -9223372036854775807L;
    }
}
