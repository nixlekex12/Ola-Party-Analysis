package com.vungle.ads.internal.model;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b {

    @Nullable
    private String advertisingId;
    private boolean limitAdTracking;

    public b() {
    }

    @Nullable
    public final String getAdvertisingId() {
        return this.advertisingId;
    }

    public final boolean getLimitAdTracking() {
        return this.limitAdTracking;
    }

    public final void setAdvertisingId(@Nullable String r1) {
        this.advertisingId = r1;
    }

    public final void setLimitAdTracking(boolean r1) {
        this.limitAdTracking = r1;
    }
}
