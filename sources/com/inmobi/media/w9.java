package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class w9 extends RelativeLayout {
    public final String a;
    public v9 b;
    public ImageView c;
    public ProgressBar d;

    public w9(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = w9.class.getSimpleName();
        a();
    }

    public final void a() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        setVideoView(new v9(r1));
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        r0.addRule(13);
        addView(getVideoView(), r0);
        ImageView r4 = new ImageView(getContext());
        r4.setScaleType(ImageView.ScaleType.FIT_XY);
        r4.setVisibility(8);
        Unit r6 = Unit.a;
        setPosterImage(r4);
        addView(getPosterImage(), r0);
        ProgressBar r2 = new ProgressBar(getContext());
        r2.setVisibility(8);
        setProgressBar(r2);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        r3.addRule(13);
        addView(getProgressBar(), r3);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        u9 r7 = new u9(r5, null, 0);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -1);
        r8.addRule(13);
        getVideoView().setMediaController(r7);
        addView(r7, r8);
    }

    @NotNull
    public final ImageView getPosterImage() {
        ImageView r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("posterImage");
        return null;
    }

    @NotNull
    public final ProgressBar getProgressBar() {
        ProgressBar r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("progressBar");
        return null;
    }

    @NotNull
    public final v9 getVideoView() {
        v9 r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("videoView");
        return null;
    }

    public final void setPosterImage(@Nullable Bitmap r2) {
        getPosterImage().setImageBitmap(r2);
    }

    public final void setPosterImage(@NotNull ImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void setProgressBar(@NotNull ProgressBar r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void setVideoView(@NotNull v9 r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
