package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class zzasv extends zzhjw {
    ByteBuffer zza;

    public zzasv(String r1) {
        super(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhjw
    public final void zzf(ByteBuffer r3) {
        this.zza = r3;
        r3.position(r3.position() + r3.remaining());
    }
}
