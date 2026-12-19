package com.google.android.gms.internal.consent_sdk;

import android.util.Log;
import com.google.android.ump.FormError;

/* JADX INFO: loaded from: classes3.dex */
public final class zzg extends Exception {
    private final int zza;

    public zzg(int r1, String r2) {
        super(r2);
        this.zza = r1;
    }

    public zzg(int r1, String r2, Throwable r3) {
        super(r2, r3);
        this.zza = r1;
    }

    public final FormError zza() {
        if (getCause() != null) goto L5;
        Log.w("UserMessagingPlatform", getMessage());
    L7:
        return new FormError(this.zza, getMessage());
    L5:
        Log.w("UserMessagingPlatform", getMessage(), getCause());
        goto L7
    }
}
