package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class zzbfc {
    private final Map zza;
    private final zzbfe zzb;

    public zzbfc(zzbfe r1) {
        this.zzb = r1;
        this.zza = new HashMap();
    }

    public final zzbfe zza() {
        return this.zzb;
    }

    public final void zzb(String r2, @Nullable zzbfb r3) {
        this.zza.put(r2, r3);
    }

    public final void zzc(String r3, String r4, long r5) {
        zzbfb r6 = (zzbfb) this.zza.get(r4);
        String[] r0 = {r3};
        if (r6 == null) goto L5;
        this.zzb.zze(r6, r5, r0);
    L5:
        this.zza.put(r3, new zzbfb(r5, null, null));
    }
}
