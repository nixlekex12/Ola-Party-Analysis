package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends z1 {

    @NotNull
    public final r a;

    @Nullable
    public final od b;

    public q(@NotNull r r2, @Nullable od r3) {
        Intrinsics.checkNotNullParameter(r2, "adImpressionCallbackHandler");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.inmobi.media.z1
    public void a(@NotNull k2 r2) {
        Intrinsics.checkNotNullParameter(r2, "click");
        this.a.a(this.b);
    }

    @Override // com.inmobi.media.z1
    public void a(@NotNull k2 r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "click");
        Intrinsics.checkNotNullParameter(r3, "error");
        od r4 = this.b;
        if (r4 == null) goto L7;
        r4.a(r3);
        return;
    }
}
