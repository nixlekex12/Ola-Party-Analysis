package com.yy.game.gamemodule.pkgame.gameresult.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.bubble.RelativePos;

/* JADX INFO: loaded from: classes5.dex */
public class BaseResultPager extends YYRelativeLayout {
    protected com.yy.weight.bubble.g a;
    protected BubbleTextView b;
    private Animation c;
    protected SVGAImageView d;
    protected boolean f;

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ View b;
        final /* synthetic */ BaseResultPager c;

        a(BaseResultPager r1, View r2, View r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            View r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (this.b == null) goto L13;
            BaseResultPager.S(this.c, r0.getMeasuredWidth() + this.b.getMeasuredWidth());
            if (BaseResultPager.T(this.c) == null) goto L12;
            this.b.startAnimation(BaseResultPager.T(this.c));
            return;
        L12:
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ BaseResultPager a;

        b(BaseResultPager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BaseResultPager.T(this.a) == null) goto L6;
            BaseResultPager.T(this.a).cancel();
            return;
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ com.yy.hiyo.dyres.inner.d a;
        final /* synthetic */ BaseResultPager b;

        c(BaseResultPager r1, com.yy.hiyo.dyres.inner.d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            this.b.d.setVisibility(0);
            if (this.b.getOtherBtnLikeView() == null) goto L5;
            this.b.getOtherBtnLikeView().setVisibility(8);
        L5:
            this.b.d.A();
            if (this.a != com.yy.game.a.A) goto L9;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023779").p("function_id", "like_pop"));
            return;
        }
    }

    class d implements com.opensource.svgaplayer.e {
        final /* synthetic */ BaseResultPager a;

        d(BaseResultPager r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            int r1 = 8;
            this.a.d.setVisibility(8);
            if (this.a.getOtherBtnLikeView() == null) goto L9;
            this.a.getOtherBtnLikeView().setEnabled(this.a.f);
            View r0 = this.a.getOtherBtnLikeView();
            if (this.a.f == false) goto L7;
            r1 = 0;
        L7:
            r0.setVisibility(r1);
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public BaseResultPager(Context r1) {
        super(r1);
        W();
    }

    public BaseResultPager(Context r1, AttributeSet r2) {
        super(r1, r2);
        W();
    }

    public BaseResultPager(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        W();
    }

    static /* synthetic */ void S(BaseResultPager r0, int r1) {
        r0.V(r1);
    }

    static /* synthetic */ Animation T(BaseResultPager r0) {
        return r0.c;
    }

    private void V(int r3) {
        if (this.c != null) goto L11;
        if (r3 > 0) goto L7;
        return;
    L7:
        if (e0.i() == false) goto L9;
        r3 = -r3;
    L9:
        TranslateAnimation r0 = new TranslateAnimation(0.0f, r3, 0.0f, 0.0f);
        this.c = r0;
        r0.setFillAfter(false);
        this.c.setRepeatCount(-1);
        this.c.setDuration(500);
        this.c.setStartOffset(1000);
        return;
    }

    private void W() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.game_result_like_textview, null);
        BubbleTextView r1 = (BubbleTextView) r0.findViewById(R.id.tv_like_tip);
        this.b = r1;
        r1.setFillColor(x0.b(R.color.game_like_pop_color));
        this.b.setCornerRadius(w0.d(3.0f));
        com.yy.weight.bubble.g r2 = new com.yy.weight.bubble.g(r0, this.b);
        this.a = r2;
        r2.l(false);
        this.a.m(false);
    }

    protected void U() {
        com.yy.weight.bubble.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    protected void X() {
        if (this.d != null) goto L9;
        YYSvgaImageView r0 = new YYSvgaImageView(getContext());
        this.d = r0;
        addView(r0, new RelativeLayout.LayoutParams(w0.d(80.0f), w0.d(120.0f)));
        int[] r1 = new int[2];
        if (getOtherBtnLikeView() == null) goto L7;
        getOtherBtnLikeView().getLocationInWindow(r1);
    L7:
        this.d.setTranslationX(r1[0] - ((w0.d(80.0f) - w0.d(36.0f)) / 2));
        this.d.setTranslationY(r1[1] - (w0.d(120.0f) - w0.d(45.0f)));
        this.d.setCallback(new d(this));
        this.d.setLoops(1);
        return;
    }

    protected boolean Y() {
        com.yy.weight.bubble.g r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isShowing() == false) goto L7;
        return true;
    }

    protected void Z(com.yy.hiyo.dyres.inner.d r3, boolean r4) {
        this.f = r4;
        X();
        DyResLoader.a.k(this.d, r3, new c(this, r3));
    }

    protected void b0(View r5) {
        RelativePos r0 = new RelativePos(0, 0);
        r0.i(2);
        this.a.s(r5, r0, 0, 10);
        this.a.k(5000);
    }

    protected void c0(View r2, View r3) {
        u.W(new a(this, r2, r3));
    }

    protected void d0() {
        u.W(new b(this));
    }

    public View getOtherBtnLikeView() {
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
