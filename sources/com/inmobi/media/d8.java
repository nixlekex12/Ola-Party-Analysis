package com.inmobi.media;

import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class d8 {

    @NotNull
    public final ub a;

    @NotNull
    public final String b;

    @Nullable
    public final l5 c;
    public final String d;

    @Nullable
    public ViewGroup e;
    public int f;

    public d8(@NotNull ub r2, @NotNull String r3, @Nullable l5 r4) {
        Intrinsics.checkNotNullParameter(r2, "mRenderView");
        Intrinsics.checkNotNullParameter(r3, "markupType");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = d8.class.getSimpleName();
    }
}
