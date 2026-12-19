package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzblq implements zzblp {
    private final zzdya zza;

    public zzblq(zzdya r2) {
        Preconditions.checkNotNull(r2, "The Inspector Manager must not be null");
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r2, Map r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.containsKey("persistentData") == true) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty((CharSequence) r3.get("persistentData")) == true) goto L12;
        this.zza.zzj((String) r3.get("persistentData"));
        return;
    }
}
