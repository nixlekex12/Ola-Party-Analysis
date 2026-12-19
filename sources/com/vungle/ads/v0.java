package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class v0 extends a1 {
    private boolean alreadyLogged;

    public v0(@NotNull Sdk$SDKMetric.SDKMetricType r2) {
        Intrinsics.checkNotNullParameter(r2, "metricType");
        super(r2);
    }

    public final boolean alreadyMetered$vungle_ads_release() {
        if (getValueFirst() != null) goto L5;
    L7:
        return false;
    L5:
        if (getValueSecond() == null) goto L7;
        return true;
    }

    public final boolean isLogged() {
        return this.alreadyLogged;
    }

    @Override // com.vungle.ads.a1
    public void markEnd() {
        if (getValueSecond() != null) goto L6;
        super.markEnd();
        return;
    }

    public final void markLogged() {
        this.alreadyLogged = true;
    }

    @Override // com.vungle.ads.a1
    public void markStart() {
        if (getValueFirst() != null) goto L6;
        super.markStart();
        return;
    }
}
