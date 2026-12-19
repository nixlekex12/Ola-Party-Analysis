package com.vungle.ads.internal.task;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface c {
    void cancelPendingJob(@NotNull String r1);

    void execute(@NotNull JobInfo r1);
}
