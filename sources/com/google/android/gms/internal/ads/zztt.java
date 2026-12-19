package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zztt extends Exception {

    @Nullable
    public final String zza;
    public final boolean zzb;

    @Nullable
    public final zztp zzc;

    @Nullable
    public final String zzd;

    @Nullable
    public final zztt zze;

    public zztt(zzan r11, @Nullable Throwable r12, boolean r13, int r14) {
        this("Decoder init failed: [" + r14 + "], " + r11.toString(), r12, r11.zzn, false, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_neg_" + Math.abs(r14), null);
    }

    public zztt(zzan r11, @Nullable Throwable r12, boolean r13, zztp r14) {
        String r3 = "Decoder init failed: " + r14.zza + ", " + r11.toString();
        String r5 = r11.zzn;
        int r15 = zzgd.zza;
        if ((r12 instanceof MediaCodec.CodecException) == false) goto L5;
        String r16 = ((MediaCodec.CodecException) r12).getDiagnosticInfo();
    L6:
        this(r3, r12, r5, false, r14, r16, null);
        return;
    L5:
        r16 = null;
        goto L6
    }

    private zztt(@Nullable String r1, @Nullable Throwable r2, @Nullable String r3, boolean r4, @Nullable zztp r5, @Nullable String r6, @Nullable zztt r7) {
        super(r1, r2);
        this.zza = r3;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
    }

    static /* bridge */ /* synthetic */ zztt zza(zztt r9, zztt r10) {
        zztp r5 = r9.zzc;
        String r6 = r9.zzd;
        return new zztt(r9.getMessage(), r9.getCause(), r9.zza, false, r5, r6, r10);
    }
}
