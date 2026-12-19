package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class e1 {

    @NotNull
    public final ea a;

    @NotNull
    public final a b;

    public interface a {
        void a(@Nullable fa r1);

        void b(@Nullable fa r1);
    }

    public e1(@NotNull ea r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "mRequest");
        Intrinsics.checkNotNullParameter(r3, "mCallback");
        this.a = r2;
        this.b = r3;
    }
}
