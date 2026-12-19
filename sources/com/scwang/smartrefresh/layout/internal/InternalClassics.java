package com.scwang.smartrefresh.layout.internal;

import android.R;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.api.h;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalClassics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class InternalClassics<T extends InternalClassics> extends b {
    protected TextView c;
    protected ImageView d;
    protected ImageView f;
    protected LinearLayout g;
    protected h h;
    protected a i;
    protected d j;
    protected Integer k;
    protected Integer l;
    protected int m;
    protected int n;
    protected int o;
    protected int p;

    public InternalClassics(Context r7, AttributeSet r8, int r9) {
        super(r7, r8, r9);
        this.n = 500;
        this.o = 20;
        this.p = 20;
        this.b = SpinnerStyle.Translate;
        this.d = new ImageView(r7);
        this.f = new ImageView(r7);
        TextView r10 = new TextView(r7);
        this.c = r10;
        r10.setTextColor(-10066330);
        LinearLayout r11 = new LinearLayout(r7);
        this.g = r11;
        r11.setGravity(1);
        this.g.setOrientation(1);
        ImageView r12 = this.d;
        TextView r13 = this.c;
        ImageView r0 = this.f;
        LinearLayout r1 = this.g;
        com.scwang.smartrefresh.layout.util.b r2 = new com.scwang.smartrefresh.layout.util.b();
        r13.setId(1);
        r12.setId(2);
        r0.setId(3);
        r1.setId(R.id.widget_frame);
        r1.addView(r13, new LinearLayout.LayoutParams(-2, -2));
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-2, -2);
        r14.addRule(13);
        addView(r1, r14);
        RelativeLayout.LayoutParams r15 = new RelativeLayout.LayoutParams(r2.a(20.0f), r2.a(20.0f));
        r15.addRule(15);
        r15.addRule(0, R.id.widget_frame);
        addView(r12, r15);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(r15);
        r5.addRule(15);
        r5.addRule(0, R.id.widget_frame);
        r0.animate().setInterpolator(new LinearInterpolator());
        addView(r0, r5);
        if (getPaddingTop() != 0) goto L9;
        if (getPaddingBottom() != 0) goto L7;
        int r16 = getPaddingLeft();
        int r17 = r2.a(20.0f);
    L11:
        this.o = r17;
        int r3 = getPaddingRight();
        int r4 = r2.a(20.0f);
        this.p = r4;
        setPadding(r16, r17, r3, r4);
    L14:
        if (isInEditMode() == false) goto L16;
        r12.setVisibility(8);
        return;
    L16:
        r0.setVisibility(8);
        return;
    L7:
        int r18 = getPaddingLeft();
        int r19 = r2.a(20.0f);
        this.o = r19;
        int r6 = getPaddingRight();
        int r20 = getPaddingBottom();
        this.p = r20;
        setPadding(r18, r19, r6, r20);
        goto L14
    L9:
        if (getPaddingBottom() != 0) goto L12;
        r16 = getPaddingLeft();
        r17 = getPaddingTop();
        goto L11
    L12:
        this.o = getPaddingTop();
        this.p = getPaddingBottom();
        goto L14
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void b(@NonNull h r1, int r2, int r3) {
        this.h = r1;
        r1.c(this, this.m);
    }

    protected T d() {
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void g(@NonNull i r1, int r2, int r3) {
        ImageView r4 = this.f;
        if (r4.getVisibility() == 0) goto L9;
        r4.setVisibility(0);
        Object r5 = this.f.getDrawable();
        if ((r5 instanceof Animatable) == false) goto L7;
        ((Animatable) r5).start();
        return;
    L7:
        r4.animate().rotation(36000.0f).setDuration(100000);
        return;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public int h(@NonNull i r3, boolean r4) {
        ImageView r5 = this.f;
        Object r6 = r5.getDrawable();
        if ((r6 instanceof Animatable) == false) goto L7;
        Animatable r7 = (Animatable) r6;
        if (r7.isRunning() == false) goto L8;
        r7.stop();
    L8:
        r5.setVisibility(8);
        return this.n;
    L7:
        r5.animate().rotation(0.0f).setDuration(0);
        goto L8
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void j(@NonNull i r1, int r2, int r3) {
        g(r1, r2, r3);
    }

    public T l(@ColorInt int r2) {
        this.k = Integer.valueOf(r2);
        this.c.setTextColor(r2);
        a r0 = this.i;
        if (r0 == null) goto L5;
        r0.a(r2);
    L5:
        d r1 = this.j;
        if (r1 == null) goto L9;
        r1.a(r2);
    L9:
        return (T) d();
    }

    public T m(@ColorInt int r2) {
        Integer r3 = Integer.valueOf(r2);
        this.l = r3;
        this.m = r3.intValue();
        h r4 = this.h;
        if (r4 == null) goto L6;
        r4.c(this, this.l.intValue());
    L6:
        return (T) d();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView r0 = this.d;
        ImageView r1 = this.f;
        r0.animate().cancel();
        r1.animate().cancel();
        Object r2 = this.f.getDrawable();
        if ((r2 instanceof Animatable) == false) goto L8;
        Animatable r3 = (Animatable) r2;
        if (r3.isRunning() == false) goto L9;
        r3.stop();
        return;
    L9:
        return;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int r5, int r6) {
        if (View.MeasureSpec.getMode(r6) != 1073741824) goto L5;
        setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
    L6:
        super.onMeasure(r5, r6);
        return;
    L5:
        setPadding(getPaddingLeft(), this.o, getPaddingRight(), this.p);
        goto L6
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    @Deprecated
    public void setPrimaryColors(@ColorInt int... r5) {
        if (r5.length > 0) goto L5;
        return;
    L5:
        if ((getBackground() instanceof BitmapDrawable) == true) goto L10;
        if (this.l != null) goto L10;
        m(r5[0]);
        this.l = null;
    L10:
        if (this.k == null) goto L12;
        return;
    L12:
        if (r5.length <= 1) goto L14;
        l(r5[1]);
    L18:
        this.k = null;
        return;
    L14:
        int r0 = -1;
        if (r5[0] != (-1)) goto L17;
        r0 = -10066330;
    L17:
        l(r0);
        goto L18
    }
}
