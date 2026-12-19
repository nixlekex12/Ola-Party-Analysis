package com.google.android.play.core.splitinstall.testing;

import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzv {
    public static final zzv zza = null;

    static {
        zza = zzc().zze();
    }

    public zzv() {
    }

    static zzu zzc() {
        zza r0 = new zza();
        r0.zzb(new HashMap());
        return r0;
    }

    @Nullable
    @SplitInstallErrorCode
    public abstract Integer zza();

    public abstract Map zzb();
}
