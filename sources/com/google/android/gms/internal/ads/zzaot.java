package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaot implements zzapp {
    private final zzaoc zza;
    private final zzft zzb;
    private int zzc;
    private int zzd;
    private zzgb zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    public zzaot(zzaoc r3) {
        this.zza = r3;
        this.zzb = new zzft(new byte[10], 10);
        this.zzc = 0;
    }

    private final void zzd(int r1) {
        this.zzc = r1;
        this.zzd = 0;
    }

    private final boolean zze(zzfu r4, @Nullable byte[] r5, int r6) {
        int r0 = Math.min(r4.zzb(), r6 - this.zzd);
        if (r0 > 0) goto L5;
        return true;
    L5:
        if (r5 != null) goto L7;
        r4.zzL(r0);
    L8:
        int r7 = this.zzd + r0;
        this.zzd = r7;
        if (r7 != r6) goto L11;
        return true;
    L11:
        return false;
    L7:
        r4.zzG(r5, this.zzd, r0);
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzapp
    public final void zza(zzfu r20, int r21) throws zzch {
        zzeq.zzb(this.zze);
        int r4 = -1;
        int r5 = 2;
        int r6 = 1;
        if ((r21 & 1) == 0) goto L14;
        int r2 = this.zzc;
        if (r2 == 0) goto L13;
        if (r2 == 1) goto L13;
        if (r2 == 2) goto L12;
        int r3 = this.zzj;
        if (r3 == (-1)) goto L11;
        zzfk.zzf("PesReader", "Unexpected start indicator: expected " + r3 + " more bytes");
    L11:
        this.zza.zzc();
        goto L13
    L12:
        zzfk.zzf("PesReader", "Unexpected start indicator reading extended header");
    L13:
        zzd(1);
    L14:
        int r7 = r21;
    L16:
        if (r20.zzb() <= 0) goto L70;
        int r8 = this.zzc;
        if (r8 == 0) goto L68;
        int r9 = 0;
        if (r8 == r6) goto L53;
        if (r8 != r5) goto L22;
        if (zze(r20, this.zzb.zza, Math.min(10, this.zzi)) == false) goto L69;
        if (zze(r20, null, this.zzi) == false) goto L69;
        this.zzb.zzk(0);
        if (this.zzf == false) goto L46;
        this.zzb.zzm(4);
        long r11 = this.zzb.zzd(3);
        this.zzb.zzm(r6);
        int r10 = this.zzb.zzd(15) << 15;
        this.zzb.zzm(r6);
        long r14 = this.zzb.zzd(15);
        this.zzb.zzm(r6);
        if (this.zzh == true) goto L45;
        if (this.zzg == false) goto L45;
        this.zzb.zzm(4);
        long r12 = ((long) this.zzb.zzd(3)) << 30;
        this.zzb.zzm(r6);
        int r13 = this.zzb.zzd(15) << 15;
        this.zzb.zzm(r6);
        long r15 = this.zzb.zzd(15);
        this.zzb.zzm(r6);
        this.zze.zzb((r12 | ((long) r13)) | r15);
        this.zzh = true;
    L45:
        long r16 = this.zze.zzb(((r11 << 30) | ((long) r10)) | r14);
    L48:
        if (true == this.zzk) goto L50;
        int r17 = 0;
    L51:
        r7 = r7 | r17;
        this.zza.zzd(r16, r7);
        zzd(3);
        r4 = -1;
        r5 = 2;
        r6 = 1;
        goto L16
    L50:
        r17 = 4;
        goto L51
    L46:
        r16 = -9223372036854775807L;
    L69:
        r5 = 2;
        goto L16
    L22:
        int r18 = r20.zzb();
        int r19 = this.zzj;
        if (r19 == r4) goto L26;
        r9 = r18 - r19;
    L26:
        if (r9 <= 0) goto L28;
        r18 = r18 - r9;
        r20.zzJ(r20.zzd() + r18);
    L28:
        this.zza.zza(r20);
        int r22 = this.zzj;
        if (r22 == r4) goto L69;
        int r23 = r22 - r18;
        this.zzj = r23;
        if (r23 != 0) goto L69;
        this.zza.zzc();
        zzd(r6);
        goto L69
    L53:
        if (zze(r20, this.zzb.zza, 9) == false) goto L66;
        int r24 = 0;
        this.zzb.zzk(0);
        int r25 = this.zzb.zzd(24);
        r6 = 1;
        if (r25 == 1) goto L57;
        zzfk.zzf("PesReader", "Unexpected start code prefix: " + r25);
        r4 = -1;
        this.zzj = -1;
    L65:
        zzd(r24);
        goto L69
    L57:
        this.zzb.zzm(8);
        zzft r26 = this.zzb;
        int r27 = r26.zzd(16);
        r26.zzm(5);
        this.zzk = this.zzb.zzo();
        this.zzb.zzm(2);
        this.zzf = this.zzb.zzo();
        this.zzg = this.zzb.zzo();
        this.zzb.zzm(6);
        int r28 = this.zzb.zzd(8);
        this.zzi = r28;
        if (r27 != 0) goto L62;
        this.zzj = -1;
    L60:
        r4 = -1;
    L61:
        r24 = 2;
        goto L65
    L62:
        int r29 = (r27 - 3) - r28;
        this.zzj = r29;
        if (r29 >= 0) goto L60;
        zzfk.zzf("PesReader", "Found negative packet payload size: " + r29);
        r4 = -1;
        this.zzj = -1;
        goto L61
    L66:
        r4 = -1;
        r6 = 1;
        goto L69
    L68:
        r20.zzL(r20.zzb());
        goto L69
    }

    @Override // com.google.android.gms.internal.ads.zzapp
    public final void zzb(zzgb r1, zzadx r2, zzapo r3) {
        this.zze = r1;
        this.zza.zzb(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzapp
    public final void zzc() {
        this.zzc = 0;
        this.zzd = 0;
        this.zzh = false;
        this.zza.zze();
    }
}
