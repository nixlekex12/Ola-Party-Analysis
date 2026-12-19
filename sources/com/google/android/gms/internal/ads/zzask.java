package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
final class zzask implements zzarz {
    final /* synthetic */ Context zza;
    private File zzb;

    zzask(Context r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzarz
    public final File zza() {
        if (this.zzb != null) goto L6;
        this.zzb = new File(this.zza.getCacheDir(), "volley");
    L6:
        return this.zzb;
    }
}
