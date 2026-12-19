package com.yy.pushsvc.locknotification;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.live.party.R;

/* JADX INFO: loaded from: classes10.dex */
public class PushGalleryIndicator extends FrameLayout {
    private View indicatorView;

    public PushGalleryIndicator(Context r1) {
        super(r1);
        init(r1);
    }

    public PushGalleryIndicator(Context r1, AttributeSet r2) {
        super(r1, r2);
        init(r1);
    }

    public PushGalleryIndicator(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        init(r1);
    }

    private void init(Context r2) {
        setBackgroundResource(R.drawable.shape_indicator_bg);
        View r0 = new View(r2);
        this.indicatorView = r0;
        r0.setBackgroundResource(R.drawable.shape_indicator_fore);
        addView(this.indicatorView);
    }

    public int getIndicatorWidth() {
        return this.indicatorView.getWidth();
    }

    public void setIndicatorTranslationX(float r2) {
        this.indicatorView.setTranslationX(r2);
    }

    public void setIndicatorWidth(int r3) {
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) this.indicatorView.getLayoutParams();
        r0.gravity = 8388611;
        r0.width = r3;
    }
}
