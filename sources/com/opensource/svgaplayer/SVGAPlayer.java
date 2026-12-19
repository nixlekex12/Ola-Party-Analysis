package com.opensource.svgaplayer;

import android.content.Context;
import android.util.AttributeSet;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class SVGAPlayer extends SVGAImageView {
    public SVGAPlayer(@NotNull Context r8, @NotNull AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "attrs");
        super(r8, r9, 0, 4, null);
    }

    public SVGAPlayer(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
    }
}
