package com.google.android.play.core.splitcompat;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzp implements com.google.android.play.core.splitinstall.zzq {
    final /* synthetic */ SplitCompat zza;

    zzp(SplitCompat r1) {
        this.zza = r1;
    }

    @Override // com.google.android.play.core.splitinstall.zzq
    public final Set zza() {
        return SplitCompat.zzb(this.zza);
    }
}
