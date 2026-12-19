package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzbg implements zzan {
    zzbg() {
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final void zza(ClassLoader r1, Set r2) {
        zzbd.zzc(r1, r2);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final boolean zzb(ClassLoader r8, File r9, File r10, boolean r11) {
        return zzat.zze(r8, r9, r10, r11, new zzav(), "path", new zzbf());
    }
}
