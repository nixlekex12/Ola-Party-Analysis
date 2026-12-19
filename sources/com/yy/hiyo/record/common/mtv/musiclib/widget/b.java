package com.yy.hiyo.record.common.mtv.musiclib.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import androidx.constraintlayout.widget.Constraints;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class b extends YYConstraintLayout implements Animation.AnimationListener {

    @Nullable
    private Context d;

    @NotNull
    private final Interpolator f;

    public b(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.f = new a();
        this.d = r2;
        v3();
    }

    public static /* synthetic */ float r3(float r0) {
        return w3(r0);
    }

    private final void v3() {
        setLayoutParams(new Constraints.LayoutParams(-1, -1));
        startAnimation(t3());
    }

    private static final float w3(float r8) {
        double r0 = r8;
        double r2 = 1.0d;
        if (r0 != 1.0d) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == true) goto L10;
        r2 = 1.001d * ((-Math.pow(2.0d, ((double) (-10)) * r0)) + ((double) 1));
    L10:
        return (float) r2;
    L5:
        r4 = false;
        goto L6
    }

    @Nullable
    public final Context getMContext() {
        return this.d;
    }

    @NotNull
    public final Interpolator getMPopUpAnimInterpolator() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(@Nullable Animation r2) {
        if (getParent() != null) goto L5;
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L9;
        ViewParent r3 = getParent();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r3).removeView(this);
        return;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(@Nullable Animation r1) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(@Nullable Animation r1) {
    }

    @Nullable
    public final Animation s3() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        r1.setDuration(300);
        r1.setInterpolator(new DecelerateInterpolator());
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        return r0;
    }

    public final void setMContext(@Nullable Context r1) {
        this.d = r1;
    }

    @Nullable
    public final Animation t3() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        r1.setDuration(300);
        r1.setInterpolator(this.f);
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        return r0;
    }

    protected void u3() {
        startAnimation(s3());
    }
}
