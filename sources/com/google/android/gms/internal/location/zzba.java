package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzba extends zzaj {
    private final BaseImplementation.ResultHolder zza;

    public zzba(BaseImplementation.ResultHolder r3) {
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

    private final void zze(int r5) {
        BaseImplementation.ResultHolder r0 = this.zza;
        if (r5 != 0) goto L5;
    L10:
        r0.setResult(new Status(r5));
        return;
    L5:
        if (r5 >= 1000) goto L7;
    L9:
        r5 = 13;
        goto L10
    L7:
        if (r5 >= 1006) goto L9;
        goto L9
    }

    @Override // com.google.android.gms.internal.location.zzak
    public final void zzb(int r1, String[] r2) {
        zze(r1);
    }

    @Override // com.google.android.gms.internal.location.zzak
    public final void zzc(int r1, PendingIntent r2) {
        zze(r1);
    }

    @Override // com.google.android.gms.internal.location.zzak
    public final void zzd(int r1, String[] r2) {
        zze(r1);
    }
}
