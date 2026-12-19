package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzadi implements zzadv {
    private final byte[] zza;
    private final zzu zzb;
    private final long zzc;
    private long zzd;
    private byte[] zze;
    private int zzf;
    private int zzg;

    static {
        zzbv.zzb("media3.extractor");
    }

    public zzadi(zzu r1, long r2, long r4) {
        this.zzb = r1;
        this.zzd = r2;
        this.zzc = r4;
        this.zze = new byte[65536];
        this.zza = new byte[4096];
    }

    private final int zzp(byte[] r3, int r4, int r5) {
        int r0 = this.zzg;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r6 = Math.min(r0, r5);
        System.arraycopy(this.zze, 0, r3, r4, r6);
        zzu(r6);
        return r6;
    }

    private final int zzq(byte[] r2, int r3, int r4, int r5, boolean r6) throws IOException {
        if (Thread.interrupted() == true) goto L14;
        int r7 = this.zzb.zza(r2, r3 + r5, r4 - r5);
        if (r7 != (-1)) goto L12;
        if (r5 != 0) goto L10;
        if (r6 == false) goto L10;
        return -1;
    L10:
        throw new EOFException();
    L12:
        return r5 + r7;
    L14:
        throw new InterruptedIOException();
    }

    private final int zzr(int r2) {
        int r3 = Math.min(this.zzg, r2);
        zzu(r3);
        return r3;
    }

    private final void zzs(int r5) {
        if (r5 == (-1)) goto L6;
        this.zzd += (long) r5;
        return;
    }

    private final void zzt(int r4) {
        int r0 = this.zzf + r4;
        int r5 = this.zze.length;
        if (r0 <= r5) goto L6;
        int r6 = r5 + r5;
        int r7 = Math.max(65536 + r0, Math.min(r6, r0 + 524288));
        this.zze = Arrays.copyOf(this.zze, r7);
        return;
    }

    private final void zzu(int r6) {
        int r0 = this.zzg - r6;
        this.zzg = r0;
        this.zzf = 0;
        byte[] r2 = this.zze;
        if (r0 >= (r2.length - 524288)) goto L5;
        byte[] r3 = new byte[65536 + r0];
    L6:
        System.arraycopy(r2, r6, r3, 0, r0);
        this.zze = r3;
        return;
    L5:
        r3 = r2;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzadv, com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r8, int r9, int r10) throws IOException {
        int r0 = zzp(r8, r9, r10);
        if (r0 != 0) goto L5;
        r0 = zzq(r8, r9, r10, 0, true);
    L5:
        zzs(r0);
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final int zzb(byte[] r8, int r9, int r10) throws IOException {
        zzt(r10);
        int r0 = this.zzg;
        int r3 = this.zzf;
        int r1 = r0 - r3;
        if (r1 != 0) goto L8;
        int r11 = zzq(this.zze, r3, r10, 0, true);
        if (r11 != (-1)) goto L7;
        return -1;
    L7:
        this.zzg += r11;
    L9:
        System.arraycopy(this.zze, this.zzf, r8, r9, r11);
        this.zzf += r11;
        return r11;
    L8:
        r11 = Math.min(r10, r1);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final int zzc(int r8) throws IOException {
        int r0 = zzr(1);
        if (r0 != 0) goto L5;
        r0 = zzq(this.zza, 0, Math.min(1, 4096), 0, true);
    L5:
        zzs(r0);
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final long zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final long zze() {
        return this.zzd + ((long) this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final long zzf() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzg(int r2) throws IOException {
        zzl(r2, false);
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzh(byte[] r2, int r3, int r4) throws IOException {
        zzm(r2, r3, r4, false);
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzi(byte[] r2, int r3, int r4) throws IOException {
        zzn(r2, r3, r4, false);
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzj() {
        this.zzf = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzk(int r2) throws IOException {
        zzo(r2, false);
    }

    public final boolean zzl(int r8, boolean r9) throws IOException {
        zzt(r8);
        int r5 = this.zzg - this.zzf;
    L3:
        if (r5 >= r8) goto L9;
        r5 = zzq(this.zze, this.zzf, r8, r5, r9);
        if (r5 == (-1)) goto L6;
        this.zzg = this.zzf + r5;
        goto L3
    L6:
        return false;
    L9:
        this.zzf += r8;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final boolean zzm(byte[] r2, int r3, int r4, boolean r5) throws IOException {
        if (zzl(r4, r5) == true) goto L6;
        return false;
    L6:
        System.arraycopy(this.zze, this.zzf - r4, r2, r3, r4);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final boolean zzn(byte[] r8, int r9, int r10, boolean r11) throws IOException {
        int r5 = zzp(r8, r9, r10);
    L4:
        if (r5 >= r10) goto L7;
        if (r5 == (-1)) goto L7;
        r5 = zzq(r8, r9, r10, r5, r11);
    L7:
        zzs(r5);
        if (r5 == (-1)) goto L11;
        return true;
    L11:
        return false;
    }

    public final boolean zzo(int r7, boolean r8) throws IOException {
        int r4 = zzr(r7);
    L4:
        if (r4 >= r7) goto L7;
        if (r4 == (-1)) goto L7;
        r4 = zzq(this.zza, -r4, Math.min(r7, r4 + 4096), r4, false);
    L7:
        zzs(r4);
        if (r4 == (-1)) goto L11;
        return true;
    L11:
        return false;
    }
}
