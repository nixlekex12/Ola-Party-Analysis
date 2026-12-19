package com.google.android.gms.common.internal.service;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;

/* JADX INFO: loaded from: classes2.dex */
public final class zae {
    public zae() {
    }

    public final PendingResult zaa(GoogleApiClient r2) {
        return r2.execute(new zac(this, r2));
    }
}
