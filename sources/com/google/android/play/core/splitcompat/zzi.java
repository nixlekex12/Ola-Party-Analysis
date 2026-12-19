package com.google.android.play.core.splitcompat;

import java.io.IOException;
import java.util.Set;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes3.dex */
final class zzi implements zzk {
    final /* synthetic */ Set zza;
    final /* synthetic */ zzt zzb;
    final /* synthetic */ zzn zzc;

    zzi(zzn r1, Set r2, zzt r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.play.core.splitcompat.zzk
    public final void zza(ZipFile r4, Set r5) throws IOException {
        this.zza.addAll(zzn.zza(this.zzc, r5, this.zzb, r4));
    }
}
