package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class ExpressVideoView extends NativeVideoTsView implements View.OnClickListener {
    private boolean mnm;

    public ExpressVideoView(@NonNull Context r9, @NonNull cR r10, String r11, com.bytedance.sdk.openadsdk.icD.yiw r12) {
        super(r9, r10, false, r11, false, false, r12);
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
    }

    private void cR() {
        yiw();
        RelativeLayout r0 = this.yiw;
        if (r0 != null) goto L5;
    L8:
        vA();
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        return;
    L7:
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.pvs.od().Wyp(), this.pvs.od().vG(), this.pvs.od().icD(), this.so, this.pvs);
        goto L8
    }

    private void vA() {
        Pj.pvs(this.yiw, 0);
        Pj.pvs(this.so, 0);
        Pj.pvs(this.Wyp, 8);
    }

    public void Jd() {
        ImageView r0 = this.Wyp;
        if (r0 == null) goto L6;
        Pj.pvs(r0, 8);
        return;
    }

    protected void NB() {
        yiw();
        Pj.pvs(this.yiw, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void icD() {
        if (this.NB == true) goto L5;
    L6:
        this.Jd = false;
    L7:
        super.icD();
        return;
    L5:
        if (vA.icD(this.kj) == true) goto L7;
        goto L6
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r1) {
        ImageView r2 = this.Mxy;
        if (r2 != null) goto L5;
    L7:
        vG();
        return;
    L5:
        if (r2.getVisibility() != 0) goto L7;
        Pj.NB(this.yiw);
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    public void onWindowFocusChanged(boolean r2) {
        ImageView r0 = this.Mxy;
        if (r0 != null) goto L5;
    L8:
        super.onWindowFocusChanged(r2);
        return;
    L5:
        if (r0.getVisibility() != 0) goto L8;
        cR();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    protected void onWindowVisibilityChanged(int r2) {
        ImageView r0 = this.Mxy;
        if (r0 != null) goto L5;
    L8:
        super.onWindowVisibilityChanged(r2);
        return;
    L5:
        if (r0.getVisibility() != 0) goto L8;
        cR();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void pvs(boolean r1) {
    }

    public void setCanInterruptVideoPlay(boolean r1) {
        this.mnm = r1;
    }

    public void setShouldCheckNetChange(boolean r2) {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 == null) goto L6;
        r0.NB(r2);
        return;
    }

    public void setShowAdInteractionView(boolean r2) {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 == null) goto L8;
        com.bykv.vk.openvk.component.video.api.Jd.icD r1 = r0.Ju();
        if (r1 == null) goto L9;
        r1.pvs(r2);
        return;
    L9:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void vG() {
        if (this.mnm == false) goto L6;
        super.vG();
        return;
    }
}
