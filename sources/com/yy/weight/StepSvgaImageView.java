package com.yy.weight;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class StepSvgaImageView extends YYSvgaImageView {
    private double H;
    private boolean I;

    public StepSvgaImageView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
        this.H = -1.0d;
    }

    @Override // com.yy.framework.core.ui.svga.YYSvgaImageView, com.opensource.svgaplayer.SVGAImageView
    public void A() {
        double r0 = this.H;
        if (r0 < 0.0d) goto L5;
        H(r0, this.I);
        return;
    L5:
        super.A();
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    public void H(double r4, boolean r6) {
        if (r4 < 0.0d) goto L5;
        super.H(r4, r6);
    L5:
        this.I = r6;
        this.H = r4;
    }
}
