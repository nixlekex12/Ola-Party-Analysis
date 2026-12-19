package com.google.android.play.core.splitcompat;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzg implements zzl {
    final /* synthetic */ zzh zza;

    zzg(zzh r1) {
        this.zza = r1;
    }

    @Override // com.google.android.play.core.splitcompat.zzl
    public final void zza(zzm r1, File r2, boolean r3) throws IOException {
        this.zza.zzb.add(r2);
        if (r3 == true) goto L6;
        this.zza.zzc.set(false);
        return;
    }
}
