package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzakw implements zzald {
    private final zzalc zza;
    private final long zzb;
    private final long zzc;
    private final zzali zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    public zzakw(zzali r5, long r6, long r8, long r10, long r12, boolean r14) {
        if (r6 >= 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        zzeq.zzd(r1);
        this.zzd = r5;
        this.zzb = r6;
        this.zzc = r8;
        if (r10 == (r8 - r6)) goto L13;
        if (r14 == true) goto L13;
        this.zze = 0;
    L14:
        this.zza = new zzalc();
        return;
    L13:
        this.zzf = r12;
        this.zze = 4;
        goto L14
    L5:
        if (r8 <= r6) goto L7;
        r1 = true;
        goto L8
    }

    static /* bridge */ /* synthetic */ long zza(zzakw r2) {
        return r2.zzc;
    }

    static /* bridge */ /* synthetic */ long zzb(zzakw r2) {
        return r2.zzb;
    }

    static /* bridge */ /* synthetic */ long zzc(zzakw r2) {
        return r2.zzf;
    }

    static /* bridge */ /* synthetic */ zzali zzf(zzakw r0) {
        return r0.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzald
    public final long zzd(zzadv r22) throws IOException {
        int r2 = this.zze;
        if (r2 == 0) goto L44;
        if (r2 != 1) goto L6;
    L47:
        this.zza.zza();
        if (this.zza.zzc(r22, -1) == false) goto L63;
        this.zza.zzb(r22, false);
        zzalc r3 = this.zza;
        ((zzadi) r22).zzo(r3.zzd + r3.zze, false);
    L50:
        long r4 = this.zza.zzb;
        zzalc r5 = this.zza;
        if ((r5.zza & 4) == 4) goto L60;
        if (r5.zzc(r22, -1) == false) goto L60;
        if (r22.zzf() >= this.zzc) goto L60;
        if (this.zza.zzb(r22, true) == false) goto L60;
        zzalc r6 = this.zza;
        if (zzady.zze(r22, r6.zzd + r6.zze) == true) goto L50;
    L60:
        this.zzf = r4;
        this.zze = 4;
        return this.zzg;
    L63:
        throw new EOFException();
    L6:
        if (r2 == 2) goto L9;
        if (r2 == 3) goto L39;
        return -1;
    L39:
        this.zza.zzc(r22, -1);
        this.zza.zzb(r22, false);
        zzalc r7 = this.zza;
        if (r7.zzb > this.zzh) goto L41;
        ((zzadi) r22).zzo(r7.zzd + r7.zze, false);
        this.zzi = r22.zzf();
        this.zzk = this.zza.zzb;
        goto L39
    L41:
        r22.zzj();
        this.zze = 4;
        return -(this.zzk + 2);
    L9:
        long r8 = this.zzi;
        long r11 = this.zzj;
        if (r8 != r11) goto L12;
    L11:
        long r12 = -1;
    L36:
        if (r12 == (-1)) goto L38;
        return r12;
    L38:
        this.zze = 3;
        goto L39
    L12:
        long r9 = r22.zzf();
        if (this.zza.zzc(r22, r11) == true) goto L19;
        r12 = this.zzi;
        if (r12 != r9) goto L36;
        throw new IOException("No ogg page can be found.");
    L19:
        this.zza.zzb(r22, false);
        r22.zzj();
        long r13 = this.zzh;
        zzalc r14 = this.zza;
        long r15 = r14.zzb;
        long r16 = r13 - r15;
        int r10 = r14.zzd + r14.zze;
        if (r16 >= 0) goto L22;
    L24:
        if (r16 >= 0) goto L26;
        this.zzj = r9;
        this.zzl = r15;
    L27:
        long r17 = this.zzj;
        long r18 = this.zzi;
        long r19 = r17 - r18;
        if (r19 >= 100000) goto L30;
        this.zzj = r18;
        r12 = r18;
        goto L36
    L30:
        long r20 = r10;
        if (r16 > 0) goto L33;
        long r21 = 2;
    L34:
        r12 = Math.max(r18, Math.min((r22.zzf() - (r20 * r21)) + ((r16 * r19) / (this.zzl - this.zzk)), r17 - 1));
        goto L36
    L33:
        r21 = 1;
        goto L34
    L26:
        this.zzi = r22.zzf() + ((long) r10);
        this.zzk = r15;
        goto L27
    L22:
        if (r16 >= 72000) goto L24;
    L44:
        long r23 = r22.zzf();
        this.zzg = r23;
        this.zze = 1;
        long r24 = this.zzc - 65307;
        if (r24 <= r23) goto L47;
        return r24;
    }

    @Override // com.google.android.gms.internal.ads.zzald
    @Nullable
    public final /* bridge */ /* synthetic */ zzaet zze() {
        zzaku r2 = null;
        if (this.zzf != 0) goto L5;
        return null;
    L5:
        return new zzakv(this, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzald
    public final void zzg(long r5) {
        this.zzh = Math.max(0, Math.min(r5, this.zzf - 1));
        this.zze = 2;
        this.zzi = this.zzb;
        this.zzj = this.zzc;
        this.zzk = 0;
        this.zzl = this.zzf;
    }
}
