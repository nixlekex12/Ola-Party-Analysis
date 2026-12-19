package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaga implements zzadu {
    public static final zzaea zza = null;
    private final byte[] zzb;
    private final zzfu zzc;
    private final zzaeb zzd;
    private zzadx zze;
    private zzafa zzf;
    private int zzg;

    @Nullable
    private zzcd zzh;
    private zzaeg zzi;
    private int zzj;
    private int zzk;
    private zzafy zzl;
    private int zzm;
    private long zzn;

    static {
        zza = new zzafz();
    }

    public zzaga() {
        throw null;
    }

    public zzaga(int r3) {
        this.zzb = new byte[42];
        this.zzc = new zzfu(new byte[32768], 0);
        this.zzd = new zzaeb();
        this.zzg = 0;
    }

    private final long zza(zzfu r5, boolean r6) {
        this.zzi.getClass();
        int r0 = r5.zzd();
    L4:
        if (r0 > (r5.zze() - 16)) goto L10;
        r5.zzK(r0);
        if (zzaec.zzc(r5, this.zzi, this.zzk, this.zzd) == true) goto L7;
        r0 = r0 + 1;
    L7:
        r5.zzK(r0);
        return this.zzd.zza;
    L10:
        if (r6 == true) goto L12;
        r5.zzK(r0);
        return -1;
    L12:
        if (r0 > (r5.zze() - this.zzj)) goto L23;
        r5.zzK(r0);
        boolean r7 = zzaec.zzc(r5, this.zzi, this.zzk, this.zzd);     // Catch: IndexOutOfBoundsException -> L16
    L18:
        if (r5.zzd() > r5.zze()) goto L22;
        if (r7 == true) goto L7;
    L22:
        r0 = r0 + 1;
    L16:
        r7 = false;
        goto L18
    L23:
        r5.zzK(r5.zze());
        return -1;
    }

    private final void zzg() {
        long r0 = this.zzn * 1000000;
        zzaeg r2 = this.zzi;
        int r3 = zzgd.zza;
        long r5 = r0 / ((long) r2.zze);
        this.zzf.zzs(r5, 1, this.zzm, 0, null);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r19, zzaeq r20) throws IOException {
        int r2 = this.zzg;
        boolean r3 = true;
        if (r2 != 0) goto L5;
        r19.zzj();
        long r5 = r19.zze();
        zzcd r4 = zzaed.zza(r19, true);
        ((zzadi) r19).zzo((int) (r19.zze() - r5), false);
        this.zzh = r4;
        this.zzg = 1;
        return 0;
    L5:
        if (r2 != 1) goto L7;
        ((zzadi) r19).zzm(this.zzb, 0, 42, false);
        r19.zzj();
        this.zzg = 2;
        return 0;
    L7:
        if (r2 == 2) goto L75;
        if (r2 != 3) goto L10;
        zzaeg r6 = this.zzi;
    L58:
        r19.zzj();
        zzft r7 = new zzft(new byte[4], 4);
        zzadi r8 = (zzadi) r19;
        r8.zzm(r7.zza, 0, 4, false);
        boolean r9 = r7.zzo();
        int r10 = r7.zzd(7);
        int r11 = r7.zzd(24) + 4;
        if (r10 != 0) goto L61;
        byte[] r12 = new byte[38];
        r8.zzn(r12, 0, 38, false);
        r6 = new zzaeg(r12, 4);
    L69:
        int r13 = zzgd.zza;
        this.zzi = r6;
        if (r9 == false) goto L58;
        r6.getClass();
        this.zzj = Math.max(r6.zzc, 6);
        this.zzf.zzl(this.zzi.zzc(this.zzb, this.zzh));
        this.zzg = 4;
        return 0;
    L61:
        if (r6 == null) goto L74;
        if (r10 != 3) goto L64;
        zzfu r14 = new zzfu(r11);
        r8.zzn(r14.zzM(), 0, r11, false);
        r6 = r6.zzf(zzaed.zzb(r14));
        goto L69
    L64:
        if (r10 != 4) goto L66;
        zzfu r15 = new zzfu(r11);
        r8.zzn(r15.zzM(), 0, r11, false);
        r15.zzL(4);
        r6 = r6.zzg(Arrays.asList(zzafg.zzc(r15, false, false).zzb));
        goto L69
    L66:
        if (r10 != 6) goto L68;
        zzfu r16 = new zzfu(r11);
        r8.zzn(r16.zzM(), 0, r11, false);
        r16.zzL(4);
        r6 = r6.zze(zzgbc.zzn(zzagw.zzb(r16)));
        goto L69
    L68:
        r8.zzo(r11, false);
        goto L69
    L74:
        throw new IllegalArgumentException();
    L10:
        if (r2 == 4) goto L42;
        this.zzf.getClass();
        zzaeg r17 = this.zzi;
        r17.getClass();
        zzafy r18 = this.zzl;
        if (r18 == null) goto L17;
        if (r18.zze() == false) goto L17;
        return r18.zza(r19, r20);
    L17:
        if (this.zzn != (-1)) goto L19;
        this.zzn = zzaec.zzb(r19, r17);
        return 0;
    L19:
        zzfu r21 = this.zzc;
        int r22 = r21.zze();
        if (r22 >= 32768) goto L30;
        int r1 = r19.zza(r21.zzM(), r22, 32768 - r22);
        if (r1 == (-1)) goto L25;
        r3 = false;
    L25:
        if (r3 == true) goto L28;
        this.zzc.zzJ(r22 + r1);
    L31:
        zzfu r23 = this.zzc;
        int r24 = r23.zzd();
        int r25 = this.zzm;
        int r26 = this.zzj;
        if (r25 >= r26) goto L34;
        r23.zzL(Math.min(r26 - r25, r23.zzb()));
    L34:
        long r27 = zza(this.zzc, r3);
        zzfu r28 = this.zzc;
        int r29 = r28.zzd() - r24;
        r28.zzK(r24);
        zzaey.zzb(this.zzf, this.zzc, r29);
        this.zzm += r29;
        if (r27 == (-1)) goto L37;
        zzg();
        this.zzm = 0;
        this.zzn = r27;
    L37:
        zzfu r30 = this.zzc;
        if (r30.zzb() >= 16) goto L90;
        int r31 = r30.zzb();
        System.arraycopy(r30.zzM(), r30.zzd(), r30.zzM(), 0, r31);
        this.zzc.zzK(0);
        this.zzc.zzJ(r31);
        return 0;
    L90:
        return 0;
    L28:
        if (this.zzc.zzb() != 0) goto L31;
        zzg();
        return -1;
    L30:
        r3 = false;
        goto L31
    L42:
        r19.zzj();
        zzfu r32 = new zzfu(2);
        ((zzadi) r19).zzm(r32.zzM(), 0, 2, false);
        int r33 = r32.zzq();
        int r34 = r33 >> 2;
        r19.zzj();
        if (r34 != 16382) goto L56;
        this.zzk = r33;
        zzadx r35 = this.zze;
        int r36 = zzgd.zza;
        long r110 = r19.zzf();
        long r111 = r19.zzd();
        zzaeg r112 = this.zzi;
        r112.getClass();
        if (r112.zzk == null) goto L48;
        zzaet r37 = new zzaee(r112, r110);
    L53:
        r35.zzO(r37);
        this.zzg = 5;
        return 0;
    L48:
        if (r111 != (-1)) goto L50;
    L52:
        r37 = new zzaes(r112.zza(), 0);
        goto L53
    L50:
        if (r112.zzj <= 0) goto L52;
        zzafy r38 = new zzafy(r112, this.zzk, r110, r111);
        this.zzl = r38;
        r37 = r38.zzb();
        goto L53
    L56:
        throw zzch.zza("First frame does not start with sync code.", null);
    L75:
        zzfu r39 = new zzfu(4);
        ((zzadi) r19).zzn(r39.zzM(), 0, 4, false);
        if (r39.zzu() != 1716281667) goto L80;
        this.zzg = 3;
        return 0;
    L80:
        throw zzch.zza("Failed to read FLAC stream marker.", null);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r3) {
        this.zze = r3;
        this.zzf = r3.zzw(0, 1);
        r3.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r5, long r7) {
        long r1 = 0;
        if (r5 != 0) goto L5;
        this.zzg = 0;
    L9:
        if (r7 == 0) goto L12;
        r1 = -1;
    L12:
        this.zzn = r1;
        this.zzm = 0;
        this.zzc.zzH(0);
        return;
    L5:
        zzafy r6 = this.zzl;
        if (r6 == null) goto L9;
        r6.zzd(r7);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r6) throws IOException {
        zzaed.zza(r6, false);
        zzfu r1 = new zzfu(4);
        zzadi r7 = (zzadi) r6;
        r7.zzm(r1.zzM(), 0, 4, false);
        if (r1.zzu() != 1716281667) goto L6;
        return true;
    L6:
        return false;
    }
}
