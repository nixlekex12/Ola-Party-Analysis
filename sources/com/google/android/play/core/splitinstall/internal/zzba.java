package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzba implements zzan {
    zzba() {
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final void zza(ClassLoader r2, Set r3) {
        zzay.zzc(r2, r3, new zzaw());
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final boolean zzb(ClassLoader r2, File r3, File r4, boolean r5) {
        return zzay.zzd(r2, r3, r4, r5, "zip");
    }
}
