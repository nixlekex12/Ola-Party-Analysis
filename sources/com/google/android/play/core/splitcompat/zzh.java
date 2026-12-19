package com.google.android.play.core.splitcompat;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes3.dex */
final class zzh implements zzk {
    final /* synthetic */ zzt zza;
    final /* synthetic */ Set zzb;
    final /* synthetic */ AtomicBoolean zzc;
    final /* synthetic */ zzn zzd;

    zzh(zzn r1, zzt r2, Set r3, AtomicBoolean r4) {
        this.zzd = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.play.core.splitcompat.zzk
    public final void zza(ZipFile r3, Set r4) throws IOException {
        zzn.zzd(this.zzd, this.zza, r4, new zzg(this));
    }
}
