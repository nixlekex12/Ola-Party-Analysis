package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.LocationSettingsResult;

/* JADX INFO: loaded from: classes3.dex */
final class zzbd extends zzap {
    private final BaseImplementation.ResultHolder zza;

    public zzbd(BaseImplementation.ResultHolder r3) {
        if (r3 == null) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkArgument(r0, "listener can't be null.");
        this.zza = r3;
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.location.zzaq
    public final void zzb(LocationSettingsResult r2) {
        this.zza.setResult(r2);
    }
}
