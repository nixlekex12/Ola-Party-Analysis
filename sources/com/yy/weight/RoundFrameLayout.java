package com.yy.weight;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes10.dex */
public class RoundFrameLayout extends YYFrameLayout {
    private float a;
    private boolean b;
    private ViewOutlineProvider c;

    class a extends ViewOutlineProvider {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ float c;
        final /* synthetic */ RoundFrameLayout d;

        a(RoundFrameLayout r1, int r2, int r3, float r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View r7, Outline r8) {
            r8.setRoundRect(0, 0, this.a, this.b, this.c);
        }
    }

    public RoundFrameLayout(Context r2) {
        this(r2, null);
    }

    public RoundFrameLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public RoundFrameLayout(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.b = true;
        if (r4 == null) goto L6;
        TypedArray r6 = r3.obtainStyledAttributes(r4, new int[]{R.attr.RoundFrameLayout_radius});
        this.a = r6.getDimensionPixelSize(0, 0);
        r6.recycle();
        return;
    }

    private boolean gc() {
        return false;
    }

    private void hc(float r6) {
        if (this.b == true) goto L6;
        return;
    L6:
        if (gc() == true) goto L18;
        int r0 = getWidth();
        int r3 = getHeight();
        if (r0 == 0) goto L15;
        if (r3 == 0) goto L15;
        if (r6 <= 0.0f) goto L15;
        this.c = new a(this, r0, r3, r6);
        setClipToOutline(true);
        setOutlineProvider(this.c);
    L15:
        if (this.c == null) goto L17;
        this.c = null;
        setOutlineProvider(null);
    L17:
        setClipToOutline(false);
    L18:
        this.a = Math.max(r6, 0.0f);
        this.b = false;
        postInvalidate();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r6) {
        if (gc() == false) goto L5;
        Path r0 = new Path();
        RectF r1 = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float r2 = this.a;
        r0.addRoundRect(r1, r2, r2, Path.Direction.CW);
        r6.clipPath(r0, Region.Op.INTERSECT);
    L5:
        super.dispatchDraw(r6);
    }

    public float getRoundRadius() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        if (r1 != r3) goto L5;
        if (r2 != r4) goto L5;
    L6:
        hc(this.a);
        return;
    L5:
        this.b = true;
        goto L6
    }

    public void setRoundRadius(float r2) {
        this.b = true;
        hc(r2);
    }
}
