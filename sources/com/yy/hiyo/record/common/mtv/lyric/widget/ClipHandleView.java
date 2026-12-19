package com.yy.hiyo.record.common.mtv.lyric.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes9.dex */
public class ClipHandleView extends YYFrameLayout {
    private float a;
    private float b;
    private float c;
    private int d;
    private float f;
    private ClipLyricView.e g;

    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ ClipHandleView a;

        a(ClipHandleView r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r2) {
            float r3 = ((Float) r2.getAnimatedValue()).floatValue();
            this.a.setTranslationY(r3);
        }
    }

    public ClipHandleView(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ClipHandleView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        TypedArray r6 = r3.obtainStyledAttributes(r4, new int[]{R.attr.view_position});
        int r7 = r6.getInt(0, 0);
        r6.recycle();
        this.d = r7;
        gc(r3);
    }

    private void gc(Context r2) {
        int r0 = this.d;
        LayoutInflater r3 = LayoutInflater.from(r2);
        if (r0 != 0) goto L5;
        int r1 = R.layout.view_clip_handle_start;
    L6:
        r3.inflate(r1, this);
        return;
    L5:
        r1 = R.layout.view_clip_handle_end;
        goto L6
    }

    public float getCurrentTranY() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void hc(float r1) {
        this.a = r1;
        setTranslationY(r1);
    }

    public void jc(float r4) {
        ValueAnimator r0 = h.ofFloat(new float[]{this.a, r4});
        r0.addUpdateListener(new a(this));
        r0.setDuration(200);
        com.yy.base.ani.a.c(r0, this, "");
        r0.start();
        this.a = r4;
    }

    public void lc(float r1, float r2) {
        this.b = r1;
        this.c = r2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r4) {
        getParent().requestDisallowInterceptTouchEvent(true);
        if (r4.getAction() != 0) goto L6;
    L4:
        this.f = r4.getRawY();
    L21:
        return true;
    L6:
        if (r4.getAction() != 2) goto L15;
        float r0 = r4.getRawY() - this.f;
        float r2 = getTranslationY() + r0;
        if (r2 <= this.b) goto L4;
        if (r2 >= this.c) goto L4;
        this.a = r2;
        setTranslationY(r2);
        ClipLyricView.e r1 = this.g;
        if (r1 == null) goto L4;
        r1.a(this.a);
        goto L4
    L15:
        if (r4.getAction() != 3) goto L17;
    L18:
        ClipLyricView.e r5 = this.g;
        if (r5 == null) goto L21;
        r5.b(this.a);
        goto L21
    L17:
        if (r4.getAction() != 1) goto L21;
        goto L18
    }

    public void setHandleMoveListener(ClipLyricView.e r1) {
        this.g = r1;
    }
}
