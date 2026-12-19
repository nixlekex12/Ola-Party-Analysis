package com.appsflyer.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFe1bSDK extends AFe1iSDK {
    AFe1bSDK() {
        this(null, null);
    }

    AFe1bSDK(@Nullable String r7, @Nullable Boolean r8) {
        super(r7, null, Boolean.FALSE, null, r8);
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final boolean AFLogger() {
        return false;
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final boolean afErrorLog() {
        return false;
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final boolean afInfoLog() {
        return false;
    }
}
