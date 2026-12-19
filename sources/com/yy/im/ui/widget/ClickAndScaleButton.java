package com.yy.im.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes9.dex */
public class ClickAndScaleButton extends YYTextView {
    private Context a;
    private boolean b;
    private View c;

    public ClickAndScaleButton(Context r2, AttributeSet r3) {
        super(r2, r3, 0);
        this.a = r2;
    }

    public ClickAndScaleButton(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    private synchronized void b(int r3, boolean r4) {
        monitor-enter(this);
        Animation r5 = AnimationUtils.loadAnimation(this.a, r3);     // Catch: Throwable -> L8
        r5.setDuration(80);     // Catch: Throwable -> L8
        r5.setFillAfter(r4);     // Catch: Throwable -> L8
        startAnimation(r5);     // Catch: Throwable -> L8
        View r6 = this.c;     // Catch: Throwable -> L8
        if (r6 == null) goto L6;
        r6.startAnimation(r5);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        super.onTouchEvent(r3);
        if (this.b == true) goto L13;
        int r4 = r3.getAction() & 255;
        if (r4 == 0) goto L11;
        if (r4 != 1) goto L8;
    L10:
        b(R.anim.btn_click_to_zoom_in_anim, false);
        goto L13
    L8:
        if (r4 == 3) goto L10;
    L11:
        b(R.anim.btn_click_to_zoom_out_anim, true);
    L13:
        return !this.b;
    }

    public void setBtnShadowView(View r1) {
        this.c = r1;
    }

    public void setDownloading(boolean r2) {
        this.b = r2;
        if (r2 == false) goto L7;
        setBackgroundResource(R.drawable.bg_btn_im_downloading);
        View r3 = this.c;
        if (r3 == null) goto L12;
        int r0 = 8;
    L10:
        r3.setVisibility(r0);
        return;
    L12:
        return;
    L7:
        setBackgroundResource(R.drawable.bg_btn_im_game_card_join);
        r3 = this.c;
        if (r3 == null) goto L13;
        r0 = 0;
        goto L10
    }
}
