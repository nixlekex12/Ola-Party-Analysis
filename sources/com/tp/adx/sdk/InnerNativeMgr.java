package com.tp.adx.sdk;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.iab.omid.library.tradplus.adsession.AdEvents;
import com.iab.omid.library.tradplus.adsession.AdSession;
import com.iab.omid.library.tradplus.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.tradplus.adsession.media.MediaEvents;
import com.live.party.R;
import com.tp.ads.b0;
import com.tp.ads.c0;
import com.tp.ads.g0;
import com.tp.ads.h0;
import com.tp.ads.q;
import com.tp.adx.open.AdError;
import com.tp.adx.open.InnerSdk;
import com.tp.adx.open.TPAdOptions;
import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.open.TPInnerMediaView;
import com.tp.adx.open.TPInnerNativeAd;
import com.tp.adx.sdk.bean.TPNativeInfo;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import com.tp.adx.sdk.common.GlobalInner;
import com.tp.adx.sdk.common.InnerTaskManager;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.adx.sdk.ui.InnerWebViewActivity;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.JumpUtils;
import com.tp.adx.sdk.util.ViewUtils;
import com.tp.common.DeviceUtils;
import com.tp.common.InnerImpressionUtils;
import com.tp.vast.VastManager;
import com.tp.vast.VastManagerFactory;
import com.tp.vast.VastTracker;
import com.tp.vast.VastVideoConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class InnerNativeMgr extends InnerBaseMgr {
    public boolean h;
    public AdSession i;
    public AdEvents j;
    public MediaEvents k;
    public TPPayloadInfo l;
    public InnerSendEventMessage m;
    public TPPayloadInfo.SeatBid.Bid n;
    public TPInnerNativeAd o;
    public TPNativeInfo p;
    public boolean q;
    public TPInnerMediaView r;
    public boolean s;
    public TPInnerMediaView.OnPlayerListener t;
    public boolean u;
    public ViewGroup v;
    public int w;
    public View.OnClickListener x;

    public class a implements VastManager.VastManagerListener {
        public final /* synthetic */ long a;
        public final /* synthetic */ InnerNativeMgr b;

        public a(InnerNativeMgr r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.tp.vast.VastManager.VastManagerListener
        public void onVastVideoConfigurationPrepared(VastVideoConfig r6) {
            InnerNativeMgr r0 = this.b;
            InnerSendEventMessage r1 = r0.m;
            if (r1 == null) goto L5;
            String r2 = r1.getRequestId();
        L6:
            r0.a(r2);
            if (r6 != null) goto L9;
        L39:
            TPInnerAdListener r7 = this.b.e;
            if (r7 == null) goto L42;
            q.a(1006, "ad media source download fail", r7);
        L42:
            InnerSendEventMessage r8 = this.b.m;
            if (r8 == null) goto L56;
            r8.sendDownloadAdEnd("5840", 18, this.a);
            return;
        L56:
            return;
        L9:
            if (r6.getDiskMediaFileUrl() == null) goto L39;
            TPPayloadInfo.SeatBid.Bid r3 = this.b.n;
            if (r3 != null) goto L14;
        L28:
            InnerNativeMgr r4 = this.b;
            r4.q = true;
            TPInnerNativeAd r5 = r4.o;
            if (r5 == null) goto L31;
            r5.setVastVideoConfig(r6);
        L31:
            TPInnerAdListener r9 = this.b.e;
            if (r9 == null) goto L34;
            r9.onAdLoaded();
        L34:
            InnerSendEventMessage r10 = this.b.m;
            if (r10 == null) goto L37;
            r10.sendDownloadAdEnd("5840", 1, this.a);
        L37:
            InnerNativeMgr r11 = this.b;
            r11.getClass();
            InnerTaskManager.getInstance().runOnMainThread(new c0(r11));
            return;
        L14:
            if (r3.getExt() != null) goto L16;
            r3.setExt(new TPPayloadInfo.SeatBid.Bid.Ext());
        L16:
            Iterator<VastTracker> r12 = r6.getImpressionTrackers().iterator();
        L18:
            if (r12.hasNext() == false) goto L22;
            VastTracker r13 = r12.next();
            if (TextUtils.isEmpty(r13.getContent()) == true) goto L18;
            r3.getExt().getImpurl().add(r13.getContent());
            goto L18
        L22:
            Iterator<VastTracker> r14 = r6.getClickTrackers().iterator();
        L24:
            if (r14.hasNext() == false) goto L28;
            VastTracker r15 = r14.next();
            if (TextUtils.isEmpty(r15.getContent()) == true) goto L24;
            r3.getExt().getClkurl().add(r15.getContent());
            goto L24
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.tp.vast.VastManager.VastManagerListener
        public void onVastVideoDownloadStart() {
            this.b.m.sendDownloadAdStart("5830");
        }
    }

    public class b implements TPInnerMediaView.OnPlayerListener {
        public final /* synthetic */ InnerNativeMgr a;

        public b(InnerNativeMgr r1) {
            this.a = r1;
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoMute() {
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoNoMute() {
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoPlayCompletion() {
            InnerNativeMgr.a(this.a, 100);
            this.a.getClass();
            TPInnerAdListener r0 = this.a.e;
            if (r0 == null) goto L6;
            r0.onVideoEnd();
            return;
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoPlayProgress(int r2) {
            InnerNativeMgr.a(this.a, r2);
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoPlayStart() {
            InnerNativeMgr.a(this.a, 0);
            TPInnerAdListener r0 = this.a.e;
            if (r0 == null) goto L6;
            r0.onVideoStart();
            return;
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoShowFailed() {
            InnerSendEventMessage r0 = this.a.m;
            if (r0 == null) goto L5;
            r0.sendShowEndAd(24);
        L5:
            this.a.b("405");
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoUpdateProgress(int r1, int r2) {
            this.a.getClass();
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ InnerNativeMgr a;

        public c(InnerNativeMgr r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            this.a.a(r5.getContext(), JumpUtils.getJumpPrivacyUrl(r5.getContext()), "", this.a.b);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ ViewGroup a;
        public final /* synthetic */ InnerNativeMgr b;

        public d(InnerNativeMgr r1, ViewGroup r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            TPNativeInfo r0 = this.b.p;
            if (r0 == null) goto L24;
            ArrayList<TPNativeInfo.Asset> r1 = r0.getAssets();
            Iterator<TPNativeInfo.Asset> r2 = r1.iterator();
        L7:
            if (r2.hasNext() == false) goto L15;
            TPNativeInfo.Asset r3 = r2.next();
            if (201 != r3.getId()) goto L7;
            if (r3.getImg() == null) goto L7;
            TPNativeInfo.Asset.Img r4 = r3.getImg();
            if (r4 == null) goto L15;
        L26:
            if (InnerImpressionUtils.needViewVisible(this.b.l) == true) goto L28;
        L29:
            ViewGroup r5 = this.a;
            TPPayloadInfo r6 = this.b.l;
            int r7 = 0;
            if (r4 != null) goto L32;
            int r8 = 0;
        L33:
            if (r4 == null) goto L37;
            r7 = r4.getH();
        L37:
            if (InnerImpressionUtils.isCover(r5, r6, r8, r7) == false) goto L40;
        L38:
            this.b.a(this.a);
            return;
        L40:
            InnerNativeMgr r9 = this.b;
            int r10 = r9.w + 1;
            r9.w = r10;
            if (r10 < InnerImpressionUtils.getValidCount(r9.l)) goto L43;
            InnerNativeMgr r11 = this.b;
            r11.v = this.a;
            r11.c();
            return;
        L43:
            this.b.a(this.a);
            return;
        L32:
            r8 = r4.getW();
            goto L33
        L28:
            if (InnerNativeMgr.a(this.b, this.a) == false) goto L38;
        L15:
            Iterator<TPNativeInfo.Asset> r12 = r1.iterator();
        L17:
            if (r12.hasNext() == false) goto L24;
            TPNativeInfo.Asset r13 = r12.next();
            if (203 != r13.getId()) goto L17;
            if (r13.getImg() == null) goto L17;
            r4 = r13.getImg();
        L24:
            r4 = null;
            goto L26
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ InnerNativeMgr a;

        public e(InnerNativeMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdEvents r0 = this.a.j;
            if (r0 == null) goto L6;
            r0.impressionOccurred();
            return;
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ InnerNativeMgr a;

        public f(InnerNativeMgr r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r6) {
            InnerNativeMgr r1 = this.a;
            ViewGroup r2 = r1.v;
            if (r2 != null) goto L5;
            return;
        L5:
            if (InnerNativeMgr.a(r1, r2) == false) goto L36;
            Object r3 = r6.getTag();     // Catch: Exception -> L32
            if ((r3 instanceof String) == true) goto L10;
        L13:
            TPInnerMediaView r4 = this.a.r;     // Catch: Exception -> L32
            if (r4 == null) goto L16;
            r4.setClickEvent();     // Catch: Exception -> L32
        L16:
            InnerSendEventMessage r5 = this.a.m;     // Catch: Exception -> L32
            if (r5 == null) goto L19;
            r5.sendClickAdStart();     // Catch: Exception -> L32
        L19:
            ArrayList<String> r7 = new ArrayList();     // Catch: Exception -> L32
            InnerNativeMgr r8 = this.a;     // Catch: Exception -> L32
            r8.a(r8.p, r7);     // Catch: Exception -> L32
            if (r7.size() != 0) goto L22;
            return;
        L22:
            Log.v("InnerSDK", "onClick");     // Catch: Exception -> L32
            InnerLog.v("InnerSDK", "onClick :" + r7.get(0));     // Catch: Exception -> L32
            boolean r9 = this.a.a(r6.getContext(), r7.get(0), this.a.m.getRequestId(), this.a.b);     // Catch: Exception -> L32
            TPInnerAdListener r0 = this.a.e;     // Catch: Exception -> L32
            if (r0 == null) goto L25;
            r0.onAdClicked();     // Catch: Exception -> L32
        L25:
            h0.a().d(this.a.o.getVastVideoConfig());     // Catch: Exception -> L32
            InnerNativeMgr r10 = this.a;     // Catch: Exception -> L32
            g0.b(r10.n, r10.m, VastManager.getVastNetworkMediaUrl(r10.o.getVastVideoConfig()));     // Catch: Exception -> L32
            InnerSendEventMessage r11 = this.a.m;     // Catch: Exception -> L32
            if (r11 == null) goto L35;
            if (r9 == false) goto L29;
            int r12 = 1;
        L30:
            r11.sendClickAdEnd(r12);     // Catch: Exception -> L32
            return;
        L29:
            r12 = 32;
            goto L30
        L35:
            return;
        L10:
            if ("tp_inner_privacy_tag".equals(String.valueOf(r3)) == false) goto L13;
            this.a.a(r6.getContext(), JumpUtils.getJumpPrivacyUrl(r6.getContext()), "", this.a.b);     // Catch: Exception -> L32
            return;
        L37:
            return;
        }
    }

    public InnerNativeMgr(String r1, String r2) {
        super(r1, r2);
        this.s = true;
        this.t = new b(this);
        this.u = false;
        this.x = new f(this);
    }

    public static void a(InnerNativeMgr r1, int r2) {
        r1.getClass();
        h0 r0 = h0.a();
        TPInnerNativeAd r3 = r1.o;
        if (r3 == null) goto L5;
        VastVideoConfig r4 = r3.getVastVideoConfig();
    L6:
        r0.c(r2, r4);
        return;
    L5:
        r4 = null;
        goto L6
    }

    public static boolean a(InnerNativeMgr r2, View r3) {
        r2.getClass();
        if (r3.getVisibility() == 0) goto L5;
    L16:
        InnerLog.v("InnerSDK", "view is not visible");
        return false;
    L5:
        if (r3.isShown() == false) goto L16;
        if (r3.getWidth() > 100) goto L10;
        return false;
    L10:
        if (r3.getHeight() > 100) goto L13;
        return false;
    L13:
        if (r3.getGlobalVisibleRect(new Rect()) == false) goto L21;
        return true;
    L21:
        return false;
    }

    public static /* synthetic */ boolean a(InnerNativeMgr r0, boolean r1) {
        r0.u = r1;
        return r1;
    }

    public void a(ViewGroup r5) {
        if (this.h == false) goto L5;
        return;
    L5:
        InnerTaskManager.getInstance().getThreadHandler().postDelayed(new d(this, r5), 1000);
    }

    public void a(ViewGroup r4, ArrayList<View> r5) {
        int r0 = 0;
    L4:
        if (r0 >= r4.getChildCount()) goto L9;
        View r1 = r4.getChildAt(r0);
        if ((r1 instanceof ViewGroup) == false) goto L8;
        a((ViewGroup) r1, r5);
    L8:
        r5.add(r1);
        r0 = r0 + 1;
        goto L4
    }

    public void a(TPNativeInfo r2, ArrayList<String> r3) {
        TPNativeInfo.Link r4 = r2.getLink();
        if (r4 != null) goto L5;
    L10:
        TPInnerNativeAd r5 = this.o;
        if (r5 != null) goto L13;
        return;
    L13:
        if (r5.getVastVideoConfig() != null) goto L15;
        return;
    L15:
        if (TextUtils.isEmpty(this.o.getVastVideoConfig().getClickThroughUrl()) == true) goto L20;
        r3.add(this.o.getVastVideoConfig().getClickThroughUrl());
        return;
    L20:
        return;
    L5:
        if (TextUtils.isEmpty(r4.getUrl()) == true) goto L8;
        r3.add(r4.getUrl());
    L8:
        if (TextUtils.isEmpty(r4.getFallback()) == true) goto L10;
        r3.add(r4.getFallback());
        goto L10
    }

    public boolean a() {
        if (this.e != null) goto L5;
        this.e = new TPInnerAdListener();
    L5:
        String r0 = this.b;
        if (r0 != null) goto L8;
    L58:
        q.a(1000, "adUnitId is null", this.e);
        return false;
    L8:
        if (r0.length() <= 0) goto L58;
        String r1 = this.c;
        if (r1 != null) goto L13;
    L56:
        q.a(1001, "payload is null", this.e);
        return false;
    L13:
        if (r1.length() <= 0) goto L56;
        InnerLog.v("InnerSDK", "payload:" + this.c + " adUnitId:" + this.b);
        this.l = (TPPayloadInfo) new com.google.gson.e().l(this.c, TPPayloadInfo.class);
        InnerSendEventMessage r2 = new InnerSendEventMessage(GlobalInner.getInstance().getContext(), this.b, this.l);
        this.m = r2;
        r2.sendLoadAdNetworkStart();
        TPPayloadInfo.SeatBid r5 = this.l.getSeatBid().get(0);     // Catch: Throwable -> L35
        if (r5 != null) goto L22;
        TPInnerAdListener r6 = this.e;     // Catch: Throwable -> L35
        if (r6 == null) goto L28;
        AdError r7 = new AdError(1001, "payload is null");     // Catch: Throwable -> L35
    L21:
        r6.onAdLoadFailed(r7);     // Catch: Throwable -> L35
    L28:
        this.m.sendLoadAdNetworkEnd(12);     // Catch: Throwable -> L35
    L39:
        boolean r3 = true;
    L40:
        if (r3 == false) goto L42;
        return false;
    L42:
        TPPayloadInfo r4 = this.l;
        if (r4 != null) goto L45;
    L54:
        q.a(1100, "no fill, payload is null", this.e);
        this.m.sendLoadAdNetworkEnd(12);
        return false;
    L45:
        if (r4.getSeatBid() == null) goto L54;
        if (this.l.getSeatBid().size() <= 0) goto L54;
        if (this.l.getSeatBid().get(0).getBid() == null) goto L54;
        if (this.l.getSeatBid().get(0).getBid().size() <= 0) goto L54;
        return true;
    L22:
        int r8 = r5.getIscn();     // Catch: Throwable -> L35
        TPPayloadInfo.SeatBid.BidCn r9 = r5.getBidcn();     // Catch: Throwable -> L35
        this.a = r9;     // Catch: Throwable -> L35
        if (r8 != 1) goto L34;
        if (r9 != null) goto L29;
        r6 = this.e;     // Catch: Throwable -> L35
        if (r6 == null) goto L28;
        r7 = new AdError(1001, "payload is null");     // Catch: Throwable -> L35
        goto L21
    L29:
        this.q = true;     // Catch: Throwable -> L35
        TPInnerAdListener r10 = this.e;     // Catch: Throwable -> L35
        if (r10 == null) goto L32;
        r10.onAdLoaded();     // Catch: Throwable -> L35
    L32:
        this.m.sendLoadAdNetworkEnd(1);     // Catch: Throwable -> L35
        goto L39
    L34:
        r3 = false;
    L35:
        TPInnerAdListener r11 = this.e;
        if (r11 == null) goto L38;
        q.a(1001, "Exception,payload is null", r11);
    L38:
        this.m.sendLoadAdNetworkEnd(12);
        goto L39
    }

    public boolean a(Context r4, String r5, String r6, String r7) {
    L15:
        th = move-exception;
        StringBuilder r8 = com.tp.ads.b.a("onJumpAction:");
        r8.append(th.getMessage());
        InnerLog.v("InnerSDK", r8.toString());
        return false;
    L4:
        if (r5.startsWith("market:") == false) goto L8;
        Intent r9 = new Intent("android.intent.action.VIEW");     // Catch: Throwable -> L15
        r9.setData(Uri.parse(r5));     // Catch: Throwable -> L15
        r9.setFlags(268435456);     // Catch: Throwable -> L15
    L6:
        r4.startActivity(r9);     // Catch: Throwable -> L15
    L14:
        return true;
    L8:
        if (r5.startsWith("http") == false) goto L11;
        b(r4, r5, r6, r7);     // Catch: Throwable -> L15
        goto L14
    L11:
        if (TextUtils.isEmpty(r5) == true) goto L14;
        Uri r10 = Uri.parse(r5);     // Catch: Throwable -> L15
        r9 = new Intent("android.intent.action.VIEW", r10);     // Catch: Throwable -> L15
        r9.setData(r10);     // Catch: Throwable -> L15
        r9.setFlags(268435456);     // Catch: Throwable -> L15
        goto L6
    }

    public boolean a(TPInnerNativeAd r4) {
        if (r4 != null) goto L4;
        boolean r0 = false;
    L6:
        if (TextUtils.isEmpty(r4.getCallToAction()) == false) goto L8;
        r4.setCallToAction("GET");
    L8:
        if (r0 == true) goto L10;
        q.a(1100, "no fill, parse assets no matched resource", this.e);
        this.m.sendLoadAdNetworkEnd(17);
    L10:
        return r0;
    L4:
        r0 = true;
        goto L6
    }

    public void b() {
        TPPayloadInfo.SeatBid.Bid r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.p != null) goto L8;
        return;
    L8:
        if (r0.getExt() != null) goto L11;
        this.n.setExt(new TPPayloadInfo.SeatBid.Bid.Ext());
    L11:
        if (this.p.getLink() == null) goto L21;
        ArrayList<String> r1 = this.p.getLink().getClicktrackers();
        if (r1 == null) goto L21;
        Iterator<String> r2 = r1.iterator();
    L16:
        if (r2.hasNext() == false) goto L21;
        String r3 = r2.next();
        if (TextUtils.isEmpty(r3) == true) goto L16;
        this.n.getExt().getClkurl().add(r3);
    L21:
        if (this.p.getEventTrackers() == null) goto L31;
        Iterator<TPNativeInfo.EventTracker> r4 = this.p.getEventTrackers().iterator();
    L24:
        if (r4.hasNext() == false) goto L31;
        TPNativeInfo.EventTracker r5 = r4.next();
        if (r5.getEvent() != 1) goto L24;
        if (TextUtils.isEmpty(r5.getUrl()) == true) goto L24;
        this.n.getExt().getImpurl().add(r5.getUrl());
    L31:
        if (this.p.getImptrackers() == null) goto L58;
        ArrayList<String> r6 = this.p.getImptrackers();
        if (r6 == null) goto L59;
        Iterator<String> r7 = r6.iterator();
    L36:
        if (r7.hasNext() == false) goto L61;
        String r8 = r7.next();
        if (TextUtils.isEmpty(r8) == true) goto L36;
        this.n.getExt().getImpurl().add(r8);
        goto L36
    L61:
        return;
    L59:
        return;
    }

    public void b(Context r3, String r4, String r5, String r6) {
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
        r0.putExtra("inner_adx_tp", this.l);
        if (r5 == null) goto L9;
        if (r6 == null) goto L9;
        r0.putExtra("inner_adx_request_id", r5);
        r0.putExtra("inner_adx_pid", r6);
    L9:
        r7 = r0;
        goto L10
    }

    public void b(String r5) {
        TPInnerNativeAd r0 = this.o;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVastVideoConfig() == null) goto L20;
        HashSet r1 = new HashSet();
        Iterator<VastTracker> r2 = this.o.getVastVideoConfig().getErrorTrackers().iterator();
    L8:
        if (r2.hasNext() == false) goto L12;
        VastTracker r3 = r2.next();
        if (TextUtils.isEmpty(r3.getContent()) == true) goto L8;
        r1.add(r3.getContent());
        goto L8
    L12:
        g0.e(r1, r5, VastManager.getVastNetworkMediaUrl(this.o.getVastVideoConfig()));
        return;
    }

    public void c() {
        InnerTaskManager.getInstance().runOnMainThread(new e(this));
        this.m.sendShowEndAd(1);
        h0.a().e(this.o.getVastVideoConfig());
        g0.f(this.n, this.m, VastManager.getVastNetworkMediaUrl(this.o.getVastVideoConfig()));
        Log.i("InnerSDK", "onShown");
        TPInnerAdListener r0 = this.e;
        if (r0 == null) goto L6;
        r0.onAdImpression();
        return;
    }

    public TPInnerNativeAd d() {
        TPInnerNativeAd r0 = new TPInnerNativeAd();
        Iterator<TPNativeInfo.Asset> r1 = this.p.getAssets().iterator();
    L4:
        if (r1.hasNext() == false) goto L75;
        TPNativeInfo.Asset r2 = r1.next();
        if (100 == r2.getId()) goto L8;
        if (203 == r2.getId()) goto L14;
        if (402 == r2.getId()) goto L20;
        if (412 == r2.getId()) goto L26;
        if (300 == r2.getId()) goto L32;
        if (403 == r2.getId()) goto L38;
        if (404 == r2.getId()) goto L44;
        if (401 == r2.getId()) goto L50;
        if (201 == r2.getId()) goto L56;
        if (202 != r2.getId()) goto L66;
        if (r2.getData() == null) goto L4;
        r0.setLogoUrl(r2.getData().getValue());
    L66:
        if (r2.getLink() == null) goto L4;
        if (TextUtils.isEmpty(r2.getLink().getUrl()) == false) goto L71;
        if (TextUtils.isEmpty(r2.getLink().getFallback()) == true) goto L4;
    L71:
        TPNativeInfo.Link r3 = this.p.getLink();
        if (r3 != null) goto L74;
        r3 = new TPNativeInfo.Link();
    L74:
        r3.setClicktrackers(r2.getLink().getClicktrackers());
        r3.setFallback(r2.getLink().getFallback());
        r3.setUrl(r2.getLink().getUrl());
        goto L4
    L56:
        if (r2.getImg() == null) goto L4;
        r0.setIconUrl(r2.getImg().getUrl());
        goto L66
    L50:
        if (r2.getData() == null) goto L4;
        r0.setSponsored(r2.getData().getValue());
        goto L66
    L44:
        if (r2.getData() == null) goto L4;
        r0.setLikes(r2.getData().getValue());
        goto L66
    L38:
        if (r2.getData() == null) goto L4;
        r0.setRating(r2.getData().getValue());
        goto L66
    L32:
        if (r2.getVideo() == null) goto L4;
        r0.setVideoVast(r2.getVideo().getVasttag());
        goto L66
    L26:
        if (r2.getData() == null) goto L4;
        r0.setCallToAction(r2.getData().getValue());
        goto L66
    L20:
        if (r2.getData() == null) goto L4;
        r0.setSubTitle(r2.getData().getValue());
        goto L66
    L14:
        if (r2.getImg() == null) goto L4;
        r0.setImageUrl(r2.getImg().getUrl());
        goto L66
    L8:
        if (r2.getTitle() == null) goto L4;
        r0.setTitle(r2.getTitle().getText());
        goto L66
    L75:
        return r0;
    }

    public boolean e() {
        TPPayloadInfo.SeatBid.Bid r0 = this.l.getSeatBid().get(0).getBid().get(0);
        this.n = r0;
        if (r0.getAdm() != null) goto L8;
        q.a(1100, "no fill，adm is null", this.e);
        InnerSendEventMessage r1 = this.m;
        int r2 = 12;
    L5:
        r1.sendLoadAdNetworkEnd(r2);
        return false;
    L8:
        if (DeviceUtils.isNetworkAvailable(GlobalInner.getInstance().getContext()) == true) goto L11;
        q.a(1002, "network is not connection", this.e);
        r1 = this.m;
        r2 = 7;
        goto L5
    L11:
        if (a(this.n) == false) goto L13;
        q.a(1004, "payload is timeout", this.e);
        r1 = this.m;
        r2 = 16;
        goto L5
    L13:
        return true;
    }

    public void f() {
        long r0 = System.currentTimeMillis();
        a(this.m);
        VastManagerFactory.create(GlobalInner.getInstance().getContext(), true).prepareVastVideoConfiguration(this.o.getVideoVast(), new a(this, r0), this.n.getCrid(), GlobalInner.getInstance().getContext());
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public TPInnerNativeAd getNativeAd() {
        return this.o;
    }

    public boolean isReady() {
        return this.q;
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public void loadAd() {
    L10:
        q.a(1005, "payload parse error", this.e);
        return;
    L3:
        if (a() == true) goto L6;
        return;
    L6:
        if (e() == true) goto L8;
        return;
    L8:
        parseAdm();     // Catch: Exception -> L10
    }

    public void onDestroy() {
        AdSession r0 = this.i;
        if (r0 == null) goto L5;
        r0.finish();
        this.i = null;
    L5:
        TPInnerMediaView r1 = this.r;
        if (r1 == null) goto L8;
        r1.setDestoryMediaEvent();
    L8:
        this.h = true;
    }

    public void onPause() {
        TPInnerMediaView r0 = this.r;
        if (r0 == null) goto L5;
        r0.pause();
    L5:
        h0.a().f(this.o.getVastVideoConfig());
    }

    public void onResume() {
        TPInnerMediaView r0 = this.r;
        if (r0 != null) goto L5;
    L7:
        h0.a().g(this.o.getVastVideoConfig());
        return;
    L5:
        if (r0.isPlaying() == true) goto L7;
        this.r.start();
        goto L7
    }

    public boolean parseAdm() {
        JSONObject r5 = new JSONObject(this.n.getAdm());     // Catch: Throwable -> L24
        if (TextUtils.isEmpty(r5.optString("native")) == false) goto L7;
        TPInnerAdListener r0 = this.e;     // Catch: Throwable -> L24
        AdError r6 = new AdError(1100, "no fill，adm parse error");     // Catch: Throwable -> L24
    L6:
        r0.onAdLoadFailed(r6);     // Catch: Throwable -> L24
        this.m.sendLoadAdNetworkEnd(17);     // Catch: Throwable -> L24
    L26:
        boolean r1 = false;
    L27:
        if (r1 == true) goto L29;
        return false;
    L29:
        return true;
    L7:
        TPNativeInfo r2 = (TPNativeInfo) new com.google.gson.e().l(r5.optJSONObject("native").toString(), TPNativeInfo.class);     // Catch: Throwable -> L24
        this.p = r2;     // Catch: Throwable -> L24
        if (r2 != null) goto L10;
    L21:
        r0 = this.e;     // Catch: Throwable -> L24
        r6 = new AdError(1100, "no fill, native is null");     // Catch: Throwable -> L24
        goto L6
    L10:
        if (r2.getAssets().size() <= 0) goto L21;
        TPInnerNativeAd r3 = d();     // Catch: Throwable -> L24
        this.o = r3;     // Catch: Throwable -> L24
        if (a(r3) == false) goto L26;
        b();     // Catch: Throwable -> L24
        this.m.sendLoadAdNetworkEnd(1);     // Catch: Throwable -> L24
        if (this.o.getVideoVast() != null) goto L19;
        this.q = true;     // Catch: Throwable -> L24
        g0.c(this.n, "");     // Catch: Throwable -> L24
        this.e.onAdLoaded();     // Catch: Throwable -> L24
        InnerTaskManager.getInstance().runOnMainThread(new c0(this));     // Catch: Throwable -> L24
    L20:
        r1 = true;
        goto L27
    L19:
        f();     // Catch: Throwable -> L24
        g0.c(this.n, "");     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        th.printStackTrace();
        q.a(1100, "no fill，Exception,adm parse error", this.e);
        this.m.sendLoadAdNetworkEnd(17);
        goto L26
    }

    public void prepareView(ViewGroup r6, List<View> r7, boolean r8) {
        Context r0 = r6.getContext();
        if (r8 == false) goto L44;
        ImageView r9 = new ImageView(r0);
        r9.setTag("tp_inner_privacy_tag");
        r9.setImageResource(R.drawable.tp_inner_ad_privacy);
        ViewGroup.LayoutParams r1 = ViewUtils.generateLayoutParamsByViewGroup(r6, ViewUtils.dp2px(r0, 15), ViewUtils.dp2px(r0, 15), 2);
        r9.setOnClickListener(new c(this));
        r6.addView(r9, r1);
    L44:
        ArrayList<View> r10 = new ArrayList();     // Catch: Exception -> L38
        a(r6, r10);     // Catch: Exception -> L38
        Iterator<View> r2 = r10.iterator();     // Catch: Exception -> L38
    L7:
        if (r2.hasNext() == false) goto L11;
        View r3 = r2.next();     // Catch: Exception -> L38
        if ((r3 instanceof TPInnerMediaView) == false) goto L7;
        this.r = (TPInnerMediaView) r3;     // Catch: Exception -> L38
        ((TPInnerMediaView) r3).setMute(this.s);     // Catch: Exception -> L38
        ((TPInnerMediaView) r3).setMediaEvent(this.i, this.k);     // Catch: Exception -> L38
        ((TPInnerMediaView) r3).setVastVideoConfig(this.o);     // Catch: Exception -> L38
        ((TPInnerMediaView) r3).setOnPlayerListener(this.t);     // Catch: Exception -> L38
    L11:
        r6.getContext();     // Catch: Exception -> L38
        AdSession r4 = this.i;     // Catch: Exception -> L38
        if (r4 == null) goto L19;
        r4.registerAdView(r6);     // Catch: Exception -> L38
        Iterator<View> r5 = r10.iterator();     // Catch: Exception -> L38
    L15:
        if (r5.hasNext() == false) goto L19;
        View r11 = r5.next();     // Catch: Exception -> L38
        if (r11 == null) goto L15;
        this.i.addFriendlyObstruction(r11, FriendlyObstructionPurpose.OTHER, null);     // Catch: Exception -> L38
    L19:
        View.OnClickListener r12 = this.x;     // Catch: Exception -> L38
        if (r7 == null) goto L28;
        Iterator<View> r13 = r7.iterator();     // Catch: Exception -> L38
    L23:
        if (r13.hasNext() == false) goto L32;
        View r14 = r13.next();     // Catch: Exception -> L38
        if (r10.contains(r14) == false) goto L23;
        r14.setOnClickListener(r12);     // Catch: Exception -> L38
    L32:
        TPInnerMediaView r15 = this.r;     // Catch: Exception -> L38
        if (r15 == null) goto L39;
        if (r15.isVideoVast() == false) goto L39;
        this.r.setIsMute(this.s);     // Catch: Exception -> L38
        this.r.initMuteButton();     // Catch: Exception -> L38
        goto L39
    L28:
        Iterator<View> r16 = r10.iterator();     // Catch: Exception -> L38
    L30:
        if (r16.hasNext() == false) goto L32;
        r16.next().setOnClickListener(r12);     // Catch: Exception -> L38
    L39:
        ViewTreeObserver r17 = r6.getViewTreeObserver();
        if (r17.isAlive() == false) goto L61;
        r17.addOnGlobalLayoutListener(new b0(this, r17, r6));
        return;
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public void registerView(ViewGroup r6, List<View> r7, TPInnerNativeAd r8, boolean r9) {
        if (this.m != null) goto L5;
        this.m = new InnerSendEventMessage(GlobalInner.getInstance().getContext(), this.b, "", this.l);
    L5:
        this.m.sendShowAdStart();
        if (a(this.n) == false) goto L9;
    L7:
        this.m.sendShowEndAd(14);
        return;
    L9:
        if (r6 == null) goto L7;
        if (a(r8) == false) goto L7;
        if (r8 != this.o) goto L7;
        if (this.p == null) goto L7;
        prepareView(r6, r7, r9);
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public void setAdOption(TPAdOptions r1) {
        super.setAdOption(r1);
        this.s = r1.isMute();
    }
}
