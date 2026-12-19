package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcbp {
    public zzcbp() {
    }

    public final com.google.common.util.concurrent.m zza(Context r3, int r4) {
        zzccn r5 = new zzccn();
        com.google.android.gms.ads.internal.client.zzay.zzb();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzu(r3) == false) goto L5;
        zzcci.zza.execute(new zzcbo(this, r3, r5));
    L5:
        return r5;
    }
}
