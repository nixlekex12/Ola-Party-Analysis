package com.yy.framework.core.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.opensource.svgaplayer.SVGAImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class UnRecycleSvgaView extends SVGAImageView {
    private final boolean s;

    public UnRecycleSvgaView(@NotNull Context r8, @NotNull AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "ctx");
        Intrinsics.checkNotNullParameter(r9, "att");
        super(r8, r9, 0, 4, null);
    }

    public UnRecycleSvgaView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "ctx");
        Intrinsics.checkNotNullParameter(r3, "att");
        super(r2, r3, r4);
    }

    public final boolean getRecycle() {
        return this.s;
    }

    @Override // com.opensource.svgaplayer.SVGAImageView, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        if (this.s == false) goto L6;
        super.onDetachedFromWindow();
        return;
    }
}
