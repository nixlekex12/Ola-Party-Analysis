package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzakc {
    public final zzafa zza;
    public final zzakr zzb;
    public final zzfu zzc;
    public zzaks zzd;
    public zzajy zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    private final zzfu zzj;
    private final zzfu zzk;
    private boolean zzl;

    public zzakc(zzafa r2, zzaks r3, zzajy r4) {
        this.zza = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzb = new zzakr();
        this.zzc = new zzfu();
        this.zzj = new zzfu(1);
        this.zzk = new zzfu();
        zzh(r3, r4);
    }

    static /* bridge */ /* synthetic */ void zzg(zzakc r0, boolean r1) {
        r0.zzl = true;
    }

    static /* bridge */ /* synthetic */ boolean zzj(zzakc r0) {
        return r0.zzl;
    }

    public final int zza() {
        if (this.zzl == true) goto L6;
        int r0 = this.zzd.zzg[this.zzf];
    L10:
        if (zzf() != null) goto L12;
        return r0;
    L12:
        return r0 | 1073741824;
    L6:
        if (this.zzb.zzj[this.zzf] == false) goto L8;
        r0 = 1;
        goto L10
    L8:
        r0 = 0;
        goto L10
    }

    public final int zzb() {
        if (this.zzl == true) goto L6;
        return this.zzd.zzd[this.zzf];
    L6:
        return this.zzb.zzh[this.zzf];
    }

    public final int zzc(int r10, int r11) {
        zzakq r0 = zzf();
        if (r0 != null) goto L5;
        return 0;
    L5:
        int r2 = r0.zzd;
        if (r2 == 0) goto L8;
        zzfu r1 = this.zzb.zzn;
    L9:
        boolean r3 = this.zzb.zzb(this.zzf);
        if (r3 == true) goto L14;
        if (r11 != 0) goto L14;
        boolean r5 = false;
    L15:
        zzfu r6 = this.zzj;
        if (true == r5) goto L18;
        int r7 = 0;
    L19:
        r6.zzM()[0] = (byte) (r7 | r2);
        r6.zzK(0);
        this.zza.zzr(this.zzj, 1, 1);
        this.zza.zzr(r1, r2, 1);
        if (r5 == true) goto L24;
        return r2 + 1;
    L24:
        if (r3 == true) goto L27;
        this.zzc.zzH(8);
        zzfu r4 = this.zzc;
        byte[] r8 = r4.zzM();
        r8[0] = 0;
        r8[1] = 1;
        r8[2] = 0;
        r8[3] = (byte) r11;
        r8[4] = (byte) ((r10 >> 24) & 255);
        r8[5] = (byte) ((r10 >> 16) & 255);
        r8[6] = (byte) ((r10 >> 8) & 255);
        r8[7] = (byte) (r10 & 255);
        this.zza.zzr(r4, 8, 1);
        return r2 + 9;
    L27:
        int r9 = r2 + 1;
        zzfu r12 = this.zzb.zzn;
        int r13 = r12.zzq();
        r12.zzL(-2);
        int r14 = (r13 * 6) + 2;
        if (r11 == 0) goto L30;
        this.zzc.zzH(r14);
        byte[] r15 = this.zzc.zzM();
        r12.zzG(r15, 0, r14);
        int r16 = (((r15[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r15[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) + r11;
        r15[2] = (byte) ((r16 >> 8) & 255);
        r15[3] = (byte) (r16 & 255);
        r12 = this.zzc;
    L30:
        this.zza.zzr(r12, r14, 1);
        return r9 + r14;
    L18:
        r7 = TJ.FLAG_FORCESSE3;
    L14:
        r5 = true;
        goto L15
    L8:
        byte[] r17 = r0.zze;
        int r18 = zzgd.zza;
        zzfu r19 = this.zzk;
        int r20 = r17.length;
        r19.zzI(r17, r20);
        r1 = this.zzk;
        r2 = r20;
        goto L9
    }

    public final long zzd() {
        if (this.zzl == true) goto L6;
        return this.zzd.zzc[this.zzf];
    L6:
        return this.zzb.zzf[this.zzh];
    }

    public final long zze() {
        if (this.zzl == false) goto L7;
        zzakr r0 = this.zzb;
        int r1 = this.zzf;
        return r0.zzi[r1];
    L7:
        return this.zzd.zzf[this.zzf];
    }

    @Nullable
    public final zzakq zzf() {
        if (this.zzl == true) goto L5;
        return null;
    L5:
        zzakr r0 = this.zzb;
        zzajy r2 = r0.zza;
        int r3 = zzgd.zza;
        int r4 = r2.zza;
        zzakq r1 = r0.zzm;
        if (r1 != null) goto L9;
        r1 = this.zzd.zza.zza(r4);
    L9:
        if (r1 != null) goto L11;
    L13:
        return null;
    L11:
        if (r1.zza == false) goto L13;
        return r1;
    }

    public final void zzh(zzaks r1, zzajy r2) {
        this.zzd = r1;
        this.zze = r2;
        zzan r3 = r1.zza.zzf;
        this.zza.zzl(r3);
        zzi();
    }

    public final void zzi() {
        zzakr r0 = this.zzb;
        r0.zzd = 0;
        r0.zzp = 0;
        r0.zzq = false;
        r0.zzk = false;
        r0.zzo = false;
        r0.zzm = null;
        this.zzf = 0;
        this.zzh = 0;
        this.zzg = 0;
        this.zzi = 0;
        this.zzl = false;
    }

    public final boolean zzk() {
        this.zzf++;
        if (this.zzl == true) goto L5;
        return false;
    L5:
        int r0 = this.zzg + 1;
        this.zzg = r0;
        int[] r3 = this.zzb.zzg;
        int r4 = this.zzh;
        if (r0 != r3[r4]) goto L9;
        this.zzh = r4 + 1;
        this.zzg = 0;
        return false;
    L9:
        return true;
    }
}
