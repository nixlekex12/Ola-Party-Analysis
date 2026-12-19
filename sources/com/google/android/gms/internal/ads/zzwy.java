package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzwy {
    private final zzfu zza;
    private zzwx zzb;
    private zzwx zzc;
    private zzwx zzd;
    private long zze;
    private final zzzv zzf;

    public zzwy(zzzv r4) {
        this.zzf = r4;
        this.zza = new zzfu(32);
        zzwx r5 = new zzwx(0, 65536);
        this.zzb = r5;
        this.zzc = r5;
        this.zzd = r5;
    }

    private final int zzi(int r7) {
        zzwx r0 = this.zzd;
        if (r0.zzc != null) goto L6;
        zzzo r1 = this.zzf.zzb();
        zzwx r2 = new zzwx(this.zzd.zzb, 65536);
        r0.zzc = r1;
        r0.zzd = r2;
    L6:
        return Math.min(r7, (int) (this.zzd.zzb - this.zze));
    }

    private static zzwx zzj(zzwx r3, long r4) {
    L3:
        if (r4 < r3.zzb) goto L5;
        r3 = r3.zzd;
        goto L3
    L5:
        return r3;
    }

    private static zzwx zzk(zzwx r3, long r4, ByteBuffer r6, int r7) {
        zzwx r5 = zzj(r3, r4);
    L3:
        if (r7 <= 0) goto L7;
        int r0 = Math.min(r7, (int) (r5.zzb - r4));
        r6.put(r5.zzc.zza, r5.zza(r4), r0);
        r7 = r7 - r0;
        r4 = r4 + ((long) r0);
        if (r4 != r5.zzb) goto L3;
        r5 = r5.zzd;
        goto L3
    L7:
        return r5;
    }

    private static zzwx zzl(zzwx r5, long r6, byte[] r8, int r9) {
        zzwx r7 = zzj(r5, r6);
        int r0 = r9;
    L3:
        if (r0 <= 0) goto L7;
        int r1 = Math.min(r0, (int) (r7.zzb - r6));
        System.arraycopy(r7.zzc.zza, r7.zza(r6), r8, r9 - r0, r1);
        r0 = r0 - r1;
        r6 = r6 + ((long) r1);
        if (r6 != r7.zzb) goto L3;
        r7 = r7.zzd;
        goto L3
    L7:
        return r7;
    }

    private static zzwx zzm(zzwx r19, zzin r20, zzxa r21, zzfu r22) {
        if (r20.zzk() == false) goto L32;
        long r3 = r21.zzb;
        r22.zzH(1);
        zzwx r6 = zzl(r19, r3, r22.zzM(), 1);
        long r4 = r3 + 1;
        int r8 = 0;
        byte r7 = r22.zzM()[0];
        int r9 = r7 & 128;
        int r10 = r7 & 127;
        zzik r11 = r20.zzb;
        byte[] r12 = r11.zza;
        if (r12 != null) goto L7;
        r11.zza = new byte[16];
    L8:
        if (r9 == 0) goto L10;
        boolean r13 = true;
    L11:
        zzwx r14 = zzl(r6, r4, r11.zza, r10);
        long r5 = r4 + ((long) r10);
        if (r13 == false) goto L14;
        r22.zzH(2);
        r14 = zzl(r14, r5, r22.zzM(), 2);
        r5 = r5 + 2;
        int r15 = r22.zzq();
    L15:
        int[] r16 = r11.zzd;
        if (r16 != null) goto L18;
    L19:
        r16 = new int[r15];
    L20:
        int[] r17 = r16;
        int[] r18 = r11.zze;
        if (r18 != null) goto L23;
    L24:
        r18 = new int[r15];
    L25:
        int[] r110 = r18;
        if (r13 == false) goto L30;
        int r23 = r15 * 6;
        r22.zzH(r23);
        r14 = zzl(r14, r5, r22.zzM(), r23);
        r5 = r5 + ((long) r23);
        r22.zzK(0);
    L28:
        if (r8 >= r15) goto L31;
        r17[r8] = r22.zzq();
        r110[r8] = r22.zzp();
        r8 = r8 + 1;
    L31:
        zzaez r24 = r21.zzc;
        int r25 = zzgd.zza;
        r11.zzc(r15, r17, r110, r24.zzb, r11.zza, r24.zza, r24.zzc, r24.zzd);
        long r26 = r21.zzb;
        int r27 = (int) (r5 - r26);
        r21.zzb = r26 + ((long) r27);
        r21.zza -= r27;
    L34:
        if (r20.zze() == false) goto L43;
        r22.zzH(4);
        zzwx r28 = zzl(r14, r21.zzb, r22.zzM(), 4);
        int r2 = r22.zzp();
        r21.zzb += 4;
        r21.zza -= 4;
        r20.zzi(r2);
        zzwx r29 = zzk(r28, r21.zzb, r20.zzc, r2);
        r21.zzb += (long) r2;
        int r30 = r21.zza - r2;
        r21.zza = r30;
        ByteBuffer r31 = r20.zzf;
        if (r31 != null) goto L38;
    L41:
        r20.zzf = ByteBuffer.allocate(r30);
    L46:
        return zzk(r29, r21.zzb, r20.zzf, r21.zza);
    L38:
        if (r31.capacity() < r30) goto L41;
        r20.zzf.clear();
        goto L46
    L43:
        r20.zzi(r21.zza);
        return zzk(r14, r21.zzb, r20.zzc, r21.zza);
    L30:
        r17[0] = 0;
        r110[0] = r21.zza - ((int) (r5 - r21.zzb));
        goto L31
    L23:
        if (r18.length >= r15) goto L25;
    L18:
        if (r16.length >= r15) goto L20;
    L14:
        r15 = 1;
        goto L15
    L10:
        r13 = false;
        goto L11
    L7:
        Arrays.fill(r12, (byte) 0);
        goto L8
    L32:
        r14 = r19;
        goto L34
    }

    private final void zzn(int r6) {
        long r0 = this.zze + ((long) r6);
        this.zze = r0;
        zzwx r7 = this.zzd;
        if (r0 != r7.zzb) goto L6;
        this.zzd = r7.zzd;
        return;
    }

    public final int zza(zzu r5, int r6, boolean r7) throws IOException {
        int r8 = zzi(r6);
        zzwx r0 = this.zzd;
        int r9 = r5.zza(r0.zzc.zza, r0.zza(this.zze), r8);
        if (r9 != (-1)) goto L8;
        if (r7 == false) goto L7;
        return -1;
    L7:
        throw new EOFException();
    L8:
        zzn(r9);
        return r9;
    }

    public final long zzb() {
        return this.zze;
    }

    public final void zzc(long r5) {
        if (r5 == (-1)) goto L12;
    L4:
        zzwx r0 = this.zzb;
        if (r5 < r0.zzb) goto L8;
        this.zzf.zzc(r0.zzc);
        this.zzb = this.zzb.zzb();
        goto L4
    L8:
        if (this.zzc.zza >= r0.zza) goto L13;
        this.zzc = r0;
        return;
    L13:
        return;
    }

    public final void zzd(zzin r3, zzxa r4) {
        zzfu r0 = this.zza;
        zzm(this.zzc, r3, r4, r0);
    }

    public final void zze(zzin r3, zzxa r4) {
        zzfu r0 = this.zza;
        this.zzc = zzm(this.zzc, r3, r4, r0);
    }

    public final void zzf() {
        zzwx r0 = this.zzb;
        if (r0.zzc == null) goto L5;
        this.zzf.zzd(r0);
        r0.zzb();
    L5:
        this.zzb.zze(0, 65536);
        zzwx r1 = this.zzb;
        this.zzc = r1;
        this.zzd = r1;
        this.zze = 0;
        this.zzf.zzg();
    }

    public final void zzg() {
        this.zzc = this.zzb;
    }

    public final void zzh(zzfu r6, int r7) {
    L2:
        if (r7 <= 0) goto L4;
        int r0 = zzi(r7);
        zzwx r1 = this.zzd;
        r6.zzG(r1.zzc.zza, r1.zza(this.zze), r0);
        r7 = r7 - r0;
        zzn(r0);
        goto L2
    }
}
