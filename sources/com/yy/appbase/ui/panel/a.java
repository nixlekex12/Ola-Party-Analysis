package com.yy.appbase.ui.panel;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.l;

/* JADX INFO: loaded from: classes5.dex */
public class a extends l {

    /* JADX INFO: renamed from: com.yy.appbase.ui.panel.a$a, reason: collision with other inner class name */
    class C0774a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ a a;

        C0774a(a r1) {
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
    }

    private void dimBg(boolean r2) {
        if (r2 == false) goto L5;
        ValueAnimator r3 = h.ofFloat(new float[]{0.0f, 0.5f});
    L6:
        r3.addUpdateListener(new C0774a(this));
        com.yy.base.ani.a.c(r3, this, "DimBgPanel");
        r3.start();
        return;
    L5:
        r3 = h.ofFloat(new float[]{0.5f, 0.0f});
        goto L6
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        dimBg(false);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        dimBg(true);
    }
}
