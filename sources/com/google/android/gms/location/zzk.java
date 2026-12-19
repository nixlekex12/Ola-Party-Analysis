package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
public final class zzk {
    private long zza;

    public zzk() {
        this.zza = Long.MIN_VALUE;
    }

    public final zzk zza(long r4) {
        if (r4 < 0) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkArgument(r0, "intervalMillis can't be negative.");
        this.zza = r4;
        return this;
    L5:
        r0 = false;
        goto L6
    }

    public final zzl zzb() {
        if (this.zza == Long.MIN_VALUE) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkState(r0, "Must set intervalMillis.");
        return new zzl(this.zza, true, null, null, null, false, null, 0, null);
    L5:
        r0 = false;
        goto L6
    }
}
