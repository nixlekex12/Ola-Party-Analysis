package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaxw {
    private List zza;

    public zzaxw() {
        this.zza = Collections.emptyList();
    }

    public final List zza() {
        List r0 = this.zza;
        this.zza = Collections.emptyList();
        return r0;
    }

    public final void zzb(List r2) {
        this.zza = new ArrayList(r2);
    }
}
