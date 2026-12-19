package com.google.android.gms.internal.ads;

import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzhao extends zzhat {
    final byte[] zza;
    final int zzb;
    int zzc;
    int zzd;

    zzhao(int r2) {
        super(null);
        if (r2 < 0) goto L7;
        byte[] r3 = new byte[Math.max(r2, 20)];
        this.zza = r3;
        this.zzb = r3.length;
        return;
    L7:
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final int zzb() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    final void zzc(byte r3) {
        int r0 = this.zzc;
        this.zzc = r0 + 1;
        this.zza[r0] = r3;
        this.zzd++;
    }

    final void zzd(int r5) {
        int r0 = this.zzc;
        int r1 = r0 + 1;
        byte[] r3 = this.zza;
        r3[r0] = (byte) (r5 & 255);
        int r2 = r1 + 1;
        r3[r1] = (byte) ((r5 >> 8) & 255);
        int r4 = r2 + 1;
        r3[r2] = (byte) ((r5 >> 16) & 255);
        this.zzc = r4 + 1;
        r3[r4] = (byte) ((r5 >> 24) & 255);
        this.zzd += 4;
    }

    final void zze(long r9) {
        int r0 = this.zzc;
        int r1 = r0 + 1;
        byte[] r5 = this.zza;
        r5[r0] = (byte) (r9 & 255);
        int r2 = r1 + 1;
        r5[r1] = (byte) ((r9 >> 8) & 255);
        int r3 = r2 + 1;
        r5[r2] = (byte) ((r9 >> 16) & 255);
        int r4 = r3 + 1;
        r5[r3] = (byte) (255 & (r9 >> 24));
        int r6 = r4 + 1;
        r5[r4] = (byte) (((int) (r9 >> 32)) & 255);
        int r7 = r6 + 1;
        r5[r6] = (byte) (((int) (r9 >> 40)) & 255);
        int r8 = r7 + 1;
        r5[r7] = (byte) (((int) (r9 >> 48)) & 255);
        this.zzc = r8 + 1;
        r5[r8] = (byte) (((int) (r9 >> 56)) & 255);
        this.zzd += 8;
    }

    final void zzf(int r7) {
        if (zzhat.zzI() == false) goto L12;
        long r0 = this.zzc;
    L6:
        if ((r7 & (-128)) == 0) goto L7;
        byte[] r2 = this.zza;
        int r3 = this.zzc;
        this.zzc = r3 + 1;
        zzhfa.zzq(r2, r3, (byte) ((r7 | TJ.FLAG_FORCESSE3) & 255));
        r7 = r7 >>> 7;
        goto L6
    L7:
        byte[] r4 = this.zza;
        int r5 = this.zzc;
        this.zzc = r5 + 1;
        zzhfa.zzq(r4, r5, (byte) r7);
        int r8 = this.zzd + ((int) (((long) this.zzc) - r0));
    L8:
        this.zzd = r8;
        return;
    L12:
        if ((r7 & (-128)) == 0) goto L13;
        byte[] r1 = this.zza;
        int r6 = this.zzc;
        this.zzc = r6 + 1;
        r1[r6] = (byte) ((r7 | TJ.FLAG_FORCESSE3) & 255);
        this.zzd++;
        r7 = r7 >>> 7;
        goto L12
    L13:
        byte[] r9 = this.zza;
        int r10 = this.zzc;
        this.zzc = r10 + 1;
        r9[r10] = (byte) r7;
        r8 = this.zzd + 1;
        goto L8
    }

    final void zzg(long r12) {
        if (zzhat.zzI() == false) goto L10;
        long r6 = this.zzc;
    L5:
        int r8 = (int) r12;
        if ((r12 & (-128)) == 0) goto L7;
        byte[] r0 = this.zza;
        int r9 = this.zzc;
        this.zzc = r9 + 1;
        zzhfa.zzq(r0, r9, (byte) ((r8 | TJ.FLAG_FORCESSE3) & 255));
        r12 = r12 >>> 7;
        goto L5
    L7:
        byte[] r13 = this.zza;
        int r14 = this.zzc;
        this.zzc = r14 + 1;
        zzhfa.zzq(r13, r14, (byte) r8);
        this.zzd += (int) (((long) this.zzc) - r6);
        return;
    L10:
        int r7 = (int) r12;
        if ((r12 & (-128)) == 0) goto L12;
        byte[] r1 = this.zza;
        int r10 = this.zzc;
        this.zzc = r10 + 1;
        r1[r10] = (byte) ((r7 | TJ.FLAG_FORCESSE3) & 255);
        this.zzd++;
        r12 = r12 >>> 7;
        goto L10
    L12:
        byte[] r15 = this.zza;
        int r16 = this.zzc;
        this.zzc = r16 + 1;
        r15[r16] = (byte) r7;
        this.zzd++;
    }
}
