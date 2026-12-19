package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class DataHolderResult implements Result, Releasable {

    @NonNull
    @KeepForSdk
    protected final DataHolder mDataHolder;

    @NonNull
    @KeepForSdk
    protected final Status mStatus;

    @KeepForSdk
    protected DataHolderResult(@NonNull DataHolder r3) {
        this(r3, new Status(r3.getStatusCode()));
    }

    @KeepForSdk
    protected DataHolderResult(@NonNull DataHolder r1, @NonNull Status r2) {
        this.mStatus = r2;
        this.mDataHolder = r1;
    }

    @Override // com.google.android.gms.common.api.Result
    @NonNull
    @KeepForSdk
    public Status getStatus() {
        return this.mStatus;
    }

    @Override // com.google.android.gms.common.api.Releasable
    @KeepForSdk
    public void release() {
        DataHolder r0 = this.mDataHolder;
        if (r0 == null) goto L6;
        r0.close();
        return;
    }
}
