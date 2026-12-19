package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class FullRewardExpressBackupView extends BackupView {
    private FrameLayout IP;
    private NativeExpressView Ju;
    private FrameLayout pvs;

    public FullRewardExpressBackupView(@NonNull Context r1) {
        super(r1);
        this.icD = r1;
    }

    private void icD() {
        this.yiw = Pj.icD(this.icD, this.Ju.getExpectExpressWidth());
        this.so = Pj.icD(this.icD, this.Ju.getExpectExpressWidth());
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 != null) goto L5;
        r0 = new ViewGroup.LayoutParams(this.yiw, this.so);
    L5:
        r0.width = this.yiw;
        r0.height = this.so;
        if ((r0 instanceof FrameLayout.LayoutParams) == false) goto L8;
        ((FrameLayout.LayoutParams) r0).gravity = 17;
    L8:
        setLayoutParams(r0);
        this.vG.ae();
        vG();
    }

    private void vG() {
        PAGFrameLayout r0 = new PAGFrameLayout(this.icD);
        this.pvs = r0;
        addView(r0, new FrameLayout.LayoutParams(-1, -1));
        PAGFrameLayout r1 = new PAGFrameLayout(this.icD);
        this.IP = r1;
        this.pvs.addView(r1, new FrameLayout.LayoutParams(-1, -1));
        this.IP.removeAllViews();
    }

    public View getBackupContainerBackgroundView() {
        return this.pvs;
    }

    public FrameLayout getVideoContainer() {
        return this.IP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected void pvs(View r2, int r3, com.bytedance.sdk.openadsdk.core.model.IP r4) {
        NativeExpressView r0 = this.Ju;
        if (r0 == null) goto L6;
        r0.pvs(r2, r3, r4);
        return;
    }

    public void pvs(cR r2, NativeExpressView r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        setBackgroundColor(-1);
        this.vG = r2;
        this.Ju = r3;
        if (r2.VLm() != 7) goto L7;
        String r4 = "rewarded_video";
    L8:
        this.sUS = r4;
        icD();
        this.Ju.addView(this, new ViewGroup.LayoutParams(-2, -2));
        return;
    L7:
        r4 = "fullscreen_interstitial_ad";
        goto L8
    }
}
