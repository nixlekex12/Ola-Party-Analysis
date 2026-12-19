package com.scwang.smartrefresh.layout.footer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.c;
import com.live.party.R;
import com.scwang.smartrefresh.layout.api.e;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class BallPulseFooter extends b implements e {
    protected boolean c;
    protected boolean d;
    protected Paint f;
    protected int g;
    protected int h;
    protected float i;
    protected float[] j;
    protected boolean k;
    protected ArrayList<ValueAnimator> l;
    protected Map<ValueAnimator, ValueAnimator.AnimatorUpdateListener> m;

    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int a;
        final /* synthetic */ View b;
        final /* synthetic */ BallPulseFooter c;

        a(BallPulseFooter r1, int r2, View r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r3) {
            this.c.j[this.a] = ((Float) r3.getAnimatedValue()).floatValue();
            this.b.postInvalidate();
        }
    }

    public BallPulseFooter(@NonNull Context r2) {
        this(r2, null);
    }

    public BallPulseFooter(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public BallPulseFooter(@NonNull Context r5, @Nullable AttributeSet r6, @AttrRes int r7) {
        super(r5, r6, r7);
        this.g = -1118482;
        this.h = -1615546;
        this.j = new float[]{1.0f, 1.0f, 1.0f};
        this.m = new HashMap();
        setMinimumHeight(com.scwang.smartrefresh.layout.util.b.b(60.0f));
        TypedArray r8 = r5.obtainStyledAttributes(r6, new int[]{R.attr.srlAnimatingColor, R.attr.srlClassicsSpinnerStyle, R.attr.srlNormalColor});
        int r1 = 0;
        if (r8.hasValue(2) == false) goto L6;
        l(r8.getColor(2, 0));
    L6:
        if (r8.hasValue(0) == false) goto L8;
        d(r8.getColor(0, 0));
    L8:
        this.b = SpinnerStyle.Translate;
        this.b = SpinnerStyle.values()[r8.getInt(1, this.b.ordinal())];
        r8.recycle();
        this.i = com.scwang.smartrefresh.layout.util.b.b(4.0f);
        Paint r9 = new Paint();
        this.f = r9;
        r9.setColor(-1);
        this.f.setStyle(Paint.Style.FILL);
        this.f.setAntiAlias(true);
        this.l = new ArrayList();
        int[] r10 = {120, 240, 360};
    L9:
        if (r1 >= 3) goto L11;
        ValueAnimator r0 = ValueAnimator.ofFloat(new float[]{1.0f, 0.3f, 1.0f});
        r0.setDuration(750);
        r0.setRepeatCount(-1);
        r0.setTarget(Integer.valueOf(r1));
        r0.setStartDelay(r10[r1]);
        this.m.put(r0, new a(this, r1, this));
        this.l.add(r0);
        r1 = r1 + 1;
        goto L9
    }

    @Override // com.scwang.smartrefresh.layout.api.e
    public boolean a(boolean r1) {
        return false;
    }

    public BallPulseFooter d(@ColorInt int r2) {
        this.h = r2;
        this.d = true;
        if (this.k == false) goto L5;
        this.f.setColor(r2);
    L5:
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r9) {
        int r0 = getWidth();
        int r1 = getHeight();
        float r2 = Math.min(r0, r1);
        float r3 = this.i;
        float r4 = (r2 - (r3 * 2.0f)) / 6.0f;
        float r5 = 2.0f * r4;
        float r6 = (r0 / 2) - (r3 + r5);
        float r7 = r1 / 2;
        int r8 = 0;
    L4:
        if (r8 >= 3) goto L6;
        r9.save();
        float r10 = r8;
        r9.translate(((r5 * r10) + r6) + (this.i * r10), r7);
        float r11 = this.j[r8];
        r9.scale(r11, r11);
        r9.drawCircle(0.0f, 0.0f, r4, this.f);
        r9.restore();
        r8 = r8 + 1;
        goto L4
    L6:
        super.dispatchDraw(r9);
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void g(@NonNull i r1, int r2, int r3) {
        if (this.k == false) goto L5;
        return;
    L5:
        int r4 = 0;
    L7:
        if (r4 >= this.l.size()) goto L12;
        ValueAnimator r5 = this.l.get(r4);
        ValueAnimator.AnimatorUpdateListener r6 = this.m.get(r5);
        if (r6 == null) goto L11;
        r5.addUpdateListener(r6);
    L11:
        r5.start();
        r4 = r4 + 1;
        goto L7
    L12:
        this.k = true;
        this.f.setColor(this.h);
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public int h(@NonNull i r2, boolean r3) {
        ArrayList<ValueAnimator> r4 = this.l;
        if (r4 != null) goto L5;
    L12:
        this.f.setColor(this.g);
        return 0;
    L5:
        if (this.k == false) goto L12;
        this.k = false;
        this.j = new float[]{1.0f, 1.0f, 1.0f};
        Iterator<ValueAnimator> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L12;
        ValueAnimator r0 = r5.next();
        if (r0 == null) goto L8;
        r0.removeAllUpdateListeners();
        r0.end();
        goto L8
    }

    public BallPulseFooter l(@ColorInt int r2) {
        this.g = r2;
        this.c = true;
        if (this.k == true) goto L5;
        this.f.setColor(r2);
    L5:
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.l == null) goto L8;
        int r0 = 0;
    L6:
        if (r0 >= this.l.size()) goto L10;
        this.l.get(r0).cancel();
        this.l.get(r0).removeAllListeners();
        this.l.get(r0).removeAllUpdateListeners();
        r0 = r0 + 1;
        goto L6
    L10:
        return;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    @Deprecated
    public void setPrimaryColors(@ColorInt int... r4) {
        if (this.d == true) goto L8;
        if (r4.length <= 1) goto L8;
        d(r4[0]);
        this.d = false;
    L8:
        if (this.c == false) goto L10;
        return;
    L10:
        if (r4.length <= 1) goto L14;
        int r5 = r4[1];
    L12:
        l(r5);
    L16:
        this.c = false;
        return;
    L14:
        if (r4.length <= 0) goto L16;
        r5 = c.c(-1711276033, r4[0]);
        goto L12
    }
}
