package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends RuntimeException {

    @NotNull
    public final InMobiAdRequestStatus a;
    public final short b;

    public o(@NotNull InMobiAdRequestStatus r2, short r3) {
        Intrinsics.checkNotNullParameter(r2, "status");
        this.a = r2;
        this.b = r3;
    }

    @Override // java.lang.Throwable
    @Nullable
    public String getMessage() {
        return this.a.getMessage();
    }
}
