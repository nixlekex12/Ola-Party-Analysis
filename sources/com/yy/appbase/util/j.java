package com.yy.appbase.util;

import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends androidx.recyclerview.widget.p {
    public j(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @Override // androidx.recyclerview.widget.p
    protected float calculateSpeedPerPixel(@Nullable DisplayMetrics r2) {
        if (r2 == null) goto L5;
        return 150.0f / r2.densityDpi;
    L5:
        return super.calculateSpeedPerPixel(r2);
    }
}
