package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class zzhjx extends zzhka implements zzasr {
    zzass zza;
    protected final String zzb;

    public zzhjx(String r1) {
        this.zzb = "moov";
    }

    @Override // com.google.android.gms.internal.ads.zzasr
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzasr
    public final void zzb(zzhkb r3, ByteBuffer r4, long r5, zzaso r7) throws IOException {
        r3.zzb();
        r4.remaining();
        r4.remaining();
        this.zzd = r3;
        this.zzf = r3.zzb();
        r3.zze(r3.zzb() + r5);
        this.zzg = r3.zzb();
        this.zzc = r7;
    }

    @Override // com.google.android.gms.internal.ads.zzasr
    public final void zzc(zzass r1) {
        this.zza = r1;
    }
}
