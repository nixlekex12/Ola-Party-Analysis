package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes2.dex */
public class BooleanResult implements Result {
    private final Status zaa;
    private final boolean zab;

    @ShowFirstParty
    @KeepForSdk
    public BooleanResult(@NonNull Status r2, boolean r3) {
        this.zaa = (Status) Preconditions.checkNotNull(r2, "Status must not be null");
        this.zab = r3;
    }

    public final boolean equals(@Nullable Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5 != this) goto L9;
        return true;
    L9:
        if ((r5 instanceof BooleanResult) == true) goto L11;
        return false;
    L11:
        BooleanResult r6 = (BooleanResult) r5;
        if (this.zaa.equals(r6.zaa) == true) goto L14;
    L16:
        return false;
    L14:
        if (this.zab != r6.zab) goto L16;
        return true;
    }

    @Override // com.google.android.gms.common.api.Result
    @NonNull
    public Status getStatus() {
        return this.zaa;
    }

    public boolean getValue() {
        return this.zab;
    }

    public final int hashCode() {
        return ((this.zaa.hashCode() + 527) * 31) + (this.zab ? 1 : 0);
    }
}
