package com.vungle.ads.internal.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class MediaView extends RelativeLayout {
    private ImageView imageView;

    public MediaView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        initView(r2);
    }

    public MediaView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        initView(r2);
    }

    public MediaView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        initView(r2);
    }

    private final void initView(Context r4) {
        this.imageView = new ImageView(r4);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-1, -1);
        r5.addRule(13);
        ImageView r0 = this.imageView;
        ImageView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("imageView");
        r0 = null;
    L5:
        r0.setLayoutParams(r5);
        ImageView r6 = this.imageView;
        if (r6 != null) goto L8;
        Intrinsics.x("imageView");
        r6 = null;
    L8:
        r6.setAdjustViewBounds(true);
        ImageView r7 = this.imageView;
        if (r7 != null) goto L11;
        Intrinsics.x("imageView");
    L12:
        addView(r1);
        requestLayout();
        return;
    L11:
        r1 = r7;
        goto L12
    }

    public final void destroy() {
        ImageView r0 = this.imageView;
        ImageView r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("imageView");
        r0 = null;
    L5:
        r0.setImageDrawable(null);
        ImageView r1 = this.imageView;
        if (r1 != null) goto L9;
        Intrinsics.x("imageView");
        r1 = null;
    L9:
        if (r1.getParent() == null) goto L19;
        ImageView r3 = this.imageView;
        if (r3 != null) goto L13;
        Intrinsics.x("imageView");
        r3 = null;
    L13:
        ViewParent r4 = r3.getParent();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r5 = (ViewGroup) r4;
        ImageView r6 = this.imageView;
        if (r6 != null) goto L16;
        Intrinsics.x("imageView");
    L17:
        r5.removeView(r2);
        return;
    L16:
        r2 = r6;
        goto L17
    }

    @NotNull
    public final ImageView getMainImage$vungle_ads_release() {
        ImageView r0 = this.imageView;
        if (r0 != null) goto L6;
        Intrinsics.x("imageView");
        return null;
    L6:
        return r0;
    }
}
