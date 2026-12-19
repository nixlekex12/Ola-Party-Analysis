package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzext implements zzexw {
    private final zzgge zza;
    private final Context zzb;

    zzext(zzgge r1, Context r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 37;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzexr(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzexv zzc() throws Exception {
        zzbeg r0 = zzbep.zzgo;
        String r1 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0);
        final Bundle r2 = com.google.android.gms.ads.internal.util.zzad.zzb(this.zzb, r1);
        if (r2.isEmpty() == false) goto L7;
        return null;
    L7:
        return new zzexs(r2);
    }
}
