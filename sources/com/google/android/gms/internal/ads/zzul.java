package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.applovin.impl.pw;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class zzul implements zztm {
    private final MediaCodec zza;

    /* synthetic */ zzul(MediaCodec r1, zzuk r2) {
        this.zza = r1;
        int r3 = zzgd.zza;
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final int zza() {
        return this.zza.dequeueInputBuffer(0);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final int zzb(MediaCodec.BufferInfo r4) {
    L2:
        int r0 = this.zza.dequeueOutputBuffer(r4, 0);
        if (r0 != (-3)) goto L5;
        int r1 = zzgd.zza;
        r0 = -3;
    L5:
        if (r0 == (-3)) goto L2;
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final MediaFormat zzc() {
        return this.zza.getOutputFormat();
    }

    @Override // com.google.android.gms.internal.ads.zztm
    @Nullable
    public final ByteBuffer zzf(int r2) {
        int r0 = zzgd.zza;
        return this.zza.getInputBuffer(r2);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    @Nullable
    public final ByteBuffer zzg(int r2) {
        int r0 = zzgd.zza;
        return this.zza.getOutputBuffer(r2);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzi() {
        this.zza.flush();
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzj(int r8, int r9, int r10, long r11, int r13) {
        this.zza.queueInputBuffer(r8, 0, r10, r11, r13);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzk(int r8, int r9, zzik r10, long r11, int r13) {
        MediaCodec.CryptoInfo r3 = r10.zza();
        this.zza.queueSecureInputBuffer(r8, 0, r3, r11, 0);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzl() {
        this.zza.release();
    }

    @Override // com.google.android.gms.internal.ads.zztm
    @RequiresApi
    public final void zzm(int r2, long r3) {
        this.zza.releaseOutputBuffer(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzn(int r2, boolean r3) {
        this.zza.releaseOutputBuffer(r2, false);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    @RequiresApi
    public final void zzo(Surface r2) {
        pw.a(this.zza, r2);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzp(Bundle r2) {
        this.zza.setParameters(r2);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzq(int r2) {
        this.zza.setVideoScalingMode(r2);
    }
}
