package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.kj;
import com.bytedance.sdk.openadsdk.core.nativeexpress.yiw;
import com.bytedance.sdk.openadsdk.utils.Pj;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    boolean Jd;
    private FullRewardExpressView Mxy;
    boolean NB;
    private final com.bytedance.sdk.openadsdk.component.reward.pvs.pvs Wyp;
    Handler icD;
    com.com.bytedance.overseas.sdk.pvs.vG pvs;
    private boolean qh;
    private final Activity sUS;
    private final String so;
    boolean vG;
    private final cR yiw;

    public vG(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2) {
        this.Wyp = r2;
        this.sUS = r2.od;
        this.yiw = r2.icD;
        this.so = r2.NB;
    }

    private com.com.bytedance.overseas.sdk.pvs.vG pvs(cR r3) {
        if (r3.jhZ() == 4) goto L5;
        return null;
    L5:
        return com.com.bytedance.overseas.sdk.pvs.Jd.pvs(this.sUS, r3, this.so);
    }

    public boolean Jd() {
        return this.Jd;
    }

    public int Mxy() {
        FullRewardExpressView r0 = this.Mxy;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getDynamicShowType();
    }

    public Handler NB() {
        if (this.icD != null) goto L6;
        this.icD = new Handler(Looper.getMainLooper());
    L6:
        return this.icD;
    }

    public void Wyp() {
        FullRewardExpressView r0 = this.Mxy;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.so();
    }

    public FrameLayout icD() {
        FullRewardExpressView r0 = this.Mxy;
        if (r0 == null) goto L8;
        FrameLayout r1 = r0.getVideoFrameLayout();
        if (this.Mxy.Ju() == false) goto L7;
        kj();
    L7:
        return r1;
    L8:
        return null;
    }

    public void icD(boolean r1) {
        this.Jd = r1;
    }

    public void kj() {
        if (cR.NB(this.yiw) == true) goto L5;
        return;
    L5:
        if (this.yiw.Gp() == 3) goto L7;
        return;
    L7:
        if (this.yiw.ae() != 0) goto L19;
        if (this.yiw.rcB() != 1) goto L20;
        int r0 = Pj.icD(mnm.pvs(), 90.0f);     // Catch: Throwable -> L14
        FrameLayout r1 = (FrameLayout) this.Mxy.getBackupContainerBackgroundView();     // Catch: Throwable -> L14
        if (r1 == null) goto L21;
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r1.getLayoutParams();     // Catch: Throwable -> L14
        r2.bottomMargin = r0;     // Catch: Throwable -> L14
        r1.setLayoutParams(r2);     // Catch: Throwable -> L14
        return;
    L21:
        return;
    L20:
        return;
    L22:
        return;
    }

    public FullRewardExpressView pvs() {
        return this.Mxy;
    }

    public JSONObject pvs(JSONObject r3) {
        FullRewardExpressView r0 = this.Mxy;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.pvs(r3, this.Wyp.icD);
    }

    public void pvs(int r2, String r3) {
        FullRewardExpressView r0 = this.Mxy;
        if (r0 == null) goto L6;
        r0.icD(r2, r3);
        return;
    }

    public void pvs(int r2, boolean r3) {
        FullRewardExpressView r0 = this.Mxy;
        if (r0 == null) goto L6;
        r0.pvs(r2, r3);
        return;
    }

    public void pvs(AdSlot r4) {
        if (this.NB == false) goto L5;
        return;
    L5:
        this.NB = true;
        this.Mxy = new FullRewardExpressView(this.Wyp, r4, this.so);
    }

    public void pvs(PAGExpressAdWrapperListener r2) {
        FullRewardExpressView r0 = this.Mxy;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setExpressInteractionListener(r2);
    }

    public void pvs(kj r2) {
        FullRewardExpressView r0 = this.Mxy;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setExpressVideoListenerProxy(r2);
    }

    public void pvs(yiw r2, com.bytedance.sdk.openadsdk.core.nativeexpress.sUS r3) {
        if (this.Mxy == null) goto L9;
        cR r0 = this.yiw;
        if (r0 == null) goto L10;
        this.pvs = pvs(r0);
        r2.pvs(this.Mxy);
        r2.pvs(this.pvs);
        this.Mxy.setClickListener(r2);
        r3.pvs(this.Mxy);
        r3.pvs(this.pvs);
        this.Mxy.setClickCreativeListener(r3);
        return;
    L10:
        return;
    }

    public void pvs(boolean r1) {
        this.vG = r1;
    }

    public void qh() {
        FullRewardExpressView r0 = this.Mxy;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.Mxy();
        this.Mxy.Wyp();
    }

    public void sUS() {
        if (this.qh == false) goto L5;
        return;
    L5:
        this.qh = true;
        FullRewardExpressView r0 = this.Mxy;
        if (r0 == null) goto L8;
        r0.qh();
    L8:
        Handler r1 = this.icD;
        if (r1 == null) goto L12;
        r1.removeCallbacksAndMessages(null);
        return;
    }

    public boolean so() {
        FullRewardExpressView r0 = this.Mxy;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.Ju();
    }

    public boolean vG() {
        return this.vG;
    }

    public void yiw() {
        FullRewardExpressView r0 = this.Mxy;
        if (r0 == null) goto L6;
        r0.Wyp();
        return;
    }
}
