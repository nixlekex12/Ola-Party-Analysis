package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class fb extends ef {

    @Nullable
    public AdConfig.ViewabilityConfig n;

    @Nullable
    public final l5 o;
    public final int p;

    public fb(@NotNull ef.a r2, @Nullable AdConfig.ViewabilityConfig r3, byte r4, @Nullable l5 r5) {
        Intrinsics.checkNotNullParameter(r2, "visibilityChecker");
        super(r2, r4, r5);
        this.n = r3;
        this.o = r5;
        this.p = 100;
    }

    @Override // com.inmobi.media.ef
    public int c() {
        AdConfig.ViewabilityConfig r0 = this.n;
        if (r0 != null) goto L5;
        Integer r1 = null;
    L6:
        if (r1 != null) goto L9;
        return this.p;
    L9:
        return r1.intValue();
    L5:
        r1 = Integer.valueOf(r0.getVisibilityThrottleMillis());
        goto L6
    }

    @Override // com.inmobi.media.ef
    public void d() {
        l5 r0 = this.o;
        if (r0 == null) goto L6;
        r0.a("PollingVisibilityTracker", "onPostVisibilityCheck");
    L6:
        g();
    }
}
