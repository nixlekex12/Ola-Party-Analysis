package com.yy.base.bridge;

import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements com.yy.base.utils.bridge.b {
    public l() {
    }

    @Override // com.yy.base.utils.bridge.b
    public int a() {
        d r0 = FrameworkBridge.INSTANCE.getExternalConfig();
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.a();
    }

    @Override // com.yy.base.utils.bridge.b
    public boolean b() {
        d r0 = FrameworkBridge.INSTANCE.getExternalConfig();
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.b();
    }

    @Override // com.yy.base.utils.bridge.b
    @NotNull
    public com.yy.base.utils.bridge.a c() {
        com.yy.base.taskexecutor.g r0 = u.h(1000, false);
        Intrinsics.checkNotNullExpressionValue(r0, "createAFrequencyLimitExecut(1000, false)");
        return r0;
    }
}
