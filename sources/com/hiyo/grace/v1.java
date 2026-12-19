package com.hiyo.grace;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface v1 {

    @Metadata
    public static final class a {
        public static boolean a(@NotNull v1 r0) {
            return false;
        }
    }

    boolean enableRetry(@NotNull Grace r1, long r2, @Nullable Throwable r4, @Nullable Request.c r5);

    @Nullable
    String getBackUpUrl(@Nullable String r1, @Nullable Request.c r2);

    int retryTimes();

    boolean useBackupHostInLastRetry();
}
