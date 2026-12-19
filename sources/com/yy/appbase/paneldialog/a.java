package com.yy.appbase.paneldialog;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import com.live.party.R;
import com.yy.appbase.service.web.c;
import com.yy.appbase.service.web.d;
import com.yy.appbase.ui.webview.WebViewPage;
import com.yy.base.ani.h;
import com.yy.framework.core.ui.l;

/* JADX INFO: loaded from: classes5.dex */
class a extends l {
    private WebViewPage a;

    /* JADX INFO: renamed from: com.yy.appbase.paneldialog.a$a, reason: collision with other inner class name */
    class C0749a implements d {
        final /* synthetic */ a a;

        C0749a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.web.d
        public void a() {
            a.U(this.a, true);
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void onRefreshComplete(String r1, String r2) {
            c.b(this, r1, r2);
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void showNetError(String r1, int r2, String r3, String r4) {
            c.c(this, r1, r2, r3, r4);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ a a;

        b(a r1) {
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
        X();
        setShowAnim(W());
        setHideAnim(V());
    }

    static /* synthetic */ void U(a r0, boolean r1) {
        r0.hide(r1);
    }

    private Animation V() {
        AnimationSet r0 = new AnimationSet(false);
        r0.addAnimation(new AlphaAnimation(1.0f, 0.0f));
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        r0.setDuration(200);
        return r0;
    }

    private Animation W() {
        AnimationSet r0 = new AnimationSet(false);
        ScaleAnimation r1 = new ScaleAnimation(0.5f, 1.0f, 0.5f, 1.0f, 1, 0.5f, 1, 0.5f);
        r0.addAnimation(new AlphaAnimation(0.5f, 1.0f));
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        r0.setDuration(200);
        return r0;
    }

    private void X() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.room_panel_dialog_web_view, this, false);
        WebViewPage r1 = (WebViewPage) r0.findViewById(R.id.webview_page);
        this.a = r1;
        r1.setClipToOutline(true);
        setContent(r0);
        this.a.setWebPageCallback(new C0749a(this));
        this.a.setBackground(0);
    }

    private void dimBg(boolean r2) {
        if (r2 == false) goto L5;
        ValueAnimator r3 = h.ofFloat(new float[]{0.0f, 0.5f});
    L6:
        r3.addUpdateListener(new b(this));
        com.yy.base.ani.a.c(r3, this, "");
        r3.start();
        return;
    L5:
        r3 = h.ofFloat(new float[]{0.5f, 0.0f});
        goto L6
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

    public void setData(String r3) {
        this.a.lc("", r3);
    }
}
