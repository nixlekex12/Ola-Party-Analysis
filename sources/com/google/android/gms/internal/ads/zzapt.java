package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
final class zzapt implements zzapu {
    private static final int[] zza = null;
    private static final int[] zzb = null;
    private final zzadx zzc;
    private final zzafa zzd;
    private final zzapx zze;
    private final int zzf;
    private final byte[] zzg;
    private final zzfu zzh;
    private final int zzi;
    private final zzan zzj;
    private int zzk;
    private long zzl;
    private int zzm;
    private long zzn;

    static {
        zza = new int[]{-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
        zzb = new int[]{7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    }

    public zzapt(zzadx r6, zzafa r7, zzapx r8) throws zzch {
        this.zzc = r6;
        this.zzd = r7;
        this.zze = r8;
        int r9 = Math.max(1, r8.zzc / 10);
        this.zzi = r9;
        zzfu r0 = new zzfu(r8.zzf);
        r0.zzk();
        int r1 = r0.zzk();
        this.zzf = r1;
        int r2 = r8.zzb;
        int r3 = r8.zzd;
        int r4 = (((r3 - (r2 * 4)) * 8) / (r8.zze * r2)) + 1;
        if (r1 != r4) goto L7;
        int r10 = zzgd.zza;
        int r11 = ((r9 + r1) - 1) / r1;
        this.zzg = new byte[r3 * r11];
        this.zzh = new zzfu(r11 * ((r1 + r1) * r2));
        int r12 = ((r8.zzc * r8.zzd) * 8) / r1;
        zzal r5 = new zzal();
        r5.zzX("audio/raw");
        r5.zzx(r12);
        r5.zzS(r12);
        r5.zzP((r9 + r9) * r2);
        r5.zzy(r8.zzb);
        r5.zzY(r8.zzc);
        r5.zzR(2);
        this.zzj = r5.zzad();
        return;
    L7:
        throw zzch.zza("Expected frames per block: " + r4 + "; got: " + r1, null);
    }

    private final int zzd(int r2) {
        int r0 = this.zze.zzb;
        return r2 / (r0 + r0);
    }

    private final int zze(int r2) {
        return (r2 + r2) * this.zze.zzb;
    }

    private final void zzf(int r19) {
        long r12 = this.zzl + zzgd.zzt(this.zzn, 1000000, this.zze.zzc, RoundingMode.FLOOR);
        int r1 = zze(r19);
        this.zzd.zzs(r12, 1, r1, this.zzm - r1, null);
        this.zzn += (long) r19;
        this.zzm -= r1;
    }

    @Override // com.google.android.gms.internal.ads.zzapu
    public final void zza(int r9, long r10) {
        this.zzc.zzO(new zzaqa(this.zze, this.zzf, r9, r10));
        this.zzd.zzl(this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzapu
    public final void zzb(long r2) {
        this.zzk = 0;
        this.zzl = r2;
        this.zzm = 0;
        this.zzn = 0;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003c -> B:4:0x0021). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.ads.zzapu
    public final boolean zzc(zzadv r21, long r22) throws IOException {
        int r4 = this.zzi - zzd(this.zzm);
        int r3 = zzgd.zza;
        int r5 = this.zzf;
        int r6 = (((r4 + r5) - 1) / r5) * this.zze.zzd;
        if (r22 != 0) goto L5;
    L4:
        boolean r7 = true;
    L6:
        if (r7 == true) goto L13;
        int r8 = this.zzk;
        if (r8 >= r6) goto L13;
        int r9 = r21.zza(this.zzg, this.zzk, (int) Math.min(r6 - r8, r22));
        if (r9 == (-1)) goto L4;
        this.zzk += r9;
    L13:
        int r1 = this.zzk / this.zze.zzd;
        if (r1 <= 0) goto L36;
        byte[] r2 = this.zzg;
        zzfu r10 = this.zzh;
        int r11 = 0;
    L16:
        if (r11 >= r1) goto L33;
        int r12 = 0;
    L18:
        zzapx r13 = this.zze;
        int r14 = r13.zzb;
        if (r12 >= r14) goto L32;
        byte[] r15 = r10.zzM();
        int r16 = r13.zzd;
        int r17 = r11 * r16;
        int r18 = (r16 / r14) - 4;
        int r19 = r17 + (r12 * 4);
        int r110 = r2[r19 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r111 = r2[r19] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r112 = Math.min(r2[r19 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, 88);
        int r113 = zzb[r112];
        int r20 = ((this.zzf * r11) * r14) + r12;
        int r114 = (short) ((r110 << 8) | r111);
        int r23 = r20 + r20;
        r15[r23] = (byte) (r114 & 255);
        r15[r23 + 1] = (byte) (r114 >> 8);
        int r24 = 0;
    L22:
        if (r24 >= (r18 + r18)) goto L31;
        int r115 = r2[(((r14 * 4) + r19) + (((r24 / 8) * r14) * 4)) + ((r24 / 2) % 4)] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if ((r24 % 2) != 0) goto L26;
        int r116 = r115 & 15;
    L27:
        int r117 = r116 & 7;
        byte[] r118 = r2;
        int r25 = (((r117 + r117) + 1) * r113) >> 3;
        if ((r116 & 8) == 0) goto L30;
        r25 = -r25;
    L30:
        r114 = Math.max(-32768, Math.min(r114 + r25, 32767));
        r23 = r23 + (r14 + r14);
        r15[r23] = (byte) (r114 & 255);
        r15[r23 + 1] = (byte) (r114 >> 8);
        r112 = Math.max(0, Math.min(r112 + zza[r116], 88));
        r113 = zzb[r112];
        r24 = r24 + 1;
        r18 = r18;
        r2 = r118;
        goto L22
    L26:
        r116 = r115 >> 4;
        goto L27
    L31:
        r12 = r12 + 1;
        goto L18
    L32:
        r11 = r11 + 1;
        goto L16
    L33:
        int r26 = zze(this.zzf * r1);
        r10.zzK(0);
        r10.zzJ(r26);
        this.zzk -= r1 * this.zze.zzd;
        zzfu r27 = this.zzh;
        zzafa r28 = this.zzd;
        int r29 = r27.zze();
        zzaey.zzb(r28, r27, r29);
        int r30 = this.zzm + r29;
        this.zzm = r30;
        int r31 = zzd(r30);
        int r32 = this.zzi;
        if (r31 < r32) goto L36;
        zzf(r32);
    L36:
        if (r7 == false) goto L40;
        int r33 = zzd(this.zzm);
        if (r33 <= 0) goto L40;
        zzf(r33);
    L40:
        return r7;
    L5:
        r7 = false;
        goto L6
    }
}
