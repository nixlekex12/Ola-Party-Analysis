package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class zzto extends zzil {

    @Nullable
    public final zztp zza;

    @Nullable
    public final String zzb;

    public zzto(Throwable r4, @Nullable zztp r5) {
        String r0 = null;
        if (r5 != null) goto L5;
        String r1 = null;
    L6:
        super("Decoder failed: ".concat(String.valueOf(r1)), r4);
        this.zza = r5;
        int r6 = zzgd.zza;
        if ((r4 instanceof MediaCodec.CodecException) == false) goto L9;
        r0 = ((MediaCodec.CodecException) r4).getDiagnosticInfo();
    L9:
        this.zzb = r0;
        return;
    L5:
        r1 = r5.zza;
        goto L6
    }
}
