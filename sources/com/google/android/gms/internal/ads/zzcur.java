package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcur implements zzcus {
    private final Map zza;

    zzcur(Map r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcus
    @Nullable
    public final zzehl zza(int r1, String r2) {
        return (zzehl) this.zza.get(r2);
    }
}
