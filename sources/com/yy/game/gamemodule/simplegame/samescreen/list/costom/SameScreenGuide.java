package com.yy.game.gamemodule.simplegame.samescreen.list.costom;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes5.dex */
public class SameScreenGuide extends YYConstraintLayout implements View.OnClickListener {
    View d;
    View f;
    ValueAnimator g;
    ValueAnimator h;
    ValueAnimator i;
    ValueAnimator j;
    public Runnable k;
    public Runnable l;
    private View m;
    private View n;

    class a implements Runnable {
        final /* synthetic */ SameScreenGuide a;

        a(SameScreenGuide r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SameScreenGuide.r3(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ SameScreenGuide a;

        b(SameScreenGuide r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.g.start();
            this.a.h.start();
            SameScreenGuide.s3(this.a).setPivotX(0.0f);
            SameScreenGuide.s3(this.a).setPivotY(SameScreenGuide.s3(this.a).getMeasuredHeight());
            SameScreenGuide.t3(this.a).setPivotX(SameScreenGuide.t3(this.a).getMeasuredWidth());
            SameScreenGuide.t3(this.a).setPivotY(SameScreenGuide.t3(this.a).getMeasuredHeight());
            this.a.i.start();
            this.a.j.start();
            SameScreenGuide r0 = this.a;
            r0.postDelayed(r0.k, 3000);
        }
    }

    public SameScreenGuide(@NonNull Context r2) {
        this(r2, null);
    }

    public SameScreenGuide(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SameScreenGuide(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        u3();
    }

    static /* synthetic */ void r3(SameScreenGuide r0) {
        r0.v3();
    }

    static /* synthetic */ View s3(SameScreenGuide r0) {
        return r0.m;
    }

    static /* synthetic */ View t3(SameScreenGuide r0) {
        return r0.n;
    }

    private void u3() {
        View.inflate(getContext(), R.layout.game_view_samescreen_guide, this);
        this.d = findViewById(R.id.samescreen_top_tip);
        this.f = findViewById(R.id.samescreen_bottom_tip);
        this.m = findViewById(R.id.left_flag);
        this.n = findViewById(R.id.right_flag);
        setOnClickListener(this);
        this.d.setRotation(180.0f);
        ObjectAnimator r0 = g.b(this.m, "rotation", new float[]{0.0f, 30.0f});
        this.i = r0;
        r0.setRepeatCount(-1);
        this.i.setRepeatMode(2);
        this.i.setDuration(600);
        ObjectAnimator r1 = g.b(this.n, "rotation", new float[]{0.0f, -30.0f});
        this.j = r1;
        r1.setRepeatCount(-1);
        this.j.setRepeatMode(2);
        this.j.setDuration(600);
        this.g = g.b(this.d, "translationY", new float[]{0.0f, 50.0f, 0.0f});
        this.h = g.b(this.f, "translationY", new float[]{0.0f, -50.0f, 0.0f});
        this.g.setDuration(1000);
        this.h.setDuration(1000);
        this.g.setRepeatMode(2);
        this.g.setRepeatCount(-1);
        this.h.setRepeatMode(2);
        this.h.setRepeatCount(-1);
        this.k = new a(this);
        b r2 = new b(this);
        this.l = r2;
        postDelayed(r2, 500);
    }

    private void v3() {
    L8:
        e = move-exception;
        m.l("SameScreenGuide", "removeSelf error %s", new Object[]{e});
        return;
    L3:
        if (getParent() != null) goto L5;
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L14;
        ((ViewGroup) getParent()).removeView(this);     // Catch: Exception -> L8
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r1) {
        v3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.l == null) goto L17;
        getHandler().removeCallbacks(this.l);
        getHandler().removeCallbacks(this.k);
        ValueAnimator r0 = this.g;
        if (r0 == null) goto L7;
        r0.cancel();
    L7:
        ValueAnimator r1 = this.h;
        if (r1 == null) goto L10;
        r1.cancel();
    L10:
        ValueAnimator r2 = this.i;
        if (r2 == null) goto L13;
        r2.cancel();
    L13:
        ValueAnimator r3 = this.j;
        if (r3 == null) goto L18;
        r3.cancel();
        return;
    L18:
        return;
    }
}
