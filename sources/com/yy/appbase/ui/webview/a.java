package com.yy.appbase.ui.webview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.RelativeLayout;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.l;

/* JADX INFO: loaded from: classes5.dex */
public class a extends l {
    private WebViewPage a;

    /* JADX INFO: renamed from: com.yy.appbase.ui.webview.a$a, reason: collision with other inner class name */
    class C0777a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ a a;

        C0777a(a r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r3) {
            int r4 = (int) (((Float) r3.getAnimatedValue()).floatValue() * 255.0f);
            this.a.setBackgroundColor(Color.argb(r4, 0, 0, 0));
        }
    }

    public a(Context r1) {
        super(r1);
        W();
        setShowAnim(V());
        setHideAnim(U());
    }

    private Animation U() {
        AnimationSet r0 = new AnimationSet(false);
        ScaleAnimation r1 = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        r1.setDuration(100);
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        return r0;
    }

    private Animation V() {
        AnimationSet r0 = new AnimationSet(false);
        ScaleAnimation r1 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        r1.setDuration(100);
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        return r0;
    }

    private void W() {
        this.a = new WebViewPage(getContext());
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        r0.addRule(13);
        setContent(this.a, r0);
    }

    private boolean Z(int r1, int r2) {
        if (r1 <= 0) goto L6;
        if (r2 <= 0) goto L8;
        return true;
    L8:
        return false;
    L6:
        return false;
    }

    private void dimBg(boolean r2) {
        if (r2 == false) goto L5;
        ValueAnimator r3 = h.ofFloat(new float[]{0.0f, 0.5f});
    L6:
        r3.addUpdateListener(new C0777a(this));
        com.yy.base.ani.a.c(r3, this, "WebviewPanel_dimBg");
        r3.start();
        return;
    L5:
        r3 = h.ofFloat(new float[]{0.5f, 0.0f});
        goto L6
    }

    public void X() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        r0.addRule(12);
        setContent(this.a, r0);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    public void Y(String r2, int r3, int r4) {
        if (Z(r3, r4) == false) goto L5;
        RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.a.getLayoutParams();
        r0.width = r3;
        r0.height = r4;
    L5:
        this.a.lc(null, r2);
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        dimBg(false);
        WebViewPage r0 = this.a;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        dimBg(true);
    }

    public void setData(String r2) {
        Y(r2, 0, 0);
    }
}
