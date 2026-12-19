package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzbd implements zzan {
    zzbd() {
    }

    static void zzc(ClassLoader r1, Set r2) {
        zzay.zzc(r1, r2, new zzbb());
    }

    static boolean zzd(ClassLoader r7, File r8, File r9, boolean r10) {
        return zzat.zze(r7, r8, r9, r10, new zzav(), "path", new zzbc());
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final void zza(ClassLoader r1, Set r2) {
        zzc(r1, r2);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final boolean zzb(ClassLoader r1, File r2, File r3, boolean r4) {
        return zzd(r1, r2, r3, r4);
    }
}
