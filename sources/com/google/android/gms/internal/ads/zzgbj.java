package com.google.android.gms.internal.ads;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgbj extends zzfzd {
    final /* synthetic */ Iterator zza;
    final /* synthetic */ zzfyh zzb;

    zzgbj(Iterator r1, zzfyh r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzfzd
    @CheckForNull
    protected final Object zza() {
    L3:
        if (this.zza.hasNext() == false) goto L7;
        Iterator r0 = this.zza;
        zzfyh r1 = this.zzb;
        Object r2 = r0.next();
        if (r1.zza(r2) == false) goto L3;
        return r2;
    L7:
        zzb();
        return null;
    }
}
