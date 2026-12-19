package com.handmark.pulltorefresh.library.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public class b extends d {
    private final Animation v;
    private final Animation w;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PullToRefreshBase.Mode.values().length];
            a = r0;
            r0[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public b(Context r10, PullToRefreshBase.Mode r11, PullToRefreshBase.Orientation r12, TypedArray r13) {
        super(r10, r11, r12, r13);
        if (r11 != PullToRefreshBase.Mode.PULL_FROM_START) goto L5;
        int r14 = -180;
    L6:
        float r15 = r14;
        RotateAnimation r16 = new RotateAnimation(0.0f, r15, 1, 0.5f, 1, 0.5f);
        this.v = r16;
        Interpolator r17 = d.u;
        r16.setInterpolator(r17);
        r16.setDuration(150);
        r16.setFillAfter(true);
        RotateAnimation r18 = new RotateAnimation(r15, 0.0f, 1, 0.5f, 1, 0.5f);
        this.w = r18;
        r18.setInterpolator(r17);
        r18.setDuration(150);
        r18.setFillAfter(true);
        return;
    L5:
        r14 = 180;
        goto L6
    }

    private float getDrawableRotationAngle() {
        int r0 = a.a[this.c.ordinal()];
        if (r0 == 1) goto L12;
        if (r0 == 2) goto L8;
    L10:
        return 0.0f;
    L8:
        if (this.d != PullToRefreshBase.Orientation.HORIZONTAL) goto L10;
        return 270.0f;
    L12:
        if (this.d != PullToRefreshBase.Orientation.HORIZONTAL) goto L14;
        return 90.0f;
    L14:
        return 180.0f;
    }

    @Override // com.handmark.pulltorefresh.library.internal.d
    protected void Bc() {
        this.a.clearAnimation();
    }

    @Override // com.handmark.pulltorefresh.library.internal.d
    protected int getDefaultDrawableResId() {
        return R.drawable.default_ptr_flip;
    }

    @Override // com.handmark.pulltorefresh.library.internal.d, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.handmark.pulltorefresh.library.internal.d
    protected void hc(Drawable r6) {
        if (r6 == null) goto L5;
        int r0 = r6.getIntrinsicHeight();
        int r7 = r6.getIntrinsicWidth();
        ViewGroup.LayoutParams r1 = this.a.getLayoutParams();
        int r2 = Math.max(r0, r7);
        r1.height = r2;
        r1.width = r2;
        this.a.requestLayout();
        this.a.setScaleType(ImageView.ScaleType.MATRIX);
        Matrix r3 = new Matrix();
        r3.postTranslate((r1.width - r7) / 2.0f, (r1.height - r0) / 2.0f);
        r3.postRotate(getDrawableRotationAngle(), r1.width / 2.0f, r1.height / 2.0f);
        this.a.setImageMatrix(r3);
        return;
    }

    @Override // com.handmark.pulltorefresh.library.internal.d
    protected void lc(float r1) {
    }
}
