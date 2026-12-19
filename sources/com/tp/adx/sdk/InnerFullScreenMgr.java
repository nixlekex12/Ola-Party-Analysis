package com.tp.adx.sdk;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.e;
import com.tp.ads.q;
import com.tp.ads.w;
import com.tp.adx.open.AdError;
import com.tp.adx.open.TPAdOptions;
import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.sdk.bean.TPFullScreenInfo;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import com.tp.adx.sdk.common.GlobalInner;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.adx.sdk.ui.InnerActivity;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.common.DeviceUtils;
import com.tp.vast.VastManager;
import com.tp.vast.VastManagerFactory;
import com.tp.vast.VastVideoConfig;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class InnerFullScreenMgr extends InnerBaseMgr {
    public boolean h;
    public InnerSendEventMessage i;
    public TPPayloadInfo.SeatBid.Bid j;
    public VastVideoConfig k;
    public int l;
    public boolean m;
    public boolean n;
    public TPPayloadInfo o;
    public int p;

    public static class InnerFullscreenAdMessager {
        public Map<String, TPFullScreenInfo> a;

        public static class a {
            public static final InnerFullscreenAdMessager a = null;

            static {
                a = new InnerFullscreenAdMessager();
            }
        }

        public InnerFullscreenAdMessager() {
            this.a = new HashMap(2);
        }

        public static InnerFullscreenAdMessager getInstance() {
            return a.a;
        }

        public TPFullScreenInfo getListener(String r2) {
            return this.a.get(r2);
        }

        public void setListener(String r2, TPFullScreenInfo r3) {
            this.a.put(r2, r3);
        }

        public void unRegister(String r2) {
            this.a.remove(r2);
        }
    }

    public InnerFullScreenMgr(String r1, String r2) {
        super(r1, r2);
        this.h = true;
    }

    public static /* synthetic */ boolean a(InnerFullScreenMgr r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    public static /* synthetic */ boolean b(InnerFullScreenMgr r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    public final void a(TPPayloadInfo r10) {
        TPPayloadInfo.SeatBid.Bid r11 = r10.getSeatBid().get(0).getBid().get(0);
        this.j = r11;
        if (r11.getAdm() != null) goto L7;
        q.a(1100, "no fill，adm is null", this.e);
        this.i.sendLoadAdNetworkEnd(12);
        return;
    L7:
        if (DeviceUtils.isNetworkAvailable(GlobalInner.getInstance().getContext()) == true) goto L11;
        q.a(1002, "network is not connection", this.e);
        this.i.sendLoadAdNetworkEnd(7);
        return;
    L11:
        if (a(this.j) == false) goto L14;
        q.a(1004, "payload is timeout", this.e);
        this.i.sendLoadAdNetworkEnd(16);
        return;
    L14:
        TPPayloadInfo.SeatBid.Bid r12 = this.j;
        this.i.sendLoadAdNetworkEnd(1);
        a(this.i);
        long r4 = System.currentTimeMillis();
        VastManager r0 = VastManagerFactory.create(GlobalInner.getInstance().getContext(), true);
        r0.prepareVastVideoConfiguration(r12.getAdm(), new w(this, r0, r4, r12), r12.getCrid(), GlobalInner.getInstance().getContext());
    }

    public boolean hasDiskFileUrl() {
        if (this.n == false) goto L6;
        return true;
    L6:
        VastVideoConfig r0 = this.k;
        if (r0 == null) goto L12;
        String r1 = r0.getDiskMediaFileUrl();
        if (TextUtils.isEmpty(r1) == false) goto L11;
        return false;
    L11:
        return new File(r1).exists();
    L12:
        return false;
    }

    public boolean isReady() {
        this.i.sendAdNetworkIsReady(0, this.m);
        if (this.m == false) goto L10;
        if (a(this.j) == true) goto L10;
        if (this.l != 0) goto L10;
        return true;
    L10:
        return hasDiskFileUrl();
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public void loadAd() {
    L35:
        q.a(1005, "payload parse error", this.e);
        return;
    L4:
        if (this.e != null) goto L6;
        this.e = new TPInnerAdListener();     // Catch: Throwable -> L35
    L6:
        String r1 = this.b;     // Catch: Throwable -> L35
        if (r1 != null) goto L9;
    L33:
        this.e.onAdLoadFailed(new AdError(1000, "adUnitId is null"));     // Catch: Throwable -> L35
        return;
    L9:
        if (r1.length() <= 0) goto L33;
        String r2 = this.c;     // Catch: Throwable -> L35
        if (r2 != null) goto L14;
    L31:
        this.e.onAdLoadFailed(new AdError(1001, "payload is null"));     // Catch: Throwable -> L35
        return;
    L14:
        if (r2.length() <= 0) goto L31;
        Log.v("InnerSDK", "fullscreen loadStart");     // Catch: Throwable -> L35
        InnerLog.v("InnerSDK", "payload:" + this.c + " adUnitId:" + this.b);     // Catch: Throwable -> L35
        this.o = (TPPayloadInfo) new e().l(this.c, TPPayloadInfo.class);     // Catch: Throwable -> L35
        InnerSendEventMessage r0 = new InnerSendEventMessage(GlobalInner.getInstance().getContext(), this.b, this.o);     // Catch: Throwable -> L35
        this.i = r0;     // Catch: Throwable -> L35
        r0.sendLoadAdNetworkStart();     // Catch: Throwable -> L35
        TPPayloadInfo r3 = this.o;     // Catch: Throwable -> L35
        if (r3 != null) goto L19;
    L29:
        this.e.onAdLoadFailed(new AdError(1100, "no fill, payload is null"));     // Catch: Throwable -> L35
        this.i.sendLoadAdNetworkEnd(12);     // Catch: Throwable -> L35
        return;
    L19:
        if (r3.getSeatBid() == null) goto L29;
        if (this.o.getSeatBid().size() <= 0) goto L29;
        if (this.o.getSeatBid().get(0).getBid() == null) goto L29;
        if (this.o.getSeatBid().get(0).getBid().size() <= 0) goto L29;
        a(this.o);     // Catch: Throwable -> L35
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public void setAdOption(TPAdOptions r2) {
        super.setAdOption(r2);
        this.h = r2.isMute();
        this.l = r2.getRewarded();
        this.p = r2.getSkipTime();
    }

    public void show() {
        TPFullScreenInfo r0 = new TPFullScreenInfo();
        r0.setAdUnitId(this.b);
        r0.setBidInfo(this.j);
        r0.setVastVideoConfig(this.k);
        r0.setMute(this.h);
        r0.setIsRewared(this.l);
        r0.setHtml(this.n);
        r0.setInnerSendEventMessage(this.i);
        r0.setTpPayloadInfo(this.o);
        r0.setTpInnerAdListener(this.e);
        r0.setSkipTime(this.p);
        TPPayloadInfo r1 = this.o;
        if (r1 != null) goto L5;
    L21:
        InnerFullscreenAdMessager.getInstance().setListener(this.b, r0);
        String r2 = this.b;
        int r3 = InnerActivity.b0;
        Intent r4 = new Intent(GlobalInner.getInstance().getContext(), InnerActivity.class);
        r4.putExtra("adUnitId", r2);
        r4.addFlags(268435456);
        GlobalInner.getInstance().getContext().startActivity(r4);
        return;
    L5:
        if (r1.getExt() == null) goto L21;
        TPPayloadInfo.Ext.AppRenderStye r5 = this.o.getExt().getRender_style();
        if (r5 == null) goto L21;
        r0.setEndcard_close_time(r5.getEndcard_close_time());
        r0.setInterstitial_video_skip_time(r5.getVideo_skip_time());
        boolean r6 = false;
        if (r5.getVideo_click_area() != 2) goto L11;
        boolean r7 = true;
    L12:
        r0.setCanFullClick(r7);
        r0.setSkip_btn_ratio(r5.getSkip_btn_ratio());
        r0.setCountdown_color(r5.getCountdown_color());
        r0.setCountdown_style(r5.getCountdown_style());
        String r8 = r5.getEndcard2_icon_url();
        String r9 = r5.getEndcard2_title();
        if (TextUtils.isEmpty(r8) == false) goto L15;
    L20:
        r0.setEndcard2_icon(r5.getEndcard2_icon_url());
        r0.setEndcard2_title(r5.getEndcard2_title());
        r0.setEndcard2_close_time(r5.getEndcard2_close_time());
        goto L21
    L15:
        if (TextUtils.isEmpty(r9) == true) goto L20;
        if (r5.getIs_endcard2() != 1) goto L19;
        r6 = true;
    L19:
        r0.setNeedSecondEndCard(r6);
        goto L20
    L11:
        r7 = false;
        goto L12
    }
}
