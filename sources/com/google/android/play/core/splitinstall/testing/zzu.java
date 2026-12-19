package com.google.android.play.core.splitinstall.testing;

import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzu {
    zzu() {
    }

    abstract zzu zza(@SplitInstallErrorCode int r1);

    abstract zzu zzb(Map r1);

    abstract zzv zzc();

    abstract Map zzd();

    final zzv zze() {
        zzb(Collections.unmodifiableMap(zzd()));
        return zzc();
    }
}
