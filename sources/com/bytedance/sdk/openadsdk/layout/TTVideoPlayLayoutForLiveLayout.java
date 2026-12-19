package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;

/* JADX INFO: loaded from: classes2.dex */
public class TTVideoPlayLayoutForLiveLayout extends PAGRelativeLayout {
    public TTVideoPlayLayoutForLiveLayout(Context r2) {
        this(r2, null);
    }

    public TTVideoPlayLayoutForLiveLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TTVideoPlayLayoutForLiveLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        pvs(r1);
    }

    private void pvs(Context r6) {
        setBackgroundColor(Color.parseColor("#000000"));
        setId(520093726);
        int r0 = Pj.icD(r6, 60.0f);
        PAGFrameLayout r1 = new PAGFrameLayout(r6);
        r1.setId(kj.nS);
        r1.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        r1.setBackgroundColor(0);
        addView(r1);
        PAGImageView r2 = new PAGImageView(r6);
        r2.setId(kj.Lxj);
        r2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r1.addView(r2);
        PAGProgressBar r3 = new PAGProgressBar(r6);
        r3.setId(kj.VVr);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(r0, r0);
        r4.gravity = 17;
        r3.setLayoutParams(r4);
        r3.setIndeterminateDrawable(so.pvs(r6, "tt_video_loading_progress_bar"));
        r1.addView(r3);
        PAGImageView r5 = new PAGImageView(r6);
        r5.setId(kj.BiC);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-2, -2);
        r7.addRule(13);
        r5.setLayoutParams(r7);
        r5.setScaleType(ImageView.ScaleType.CENTER);
        r5.setImageDrawable(so.pvs(r6, "tt_play_movebar_textpage"));
        r5.setVisibility(8);
        addView(r5);
        View r8 = new TTVideoAdCoverLayout(r6);
        r8.setId(kj.Oa);
        r8.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(r8);
    }
}
