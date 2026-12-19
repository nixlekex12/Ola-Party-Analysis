package com.handmark.pulltorefresh.library.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
public class e extends d {
    private final Animation v;
    private final Matrix w;
    private final boolean x;
    private float y;
    private float z;

    public e(Context r8, PullToRefreshBase.Mode r9, PullToRefreshBase.Orientation r10, TypedArray r11) {
        super(r8, r9, r10, r11);
        this.x = r11.getBoolean(15, true);
        this.a.setScaleType(ImageView.ScaleType.MATRIX);
        Matrix r12 = new Matrix();
        this.w = r12;
        this.a.setImageMatrix(r12);
        RotateAnimation r13 = new RotateAnimation(0.0f, 720.0f, 1, 0.5f, 1, 0.5f);
        this.v = r13;
        r13.setInterpolator(d.u);
        r13.setDuration(1200);
        r13.setRepeatCount(-1);
        r13.setRepeatMode(1);
    }

    private void Ec() {
        Matrix r0 = this.w;
        if (r0 == null) goto L6;
        r0.reset();
        this.a.setImageMatrix(this.w);
        return;
    }

    @Override // com.handmark.pulltorefresh.library.internal.d
    protected void Bc() {
        this.a.clearAnimation();
        Ec();
    }

    @Override // com.handmark.pulltorefresh.library.internal.d
    protected int getDefaultDrawableResId() {
        return R.drawable.default_ptr_rotate;
    }

    @Override // com.handmark.pulltorefresh.library.internal.d, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.handmark.pulltorefresh.library.internal.d
    public void hc(Drawable r3) {
        if (r3 == null) goto L5;
        this.y = Math.round(r3.getIntrinsicWidth() / 2.0f);
        this.z = Math.round(r3.getIntrinsicHeight() / 2.0f);
        return;
    }

    @Override // com.handmark.pulltorefresh.library.internal.d
    protected void lc(float r4) {
        if (this.x == false) goto L5;
        float r5 = r4 * 90.0f;
    L6:
        this.w.setRotate(r5, this.y, this.z);
        this.a.setImageMatrix(this.w);
        return;
    L5:
        r5 = Math.max(0.0f, Math.min(180.0f, (r4 * 360.0f) - 180.0f));
        goto L6
    }
}
