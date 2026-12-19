package com.google.android.libraries.places.internal;

import java.io.IOException;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzafj extends zzafm {
    private final byte[] zzc;
    private final int zzd;
    private int zze;

    zzafj(byte[] r3, int r4, int r5) {
        super(null);
        if (r3 == null) goto L11;
        int r6 = r3.length;
        if (((r6 - r5) | r5) < 0) goto L9;
        this.zzc = r3;
        this.zze = 0;
        this.zzd = r5;
        return;
    L9:
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(r6), 0, Integer.valueOf(r5)}));
    L11:
        throw new NullPointerException("buffer");
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final int zza() {
        return this.zzd - this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzb(byte r5) throws IOException {
        byte[] r0 = this.zzc;     // Catch: IndexOutOfBoundsException -> L4
        int r1 = this.zze;     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r1 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r1] = r5;     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        throw new zzafk(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1}), e);
    }

    public final void zzc(byte[] r4, int r5, int r6) throws IOException {
        System.arraycopy(r4, 0, this.zzc, this.zze, r6);     // Catch: IndexOutOfBoundsException -> L5
        this.zze += r6;     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new zzafk(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zze), Integer.valueOf(this.zzd), Integer.valueOf(r6)}), e);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzd(int r1, boolean r2) throws IOException {
        zzq(r1 << 3);
        zzb(r2 ? 1 : 0);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zze(int r1, zzafe r2) throws IOException {
        zzq((r1 << 3) | 2);
        zzq(r2.zzd());
        r2.zzh(this);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzf(int r1, int r2) throws IOException {
        zzq((r1 << 3) | 5);
        zzg(r2);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzg(int r5) throws IOException {
        byte[] r0 = this.zzc;     // Catch: IndexOutOfBoundsException -> L4
        int r1 = this.zze;     // Catch: IndexOutOfBoundsException -> L4
        int r2 = r1 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r1] = (byte) (r5 & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r3 = r2 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r2] = (byte) ((r5 >> 8) & 255);     // Catch: IndexOutOfBoundsException -> L4
        int r4 = r3 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r3] = (byte) ((r5 >> 16) & 255);     // Catch: IndexOutOfBoundsException -> L4
        this.zze = r4 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r4] = (byte) ((r5 >> 24) & 255);     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        throw new zzafk(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1}), e);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzh(int r1, long r2) throws IOException {
        zzq((r1 << 3) | 1);
        zzi(r2);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzi(long r6) throws IOException {
        byte[] r0 = this.zzc;     // Catch: IndexOutOfBoundsException -> L4
        int r1 = this.zze;     // Catch: IndexOutOfBoundsException -> L4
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
        this.zze = r9 + 1;     // Catch: IndexOutOfBoundsException -> L4
        r0[r9] = (byte) (((int) (r6 >> 56)) & 255);     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        throw new zzafk(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1}), e);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzj(int r1, int r2) throws IOException {
        zzq(r1 << 3);
        zzk(r2);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzk(int r3) throws IOException {
        if (r3 < 0) goto L5;
        zzq(r3);
        return;
    L5:
        zzs(r3);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzl(byte[] r1, int r2, int r3) throws IOException {
        zzc(r1, 0, r3);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzm(int r1, String r2) throws IOException {
        zzq((r1 << 3) | 2);
        zzn(r2);
    }

    public final void zzn(String r6) throws IOException {
        int r0 = this.zze;
        int r1 = zzafm.zzx(r6.length() * 3);     // Catch: IndexOutOfBoundsException -> L9 zzaiw -> L12
        int r2 = zzafm.zzx(r6.length());     // Catch: IndexOutOfBoundsException -> L9 zzaiw -> L12
        if (r2 != r1) goto L7;
        int r3 = r0 + r2;     // Catch: IndexOutOfBoundsException -> L9 zzaiw -> L12
        this.zze = r3;     // Catch: IndexOutOfBoundsException -> L9 zzaiw -> L12
        int r4 = zzaix.zzb(r6, this.zzc, r3, this.zzd - r3);     // Catch: IndexOutOfBoundsException -> L9 zzaiw -> L12
        this.zze = r0;     // Catch: IndexOutOfBoundsException -> L9 zzaiw -> L12
        zzq((r4 - r0) - r2);     // Catch: IndexOutOfBoundsException -> L9 zzaiw -> L12
        this.zze = r4;     // Catch: IndexOutOfBoundsException -> L9 zzaiw -> L12
        return;
    L7:
        zzq(zzaix.zzc(r6));     // Catch: IndexOutOfBoundsException -> L9 zzaiw -> L12
        byte[] r5 = this.zzc;     // Catch: IndexOutOfBoundsException -> L9 zzaiw -> L12
        int r7 = this.zze;     // Catch: IndexOutOfBoundsException -> L9 zzaiw -> L12
        this.zze = zzaix.zzb(r6, r5, r7, this.zzd - r7);     // Catch: IndexOutOfBoundsException -> L9 zzaiw -> L12
        return;
    L12:
        e = move-exception;
        this.zze = r0;
        zzB(r6, e);
        return;
    L9:
        e = move-exception;
        throw new zzafk(e);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzo(int r1, int r2) throws IOException {
        zzq((r1 << 3) | r2);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzp(int r1, int r2) throws IOException {
        zzq(r1 << 3);
        zzq(r2);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzq(int r5) throws IOException {
    L3:
        if ((r5 & (-128)) == 0) goto L4;
        byte[] r0 = this.zzc;     // Catch: IndexOutOfBoundsException -> L8
        int r1 = this.zze;     // Catch: IndexOutOfBoundsException -> L8
        this.zze = r1 + 1;     // Catch: IndexOutOfBoundsException -> L8
        r0[r1] = (byte) ((r5 & 127) | TJ.FLAG_FORCESSE3);     // Catch: IndexOutOfBoundsException -> L8
        r5 = r5 >>> 7;
    L8:
        e = move-exception;
        throw new zzafk(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1}), e);
    L4:
        byte[] r2 = this.zzc;     // Catch: IndexOutOfBoundsException -> L8
        int r3 = this.zze;     // Catch: IndexOutOfBoundsException -> L8
        this.zze = r3 + 1;     // Catch: IndexOutOfBoundsException -> L8
        r2[r3] = (byte) r5;     // Catch: IndexOutOfBoundsException -> L8
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzr(int r1, long r2) throws IOException {
        zzq(r1 << 3);
        zzs(r2);
    }

    @Override // com.google.android.libraries.places.internal.zzafm
    public final void zzs(long r10) throws IOException {
        if (zzafm.zzC() == false) goto L12;
        if ((this.zzd - this.zze) < 10) goto L12;
    L7:
        if ((r10 & (-128)) == 0) goto L8;
        byte[] r0 = this.zzc;
        int r6 = this.zze;
        this.zze = r6 + 1;
        zzait.zzn(r0, r6, (byte) ((((int) r10) & 127) | TJ.FLAG_FORCESSE3));
        r10 = r10 >>> 7;
        goto L7
    L8:
        byte[] r1 = this.zzc;
        int r2 = this.zze;
        this.zze = r2 + 1;
        zzait.zzn(r1, r2, (byte) r10);
        return;
    L12:
        if ((r10 & (-128)) == 0) goto L13;
        byte[] r3 = this.zzc;     // Catch: IndexOutOfBoundsException -> L17
        int r7 = this.zze;     // Catch: IndexOutOfBoundsException -> L17
        this.zze = r7 + 1;     // Catch: IndexOutOfBoundsException -> L17
        r3[r7] = (byte) ((((int) r10) & 127) | TJ.FLAG_FORCESSE3);     // Catch: IndexOutOfBoundsException -> L17
        r10 = r10 >>> 7;
    L17:
        e = move-exception;
        throw new zzafk(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1}), e);
    L13:
        byte[] r4 = this.zzc;     // Catch: IndexOutOfBoundsException -> L17
        int r5 = this.zze;     // Catch: IndexOutOfBoundsException -> L17
        this.zze = r5 + 1;     // Catch: IndexOutOfBoundsException -> L17
        r4[r5] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L17
    }
}
