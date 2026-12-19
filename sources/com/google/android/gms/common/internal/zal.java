package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes2.dex */
public final class zal {
    private final SparseIntArray zaa;
    private GoogleApiAvailabilityLight zab;

    public zal() {
        this(GoogleApiAvailability.getInstance());
    }

    public zal(@NonNull GoogleApiAvailabilityLight r2) {
        this.zaa = new SparseIntArray();
        Preconditions.checkNotNull(r2);
        this.zab = r2;
    }

    public final int zaa(Context r2, int r3) {
        return this.zaa.get(r3, -1);
    }

    @ResultIgnorabilityUnspecified
    public final int zab(@NonNull Context r6, @NonNull Api.Client r7) {
        Preconditions.checkNotNull(r6);
        Preconditions.checkNotNull(r7);
        int r1 = 0;
        if (r7.requiresGooglePlayServices() == true) goto L5;
        return 0;
    L5:
        int r8 = r7.getMinApkVersion();
        int r0 = zaa(r6, r8);
        if (r0 != (-1)) goto L22;
        int r2 = 0;
    L10:
        if (r2 >= this.zaa.size()) goto L17;
        int r3 = this.zaa.keyAt(r2);
        if (r3 <= r8) goto L16;
        if (this.zaa.get(r3) != 0) goto L16;
    L18:
        if (r1 != (-1)) goto L20;
        r0 = this.zab.isGooglePlayServicesAvailable(r6, r8);
    L21:
        this.zaa.put(r8, r0);
        goto L22
    L20:
        r0 = r1;
    L16:
        r2 = r2 + 1;
        goto L10
    L17:
        r1 = -1;
    L22:
        return r0;
    }

    public final void zac() {
        this.zaa.clear();
    }
}
