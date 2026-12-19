package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzanv implements zzaoc {
    private final zzft zza;
    private final zzfu zzb;

    @Nullable
    private final String zzc;
    private final int zzd;
    private String zze;
    private zzafa zzf;
    private int zzg;
    private int zzh;
    private boolean zzi;
    private long zzj;
    private zzan zzk;
    private int zzl;
    private long zzm;

    public zzanv() {
        throw null;
    }

    public zzanv(@Nullable String r4, int r5) {
        zzft r0 = new zzft(new byte[16], 16);
        this.zza = r0;
        this.zzb = new zzfu(r0.zza);
        this.zzg = 0;
        this.zzh = 0;
        this.zzi = false;
        this.zzm = -9223372036854775807L;
        this.zzc = r4;
        this.zzd = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu r12) {
        zzeq.zzb(this.zzf);
    L4:
        if (r12.zzb() <= 0) goto L48;
        int r0 = this.zzg;
        boolean r2 = true;
        if (r0 != 0) goto L7;
    L28:
        if (r12.zzb() <= 0) goto L4;
        if (this.zzi == false) goto L32;
        int r1 = r12.zzm();
        if (r1 != 172) goto L39;
        boolean r4 = true;
    L40:
        this.zzi = r4;
        byte r5 = 64;
        if (r1 == 64) goto L44;
        if (r1 != 65) goto L28;
        r1 = 65;
    L44:
        this.zzg = 1;
        zzfu r6 = this.zzb;
        r6.zzM()[0] = -84;
        if (r1 != 65) goto L47;
        r5 = 65;
    L47:
        r6.zzM()[1] = r5;
        this.zzh = 2;
        goto L4
    L39:
        r4 = false;
        goto L40
    L32:
        if (r12.zzm() != 172) goto L34;
        boolean r3 = true;
    L35:
        this.zzi = r3;
        goto L28
    L34:
        r3 = false;
        goto L35
    L7:
        if (r0 != 1) goto L8;
        byte[] r7 = this.zzb.zzM();
        int r8 = Math.min(r12.zzb(), 16 - this.zzh);
        r12.zzG(r7, this.zzh, r8);
        int r9 = this.zzh + r8;
        this.zzh = r9;
        if (r9 != 16) goto L4;
        this.zza.zzk(0);
        zzacv r10 = zzacw.zza(this.zza);
        zzan r11 = this.zzk;
        if (r11 != null) goto L20;
    L25:
        zzal r13 = new zzal();
        r13.zzK(this.zze);
        r13.zzX("audio/ac4");
        r13.zzy(2);
        r13.zzY(r10.zza);
        r13.zzO(this.zzc);
        r13.zzV(this.zzd);
        zzan r14 = r13.zzad();
        this.zzk = r14;
        this.zzf.zzl(r14);
    L26:
        this.zzl = r10.zzb;
        this.zzj = (((long) r10.zzc) * 1000000) / ((long) this.zzk.zzB);
        this.zzb.zzK(0);
        this.zzf.zzq(this.zzb, 16);
        this.zzg = 2;
        goto L4
    L20:
        if (r11.zzA != 2) goto L25;
        if (r10.zza != r11.zzB) goto L25;
        if ("audio/ac4".equals(r11.zzn) == true) goto L26;
    L8:
        int r15 = Math.min(r12.zzb(), this.zzl - this.zzh);
        this.zzf.zzq(r12, r15);
        int r16 = this.zzh + r15;
        this.zzh = r16;
        if (r16 != this.zzl) goto L4;
        if (this.zzm != (-9223372036854775807L)) goto L14;
        r2 = false;
    L14:
        zzeq.zzf(r2);
        this.zzf.zzs(this.zzm, 1, this.zzl, 0, null);
        this.zzm += this.zzj;
        this.zzg = 0;
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx r2, zzapo r3) {
        r3.zzc();
        this.zze = r3.zzb();
        this.zzf = r2.zzw(r3.zza(), 1);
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
        this.zzi = false;
        this.zzm = -9223372036854775807L;
    }
}
