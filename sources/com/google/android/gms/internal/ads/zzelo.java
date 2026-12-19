package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzelo {

    @Nullable
    private zzelf zza;

    zzelo() {
    }

    private zzelo(zzelf r1) {
        this.zza = r1;
    }

    public static zzelo zzb(zzelf r1) {
        return new zzelo(r1);
    }

    public final zzelf zza(Clock r2, zzelh r3, zzehq r4, zzfoe r5) {
        zzelf r0 = this.zza;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new zzelf(r2, r3, r4, r5);
    }
}
