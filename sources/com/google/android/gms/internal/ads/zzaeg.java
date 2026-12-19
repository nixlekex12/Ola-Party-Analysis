package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaeg {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final long zzj;

    @Nullable
    public final zzaef zzk;

    @Nullable
    private final zzcd zzl;

    private zzaeg(int r1, int r2, int r3, int r4, int r5, int r6, int r7, long r8, @Nullable zzaef r10, @Nullable zzcd r11) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = zzi(r5);
        this.zzg = r6;
        this.zzh = r7;
        this.zzi = zzh(r7);
        this.zzj = r8;
        this.zzk = r10;
        this.zzl = r11;
    }

    public zzaeg(byte[] r7, int r8) {
        zzft r0 = new zzft(r7, r7.length);
        r0.zzk(r8 * 8);
        this.zza = r0.zzd(16);
        this.zzb = r0.zzd(16);
        this.zzc = r0.zzd(24);
        this.zzd = r0.zzd(24);
        int r9 = r0.zzd(20);
        this.zze = r9;
        this.zzf = zzi(r9);
        this.zzg = r0.zzd(3) + 1;
        int r10 = r0.zzd(5) + 1;
        this.zzh = r10;
        this.zzi = zzh(r10);
        int r11 = r0.zzd(4);
        int r1 = r0.zzd(32);
        int r2 = zzgd.zza;
        this.zzj = ((((long) r11) & 4294967295L) << 32) | (((long) r1) & 4294967295L);
        this.zzk = null;
        this.zzl = null;
    }

    private static int zzh(int r1) {
        if (r1 != 8) goto L5;
        return 1;
    L5:
        if (r1 != 12) goto L7;
        return 2;
    L7:
        if (r1 != 16) goto L9;
        return 4;
    L9:
        if (r1 != 20) goto L11;
        return 5;
    L11:
        if (r1 == 24) goto L14;
        return -1;
    L14:
        return 6;
    }

    private static int zzi(int r0) {
        switch(r0) {
            case 8000: goto L25;
            case 16000: goto L23;
            case 22050: goto L21;
            case 24000: goto L19;
            case 32000: goto L17;
            case 44100: goto L15;
            case 48000: goto L13;
            case 88200: goto L11;
            case 96000: goto L9;
            case 176400: goto L7;
            case 192000: goto L5;
            default: goto L3;
        };
    L3:
        return -1;
    L5:
        return 3;
    L7:
        return 2;
    L9:
        return 11;
    L11:
        return 1;
    L13:
        return 10;
    L15:
        return 9;
    L17:
        return 8;
    L19:
        return 7;
    L21:
        return 6;
    L23:
        return 5;
    L25:
        return 4;
    }

    public final long zza() {
        long r0 = this.zzj;
        if (r0 != 0) goto L7;
        return -9223372036854775807L;
    L7:
        return (r0 * 1000000) / ((long) this.zze);
    }

    public final long zzb(long r5) {
        return Math.max(0, Math.min((r5 * ((long) this.zze)) / 1000000, this.zzj - 1));
    }

    public final zzan zzc(byte[] r3, @Nullable zzcd r4) {
        r3[4] = -128;
        zzcd r5 = zzd(r4);
        zzal r0 = new zzal();
        r0.zzX("audio/flac");
        int r1 = this.zzd;
        if (r1 > 0) goto L5;
        r1 = -1;
    L5:
        r0.zzP(r1);
        r0.zzy(this.zzg);
        r0.zzY(this.zze);
        r0.zzR(zzgd.zzl(this.zzh));
        r0.zzL(Collections.singletonList(r3));
        r0.zzQ(r5);
        return r0.zzad();
    }

    @Nullable
    public final zzcd zzd(@Nullable zzcd r2) {
        zzcd r0 = this.zzl;
        if (r0 != null) goto L6;
        return r2;
    L6:
        return r0.zzd(r2);
    }

    public final zzaeg zze(List r14) {
        zzcd r12 = zzd(new zzcd(r14));
        return new zzaeg(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzg, this.zzh, this.zzj, this.zzk, r12);
    }

    public final zzaeg zzf(@Nullable zzaef r14) {
        zzcd r11 = this.zzl;
        return new zzaeg(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzg, this.zzh, this.zzj, r14, r11);
    }

    public final zzaeg zzg(List r13) {
        zzcd r11 = zzd(zzafg.zzb(r13));
        return new zzaeg(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzg, this.zzh, this.zzj, this.zzk, r11);
    }
}
