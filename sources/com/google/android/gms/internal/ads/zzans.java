package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzans implements zzaoc {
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

    public zzans() {
        throw null;
    }

    public zzans(@Nullable String r4, int r5) {
        zzft r0 = new zzft(new byte[TJ.FLAG_FORCESSE3], TJ.FLAG_FORCESSE3);
        this.zza = r0;
        this.zzb = new zzfu(r0.zza);
        this.zzg = 0;
        this.zzm = -9223372036854775807L;
        this.zzc = r4;
        this.zzd = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu r12) {
        zzeq.zzb(this.zzf);
    L4:
        if (r12.zzb() <= 0) goto L44;
        int r0 = this.zzg;
        boolean r2 = true;
        if (r0 != 0) goto L7;
    L31:
        if (r12.zzb() <= 0) goto L4;
        if (this.zzi == false) goto L35;
        int r1 = r12.zzm();
        if (r1 == 119) goto L41;
        if (r1 == 11) goto L36;
    L37:
        boolean r3 = false;
    L38:
        this.zzi = r3;
    L36:
        r3 = true;
        goto L38
    L41:
        this.zzi = false;
        this.zzg = 1;
        zzfu r4 = this.zzb;
        r4.zzM()[0] = 11;
        r4.zzM()[1] = 119;
        this.zzh = 2;
        goto L4
    L35:
        if (r12.zzm() != 11) goto L37;
    L7:
        if (r0 != 1) goto L8;
        byte[] r5 = this.zzb.zzM();
        int r6 = Math.min(r12.zzb(), 128 - this.zzh);
        r12.zzG(r5, this.zzh, r6);
        int r7 = this.zzh + r6;
        this.zzh = r7;
        if (r7 != 128) goto L4;
        this.zza.zzk(0);
        zzacs r8 = zzact.zze(this.zza);
        zzan r9 = this.zzk;
        if (r9 != null) goto L20;
    L25:
        zzal r10 = new zzal();
        r10.zzK(this.zze);
        r10.zzX(r8.zza);
        r10.zzy(r8.zzc);
        r10.zzY(r8.zzb);
        r10.zzO(this.zzc);
        r10.zzV(this.zzd);
        r10.zzS(r8.zzf);
        if ("audio/ac3".equals(r8.zza) == false) goto L28;
        r10.zzx(r8.zzf);
    L28:
        zzan r11 = r10.zzad();
        this.zzk = r11;
        this.zzf.zzl(r11);
    L29:
        this.zzl = r8.zzd;
        this.zzj = (((long) r8.zze) * 1000000) / ((long) this.zzk.zzB);
        this.zzb.zzK(0);
        this.zzf.zzq(this.zzb, TJ.FLAG_FORCESSE3);
        this.zzg = 2;
        goto L4
    L20:
        if (r8.zzc != r9.zzA) goto L25;
        if (r8.zzb != r9.zzB) goto L25;
        if (zzgd.zzG(r8.zza, r9.zzn) == true) goto L29;
    L8:
        int r13 = Math.min(r12.zzb(), this.zzl - this.zzh);
        this.zzf.zzq(r12, r13);
        int r14 = this.zzh + r13;
        this.zzh = r14;
        if (r14 != this.zzl) goto L4;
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
