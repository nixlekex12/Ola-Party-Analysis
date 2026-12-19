package com.google.android.gms.auth.api.signin.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class HashAccumulator {
    private int zaa;

    public HashAccumulator() {
        this.zaa = 1;
    }

    @NonNull
    @CanIgnoreReturnValue
    @KeepForSdk
    public HashAccumulator addObject(@Nullable Object r2) {
        int r0 = this.zaa * 31;
        if (r2 != null) goto L5;
        int r3 = 0;
    L6:
        this.zaa = r0 + r3;
        return this;
    L5:
        r3 = r2.hashCode();
        goto L6
    }

    @KeepForSdk
    public int hash() {
        return this.zaa;
    }

    @NonNull
    @CanIgnoreReturnValue
    public final HashAccumulator zaa(boolean r2) {
        this.zaa = (this.zaa * 31) + (r2 ? 1 : 0);
        return this;
    }
}
