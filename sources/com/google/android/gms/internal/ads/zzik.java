package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzik {

    @Nullable
    public byte[] zza;

    @Nullable
    public byte[] zzb;
    public int zzc;

    @Nullable
    public int[] zzd;

    @Nullable
    public int[] zze;
    public int zzf;
    public int zzg;
    public int zzh;
    private final MediaCodec.CryptoInfo zzi;

    @Nullable
    private final zzij zzj;

    /* JADX WARN: Multi-variable type inference failed */
    public zzik() {
        MediaCodec.CryptoInfo r0 = new MediaCodec.CryptoInfo();
        this.zzi = r0;
        zzij r2 = null;
        Object[] r3 = 0;
        if (zzgd.zza < 24) goto L5;
        r2 = new zzij(r0, r3 == true ? 1 : 0);
    L5:
        this.zzj = r2;
    }

    public final MediaCodec.CryptoInfo zza() {
        return this.zzi;
    }

    public final void zzb(int r4) {
        if (r4 != 0) goto L5;
        return;
    L5:
        if (this.zzd != null) goto L7;
        int[] r0 = new int[1];
        this.zzd = r0;
        this.zzi.numBytesOfClearData = r0;
    L7:
        int[] r1 = this.zzd;
        r1[0] = r1[0] + r4;
    }

    public final void zzc(int r2, int[] r3, int[] r4, byte[] r5, byte[] r6, int r7, int r8, int r9) {
        this.zzf = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzb = r5;
        this.zza = r6;
        this.zzc = r7;
        this.zzg = r8;
        this.zzh = r9;
        MediaCodec.CryptoInfo r0 = this.zzi;
        r0.numSubSamples = r2;
        r0.numBytesOfClearData = r3;
        r0.numBytesOfEncryptedData = r4;
        r0.key = r5;
        r0.iv = r6;
        r0.mode = r7;
        if (zzgd.zza < 24) goto L6;
        zzij r10 = this.zzj;
        r10.getClass();
        zzij.zza(r10, r8, r9);
        return;
    }
}
