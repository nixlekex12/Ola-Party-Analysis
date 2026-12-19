package com.google.android.gms.ads.mediation.customevent;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class CustomEventExtras {
    private final HashMap zza;

    public CustomEventExtras() {
        this.zza = new HashMap();
    }

    @Nullable
    public Object getExtra(@NonNull String r2) {
        return this.zza.get(r2);
    }

    public void setExtra(@NonNull String r2, @NonNull Object r3) {
        this.zza.put(r2, r3);
    }
}
