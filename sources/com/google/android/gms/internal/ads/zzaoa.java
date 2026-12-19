package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaoa implements zzaoc {
    private final zzfu zza;
    private final AtomicInteger zzb;

    @Nullable
    private final String zzc;
    private final int zzd;
    private String zze;
    private zzafa zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private long zzj;
    private zzan zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private long zzp;

    public zzaoa(@Nullable String r3, int r4, int r5) {
        this.zza = new zzfu(new byte[r5]);
        this.zzg = 0;
        this.zzp = -9223372036854775807L;
        this.zzb = new AtomicInteger();
        this.zzn = -1;
        this.zzo = -1;
        this.zzc = r3;
        this.zzd = r4;
    }

    @RequiresNonNull
    private final void zzf(zzadq r5) {
        int r0 = r5.zzb;
        if (r0 == (-2147483647)) goto L21;
        int r1 = r5.zzc;
        if (r1 == (-1)) goto L23;
        zzan r2 = this.zzk;
        if (r2 != null) goto L10;
    L15:
        zzan r3 = this.zzk;
        if (r3 != null) goto L18;
        zzal r4 = new zzal();
    L19:
        r4.zzK(this.zze);
        r4.zzX(r5.zza);
        r4.zzy(r5.zzc);
        r4.zzY(r5.zzb);
        r4.zzO(this.zzc);
        r4.zzV(this.zzd);
        zzan r6 = r4.zzad();
        this.zzk = r6;
        this.zzf.zzl(r6);
        return;
    L18:
        r4 = r3.zzb();
        goto L19
    L10:
        if (r1 != r2.zzA) goto L15;
        if (r0 != r2.zzB) goto L15;
        if (zzgd.zzG(r5.zza, r2.zzn) == false) goto L15;
        return;
    L23:
        return;
    }

    private final boolean zzg(zzfu r3, byte[] r4, int r5) {
        int r0 = Math.min(r3.zzb(), r5 - this.zzh);
        r3.zzG(r4, this.zzh, r0);
        int r6 = this.zzh + r0;
        this.zzh = r6;
        if (r6 != r5) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu r17) throws zzch {
        zzeq.zzb(this.zzf);
    L4:
        if (r17.zzb() <= 0) goto L121;
        int r2 = this.zzg;
        if (r2 != 0) goto L8;
    L81:
        if (r17.zzb() <= 0) goto L4;
        int r3 = this.zzi << 8;
        this.zzi = r3;
        int r4 = r3 | r17.zzm();
        this.zzi = r4;
        int r6 = zzadr.zza;
        if (r4 != 2147385345) goto L85;
    L110:
        int r5 = 1;
    L111:
        this.zzm = r5;
        if (r5 == 0) goto L81;
        byte[] r7 = this.zza.zzM();
        int r8 = this.zzi;
        r7[0] = (byte) ((r8 >> 24) & 255);
        r7[1] = (byte) ((r8 >> 16) & 255);
        r7[2] = (byte) ((r8 >> 8) & 255);
        r7[3] = (byte) (r8 & 255);
        this.zzh = 4;
        this.zzi = 0;
        if (r5 == 3) goto L120;
        if (r5 == 4) goto L120;
        if (r5 == 1) goto L118;
        this.zzg = 2;
        goto L4
    L118:
        this.zzg = 1;
    L120:
        this.zzg = 4;
        goto L4
    L85:
        if (r4 == (-25230976)) goto L110;
        if (r4 == 536864768) goto L110;
        if (r4 == (-14745368)) goto L110;
        if (r4 != 1683496997) goto L94;
    L109:
        r5 = 2;
        goto L111
    L94:
        if (r4 == 622876772) goto L109;
        if (r4 != 1078008818) goto L99;
    L108:
        r5 = 3;
        goto L111
    L99:
        if (r4 == (-233094848)) goto L108;
        if (r4 != 1908687592) goto L104;
    L107:
        r5 = 4;
        goto L111
    L104:
        if (r4 == (-398277519)) goto L107;
        r5 = 0;
        goto L111
    L8:
        if (r2 != 1) goto L9;
        if (zzg(r17, this.zza.zzM(), 18) == false) goto L4;
        byte[] r9 = this.zza.zzM();
        if (this.zzk != null) goto L57;
        zzan r12 = zzadr.zzc(r9, this.zze, this.zzc, this.zzd, null);
        this.zzk = r12;
        this.zzf.zzl(r12);
    L57:
        int r13 = zzadr.zza;
        byte r14 = r9[0];
        if (r14 == (-2)) goto L65;
        if (r14 == (-1)) goto L63;
        if (r14 == 31) goto L62;
        int r10 = (r9[5] & 3) << 12;
        int r11 = (r9[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4;
        byte r15 = r9[7];
    L66:
        int r16 = ((r10 | r11) | ((r15 & 240) >> 4)) + 1;
        boolean r18 = false;
    L67:
        if (r18 == false) goto L69;
        r16 = (r16 * 16) / 14;
    L69:
        this.zzl = r16;
        if (r14 == (-2)) goto L77;
        if (r14 == (-1)) goto L75;
        if (r14 == 31) goto L74;
        int r19 = (r9[4] & 1) << 6;
        byte r20 = r9[5];
    L78:
        int r21 = r20 & 252;
    L79:
        this.zzj = zzgea.zzb(zzgd.zzs((((r21 >> 2) | r19) + 1) * 32, this.zzk.zzB));
        this.zza.zzK(0);
        zzafa r22 = this.zzf;
        zzfu r23 = this.zza;
        int r24 = 18;
    L48:
        r22.zzq(r23, r24);
        this.zzg = 6;
        goto L4
    L74:
        r19 = (r9[5] & 7) << 4;
        byte r25 = r9[6];
    L76:
        r21 = r25 & 60;
        goto L79
    L75:
        r19 = (r9[4] & 7) << 4;
        r25 = r9[7];
        goto L76
    L77:
        r19 = (r9[5] & 1) << 6;
        r20 = r9[4];
        goto L78
    L62:
        int r26 = ((r9[8] & 60) >> 2) | (((3 & r9[6]) << 12) | ((r9[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4));
    L64:
        r16 = r26 + 1;
        r18 = true;
        goto L67
    L63:
        r26 = (((r9[7] & 3) << 12) | ((r9[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4)) | ((r9[9] & 60) >> 2);
        goto L64
    L65:
        r10 = (r9[4] & 3) << 12;
        r11 = (r9[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4;
        r15 = r9[6];
        goto L66
    L9:
        if (r2 != 2) goto L10;
        if (zzg(r17, this.zza.zzM(), 7) == false) goto L4;
        this.zzn = zzadr.zza(this.zza.zzM());
        this.zzg = 3;
        goto L4
    L10:
        long r110 = 0;
        if (r2 != 3) goto L12;
        if (zzg(r17, this.zza.zzM(), this.zzn) == false) goto L4;
        zzadq r27 = zzadr.zzd(this.zza.zzM());
        zzf(r27);
        this.zzl = r27.zzd;
        long r28 = r27.zze;
        if (r28 == (-9223372036854775807L)) goto L47;
        r110 = r28;
    L47:
        this.zzj = r110;
        this.zza.zzK(0);
        r22 = this.zzf;
        r23 = this.zza;
        r24 = this.zzn;
        goto L48
    L12:
        if (r2 != 4) goto L13;
        if (zzg(r17, this.zza.zzM(), 6) == false) goto L4;
        int r29 = zzadr.zzb(this.zza.zzM());
        this.zzo = r29;
        int r30 = this.zzh;
        if (r30 <= r29) goto L40;
        int r31 = r30 - r29;
        this.zzh = r30 - r31;
        r17.zzK(r17.zzd() - r31);
    L40:
        this.zzg = 5;
        goto L4
    L13:
        if (r2 != 5) goto L14;
        if (zzg(r17, this.zza.zzM(), this.zzo) == false) goto L4;
        zzfu r32 = this.zza;
        zzadq r33 = zzadr.zze(r32.zzM(), this.zzb);
        if (this.zzm != 3) goto L30;
        zzf(r33);
    L30:
        this.zzl = r33.zzd;
        long r34 = r33.zze;
        if (r34 == (-9223372036854775807L)) goto L34;
        r110 = r34;
    L34:
        this.zzj = r110;
        this.zza.zzK(0);
        r22 = this.zzf;
        r23 = this.zza;
        r24 = this.zzo;
        goto L48
    L14:
        int r35 = Math.min(r17.zzb(), this.zzl - this.zzh);
        this.zzf.zzq(r17, r35);
        int r36 = this.zzh + r35;
        this.zzh = r36;
        if (r36 != this.zzl) goto L4;
        if (this.zzp == (-9223372036854775807L)) goto L19;
        boolean r37 = true;
    L20:
        zzeq.zzf(r37);
        zzafa r38 = this.zzf;
        long r111 = this.zzp;
        if (this.zzm != 4) goto L23;
        int r112 = 0;
    L24:
        r38.zzs(r111, r112, this.zzl, 0, null);
        this.zzp += this.zzj;
        this.zzg = 0;
        goto L4
    L23:
        r112 = 1;
        goto L24
    L19:
        r37 = false;
        goto L20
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
        this.zzp = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zze() {
        this.zzg = 0;
        this.zzh = 0;
        this.zzi = 0;
        this.zzp = -9223372036854775807L;
        this.zzb.set(0);
    }
}
