package com.vungle.ads.internal.task;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class d implements f {
    public d() {
    }

    @Override // com.vungle.ads.internal.task.f
    public int makeAndroidThreadPriority(@NotNull JobInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "jobInfo");
        return Math.min(19, Math.abs(Math.min(0, r2.getPriority() - 2)) + 10);
    }
}
