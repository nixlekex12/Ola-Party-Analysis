package com.yy.pushsvc.locknotification;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.pushsvc.util.ScreenUtil;

/* JADX INFO: loaded from: classes10.dex */
public class LockIndicator extends FrameLayout {
    private View indicatorView;
    private LinearLayout ll;

    public LockIndicator(@NonNull Context r1) {
        super(r1);
        init(r1);
    }

    public LockIndicator(@NonNull Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        init(r1);
    }

    public LockIndicator(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        init(r1);
    }

    private void init(Context r3) {
        this.ll = new LinearLayout(getContext());
        View r0 = new View(r3);
        this.indicatorView = r0;
        r0.setBackgroundResource(R.drawable.shape_indicator_fore);
        addView(this.ll);
        addView(this.indicatorView);
    }

    private void setIndicatorWidth(int r3) {
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) this.indicatorView.getLayoutParams();
        r0.gravity = 8388611;
        r0.width = r3;
    }

    public int getIndicatorWidth() {
        return this.indicatorView.getWidth();
    }

    public void setIndicatorTranslationX(float r2) {
        this.indicatorView.setTranslationX(r2);
    }

    public void setSize(int r5) {
        if (r5 > 1) goto L5;
        setVisibility(8);
    L9:
        invalidate();
        return;
    L5:
        int r0 = 0;
    L6:
        if (r0 >= r5) goto L8;
        View r1 = View.inflate(getContext(), R.layout.view_dot, null);
        this.ll.addView(r1);
        r0 = r0 + 1;
        goto L6
    L8:
        setIndicatorWidth(ScreenUtil.dpToPx(13.0f));
        goto L9
    }
}
