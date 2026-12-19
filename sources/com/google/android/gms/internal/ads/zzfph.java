package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfph {
    private final zzfqv zza;
    private final String zzb;
    private final zzfoq zzc;
    private final String zzd;

    public zzfph(View r1, zzfoq r2, @Nullable String r3) {
        this.zza = new zzfqv(r1);
        this.zzb = r1.getClass().getCanonicalName();
        this.zzc = r2;
        this.zzd = "Ad overlay";
    }

    public final zzfoq zza() {
        return this.zzc;
    }

    public final zzfqv zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzd;
    }

    public final String zzd() {
        return this.zzb;
    }
}
