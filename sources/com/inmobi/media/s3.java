package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s3 {

    @NotNull
    public final a a;

    public interface a {
        void a(@NotNull x5 r1);
    }

    public s3(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
    }

    public abstract void a();

    public abstract void b();
}
