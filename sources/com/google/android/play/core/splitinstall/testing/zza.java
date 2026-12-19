package com.google.android.play.core.splitinstall.testing;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zza extends zzu {
    private Integer zza;
    private Map zzb;

    zza() {
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzu
    final zzu zza(int r1) {
        this.zza = Integer.valueOf(r1);
        return this;
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzu
    final zzu zzb(Map r2) {
        if (r2 == null) goto L6;
        this.zzb = r2;
        return this;
    L6:
        throw new NullPointerException("Null splitInstallErrorCodeByModule");
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzu
    final zzv zzc() {
        if (this.zzb == null) goto L7;
        return new zzc(this.zza, this.zzb, null);
    L7:
        throw new IllegalStateException("Missing required properties: splitInstallErrorCodeByModule");
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzu
    final Map zzd() {
        Map r0 = this.zzb;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"splitInstallErrorCodeByModule\" has not been set");
    }
}
