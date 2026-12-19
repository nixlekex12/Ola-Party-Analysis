package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.bNS;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.inmobi.commons.core.configs.CrashConfig;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private WeakReference<com.bytedance.sdk.openadsdk.core.yiw.sUS> IP;
    private boolean Jd;
    private boolean Ju;
    private NativeExpressView Mxy;
    private WeakReference<NativeVideoTsView> NB;
    private PAGMediaView Wyp;
    private final Context icD;
    private com.bytedance.sdk.openadsdk.core.icD.icD kj;
    protected final cR pvs;
    private com.bytedance.sdk.openadsdk.core.icD.pvs qh;
    private icD sUS;
    private PAGMediaView so;
    private final String vG;
    private com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.icD yiw;

    public pvs(Context r1, cR r2, String r3) {
        this.icD = r1;
        this.pvs = r2;
        this.vG = r3;
    }

    private String IP() {
        List<bNS> r0 = this.pvs.BSi();
        if (r0.isEmpty() == false) goto L5;
        return null;
    L5:
        bNS r1 = r0.get(0);
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.pvs();
    }

    private PAGMediaView bNS() {
        if (cR.NB(this.pvs) == false) goto L13;
        com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.icD r0 = this.yiw;
        if (r0 != null) goto L7;
        return null;
    L7:
        if ((r0 instanceof com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.pvs) == false) goto L20;
        NativeExpressView r1 = (NativeExpressVideoView) r0.Jd();
        r1.setTag(520093762, Boolean.TRUE);
        if (this.Ju == true) goto L11;
    L10:
        this.yiw.NB();
    L11:
        this.Ju = true;
        return pvs(r1);
    L20:
        return null;
    L13:
        com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.icD r2 = this.yiw;
        if (r2 == null) goto L21;
        r1 = r2.Jd();
        r1.setTag(520093762, Boolean.TRUE);
        if (this.Ju == true) goto L11;
    L21:
        return null;
    }

    private vG icD(final PAGVideoAdListener r2) {
        return new AnonymousClass7(this, r2);
    }

    private PAGMediaView pvs(final View r5) {
        if (r5 != null) goto L6;
        return null;
    L6:
        if ((r5.getParent() instanceof ViewGroup) == false) goto L8;
        ((ViewGroup) r5.getParent()).removeView(r5);
    L8:
        NativeExpressView r1 = this.Mxy;
        if (r1 == null) goto L11;
        r1.setClickListener(null);
        this.Mxy.setClickCreativeListener(null);
    L11:
        com.bytedance.sdk.openadsdk.core.icD.icD r0 = this.kj;
        if (r0 != null) goto L14;
    L18:
        com.bytedance.sdk.openadsdk.core.icD.pvs r2 = this.qh;
        if (r2 != null) goto L21;
    L25:
        final Context r3 = this.icD;
        PAGMediaView r4 = new AnonymousClass5(this, r3, r5);
        int r6 = -1;
        r4.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams r7 = r5.getLayoutParams();
        if (r7 == null) goto L28;
        r6 = r7.width;
        int r8 = r7.height;
    L29:
        FrameLayout.LayoutParams r9 = new FrameLayout.LayoutParams(r6, r8);
        r9.gravity = 17;
        r4.addView(r5, r9);
        if ((r5 instanceof NativeExpressView) == false) goto L32;
        this.Mxy = (NativeExpressView) r5;
    L32:
        return r4;
    L28:
        r8 = -1;
        goto L29
    L21:
        if ((r2 instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.sUS) == false) goto L25;
        if ((r5 instanceof NativeExpressView) == false) goto L25;
        ((NativeExpressView) r5).setClickCreativeListener((com.bytedance.sdk.openadsdk.core.nativeexpress.sUS) r2);
        goto L25
    L14:
        if ((r0 instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.yiw) == false) goto L18;
        if ((r5 instanceof NativeExpressView) == false) goto L18;
        ((NativeExpressView) r5).setClickListener((com.bytedance.sdk.openadsdk.core.nativeexpress.yiw) r0);
        goto L18
    }

    private void pvs(final PAGMediaView r6) {
        if (r6 != null) goto L9;
        return;
    L9:
        String r0 = IP();     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r0) == true) goto L11;
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r0).pvs(CrashConfig.DEFAULT_MAX_NO_OF_LINES).icD(CrashConfig.DEFAULT_MAX_NO_OF_LINES).NB(Pj.Jd(mnm.pvs())).Jd(Pj.vG(mnm.pvs())).vG(2).pvs(new AnonymousClass3(this)).pvs(new com.bytedance.sdk.openadsdk.sUS.icD(this.pvs, r0, new AnonymousClass2(this, r6)));     // Catch: Exception -> L8
        return;
    L11:
        return;
    }

    public String Jd() {
        cR r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.qd();
    }

    public void Ju() {
        WeakReference<com.bytedance.sdk.openadsdk.core.yiw.sUS> r0 = this.IP;
        if (r0 == null) goto L8;
        com.bytedance.sdk.openadsdk.core.yiw.sUS r1 = r0.get();
        if (r1 == null) goto L9;
        r1.pvs(13);
        return;
    L9:
        return;
    }

    public PAGMediaView Mxy() {
        if (cR.NB(this.pvs) == false) goto L23;
        icD r0 = this.sUS;
        if (r0 == null) goto L22;
        View r1 = r0.NB();
        if (r1 != null) goto L9;
        RuntimeException r2 = new RuntimeException();
        String r3 = "adVideoView null";
    L41:
        ApmHelper.reportCustomError(r3, "getMediaView return null", r2);
        return null;
    L9:
        if ((r1.getParent() instanceof ViewGroup) == false) goto L11;
        ((ViewGroup) r1.getParent()).removeView(r1);
    L11:
        PAGMediaView r4 = this.so;
        if (r4 == null) goto L14;
        r4.setOnClickListener(null);
        this.so.setOnTouchListener(null);
    L14:
        PAGVideoMediaView r5 = new PAGVideoMediaView(this.icD, r1, this);
        r5.setTag(520093762, Boolean.TRUE);
        if (this.qh != null) goto L17;
    L19:
        com.bytedance.sdk.openadsdk.core.icD.vG r6 = new AnonymousClass4(this);
        r5.setOnClickListener(r6);
    L20:
        r5.setOnTouchListener(r6);
        this.so = r5;
        r5.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return r5;
    L17:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Jd(String.valueOf(this.pvs.yTz())) == false) goto L19;
        r5.setOnClickListener(this.qh);
        r6 = this.qh;
        goto L20
    L22:
        r2 = new RuntimeException();
        r3 = "mPAGFeedVideoAdImpl null";
        goto L41
    L23:
        List<bNS> r7 = this.pvs.BSi();
        if (r7 != null) goto L26;
    L40:
        r2 = new RuntimeException();
        r3 = "images empty";
        goto L41
    L26:
        if (r7.isEmpty() == true) goto L40;
        ImageView r8 = new ImageView(this.icD);
        r8.setScaleType(ImageView.ScaleType.FIT_CENTER);
        bNS r9 = r7.get(0);
        if (r9 == null) goto L30;
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r9).vG(2).pvs(com.bytedance.sdk.openadsdk.sUS.vG.pvs(this.pvs, r9.pvs(), r8));
    L30:
        PAGMediaView r10 = pvs(r8);
        if (this.qh != null) goto L33;
    L35:
        r10.setOnClickListener(null);
        r10.setOnTouchListener(null);
    L36:
        r10.setTag(520093762, Boolean.TRUE);
        PAGMediaView r11 = this.so;
        if (r11 == null) goto L39;
        r11.setOnClickListener(null);
        this.so.setOnTouchListener(null);
    L39:
        this.so = r10;
        return r10;
    L33:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Jd(String.valueOf(this.pvs.yTz())) == false) goto L35;
        r10.setOnClickListener(this.qh);
        r10.setOnTouchListener(this.qh);
        goto L36
    }

    public String NB() {
        cR r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.rW();
    }

    public View Wyp() {
        if (mnm.pvs() != null) goto L6;
        Ju.pvs("TTNativeAdImpl", "getAdLogoView mContext == null");
        return null;
    L6:
        ImageView r0 = new ImageView(mnm.pvs());
        r0.setImageResource(uc.Jd(mnm.pvs(), "tt_ad_logo_new"));
        r0.setOnClickListener(new AnonymousClass6(this));
        return r0;
    }

    public NativeExpressView icD() {
        return this.Mxy;
    }

    public void kj() {
        Context r0 = this.icD;
        if (r0 == null) goto L6;
        TTWebsiteActivity.pvs(r0, this.pvs, this.vG);
        return;
    }

    public PAGMediaView pvs() {
        return this.so;
    }

    public void pvs(PAGVideoAdListener r3) {
        if (this.pvs.OT() == 2) goto L5;
    L14:
        icD r0 = this.sUS;
        if (r0 == null) goto L19;
        r0.pvs(icD(r3));
        return;
    L19:
        return;
    L5:
        if (cR.NB(this.pvs) == false) goto L14;
        com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.icD r1 = this.yiw;
        if (r1 == null) goto L14;
        if ((r1 instanceof com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.pvs) == false) goto L14;
        NativeExpressVideoView r2 = (NativeExpressVideoView) r1.Jd();
        if (r2 == null) goto L18;
        r2.setVideoAdListener(icD(r3));
        return;
    }

    public void pvs(com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.icD r1) {
        this.yiw = r1;
    }

    public void pvs(icD r1) {
        this.sUS = r1;
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.icD.icD r1) {
        this.kj = r1;
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.icD.pvs r1) {
        this.qh = r1;
    }

    public void pvs(NativeVideoTsView r2) {
        this.NB = new WeakReference(r2);
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.yiw.sUS r2) {
        this.IP = new WeakReference(r2);
    }

    public void pvs(boolean r1) {
        this.Jd = r1;
    }

    public View qh() {
        if (mnm.pvs() == null) goto L15;
        cR r0 = this.pvs;
        if (r0 == null) goto L15;
        if (r0.SJ() == true) goto L10;
    L14:
        return null;
    L10:
        if (this.pvs.so() == false) goto L14;
        ImageView r1 = new ImageView(mnm.pvs());
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs((int) Pj.pvs(mnm.pvs(), 14.0f, true), r1, this.pvs);
        return r1;
    L15:
        Ju.pvs("TTNativeAdImpl", "getAdChoicesView mContext == null");
        return null;
    }

    public String sUS() {
        cR r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.Cwg();
    }

    public PAGMediaView so() {
        return this.Wyp;
    }

    public PAGImageItem vG() {
        cR r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.ea() != null) goto L7;
        return null;
    L7:
        return new PAGImageItem(this.pvs.ea().vG(), this.pvs.ea().icD(), this.pvs.ea().pvs(), (float) this.pvs.ea().Jd());
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public PAGMediaView yiw() {
        com.bytedance.sdk.openadsdk.utils.icD.pvs(this.pvs);
        if (this.pvs.OT() != 2) goto L5;
        PAGMediaView r0 = bNS();
        pvs(r0);
    L6:
        if (r0 == null) goto L8;
        r0.setMrcTrackerKey(com.bytedance.sdk.openadsdk.mnm.pvs.NB.icD(this.pvs));
    L10:
        if ((r0 instanceof PAGVideoMediaView) == false) goto L12;
        ((PAGVideoMediaView) r0).setMaterialMeta(this.pvs);
    L12:
        this.Wyp = r0;
        return r0;
    L8:
        final Context r1 = this.icD;
        r0 = new AnonymousClass1(this, r1);
        goto L10
    L5:
        r0 = Mxy();
        goto L6
    }
}
