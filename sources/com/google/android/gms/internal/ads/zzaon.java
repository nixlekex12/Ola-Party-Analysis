package com.google.android.gms.internal.ads;

import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaon implements zzaoc {
    private final zzapd zza;
    private String zzb;
    private zzafa zzc;
    private zzaom zzd;
    private boolean zze;
    private final boolean[] zzf;
    private final zzaor zzg;
    private final zzaor zzh;
    private final zzaor zzi;
    private final zzaor zzj;
    private final zzaor zzk;
    private long zzl;
    private long zzm;
    private final zzfu zzn;

    public zzaon(zzapd r3) {
        this.zza = r3;
        this.zzf = new boolean[3];
        this.zzg = new zzaor(32, TJ.FLAG_FORCESSE3);
        this.zzh = new zzaor(33, TJ.FLAG_FORCESSE3);
        this.zzi = new zzaor(34, TJ.FLAG_FORCESSE3);
        this.zzj = new zzaor(39, TJ.FLAG_FORCESSE3);
        this.zzk = new zzaor(40, TJ.FLAG_FORCESSE3);
        this.zzm = -9223372036854775807L;
        this.zzn = new zzfu();
    }

    @RequiresNonNull
    private final void zzf(byte[] r2, int r3, int r4) {
        this.zzd.zzb(r2, r3, r4);
        if (this.zze == true) goto L5;
        this.zzg.zza(r2, r3, r4);
        this.zzh.zza(r2, r3, r4);
        this.zzi.zza(r2, r3, r4);
    L5:
        this.zzj.zza(r2, r3, r4);
        this.zzk.zza(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu r32) {
        zzeq.zzb(this.zzc);
        int r1 = zzgd.zza;
    L4:
        if (r32.zzb() <= 0) goto L43;
        int r2 = r32.zzd();
        int r3 = r32.zze();
        byte[] r4 = r32.zzM();
        this.zzl += (long) r32.zzb();
        this.zzc.zzq(r32, r32.zzb());
    L6:
        if (r2 >= r3) goto L4;
        int r5 = zzgr.zza(r4, r2, r3, this.zzf);
        if (r5 == r3) goto L36;
        int r6 = r5 + 3;
        int r7 = r4[r6] & 126;
        int r8 = r5 - r2;
        if (r8 <= 0) goto L12;
        zzf(r4, r2, r5);
    L12:
        int r12 = r3 - r5;
        long r10 = this.zzl - ((long) r12);
        if (r8 >= 0) goto L15;
        int r9 = -r8;
    L16:
        long r11 = this.zzm;
        this.zzd.zza(r10, r12, this.zze);
        if (this.zze == true) goto L27;
        this.zzg.zzd(r9);
        this.zzh.zzd(r9);
        this.zzi.zzd(r9);
        zzaor r13 = this.zzg;
        if (r13.zze() == false) goto L27;
        zzaor r14 = this.zzh;
        if (r14.zze() == false) goto L27;
        zzaor r15 = this.zzi;
        if (r15.zze() == false) goto L27;
        zzafa r16 = this.zzc;
        String r17 = this.zzb;
        int r18 = r13.zzb;
        byte[] r19 = new byte[(r14.zzb + r18) + r15.zzb];
        System.arraycopy(r13.zza, 0, r19, 0, r18);
        System.arraycopy(r14.zza, 0, r19, r13.zzb, r14.zzb);
        System.arraycopy(r15.zza, 0, r19, r13.zzb + r14.zzb, r15.zzb);
        zzgo r20 = zzgr.zzc(r14.zza, 5, r14.zzb);
        String r21 = zzes.zzb(r20.zza, r20.zzb, r20.zzc, r20.zzd, r20.zzg, r20.zzh);
        zzal r110 = new zzal();
        r110.zzK(r17);
        r110.zzX("video/hevc");
        r110.zzz(r21);
        r110.zzac(r20.zzi);
        r110.zzI(r20.zzj);
        zzr r22 = new zzr();
        r22.zzc(r20.zzl);
        r22.zzb(r20.zzm);
        r22.zzd(r20.zzn);
        r22.zzf(r20.zze + 8);
        r22.zza(r20.zzf + 8);
        r110.zzA(r22.zzg());
        r110.zzT(r20.zzk);
        r110.zzL(Collections.singletonList(r19));
        r16.zzl(r110.zzad());
        this.zze = true;
    L27:
        if (this.zzj.zzd(r9) == false) goto L30;
        zzaor r23 = this.zzj;
        this.zzn.zzI(this.zzj.zza, zzgr.zzb(r23.zza, r23.zzb));
        this.zzn.zzL(5);
        this.zza.zza(r11, this.zzn);
    L30:
        if (this.zzk.zzd(r9) == false) goto L32;
        zzaor r24 = this.zzk;
        this.zzn.zzI(this.zzk.zza, zzgr.zzb(r24.zza, r24.zzb));
        this.zzn.zzL(5);
        this.zza.zza(r11, this.zzn);
    L32:
        int r25 = r7 >> 1;
        this.zzd.zzd(r10, r12, r25, this.zzm, this.zze);
        if (this.zze == true) goto L35;
        this.zzg.zzc(r25);
        this.zzh.zzc(r25);
        this.zzi.zzc(r25);
    L35:
        this.zzj.zzc(r25);
        this.zzk.zzc(r25);
        r2 = r6;
        r3 = r3;
        r4 = r4;
        goto L6
    L15:
        r9 = 0;
        goto L16
    L36:
        zzf(r4, r2, r3);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx r3, zzapo r4) {
        r4.zzc();
        this.zzb = r4.zzb();
        zzafa r0 = r3.zzw(r4.zza(), 2);
        this.zzc = r0;
        this.zzd = new zzaom(r0);
        this.zza.zzb(r3, r4);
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
        this.zzl = 0;
        this.zzm = -9223372036854775807L;
        zzgr.zzf(this.zzf);
        this.zzg.zzb();
        this.zzh.zzb();
        this.zzi.zzb();
        this.zzj.zzb();
        this.zzk.zzb();
        zzaom r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.zzc();
        return;
    }
}
