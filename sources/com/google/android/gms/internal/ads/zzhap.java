package com.google.android.gms.internal.ads;

import java.io.IOException;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzhap extends zzhat {
    private final byte[] zza;
    private final int zzb;
    private int zzc;

    zzhap(byte[] r3, int r4, int r5) {
        super(null);
        int r6 = r3.length;
        if (((r6 - r5) | r5) < 0) goto L7;
        this.zza = r3;
        this.zzc = 0;
        this.zzb = r5;
        return;
    L7:
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(r6), 0, Integer.valueOf(r5)}));
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzL() {
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzM(byte r5) throws IOException {
        byte[] r0 = this.zza;     // Catch: IndexOutOfBoundsException -> L4
        int r1 = this.zzc;     // Catch: IndexOutOfBoundsException -> L4
        this.zzc = r1 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r1] = r5;     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        throw new zzhaq(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1}), e);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzN(int r1, boolean r2) throws IOException {
        zzu(r1 << 3);
        zzM(r2 ? 1 : 0);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzO(int r1, zzhac r2) throws IOException {
        zzu((r1 << 3) | 2);
        zzu(r2.zzd());
        r2.zzo(this);
    }

    @Override // com.google.android.gms.internal.ads.zzhat, com.google.android.gms.internal.ads.zzgzq
    public final void zza(byte[] r1, int r2, int r3) throws IOException {
        zze(r1, r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final int zzb() {
        return this.zzb - this.zzc;
    }

    public final void zze(byte[] r4, int r5, int r6) throws IOException {
        System.arraycopy(r4, r5, this.zza, this.zzc, r6);     // Catch: IndexOutOfBoundsException -> L4
        this.zzc += r6;     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        throw new zzhaq(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), Integer.valueOf(r6)}), e);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzh(int r1, int r2) throws IOException {
        zzu((r1 << 3) | 5);
        zzi(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzi(int r5) throws IOException {
        byte[] r0 = this.zza;     // Catch: IndexOutOfBoundsException -> L4
        int r1 = this.zzc;     // Catch: IndexOutOfBoundsException -> L4
        int r2 = r1 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r1] = (byte) (r5 & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r3 = r2 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r2] = (byte) ((r5 >> 8) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r4 = r3 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r3] = (byte) ((r5 >> 16) & 255);     // Catch: IndexOutOfBoundsException -> L4
        this.zzc = r4 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r4] = (byte) ((r5 >> 24) & 255);     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        throw new zzhaq(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1}), e);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzj(int r1, long r2) throws IOException {
        zzu((r1 << 3) | 1);
        zzk(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzk(long r6) throws IOException {
        byte[] r0 = this.zza;     // Catch: IndexOutOfBoundsException -> L4
        int r1 = this.zzc;     // Catch: IndexOutOfBoundsException -> L4
        int r2 = r1 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r1] = (byte) (((int) r6) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r3 = r2 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r2] = (byte) (((int) (r6 >> 8)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r4 = r3 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r3] = (byte) (((int) (r6 >> 16)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r5 = r4 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r4] = (byte) (((int) (r6 >> 24)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r7 = r5 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r5] = (byte) (((int) (r6 >> 32)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r8 = r7 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r7] = (byte) (((int) (r6 >> 40)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r9 = r8 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r8] = (byte) (((int) (r6 >> 48)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        this.zzc = r9 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r9] = (byte) (((int) (r6 >> 56)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        throw new zzhaq(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1}), e);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzl(int r1, int r2) throws IOException {
        zzu(r1 << 3);
        zzm(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzm(int r3) throws IOException {
        if (r3 < 0) goto L5;
        zzu(r3);
        return;
    L5:
        zzw(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    final void zzn(int r1, zzhde r2, zzhdz r3) throws IOException {
        zzu((r1 << 3) | 2);
        zzu(((zzgzi) r2).zzaM(r3));
        r3.zzj(r2, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzo(int r2, zzhde r3) throws IOException {
        zzu(11);
        zzt(2, r2);
        zzu(26);
        zzu(r3.zzaY());
        r3.zzda(this);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzp(int r2, zzhac r3) throws IOException {
        zzu(11);
        zzt(2, r2);
        zzO(3, r3);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzq(int r1, String r2) throws IOException {
        zzu((r1 << 3) | 2);
        zzr(r2);
    }

    public final void zzr(String r6) throws IOException {
        int r0 = this.zzc;
        int r1 = zzhat.zzD(r6.length() * 3);     // Catch: IndexOutOfBoundsException -> L9 zzhfe -> L12
        int r2 = zzhat.zzD(r6.length());     // Catch: IndexOutOfBoundsException -> L9 zzhfe -> L12
        if (r2 != r1) goto L7;
        int r3 = r0 + r2;     // Catch: IndexOutOfBoundsException -> L9 zzhfe -> L12
        this.zzc = r3;     // Catch: IndexOutOfBoundsException -> L9 zzhfe -> L12
        int r4 = zzhff.zzd(r6, this.zza, r3, this.zzb - r3);     // Catch: IndexOutOfBoundsException -> L9 zzhfe -> L12
        this.zzc = r0;     // Catch: IndexOutOfBoundsException -> L9 zzhfe -> L12
        zzu((r4 - r0) - r2);     // Catch: IndexOutOfBoundsException -> L9 zzhfe -> L12
        this.zzc = r4;     // Catch: IndexOutOfBoundsException -> L9 zzhfe -> L12
        return;
    L7:
        zzu(zzhff.zze(r6));     // Catch: IndexOutOfBoundsException -> L9 zzhfe -> L12
        byte[] r5 = this.zza;     // Catch: IndexOutOfBoundsException -> L9 zzhfe -> L12
        int r7 = this.zzc;     // Catch: IndexOutOfBoundsException -> L9 zzhfe -> L12
        this.zzc = zzhff.zzd(r6, r5, r7, this.zzb - r7);     // Catch: IndexOutOfBoundsException -> L9 zzhfe -> L12
        return;
    L12:
        e = move-exception;
        this.zzc = r0;
        zzH(r6, e);
        return;
    L9:
        e = move-exception;
        throw new zzhaq(e);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzs(int r1, int r2) throws IOException {
        zzu((r1 << 3) | r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzt(int r1, int r2) throws IOException {
        zzu(r1 << 3);
        zzu(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzu(int r5) throws IOException {
    L3:
        if ((r5 & (-128)) == 0) goto L4;
        byte[] r0 = this.zza;     // Catch: IndexOutOfBoundsException -> L8
        int r1 = this.zzc;     // Catch: IndexOutOfBoundsException -> L8
        this.zzc = r1 + 1;     // Catch: IndexOutOfBoundsException -> L8
        r0[r1] = (byte) ((r5 | TJ.FLAG_FORCESSE3) & 255);     // Catch: IndexOutOfBoundsException -> L8
        r5 = r5 >>> 7;
    L8:
        e = move-exception;
        throw new zzhaq(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1}), e);
    L4:
        byte[] r2 = this.zza;     // Catch: IndexOutOfBoundsException -> L8
        int r3 = this.zzc;     // Catch: IndexOutOfBoundsException -> L8
        this.zzc = r3 + 1;     // Catch: IndexOutOfBoundsException -> L8
        r2[r3] = (byte) r5;     // Catch: IndexOutOfBoundsException -> L8
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzv(int r1, long r2) throws IOException {
        zzu(r1 << 3);
        zzw(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzw(long r10) throws IOException {
        if (zzhat.zzI() == false) goto L12;
        if ((this.zzb - this.zzc) < 10) goto L12;
    L6:
        int r6 = (int) r10;
        if ((r10 & (-128)) == 0) goto L8;
        byte[] r0 = this.zza;
        int r7 = this.zzc;
        this.zzc = r7 + 1;
        zzhfa.zzq(r0, r7, (byte) ((r6 | TJ.FLAG_FORCESSE3) & 255));
        r10 = r10 >>> 7;
        goto L6
    L8:
        byte[] r11 = this.zza;
        int r12 = this.zzc;
        this.zzc = r12 + 1;
        zzhfa.zzq(r11, r12, (byte) r6);
        return;
    L12:
        if ((r10 & (-128)) == 0) goto L13;
        byte[] r1 = this.zza;     // Catch: IndexOutOfBoundsException -> L17
        int r8 = this.zzc;     // Catch: IndexOutOfBoundsException -> L17
        this.zzc = r8 + 1;     // Catch: IndexOutOfBoundsException -> L17
        r1[r8] = (byte) ((((int) r10) | TJ.FLAG_FORCESSE3) & 255);     // Catch: IndexOutOfBoundsException -> L17
        r10 = r10 >>> 7;
    L17:
        e = move-exception;
        throw new zzhaq(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1}), e);
    L13:
        byte[] r2 = this.zza;     // Catch: IndexOutOfBoundsException -> L17
        int r3 = this.zzc;     // Catch: IndexOutOfBoundsException -> L17
        this.zzc = r3 + 1;     // Catch: IndexOutOfBoundsException -> L17
        r2[r3] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L17
    }
}
