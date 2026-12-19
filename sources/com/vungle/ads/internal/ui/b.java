package com.vungle.ads.internal.ui;

import com.vungle.ads.internal.util.ActivityManager;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b implements ActivityManager.b {

    @Nullable
    private final com.vungle.ads.internal.presenter.a bus;

    @Nullable
    private final String placementRefId;

    public b(@Nullable com.vungle.ads.internal.presenter.a r1, @Nullable String r2) {
        this.bus = r1;
        this.placementRefId = r2;
    }

    @Override // com.vungle.ads.internal.util.ActivityManager.b
    public void onLeftApplication() {
        com.vungle.ads.internal.presenter.a r0 = this.bus;
        if (r0 == null) goto L6;
        r0.onNext("open", "adLeftApplication", this.placementRefId);
        return;
    }
}
