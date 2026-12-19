package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhjy extends zzhjw {
    private int zza;

    protected zzhjy(String r1) {
        super("mvhd");
    }

    public final int zzh() {
        if (this.zzc == true) goto L6;
        zzg();
    L6:
        return this.zza;
    }

    protected final long zzi(ByteBuffer r3) {
        this.zza = zzasq.zzc(r3.get());
        zzasq.zzd(r3);
        r3.get();
        return 4;
    }
}
