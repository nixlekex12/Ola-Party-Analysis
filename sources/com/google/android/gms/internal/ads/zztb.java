package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.applovin.impl.pw;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zztb implements zztm {
    private final MediaCodec zza;
    private final zzth zzb;
    private final zztn zzc;
    private boolean zzd;
    private int zze;

    /* synthetic */ zztb(MediaCodec r1, HandlerThread r2, zztn r3, zzta r4) {
        this.zza = r1;
        this.zzb = new zzth(r2);
        this.zzc = r3;
        this.zze = 0;
    }

    static /* synthetic */ String zzd(int r1) {
        return zzr(r1, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    static /* synthetic */ String zze(int r1) {
        return zzr(r1, "ExoPlayer:MediaCodecQueueingThread:");
    }

    static /* bridge */ /* synthetic */ void zzh(zztb r1, MediaFormat r2, Surface r3, MediaCrypto r4, int r5) {
        r1.zzb.zzf(r1.zza);
        Trace.beginSection("configureCodec");
        r1.zza.configure(r2, r3, null, r5);
        Trace.endSection();
        r1.zzc.zzh();
        Trace.beginSection("startCodec");
        r1.zza.start();
        Trace.endSection();
        r1.zze = 1;
    }

    private static String zzr(int r1, String r2) {
        StringBuilder r0 = new StringBuilder(r2);
        if (r1 != 1) goto L7;
        String r3 = "Audio";
    L5:
        r0.append(r3);
        return r0.toString();
    L7:
        if (r1 != 2) goto L9;
        r3 = "Video";
        goto L5
    L9:
        r0.append("Unknown(");
        r0.append(r1);
        r3 = ")";
        goto L5
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final int zza() {
        this.zzc.zzc();
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final int zzb(MediaCodec.BufferInfo r2) {
        this.zzc.zzc();
        return this.zzb.zzb(r2);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final MediaFormat zzc() {
        return this.zzb.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zztm
    @Nullable
    public final ByteBuffer zzf(int r2) {
        return this.zza.getInputBuffer(r2);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    @Nullable
    public final ByteBuffer zzg(int r2) {
        return this.zza.getOutputBuffer(r2);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzi() {
        this.zzc.zzb();
        this.zza.flush();
        this.zzb.zze();
        this.zza.start();
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzj(int r8, int r9, int r10, long r11, int r13) {
        this.zzc.zzd(r8, 0, r10, r11, r13);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzk(int r8, int r9, zzik r10, long r11, int r13) {
        this.zzc.zze(r8, 0, r10, r11, 0);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzl() {
    L11:
        th = move-exception;
        if (this.zzd == true) goto L16;
        this.zza.release();
        this.zzd = true;
    L16:
        throw th;
    L4:
        if (this.zze != 1) goto L6;
        this.zzc.zzg();     // Catch: Throwable -> L11
        this.zzb.zzg();     // Catch: Throwable -> L11
    L6:
        this.zze = 2;     // Catch: Throwable -> L11
        if (this.zzd == true) goto L19;
        this.zza.release();
        this.zzd = true;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzm(int r2, long r3) {
        this.zza.releaseOutputBuffer(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzn(int r2, boolean r3) {
        this.zza.releaseOutputBuffer(r2, false);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzo(Surface r2) {
        pw.a(this.zza, r2);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzp(Bundle r2) {
        this.zzc.zzf(r2);
    }

    @Override // com.google.android.gms.internal.ads.zztm
    public final void zzq(int r2) {
        this.zza.setVideoScalingMode(r2);
    }
}
