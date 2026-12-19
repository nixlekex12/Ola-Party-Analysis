package com.bytedance.sdk.openadsdk.core.ugen.component.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.bytedance.adsdk.ugeno.component.frame.UGFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class UGVideoPlaceholderView extends UGFrameLayout {
    private final UGFrameLayout icD;
    private final UGFrameLayout pvs;

    public UGVideoPlaceholderView(Context r4) {
        super(r4);
        UGFrameLayout r0 = new UGFrameLayout(r4);
        this.pvs = r0;
        addView(r0, new FrameLayout.LayoutParams(-1, -1));
        UGFrameLayout r1 = new UGFrameLayout(r4);
        this.icD = r1;
        r1.setBackgroundColor(0);
        addView(r1, new FrameLayout.LayoutParams(-1, -1));
    }

    public UGFrameLayout getVideoView() {
        return this.pvs;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener r2) {
        this.icD.setOnClickListener(r2);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener r2) {
        this.icD.setOnTouchListener(r2);
    }
}
