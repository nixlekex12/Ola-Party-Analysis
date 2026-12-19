package com.tp.adx.sdk;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.iab.omid.library.tradplus.adsession.AdEvents;
import com.iab.omid.library.tradplus.adsession.AdSession;
import com.iab.omid.library.tradplus.adsession.CreativeType;
import com.live.party.R;
import com.tp.ads.adx.utils.AdSessionUtil;
import com.tp.ads.e0;
import com.tp.ads.f0;
import com.tp.ads.g0;
import com.tp.ads.h;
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
import com.tp.adx.sdk.common.InnerImageLoader;
import com.tp.adx.sdk.common.InnerTaskManager;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.adx.sdk.ui.InnerWebViewActivity;
import com.tp.adx.sdk.ui.views.CountDownAnimiView;
import com.tp.adx.sdk.util.BitmapUtil;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.JumpUtils;
import com.tp.adx.sdk.util.ResourceUtils;
import com.tp.adx.sdk.util.ViewUtils;
import com.tp.common.DeviceUtils;
import com.tp.common.InnerImpressionUtils;
import com.tp.vast.VastManager;
import com.tp.vast.VastManagerFactory;
import com.tp.vast.VastTracker;
import com.tp.vast.VastVideoConfig;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class InnerSplashMgr extends InnerBaseMgr {
    public View.OnClickListener A;
    public boolean h;
    public boolean i;
    public com.tp.adx.sdk.ui.views.c j;
    public AdSession k;
    public com.tp.adx.sdk.ui.e l;
    public TPPayloadInfo m;
    public InnerSendEventMessage n;
    public TPPayloadInfo.SeatBid.Bid o;
    public TPInnerNativeAd p;
    public TPNativeInfo q;
    public VastVideoConfig r;
    public boolean s;
    public boolean t;
    public TPInnerMediaView.OnPlayerListener u;
    public boolean v;
    public com.tp.adx.sdk.ui.e.d w;
    public boolean x;
    public ViewGroup y;
    public int z;

    public class a implements VastManager.VastManagerListener {
        public final /* synthetic */ long a;
        public final /* synthetic */ InnerSplashMgr b;

        public a(InnerSplashMgr r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.tp.vast.VastManager.VastManagerListener
        public void onVastVideoConfigurationPrepared(VastVideoConfig r6) {
            InnerSplashMgr r0 = this.b;
            InnerSendEventMessage r1 = r0.n;
            if (r1 == null) goto L5;
            String r2 = r1.getRequestId();
        L6:
            r0.a(r2);
            if (r6 != null) goto L9;
        L22:
            TPInnerAdListener r7 = this.b.e;
            if (r7 == null) goto L25;
            q.a(1006, "ad media source download fail", r7);
        L25:
            InnerSendEventMessage r8 = this.b.n;
            if (r8 == null) goto L29;
            r8.sendDownloadAdEnd("5840", 18, this.a);
            return;
        L29:
            return;
        L9:
            if (r6.getDiskMediaFileUrl() == null) goto L22;
            InnerSplashMgr r3 = this.b;
            r3.a(r3.o, r6);
            InnerSplashMgr r4 = this.b;
            r4.s = true;
            TPInnerNativeAd r5 = r4.p;
            if (r5 == null) goto L14;
            r5.setVastVideoConfig(r6);
        L14:
            TPInnerAdListener r9 = this.b.e;
            if (r9 == null) goto L17;
            r9.onAdLoaded();
        L17:
            InnerSendEventMessage r10 = this.b.n;
            if (r10 == null) goto L20;
            r10.sendDownloadAdEnd("5840", 1, this.a);
        L20:
            this.b.getClass();
            return;
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.tp.vast.VastManager.VastManagerListener
        public void onVastVideoDownloadStart() {
            this.b.n.sendDownloadAdStart("5830");
        }
    }

    public class b implements TPInnerMediaView.OnPlayerListener {
        public final /* synthetic */ InnerSplashMgr a;

        public b(InnerSplashMgr r1) {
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
            InnerSplashMgr.a(this.a, 100);
            com.tp.adx.sdk.ui.e r0 = this.a.l;
            if (r0 == null) goto L5;
            r0.b();
        L5:
            TPInnerAdListener r1 = this.a.e;
            if (r1 == null) goto L9;
            r1.onVideoEnd();
            return;
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoPlayProgress(int r2) {
            InnerSplashMgr.a(this.a, r2);
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoPlayStart() {
            InnerSplashMgr.a(this.a, 0);
            TPInnerAdListener r0 = this.a.e;
            if (r0 == null) goto L6;
            r0.onVideoStart();
            return;
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoShowFailed() {
            InnerSendEventMessage r0 = this.a.n;
            if (r0 == null) goto L5;
            r0.sendShowEndAd(24);
        L5:
            this.a.b("405");
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoUpdateProgress(int r3, int r4) {
            com.tp.adx.sdk.ui.e r5 = this.a.l;
            if (r5 == null) goto L6;
            InnerTaskManager.getInstance().runOnMainThread(new com.tp.ads.e(r5, r3));
            return;
        }
    }

    public class c implements com.tp.adx.sdk.ui.e.d {
        public final /* synthetic */ InnerSplashMgr a;

        public c(InnerSplashMgr r1) {
            this.a = r1;
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ ViewGroup a;
        public final /* synthetic */ InnerSplashMgr b;

        public d(InnerSplashMgr r1, ViewGroup r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            TPNativeInfo r0 = this.b.q;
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
            if (InnerImpressionUtils.needViewVisible(this.b.m) == true) goto L28;
        L29:
            ViewGroup r5 = this.a;
            TPPayloadInfo r6 = this.b.m;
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
            InnerSplashMgr r9 = this.b;
            int r10 = r9.z + 1;
            r9.z = r10;
            if (r10 < InnerImpressionUtils.getValidCount(r9.m)) goto L43;
            InnerSplashMgr r11 = this.b;
            r11.y = this.a;
            r11.e();
            return;
        L43:
            this.b.a(this.a);
            return;
        L32:
            r8 = r4.getW();
            goto L33
        L28:
            if (InnerSplashMgr.a(this.b, this.a) == false) goto L38;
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

    public class e implements View.OnClickListener {
        public final /* synthetic */ InnerSplashMgr a;

        public e(InnerSplashMgr r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            InnerSplashMgr r0 = this.a;
            ViewGroup r1 = r0.y;
            if (r1 != null) goto L5;
            return;
        L5:
            if (InnerSplashMgr.a(r0, r1) == false) goto L18;
            Object r2 = r5.getTag();     // Catch: Exception -> L15
            if ((r2 instanceof String) == true) goto L10;
        L13:
            InnerSplashMgr.a(this.a, r5.getContext());     // Catch: Exception -> L15
            return;
        L10:
            if ("tp_inner_privacy_tag".equals(String.valueOf(r2)) == false) goto L13;
            this.a.a(r5.getContext(), JumpUtils.getJumpPrivacyUrl(r5.getContext()), "", this.a.b);     // Catch: Exception -> L15
            return;
        L19:
            return;
        }
    }

    public InnerSplashMgr(String r1, String r2) {
        super(r1, r2);
        this.t = true;
        this.u = new b(this);
        this.w = new c(this);
        this.x = false;
        this.A = new e(this);
    }

    public static void a(InnerSplashMgr r1, int r2) {
        r1.getClass();
        h0.a().c(r2, r1.d());
    }

    public static void a(InnerSplashMgr r5, Context r6) {
        InnerSendEventMessage r0 = r5.n;
        if (r0 == null) goto L5;
        r0.sendClickAdStart();
    L5:
        int r1 = 1;
        if (r5.b() != 1) goto L26;
        ArrayList r2 = new ArrayList();
        TPNativeInfo.Link r3 = r5.q.getLink();
        if (r3 != null) goto L10;
    L15:
        TPInnerNativeAd r4 = r5.p;
        if (r4 == null) goto L23;
        if (r4.getVastVideoConfig() == null) goto L23;
        if (TextUtils.isEmpty(r5.p.getVastVideoConfig().getClickThroughUrl()) == true) goto L23;
        r2.add(r5.p.getVastVideoConfig().getClickThroughUrl());
    L23:
        if (r2.size() <= 0) goto L44;
        InnerLog.v("InnerSDK", "onClick :" + ((String) r2.get(0)));
        String r7 = (String) r2.get(0);
    L27:
        boolean r8 = r5.a(r6, r7, r5.n.getRequestId(), r5.b);
        TPInnerAdListener r9 = r5.e;
        if (r9 == null) goto L30;
        r9.onAdClicked();
    L30:
        com.tp.adx.sdk.ui.views.c r10 = r5.j;
        if (r10 == null) goto L33;
        r10.a();
        r10.m = true;
    L33:
        com.tp.adx.sdk.ui.e r11 = r5.l;
        if (r11 == null) goto L36;
        r11.c();
    L36:
        h0.a().d(r5.d());
        g0.b(r5.o, r5.n, VastManager.getVastNetworkMediaUrl(r5.d()));
        InnerSendEventMessage r12 = r5.n;
        if (r12 == null) goto L43;
        if (r8 == true) goto L41;
        r1 = 32;
    L41:
        r12.sendClickAdEnd(r1);
        return;
    L43:
        return;
    L44:
        return;
    L10:
        if (TextUtils.isEmpty(r3.getUrl()) == true) goto L13;
        r2.add(r3.getUrl());
    L13:
        if (TextUtils.isEmpty(r3.getFallback()) == true) goto L15;
        r2.add(r3.getFallback());
        goto L15
    L26:
        r7 = r5.r.getClickThroughUrl();
        goto L27
    }

    public static boolean a(InnerSplashMgr r2, View r3) {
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

    public static /* synthetic */ boolean a(InnerSplashMgr r0, boolean r1) {
        r0.v = r1;
        return r1;
    }

    public static /* synthetic */ boolean b(InnerSplashMgr r0, boolean r1) {
        r0.x = r1;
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

    public void a(TPPayloadInfo.SeatBid.Bid r4, VastVideoConfig r5) {
        if (r4 == null) goto L20;
        if (r5 != null) goto L6;
        return;
    L6:
        if (r4.getExt() != null) goto L8;
        r4.setExt(new TPPayloadInfo.SeatBid.Bid.Ext());
    L8:
        Iterator<VastTracker> r0 = r5.getImpressionTrackers().iterator();
    L10:
        if (r0.hasNext() == false) goto L14;
        VastTracker r1 = r0.next();
        if (TextUtils.isEmpty(r1.getContent()) == true) goto L10;
        r4.getExt().getImpurl().add(r1.getContent());
        goto L10
    L14:
        Iterator<VastTracker> r6 = r5.getClickTrackers().iterator();
    L16:
        if (r6.hasNext() == false) goto L32;
        VastTracker r2 = r6.next();
        if (TextUtils.isEmpty(r2.getContent()) == true) goto L16;
        r4.getExt().getClkurl().add(r2.getContent());
        goto L16
    L32:
        return;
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
        this.m = (TPPayloadInfo) new com.google.gson.e().l(this.c, TPPayloadInfo.class);
        InnerSendEventMessage r2 = new InnerSendEventMessage(GlobalInner.getInstance().getContext(), this.b, this.m);
        this.n = r2;
        r2.sendLoadAdNetworkStart();
        TPPayloadInfo.SeatBid r5 = this.m.getSeatBid().get(0);     // Catch: Throwable -> L35
        if (r5 != null) goto L22;
        TPInnerAdListener r6 = this.e;     // Catch: Throwable -> L35
        if (r6 == null) goto L28;
        AdError r7 = new AdError(1001, "payload is null");     // Catch: Throwable -> L35
    L21:
        r6.onAdLoadFailed(r7);     // Catch: Throwable -> L35
    L28:
        this.n.sendLoadAdNetworkEnd(12);     // Catch: Throwable -> L35
    L39:
        boolean r3 = true;
    L40:
        if (r3 == false) goto L42;
        return false;
    L42:
        TPPayloadInfo r4 = this.m;
        if (r4 != null) goto L45;
    L54:
        q.a(1100, "no fill, payload is null", this.e);
        this.n.sendLoadAdNetworkEnd(12);
        return false;
    L45:
        if (r4.getSeatBid() == null) goto L54;
        if (this.m.getSeatBid().size() <= 0) goto L54;
        if (this.m.getSeatBid().get(0).getBid() == null) goto L54;
        if (this.m.getSeatBid().get(0).getBid().size() <= 0) goto L54;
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
        this.s = true;     // Catch: Throwable -> L35
        TPInnerAdListener r10 = this.e;     // Catch: Throwable -> L35
        if (r10 == null) goto L32;
        r10.onAdLoaded();     // Catch: Throwable -> L35
    L32:
        this.n.sendLoadAdNetworkEnd(1);     // Catch: Throwable -> L35
        goto L39
    L34:
        r3 = false;
    L35:
        TPInnerAdListener r11 = this.e;
        if (r11 == null) goto L38;
        q.a(1001, "Exception,payload is null", r11);
    L38:
        this.n.sendLoadAdNetworkEnd(12);
        goto L39
    }

    public boolean a(Context r4, String r5, String r6, String r7) {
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

    public boolean a(TPInnerNativeAd r4) {
        if (r4 != null) goto L4;
        boolean r0 = false;
    L6:
        if (TextUtils.isEmpty(r4.getCallToAction()) == false) goto L8;
        r4.setCallToAction("GET");
    L8:
        if (r0 == true) goto L10;
        q.a(1100, "no fill, parse assets no matched resource", this.e);
        this.n.sendLoadAdNetworkEnd(17);
    L10:
        return r0;
    L4:
        r0 = true;
        goto L6
    }

    public int b() {
        TPPayloadInfo r0 = this.m;
        if (r0 != null) goto L5;
        return 0;
    L5:
        TPPayloadInfo.Ext r1 = r0.getExt();
        if (r1 != null) goto L8;
        return 0;
    L8:
        TPPayloadInfo.Ext.Tp r2 = r1.getTp();
        if (r2 != null) goto L12;
        return 0;
    L12:
        return r2.getDsp_ad_type();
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
        r0.putExtra("inner_adx_tp", this.m);
        if (r5 == null) goto L9;
        if (r6 == null) goto L9;
        r0.putExtra("inner_adx_request_id", r5);
        r0.putExtra("inner_adx_pid", r6);
    L9:
        r7 = r0;
        goto L10
    }

    public void b(String r5) {
        TPInnerNativeAd r0 = this.p;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVastVideoConfig() == null) goto L20;
        HashSet r1 = new HashSet();
        Iterator<VastTracker> r2 = this.p.getVastVideoConfig().getErrorTrackers().iterator();
    L8:
        if (r2.hasNext() == false) goto L12;
        VastTracker r3 = r2.next();
        if (TextUtils.isEmpty(r3.getContent()) == true) goto L8;
        r1.add(r3.getContent());
        goto L8
    L12:
        g0.e(r1, r5, VastManager.getVastNetworkMediaUrl(this.p.getVastVideoConfig()));
        return;
    }

    public void c() {
        TPPayloadInfo.SeatBid.Bid r0 = this.o;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.q != null) goto L8;
        return;
    L8:
        if (r0.getExt() != null) goto L11;
        this.o.setExt(new TPPayloadInfo.SeatBid.Bid.Ext());
    L11:
        if (this.q.getLink() == null) goto L21;
        ArrayList<String> r1 = this.q.getLink().getClicktrackers();
        if (r1 == null) goto L21;
        Iterator<String> r2 = r1.iterator();
    L16:
        if (r2.hasNext() == false) goto L21;
        String r3 = r2.next();
        if (TextUtils.isEmpty(r3) == true) goto L16;
        this.o.getExt().getClkurl().add(r3);
    L21:
        if (this.q.getEventTrackers() == null) goto L31;
        Iterator<TPNativeInfo.EventTracker> r4 = this.q.getEventTrackers().iterator();
    L24:
        if (r4.hasNext() == false) goto L31;
        TPNativeInfo.EventTracker r5 = r4.next();
        if (r5.getEvent() != 1) goto L24;
        if (TextUtils.isEmpty(r5.getUrl()) == true) goto L24;
        this.o.getExt().getImpurl().add(r5.getUrl());
    L31:
        if (this.q.getImptrackers() == null) goto L58;
        ArrayList<String> r6 = this.q.getImptrackers();
        if (r6 == null) goto L59;
        Iterator<String> r7 = r6.iterator();
    L36:
        if (r7.hasNext() == false) goto L61;
        String r8 = r7.next();
        if (TextUtils.isEmpty(r8) == true) goto L36;
        this.o.getExt().getImpurl().add(r8);
        goto L36
    L61:
        return;
    L59:
        return;
    }

    public VastVideoConfig d() {
        if (b() != 1) goto L11;
        TPInnerNativeAd r0 = this.p;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getVastVideoConfig();
    L11:
        return this.r;
    }

    public void e() {
        AdSession r0 = this.k;
        if (r0 == null) goto L7;
        AdEvents r1 = AdEvents.createAdEvents(r0);
        if (r1 == null) goto L7;
        r1.loaded();
        r1.impressionOccurred();
    L7:
        this.n.sendShowEndAd(1);
        h0.a().e(d());
        g0.f(this.o, this.n, VastManager.getVastNetworkMediaUrl(d()));
        Log.i("InnerSDK", "onShown");
        TPInnerAdListener r2 = this.e;
        if (r2 == null) goto L11;
        r2.onAdImpression();
        return;
    }

    public TPInnerNativeAd f() {
        TPInnerNativeAd r0 = new TPInnerNativeAd();
        Iterator<TPNativeInfo.Asset> r1 = this.q.getAssets().iterator();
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
        TPNativeInfo.Link r3 = this.q.getLink();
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

    public boolean g() {
        TPPayloadInfo.SeatBid.Bid r0 = this.m.getSeatBid().get(0).getBid().get(0);
        this.o = r0;
        if (r0.getAdm() != null) goto L8;
        q.a(1100, "no fill，adm is null", this.e);
        InnerSendEventMessage r1 = this.n;
        int r2 = 12;
    L5:
        r1.sendLoadAdNetworkEnd(r2);
        return false;
    L8:
        if (DeviceUtils.isNetworkAvailable(GlobalInner.getInstance().getContext()) == true) goto L11;
        q.a(1002, "network is not connection", this.e);
        r1 = this.n;
        r2 = 7;
        goto L5
    L11:
        if (a(this.o) == false) goto L13;
        q.a(1004, "payload is timeout", this.e);
        r1 = this.n;
        r2 = 16;
        goto L5
    L13:
        return true;
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public TPInnerNativeAd getNativeAd() {
        return this.p;
    }

    public View getSplashView() {
        ViewGroup r4 = null;
        ImageView r5 = null;
        ViewGroup r6 = null;
        Bitmap r7 = null;
        if (b() != 1) goto L64;
        this.j = new com.tp.adx.sdk.ui.views.c(GlobalInner.getInstance().getContext(), this.e, this.n);
        ArrayList r0 = new ArrayList();
        Context r8 = GlobalInner.getInstance().getContext();
        TPInnerNativeAd r9 = this.p;
        boolean r10 = this.i;
        LayoutInflater r3 = (LayoutInflater) r8.getSystemService("layout_inflater");
        if (r10 == false) goto L7;
        String r11 = "tp_innerlayout_native_splash_landscape_ad";
    L8:
        ViewGroup r12 = (ViewGroup) r3.inflate(ResourceUtils.getLayoutIdByName(r8, r11), null);
        if (r12 != null) goto L12;
    L55:
        registerView(r6, r0, this.p, false);
        com.tp.adx.sdk.ui.views.c r1 = this.j;
        r1.getClass();
        r1.h.setVisibility(8);
        ViewGroup r2 = (ViewGroup) r6.getParent();
        if (r2 == null) goto L58;
        r2.removeView(r6);
    L58:
        r1.a.addView(r6);
        if (r1.d.getResources().getConfiguration().locale.getLanguage().endsWith("zh") == false) goto L61;
        TextView r13 = r1.h;
        String r14 = "跳过";
    L62:
        r13.setText(r14);
        r1.g.setCountdownTime(r1.f);
        r1.g.setAddCountDownListener(new com.tp.adx.sdk.ui.views.d(r1));
        CountDownAnimiView r15 = r1.g;
        r15.setClickable(false);
        long r16 = r15.h * 1000;
        ValueAnimator r17 = ValueAnimator.ofFloat(new float[]{0.0f, 100.0f});
        r17.setDuration(r16);
        r17.setInterpolator(new LinearInterpolator());
        r17.setRepeatCount(0);
        r17.addUpdateListener(new com.tp.adx.sdk.ui.views.a(r15));
        r17.start();
        r17.addListener(new com.tp.adx.sdk.ui.views.b(r15));
        r1.a.setVisibility(0);
        r1.b.setVisibility(0);
        return r1;
    L61:
        r13 = r1.h;
        r14 = "Skip";
        goto L62
    L12:
        if (r12.getParent() == null) goto L14;
        ((ViewGroup) r12.getParent()).removeView(r12);
    L14:
        Resources r18 = r8.getResources();
        String r19 = r8.getPackageName();
        int r110 = r18.getIdentifier("tp_innernative_title", "id", r19);
        if (r110 <= 0) goto L20;
        TextView r111 = (TextView) r12.findViewById(r110);
        if (TextUtils.isEmpty(r9.getTitle()) == true) goto L19;
        r111.setText(r9.getTitle());
    L19:
        r0.add(r111);
    L20:
        int r112 = r18.getIdentifier("tp_innernative_text", "id", r19);
        if (r112 <= 0) goto L26;
        TextView r113 = (TextView) r12.findViewById(r112);
        if (TextUtils.isEmpty(r9.getSubTitle()) == true) goto L25;
        r113.setText(r9.getSubTitle());
    L25:
        r0.add(r113);
    L26:
        int r114 = r18.getIdentifier("tp_innernative_cta_btn", "id", r19);
        if (r114 <= 0) goto L32;
        TextView r115 = (TextView) r12.findViewById(r114);
        if (TextUtils.isEmpty(r9.getCallToAction()) == true) goto L31;
        r115.setText(r9.getCallToAction());
    L31:
        r0.add(r115);
    L32:
        int r20 = r18.getIdentifier("tp_innernative_main_image", "id", r19);
        if (r20 <= 0) goto L38;
        r5 = (ImageView) r12.findViewById(r20);
        if (TextUtils.isEmpty(r9.getImageUrl()) == true) goto L37;
        InnerImageLoader.getInstance().loadImage(r5, r9.getImageUrl());
    L37:
        r0.add(r5);
    L38:
        int r21 = r18.getIdentifier("tp_innernative_icon_image", "id", r19);
        if (r21 <= 0) goto L45;
        ImageView r22 = (ImageView) r12.findViewById(r21);
        if (TextUtils.isEmpty(r9.getIconUrl()) == true) goto L43;
        InnerImageLoader.getInstance().loadImage(r22, r9.getIconUrl());
    L43:
        r0.add(r22);
    L45:
        if (r9.getVastVideoConfig() == null) goto L54;
        TPInnerMediaView r23 = new TPInnerMediaView(r8);
        ViewGroup.LayoutParams r24 = r5.getLayoutParams();
        ViewParent r25 = r5.getParent();
        if (r25 == null) goto L54;
        ViewGroup r26 = (ViewGroup) r25;
        r26.removeView(r5);
        if (r23.getParent() == null) goto L51;
        ((ViewGroup) r23.getParent()).removeView(r23);
    L51:
        r26.addView(r23, r24);
        if (r0.contains(r5) == false) goto L54;
        r0.remove(r5);
        r0.add(r23);
    L54:
        r6 = r12;
        goto L55
    L7:
        r11 = "tp_innerlayout_native_splash_ad";
        goto L8
    L64:
        com.tp.adx.sdk.ui.e r27 = new com.tp.adx.sdk.ui.e();
        this.l = r27;
        Context r28 = GlobalInner.getInstance().getContext();
        VastVideoConfig r29 = this.r;
        TPPayloadInfo.SeatBid.Bid r30 = this.o;
        boolean r116 = this.v;
        r27.i = this.w;
        ViewGroup r31 = (ViewGroup) ((LayoutInflater) r28.getSystemService("layout_inflater")).inflate(ResourceUtils.getLayoutIdByName(r28, "tp_inner_layout_interstitial_splash"), null);
        if (r31 != null) goto L68;
    L105:
        prepareView(r4, this.l.a, false);
        return r4;
    L68:
        if (r31.getParent() == null) goto L70;
        ((ViewGroup) r31.getParent()).removeView(r31);
    L70:
        Resources r117 = r28.getResources();
        String r118 = r28.getPackageName();
        ImageView r119 = (ImageView) r31.findViewById(r117.getIdentifier("tp_inner_skip", "id", r118));
        r27.h = r119;
        r119.setOnClickListener(new com.tp.adx.sdk.ui.d(r27));
        r27.k = (LinearLayout) r31.findViewById(r117.getIdentifier("tp_layout_intersittial_webview", "id", r118));
        r27.g = (TextView) r31.findViewById(r117.getIdentifier("tp_tv_countdown", "id", r118));
        r27.d = (ImageView) r31.findViewById(r117.getIdentifier("tp_img_blur", "id", r118));
        TPInnerMediaView r120 = (TPInnerMediaView) r31.findViewById(r117.getIdentifier("tp_inner_mediaview", "id", r118));
        r27.f = r120;
        r27.a.add(r120);
        ImageView r32 = (ImageView) r31.findViewById(r117.getIdentifier("tp_innernative_main_image", "id", r118));
        r27.b = r32;
        r27.a.add(r32);
        if (r29 != null) goto L73;
        if (r116 == true) goto L96;
    L104:
        r4 = r31;
        goto L105
    L96:
        if (r30.getAdm().contains("mraid.js") == false) goto L99;
        r27.j = new com.tp.adx.sdk.ui.c(GlobalInner.getInstance().getContext());     // Catch: Throwable -> L102
    L98:
        r27.d();     // Catch: Throwable -> L102
        r27.j.loadHtmlResponse(r30.getAdm());     // Catch: Throwable -> L102
        r27.a();     // Catch: Throwable -> L102
        goto L104
    L99:
        r27.j = new com.tp.adx.sdk.ui.b(GlobalInner.getInstance().getContext(), false);     // Catch: Throwable -> L102
        goto L98
    L73:
        if (r29.getVastCompanionAdConfigs().iterator().hasNext() == false) goto L75;
        r27.e = r29.getVastCompanionAdConfigs().iterator().next().getVastResource().getResource();
    L75:
        String r33 = r29.getDiskMediaFileUrl();
        if (TextUtils.isEmpty(r33) == true) goto L88;
        r27.b.setVisibility(8);
        if (TextUtils.isEmpty(r33) == true) goto L82;
        MediaMetadataRetriever r34 = new MediaMetadataRetriever();     // Catch: Throwable -> L102
        r34.setDataSource(r33);     // Catch: Throwable -> L102
        r7 = r34.getFrameAtTime();     // Catch: Throwable -> L102
        r34.release();     // Catch: Throwable -> L102
    L82:
        if (r7 == null) goto L84;
        r27.c = BitmapUtil.blurBitmap(r28, r7);     // Catch: Throwable -> L102
    L84:
        Bitmap r35 = r27.c;     // Catch: Throwable -> L102
        if (r35 == null) goto L104;
        r27.d.setImageBitmap(r35);     // Catch: Throwable -> L102
        goto L104
    L88:
        r31.removeView(r27.f);
        r27.m = 5;
        r27.b.setVisibility(0);
        r27.a();
        String r36 = r27.e;
        if (TextUtils.isEmpty(r36) == true) goto L104;
        if (r27.b == null) goto L104;
        InnerImageLoader.getInstance().loadImage(r36, new h(r27, r28));
    L102:
        th = move-exception;
        th.printStackTrace();
        goto L104
    }

    public void h() {
        long r0 = System.currentTimeMillis();
        a(this.n);
        VastManagerFactory.create(GlobalInner.getInstance().getContext(), true).prepareVastVideoConfiguration(this.p.getVideoVast(), new a(this, r0), this.o.getCrid(), GlobalInner.getInstance().getContext());
    }

    public boolean isReady() {
        return this.s;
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
        if (g() == true) goto L8;
        return;
    L8:
        parseAdm();     // Catch: Exception -> L10
    }

    public void onDestroy() {
        this.h = true;
    }

    public boolean parseAdm() {
        if (b() != 1) goto L31;
        JSONObject r5 = new JSONObject(this.o.getAdm());     // Catch: Throwable -> L26
        if (TextUtils.isEmpty(r5.optString("native")) == false) goto L9;
        TPInnerAdListener r0 = this.e;     // Catch: Throwable -> L26
        AdError r6 = new AdError(1100, "no fill，adm parse error");     // Catch: Throwable -> L26
    L8:
        r0.onAdLoadFailed(r6);     // Catch: Throwable -> L26
        this.n.sendLoadAdNetworkEnd(17);     // Catch: Throwable -> L26
    L27:
        boolean r1 = false;
    L28:
        if (r1 == true) goto L33;
        return false;
    L33:
        return true;
    L9:
        TPNativeInfo r2 = (TPNativeInfo) new com.google.gson.e().l(r5.optJSONObject("native").toString(), TPNativeInfo.class);     // Catch: Throwable -> L26
        this.q = r2;     // Catch: Throwable -> L26
        if (r2 != null) goto L12;
    L23:
        r0 = this.e;     // Catch: Throwable -> L26
        r6 = new AdError(1100, "no fill, native is null");     // Catch: Throwable -> L26
        goto L8
    L12:
        if (r2.getAssets().size() <= 0) goto L23;
        TPInnerNativeAd r3 = f();     // Catch: Throwable -> L26
        this.p = r3;     // Catch: Throwable -> L26
        if (a(r3) == false) goto L27;
        c();     // Catch: Throwable -> L26
        this.n.sendLoadAdNetworkEnd(1);     // Catch: Throwable -> L26
        if (this.p.getVideoVast() != null) goto L21;
        this.s = true;     // Catch: Throwable -> L26
        g0.c(this.o, "");     // Catch: Throwable -> L26
        this.e.onAdLoaded();     // Catch: Throwable -> L26
    L22:
        r1 = true;
        goto L28
    L21:
        h();     // Catch: Throwable -> L26
        g0.c(this.o, "");     // Catch: Throwable -> L26
    L26:
        q.a(1100, "no fill，Exception,adm parse error", this.e);
        this.n.sendLoadAdNetworkEnd(17);
        goto L27
    L31:
        if (b() != 2) goto L33;
        a(this.n);
        long r4 = System.currentTimeMillis();
        VastManager r7 = VastManagerFactory.create(GlobalInner.getInstance().getContext(), true);
        r7.prepareVastVideoConfiguration(this.o.getAdm(), new e0(this, r7, r4), this.o.getCrid(), GlobalInner.getInstance().getContext());
        goto L33
    }

    public void prepareView(ViewGroup r5, List<View> r6, boolean r7) {
        Context r0 = r5.getContext();
        if (b() == 1) goto L5;
    L40:
        ArrayList<View> r8 = new ArrayList();     // Catch: Exception -> L34
        a(r5, r8);     // Catch: Exception -> L34
        Iterator<View> r1 = r8.iterator();     // Catch: Exception -> L34
    L12:
        if (r1.hasNext() == false) goto L20;
        View r2 = r1.next();     // Catch: Exception -> L34
        if ((r2 instanceof TPInnerMediaView) == false) goto L12;
        TPInnerMediaView r3 = (TPInnerMediaView) r2;     // Catch: Exception -> L34
        ((TPInnerMediaView) r2).setIsMute(this.t);     // Catch: Exception -> L34
        if (b() != 1) goto L18;
        ((TPInnerMediaView) r2).setVastVideoConfig(this.p);     // Catch: Exception -> L34
    L19:
        ((TPInnerMediaView) r2).setOnPlayerListener(this.u);     // Catch: Exception -> L34
        goto L20
    L18:
        ((TPInnerMediaView) r2).setVastVideoConfig(this.o, this.r);     // Catch: Exception -> L34
    L20:
        View.OnClickListener r4 = this.A;     // Catch: Exception -> L34
        if (r6 == null) goto L29;
        Iterator<View> r9 = r6.iterator();     // Catch: Exception -> L34
    L24:
        if (r9.hasNext() == false) goto L35;
        View r10 = r9.next();     // Catch: Exception -> L34
        if (r8.contains(r10) == false) goto L24;
        r10.setOnClickListener(r4);     // Catch: Exception -> L34
        goto L24
    L29:
        Iterator<View> r11 = r8.iterator();     // Catch: Exception -> L34
    L31:
        if (r11.hasNext() == false) goto L35;
        r11.next().setOnClickListener(r4);     // Catch: Exception -> L34
    L35:
        ViewTreeObserver r12 = r5.getViewTreeObserver();
        if (r12.isAlive() == false) goto L51;
        r12.addOnGlobalLayoutListener(new f0(this, r12, r5));
        return;
    L51:
        return;
    L5:
        if (TextUtils.isEmpty(this.q.getPrivacy()) == true) goto L40;
        if (this.q.getPrivacy().contains("http") == false) goto L40;
        if (r7 == false) goto L40;
        ImageView r13 = new ImageView(r0);
        r13.setTag("tp_inner_privacy_tag");
        r13.setImageResource(R.drawable.tp_inner_ad_privacy);
        r5.addView(r13, ViewUtils.generateLayoutParamsByViewGroup(r5, ViewUtils.dp2px(r0, 15), ViewUtils.dp2px(r0, 15), 4));
        goto L40
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public void registerView(ViewGroup r9, List<View> r10, TPInnerNativeAd r11, boolean r12) {
        if (this.n != null) goto L5;
        this.n = new InnerSendEventMessage(GlobalInner.getInstance().getContext(), this.b, "", this.m);
    L5:
        this.n.sendShowAdStart();
        if (a(this.o) == false) goto L9;
    L7:
        this.n.sendShowEndAd(14);
        return;
    L9:
        if (r9 == null) goto L7;
        if (a(r11) == false) goto L7;
        if (r11 != this.p) goto L7;
        if (this.q == null) goto L7;
        Context r2 = r9.getContext();
        if (this.q.getEventTrackers() == null) goto L35;
        Iterator<TPNativeInfo.EventTracker> r13 = this.q.getEventTrackers().iterator();     // Catch: Throwable -> L39
    L24:
        if (r13.hasNext() == false) goto L35;
        TPNativeInfo.EventTracker r1 = r13.next();     // Catch: Throwable -> L39
        if (r1.getEvent() != 555) goto L24;
        if (r1.getMethod() != 2) goto L24;
        if (TextUtils.isEmpty(r1.getUrl()) == true) goto L24;
        URL r14 = new URL(r1.getUrl());     // Catch: Throwable -> L39
        TPNativeInfo.EventTracker.Ext r3 = r1.getExt();     // Catch: Throwable -> L39
        if (r3 == null) goto L34;
        URL r4 = r14;
        String r5 = r3.getVerification_parameters();     // Catch: Throwable -> L39
        String r6 = r3.getVendorkey();     // Catch: Throwable -> L39
    L37:
        this.k = AdSessionUtil.getNativeAdSession(r2, r4, r5, r6, "", CreativeType.NATIVE_DISPLAY);     // Catch: Throwable -> L39
        goto L40
    L34:
        r4 = r14;
        r5 = null;
    L36:
        r6 = r5;
    L35:
        r4 = null;
        r5 = null;
    L40:
        AdSession r15 = this.k;
        if (r15 == null) goto L43;
        r15.start();
    L43:
        prepareView(r9, r10, r12);
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public void setAdOption(TPAdOptions r2) {
        super.setAdOption(r2);
        this.t = r2.isMute();
        this.i = r2.isLandscape();
    }
}
