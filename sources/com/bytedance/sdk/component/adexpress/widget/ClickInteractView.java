package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class ClickInteractView extends FrameLayout {
    private AnimatorSet icD;
    private ImageView pvs;

    public ClickInteractView(Context r1) {
        super(r1);
        vG();
        Jd();
    }

    private void Jd() {
        this.icD = new AnimatorSet();
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.pvs, "scaleX", new float[]{1.0f, 1.5f, 1.0f, 1.0f, 1.0f});
        r0.setDuration(2000);
        r0.setRepeatMode(2);
        r0.setRepeatCount(-1);
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.pvs, "scaleY", new float[]{1.0f, 1.5f, 1.0f, 1.0f, 1.0f});
        r1.setDuration(2000);
        r1.setRepeatMode(2);
        r1.setRepeatCount(-1);
        this.icD.playTogether(new Animator[]{r0, r1});
    }

    private void vG() {
        ImageView r0 = new ImageView(getContext());
        this.pvs = r0;
        r0.setImageResource(uc.Jd(getContext(), "tt_white_hand"));
        int r1 = (int) yiw.pvs(getContext(), 20.0f);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(r1, r1);
        r2.gravity = 17;
        addView(this.pvs, r2);
    }

    public void icD() {
        AnimatorSet r0 = this.icD;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    public void pvs() {
        AnimatorSet r0 = this.icD;
        if (r0 == null) goto L6;
        r0.start();
        return;
    }
}
