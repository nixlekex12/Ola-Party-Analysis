package com.yy.appbase.image;

import com.hiyo.grace.Request;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class ImageRetryStrategy extends com.hiyo.grace.components.b {

    @NotNull
    private final kotlin.j a;

    public ImageRetryStrategy() {
        this.a = kotlin.k.b(ImageRetryStrategy$retryTime$2.INSTANCE);
    }

    private final int a() {
        return ((Number) this.a.getValue()).intValue();
    }

    @Override // com.hiyo.grace.components.b, com.hiyo.grace.v1
    @Nullable
    public String getBackUpUrl(@Nullable String r1, @Nullable Request.c r2) {
        return null;
    }

    @Override // com.hiyo.grace.components.b, com.hiyo.grace.v1
    public int retryTimes() {
        return a();
    }

    @Override // com.hiyo.grace.components.b, com.hiyo.grace.v1
    public boolean useBackupHostInLastRetry() {
        return true;
    }
}
