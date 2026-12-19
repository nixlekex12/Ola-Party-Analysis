package com.tp.adx.sdk;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.Button;
import com.google.gson.e;
import com.tp.ads.a0;
import com.tp.ads.h0;
import com.tp.ads.q;
import com.tp.adx.open.AdError;
import com.tp.adx.open.InnerSdk;
import com.tp.adx.open.TPAdOptions;
import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.sdk.bean.InnerAdMediaInfo;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import com.tp.adx.sdk.common.GlobalInner;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.adx.sdk.ui.InnerWebViewActivity;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.common.DeviceUtils;
import com.tp.vast.VastManager;
import com.tp.vast.VastManagerFactory;
import com.tp.vast.VastVideoConfig;

/* JADX INFO: loaded from: classes4.dex */
public class InnerMediaVideoMgr extends InnerBaseMgr {
    public String A;
    public com.tp.ads.a.InterfaceC0633a B;
    public InnerSendEventMessage h;
    public boolean i;
    public TPPayloadInfo.SeatBid.Bid j;
    public VastVideoConfig k;
    public boolean l;
    public TPPayloadInfo m;
    public com.tp.ads.a n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public ViewGroup v;
    public ViewGroup w;
    public Button x;
    public Button y;
    public InnerAdMediaInfo z;

    public class a implements com.tp.ads.a.InterfaceC0633a {
        public final /* synthetic */ InnerMediaVideoMgr a;

        public a(InnerMediaVideoMgr r1) {
            this.a = r1;
        }
    }

    public InnerMediaVideoMgr(String r1, String r2) {
        super(r1, r2);
        this.i = false;
        this.A = "tp_inner_layout_mediavideo_detail";
        this.B = new a(this);
    }

    public static void a(InnerMediaVideoMgr r1, int r2) {
        if (r1.k == null) goto L7;
        h0.a().c(r2, r1.k);
        return;
    }

    public static /* synthetic */ boolean a(InnerMediaVideoMgr r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    public static /* synthetic */ boolean b(InnerMediaVideoMgr r0, boolean r1) {
        r0.s = r1;
        return r1;
    }

    public static /* synthetic */ boolean c(InnerMediaVideoMgr r0, boolean r1) {
        r0.t = r1;
        return r1;
    }

    public static /* synthetic */ boolean d(InnerMediaVideoMgr r0, boolean r1) {
        r0.u = r1;
        return r1;
    }

    public static /* synthetic */ boolean e(InnerMediaVideoMgr r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    public final void a(TPPayloadInfo r10) {
        TPPayloadInfo.SeatBid.Bid r11 = r10.getSeatBid().get(0).getBid().get(0);
        this.j = r11;
        if (r11.getAdm() != null) goto L7;
        q.a(1100, "no fill，adm is null", this.e);
        this.h.sendLoadAdNetworkEnd(12);
        return;
    L7:
        if (DeviceUtils.isNetworkAvailable(GlobalInner.getInstance().getContext()) == true) goto L11;
        q.a(1002, "network is not connection", this.e);
        this.h.sendLoadAdNetworkEnd(7);
        return;
    L11:
        if (a(this.j) == false) goto L14;
        q.a(1004, "payload is timeout", this.e);
        this.h.sendLoadAdNetworkEnd(16);
        return;
    L14:
        TPPayloadInfo.SeatBid.Bid r12 = this.j;
        this.h.sendLoadAdNetworkEnd(1);
        a(this.h);
        long r4 = System.currentTimeMillis();
        VastManager r0 = VastManagerFactory.create(GlobalInner.getInstance().getContext(), this.o);
        r0.prepareVastVideoConfiguration(r12.getAdm(), new a0(this, r0, r4, r12), r12.getCrid(), GlobalInner.getInstance().getContext());
    }

    public final boolean a(Context r3, String r4) {
    L8:
        return false;
    L3:
        if (InnerSdk.isJumpWebViewOutSide() == false) goto L5;
        Intent r0 = new Intent("android.intent.action.VIEW", Uri.parse(r4));     // Catch: Throwable -> L8
        r0.addCategory("android.intent.category.BROWSABLE");     // Catch: Throwable -> L8
    L6:
        r0.setFlags(268435456);     // Catch: Throwable -> L8
        r3.startActivity(r0);     // Catch: Throwable -> L8
        return true;
    L5:
        r0 = new Intent(r3, InnerWebViewActivity.class);     // Catch: Throwable -> L8
        r0.putExtra("inner_adx_url", r4);     // Catch: Throwable -> L8
        goto L6
    }

    public final boolean a(Context r4, String r5, String r6, String r7) {
    L14:
        th = move-exception;
        StringBuilder r8 = com.tp.ads.b.a("onJumpAction:");
        r8.append(th.getMessage());
        InnerLog.v("InnerSDK", r8.toString());
        return false;
    L4:
        if (r5.startsWith("market:") == false) goto L7;
        Intent r9 = new Intent("android.intent.action.VIEW");     // Catch: Throwable -> L14
        r9.setData(Uri.parse(r5));     // Catch: Throwable -> L14
        r9.setFlags(268435456);     // Catch: Throwable -> L14
        r4.startActivity(r9);     // Catch: Throwable -> L14
    L13:
        return true;
    L7:
        if (r5.startsWith("http") == false) goto L18;
        b(r4, r5, r6, r7);     // Catch: Throwable -> L14
        goto L13
    L18:
        if (TextUtils.isEmpty(r5) == true) goto L13;
        Uri r10 = Uri.parse(r5);     // Catch: Throwable -> L17
        Intent r11 = new Intent("android.intent.action.VIEW", r10);     // Catch: Throwable -> L17
        r11.setData(r10);     // Catch: Throwable -> L17
        r11.setFlags(268435456);     // Catch: Throwable -> L17
        r4.startActivity(r11);     // Catch: Throwable -> L17
        goto L13
    }

    public final void b(Context r3, String r4, String r5, String r6) {
        if (InnerSdk.isJumpWebViewOutSide() == false) goto L5;
        Intent r7 = new Intent("android.intent.action.VIEW", Uri.parse(r4));
        r7.addCategory("android.intent.category.BROWSABLE");
    L10:
        r7.setFlags(268435456);
        r3.startActivity(r7);
        return;
    L5:
        Intent r0 = new Intent(r3, InnerWebViewActivity.class);
        r0.putExtra("inner_adx_url", r4);
        r0.putExtra("inner_adx_tp", this.h.getTpPayloadInfo());
        if (r5 == null) goto L9;
        if (r6 == null) goto L9;
        r0.putExtra("inner_adx_request_id", r5);
        r0.putExtra("inner_adx_pid", r6);
    L9:
        r7 = r0;
        goto L10
    }

    public com.tp.ads.a.InterfaceC0633a getInnerVideoAdPlayerCallback() {
        return this.B;
    }

    public boolean isReady() {
        this.h.sendAdNetworkIsReady(0, this.l);
        if (this.l == true) goto L5;
        return false;
    L5:
        if (a(this.j) == true) goto L9;
        return true;
    L9:
        return false;
    }

    public void load() {
        com.tp.ads.a r0 = this.n;
        if (r0 == null) goto L6;
        r0.loadAd(this.z, null);
        return;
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
        Log.v("InnerSDK", "mediaVideo loadStart");     // Catch: Throwable -> L35
        InnerLog.v("InnerSDK", "payload:" + this.c + " adUnitId:" + this.b);     // Catch: Throwable -> L35
        this.m = (TPPayloadInfo) new e().l(this.c, TPPayloadInfo.class);     // Catch: Throwable -> L35
        InnerSendEventMessage r0 = new InnerSendEventMessage(GlobalInner.getInstance().getContext(), this.b, this.m);     // Catch: Throwable -> L35
        this.h = r0;     // Catch: Throwable -> L35
        r0.sendLoadAdNetworkStart();     // Catch: Throwable -> L35
        TPPayloadInfo r3 = this.m;     // Catch: Throwable -> L35
        if (r3 != null) goto L19;
    L29:
        this.e.onAdLoadFailed(new AdError(1100, "no fill, payload is null"));     // Catch: Throwable -> L35
        this.h.sendLoadAdNetworkEnd(12);     // Catch: Throwable -> L35
        return;
    L19:
        if (r3.getSeatBid() == null) goto L29;
        if (this.m.getSeatBid().size() <= 0) goto L29;
        if (this.m.getSeatBid().get(0).getBid() == null) goto L29;
        if (this.m.getSeatBid().get(0).getBid().size() <= 0) goto L29;
        this.i = false;     // Catch: Throwable -> L35
        a(this.m);     // Catch: Throwable -> L35
    }

    public void pause() {
        com.tp.ads.a r0 = this.n;
        if (r0 == null) goto L6;
        r0.pauseAd(this.z);
        return;
    }

    public void setAdContainerView(ViewGroup r1) {
        this.w = r1;
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public void setAdOption(TPAdOptions r1) {
        super.setAdOption(r1);
        r1.isMute();
        r1.getRewarded();
        r1.getSkipTime();
    }

    public void setDetailLayoutId(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        this.A = r2;
    }

    public void setInnerVideoAdPlayer(com.tp.ads.a r1) {
        this.n = r1;
    }

    public void setPreload(boolean r1) {
        this.o = r1;
    }

    public void start() {
        com.tp.ads.a r0 = this.n;
        if (r0 == null) goto L6;
        r0.playAd(this.z);
        return;
    }

    public void stop() {
        com.tp.ads.a r0 = this.n;
        if (r0 == null) goto L6;
        r0.stopAd(this.z);
        this.n.release();
        return;
    }
}
