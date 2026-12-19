package com.vungle.ads.internal.task;

import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class e implements VungleThreadPoolExecutor.b {
    public e() {
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "other");
        if ((r2 instanceof e) == false) goto L6;
        int r0 = getPriority();
        return Intrinsics.h(((e) r2).getPriority(), r0);
    L6:
        return -1;
    }

    public abstract int getPriority();
}
