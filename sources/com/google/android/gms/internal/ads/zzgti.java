package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgti {
    private HashMap zza;

    public zzgti() {
        this.zza = new HashMap();
    }

    public final zzgtk zza() {
        if (this.zza == null) goto L7;
        zzgtk r0 = new zzgtk(Collections.unmodifiableMap(this.zza), null);
        this.zza = null;
        return r0;
    L7:
        throw new IllegalStateException("cannot call build() twice");
    }
}
