package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaol implements zzaoc {
    private final zzapd zza;
    private final zzaor zzb;
    private final zzaor zzc;
    private final zzaor zzd;
    private long zze;
    private final boolean[] zzf;
    private String zzg;
    private zzafa zzh;
    private zzaok zzi;
    private boolean zzj;
    private long zzk;
    private boolean zzl;
    private final zzfu zzm;

    public zzaol(zzapd r1, boolean r2, boolean r3) {
        this.zza = r1;
        this.zzf = new boolean[3];
        this.zzb = new zzaor(7, TJ.FLAG_FORCESSE3);
        this.zzc = new zzaor(8, TJ.FLAG_FORCESSE3);
        this.zzd = new zzaor(6, TJ.FLAG_FORCESSE3);
        this.zzk = -9223372036854775807L;
        this.zzm = new zzfu();
    }

    @RequiresNonNull
    private final void zzf(byte[] r2, int r3, int r4) {
        if (this.zzj == true) goto L5;
        this.zzb.zza(r2, r3, r4);
        this.zzc.zza(r2, r3, r4);
    L5:
        this.zzd.zza(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu r19) {
        zzeq.zzb(this.zzh);
        int r1 = zzgd.zza;
        int r2 = r19.zzd();
        int r3 = r19.zze();
        byte[] r4 = r19.zzM();
        this.zze += (long) r19.zzb();
        this.zzh.zzq(r19, r19.zzb());
    L3:
        int r5 = zzgr.zza(r4, r2, r3, this.zzf);
        if (r5 == r3) goto L40;
        int r6 = r5 + 3;
        int r10 = r4[r6] & 31;
        int r7 = r5 - r2;
        if (r7 <= 0) goto L8;
        zzf(r4, r2, r5);
    L8:
        int r8 = r3 - r5;
        long r9 = this.zze - ((long) r8);
        if (r7 >= 0) goto L11;
        int r11 = -r7;
    L12:
        long r12 = this.zzk;
        if (this.zzj == false) goto L15;
    L14:
        int r17 = r3;
        int r16 = r6;
    L31:
        if (this.zzd.zzd(r11) == false) goto L34;
        zzaor r13 = this.zzd;
        this.zzm.zzI(this.zzd.zza, zzgr.zzb(r13.zza, r13.zzb));
        this.zzm.zzK(4);
        this.zza.zza(r12, this.zzm);
    L34:
        if (this.zzi.zze(r9, r8, this.zzj) == false) goto L36;
        this.zzl = false;
    L36:
        long r14 = this.zzk;
        if (this.zzj == true) goto L39;
        this.zzb.zzc(r10);
        this.zzc.zzc(r10);
    L39:
        this.zzd.zzc(r10);
        this.zzi.zzd(r9, r10, r14, this.zzl);
        r2 = r16;
        r3 = r17;
        goto L3
    L15:
        this.zzb.zzd(r11);
        this.zzc.zzd(r11);
        if (this.zzj == false) goto L18;
        r17 = r3;
        r16 = r6;
        zzaor r15 = this.zzb;
        if (r15.zze() == false) goto L26;
        this.zzi.zzb(zzgr.zze(r15.zza, 4, r15.zzb));
        zzaor r18 = this.zzb;
    L25:
        r18.zzb();
        goto L31
    L26:
        zzaor r20 = this.zzc;
        if (r20.zze() == false) goto L31;
        this.zzi.zza(zzgr.zzd(r20.zza, 4, r20.zzb));
    L29:
        r18 = this.zzc;
        goto L25
    L18:
        if (this.zzb.zze() == false) goto L14;
        if (this.zzc.zze() == false) goto L14;
        ArrayList r21 = new ArrayList();
        zzaor r110 = this.zzb;
        r21.add(Arrays.copyOf(r110.zza, r110.zzb));
        zzaor r111 = this.zzc;
        r21.add(Arrays.copyOf(r111.zza, r111.zzb));
        zzaor r112 = this.zzb;
        zzgq r113 = zzgr.zze(r112.zza, 4, r112.zzb);
        zzaor r114 = this.zzc;
        zzgp r22 = zzgr.zzd(r114.zza, 4, r114.zzb);
        r16 = r6;
        String r23 = zzes.zza(r113.zza, r113.zzb, r113.zzc);
        zzafa r115 = this.zzh;
        zzal r116 = new zzal();
        r17 = r3;
        r116.zzK(this.zzg);
        r116.zzX("video/avc");
        r116.zzz(r23);
        r116.zzac(r113.zze);
        r116.zzI(r113.zzf);
        zzr r24 = new zzr();
        r24.zzc(r113.zzj);
        r24.zzb(r113.zzk);
        r24.zzd(r113.zzl);
        r24.zzf(r113.zzh + 8);
        r24.zza(r113.zzi + 8);
        r116.zzA(r24.zzg());
        r116.zzT(r113.zzg);
        r116.zzL(r21);
        r115.zzl(r116.zzad());
        this.zzj = true;
        this.zzi.zzb(r113);
        this.zzi.zza(r22);
        this.zzb.zzb();
        goto L29
    L11:
        r11 = 0;
        goto L12
    L40:
        zzf(r4, r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx r4, zzapo r5) {
        r5.zzc();
        this.zzg = r5.zzb();
        zzafa r0 = r4.zzw(r5.zza(), 2);
        this.zzh = r0;
        this.zzi = new zzaok(r0, false, false);
        this.zza.zzb(r4, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzd(long r1, int r3) {
        this.zzk = r1;
        int r2 = r3 & 2;
        boolean r4 = this.zzl;
        if (r2 == 0) goto L5;
        boolean r5 = true;
    L6:
        this.zzl = r5 | r4;
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zze() {
        this.zze = 0;
        this.zzl = false;
        this.zzk = -9223372036854775807L;
        zzgr.zzf(this.zzf);
        this.zzb.zzb();
        this.zzc.zzb();
        this.zzd.zzb();
        zzaok r0 = this.zzi;
        if (r0 == null) goto L6;
        r0.zzc();
        return;
    }
}
