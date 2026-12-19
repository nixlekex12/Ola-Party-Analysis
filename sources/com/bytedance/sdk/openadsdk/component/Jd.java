package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.OT;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.dyT;
import com.bytedance.sdk.openadsdk.utils.rCZ;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class Jd extends PAGAppOpenAd {
    private com.bytedance.sdk.openadsdk.apiImpl.vG.icD Jd;
    private boolean Mxy;
    private final AtomicBoolean NB;
    private final cR icD;
    private final Context pvs;
    private final String sUS;
    private boolean so;
    private final AdSlot vG;
    private final boolean yiw;

    public Jd(Context r3, @NonNull cR r4, boolean r5, AdSlot r6) {
        this.NB = new AtomicBoolean(false);
        this.pvs = r3;
        this.icD = r4;
        this.yiw = r5;
        this.sUS = rCZ.pvs();
        this.vG = r6;
    }

    static /* synthetic */ Context Jd(Jd r0) {
        return r0.pvs;
    }

    static /* synthetic */ String icD(Jd r0) {
        return r0.sUS;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.vG.icD pvs(Jd r0) {
        return r0.Jd;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.vG.icD pvs(Jd r0, com.bytedance.sdk.openadsdk.apiImpl.vG.icD r1) {
        r0.Jd = r1;
        return r1;
    }

    private void pvs() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L5;
        return;
    L5:
        final String r1 = "AppOpenAd_registerMultiProcessListener";
        ae.vG(new AnonymousClass1(this, r1), 5);
    }

    static /* synthetic */ AdSlot vG(Jd r0) {
        return r0.vG;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        cR r0 = this.icD;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.Wby();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double r2, String r3, String r4) {
        if (this.Mxy == true) goto L6;
        dyT.pvs(this.icD, r2, r3, r4);
        this.Mxy = true;
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback r2) {
        this.Jd = new NB(r2);
        pvs();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener r2) {
        this.Jd = new NB(r2);
        pvs();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(Activity r6) {
        if (r6 != null) goto L5;
    L7:
        int r2 = 1;
        if (this.NB.getAndSet(true) == false) goto L11;
        return;
    L11:
        if (Looper.getMainLooper() != Looper.myLooper()) goto L31;
        if (r6 == null) goto L14;
        Context r1 = r6;
    L15:
        if (r1 != null) goto L17;
        r1 = mnm.pvs();
    L17:
        int r3 = 0;
        r3 = r6.getWindowManager().getDefaultDisplay().getRotation();     // Catch: Exception -> L20
    L21:
        Intent r7 = new Intent(r1, TTAppOpenAdActivity.class);
        r7.putExtra("orientation_angle", r3);
        if (this.yiw == true) goto L25;
        r2 = 2;
    L25:
        r7.putExtra("ad_source", r2);
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L28;
        r7.putExtra("multi_process_materialmeta", this.icD.wjr().toString());
        r7.putExtra("multi_process_meta_md5", this.sUS);
    L29:
        r7.putExtra("start_show_time", SystemClock.elapsedRealtime());
        com.bytedance.sdk.component.utils.icD.pvs(r1, r7, new AnonymousClass2(this));
        Ju.icD().post(new AnonymousClass3(this));
        return;
    L28:
        OT.pvs().sUS();
        OT.pvs().pvs(this.icD);
        OT.pvs().pvs(this.Jd);
        this.Jd = null;
        goto L29
    L14:
        r1 = this.pvs;
        goto L15
    L31:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAppOpenAdImpl", "showTTAppOpenAd error: not main looper");
        throw new IllegalStateException("Cannot be called in a child thread ---- TTAppOpenAdImpl.showAppOpenAd");
    L5:
        if (r6.isFinishing() == false) goto L7;
        r6 = null;
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double r2) {
        if (this.so == true) goto L6;
        dyT.pvs(this.icD, r2);
        this.so = true;
        return;
    }
}
