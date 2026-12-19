package com.inmobi.media;

import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class b5 extends fb {
    public final int q;

    public interface a extends ef.a {
        boolean a(@NotNull View r1);
    }

    public b5(@NotNull ef.a r2, @Nullable AdConfig.ViewabilityConfig r3, byte r4, @Nullable l5 r5) {
        Intrinsics.checkNotNullParameter(r2, "visibilityChecker");
        super(r2, r3, r4, r5);
        this.q = 1000;
    }

    @Override // com.inmobi.media.fb, com.inmobi.media.ef
    public int c() {
        AdConfig.ViewabilityConfig r0 = this.n;
        if (r0 != null) goto L5;
        Integer r1 = null;
    L6:
        if (r1 != null) goto L9;
        return this.q;
    L9:
        return r1.intValue();
    L5:
        r1 = Integer.valueOf(r0.getWebVisibilityThrottleMillis());
        goto L6
    }
}
