package com.facebook.internal;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class g0 {

    @NotNull
    private final f0 a;

    @Nullable
    private final Exception b;
    private final boolean c;

    @Nullable
    private final Bitmap d;

    public g0(@NotNull f0 r2, @Nullable Exception r3, boolean r4, @Nullable Bitmap r5) {
        Intrinsics.checkNotNullParameter(r2, "request");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @Nullable
    public final Bitmap a() {
        return this.d;
    }

    @Nullable
    public final Exception b() {
        return this.b;
    }

    @NotNull
    public final f0 c() {
        return this.a;
    }

    public final boolean d() {
        return this.c;
    }
}
