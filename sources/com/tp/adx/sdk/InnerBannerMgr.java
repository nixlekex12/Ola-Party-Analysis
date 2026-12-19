package com.tp.adx.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.iab.omid.library.tradplus.adsession.AdEvents;
import com.iab.omid.library.tradplus.adsession.AdSession;
import com.iab.omid.library.tradplus.adsession.CreativeType;
import com.live.party.R;
import com.tp.ads.adx.utils.AdSessionUtil;
import com.tp.ads.adx.utils.OmidJsLoader;
import com.tp.ads.g0;
import com.tp.ads.h0;
import com.tp.ads.q;
import com.tp.ads.r;
import com.tp.ads.s;
import com.tp.ads.t;
import com.tp.ads.u;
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
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.JumpUtils;
import com.tp.adx.sdk.util.ResourceUtils;
import com.tp.adx.sdk.util.ViewUtils;
import com.tp.common.DeviceUtils;
import com.tp.vast.VastManager;
import com.tp.vast.VastManagerFactory;
import com.tp.vast.VastTracker;
import com.tp.vast.VastVideoConfig;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class InnerBannerMgr extends InnerBaseMgr {
    public boolean A;
    public boolean B;
    public int C;
    public FrameLayout h;
    public com.tp.adx.sdk.ui.a i;
    public boolean j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public AdSession p;
    public AdEvents q;
    public TPPayloadInfo r;
    public InnerSendEventMessage s;
    public TPPayloadInfo.SeatBid.Bid t;
    public TPInnerNativeAd u;
    public TPNativeInfo v;
    public boolean w;
    public boolean x;
    public TPInnerMediaView.OnPlayerListener y;
    public View.OnClickListener z;

    public class a implements VastManager.VastManagerListener {
        public final /* synthetic */ long a;
        public final /* synthetic */ InnerBannerMgr b;

        public a(InnerBannerMgr r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.tp.vast.VastManager.VastManagerListener
        public void onVastVideoConfigurationPrepared(VastVideoConfig r6) {
            InnerBannerMgr r0 = this.b;
            InnerSendEventMessage r1 = r0.s;
            if (r1 == null) goto L5;
            String r2 = r1.getRequestId();
        L6:
            r0.a(r2);
            if (r6 != null) goto L9;
        L41:
            TPInnerAdListener r7 = this.b.e;
            if (r7 == null) goto L44;
            q.a(1006, "ad media source download fail", r7);
        L44:
            InnerSendEventMessage r8 = this.b.s;
            if (r8 == null) goto L59;
            r8.sendDownloadAdEnd("5840", 18, this.a);
            return;
        L59:
            return;
        L9:
            if (r6.getDiskMediaFileUrl() == null) goto L41;
            TPPayloadInfo.SeatBid.Bid r3 = this.b.t;
            if (r3 != null) goto L14;
        L28:
            InnerBannerMgr.c(this.b, true);
            TPInnerNativeAd r4 = this.b.u;
            if (r4 == null) goto L31;
            r4.setVastVideoConfig(r6);
        L31:
            TPInnerAdListener r9 = this.b.e;
            if (r9 == null) goto L34;
            r9.onAdLoaded();
        L34:
            InnerSendEventMessage r10 = this.b.s;
            if (r10 == null) goto L37;
            r10.sendDownloadAdEnd("5840", 1, this.a);
        L37:
            InnerBannerMgr r11 = this.b;
            if (r11.c() != 1) goto L58;
            r11.a();
            return;
        L58:
            return;
        L14:
            if (r3.getExt() != null) goto L16;
            r3.setExt(new TPPayloadInfo.SeatBid.Bid.Ext());
        L16:
            Iterator<VastTracker> r5 = r6.getImpressionTrackers().iterator();
        L18:
            if (r5.hasNext() == false) goto L22;
            VastTracker r12 = r5.next();
            if (TextUtils.isEmpty(r12.getContent()) == true) goto L18;
            r3.getExt().getImpurl().add(r12.getContent());
            goto L18
        L22:
            Iterator<VastTracker> r13 = r6.getClickTrackers().iterator();
        L24:
            if (r13.hasNext() == false) goto L28;
            VastTracker r14 = r13.next();
            if (TextUtils.isEmpty(r14.getContent()) == true) goto L24;
            r3.getExt().getClkurl().add(r14.getContent());
            goto L24
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.tp.vast.VastManager.VastManagerListener
        public void onVastVideoDownloadStart() {
            this.b.s.sendDownloadAdStart("5830");
        }
    }

    public class b implements TPInnerMediaView.OnPlayerListener {
        public final /* synthetic */ InnerBannerMgr a;

        public b(InnerBannerMgr r1) {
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
            InnerBannerMgr.a(this.a, 100);
            this.a.getClass();
            TPInnerAdListener r0 = this.a.e;
            if (r0 == null) goto L6;
            r0.onVideoEnd();
            return;
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoPlayProgress(int r2) {
            InnerBannerMgr.a(this.a, r2);
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoPlayStart() {
            InnerBannerMgr.a(this.a, 0);
            TPInnerAdListener r0 = this.a.e;
            if (r0 == null) goto L6;
            r0.onVideoStart();
            return;
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoShowFailed() {
            InnerSendEventMessage r0 = this.a.s;
            if (r0 == null) goto L5;
            r0.sendShowEndAd(24);
        L5:
            InnerBannerMgr r1 = this.a;
            TPInnerNativeAd r2 = r1.u;
            if (r2 != null) goto L8;
            return;
        L8:
            if (r2.getVastVideoConfig() == null) goto L23;
            HashSet r3 = new HashSet();
            Iterator<VastTracker> r4 = r1.u.getVastVideoConfig().getErrorTrackers().iterator();
        L11:
            if (r4.hasNext() == false) goto L15;
            VastTracker r5 = r4.next();
            if (TextUtils.isEmpty(r5.getContent()) == true) goto L11;
            r3.add(r5.getContent());
            goto L11
        L15:
            g0.e(r3, "405", VastManager.getVastNetworkMediaUrl(r1.u.getVastVideoConfig()));
            return;
        }

        @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
        public void onVideoUpdateProgress(int r1, int r2) {
            this.a.getClass();
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ InnerBannerMgr a;

        public c(InnerBannerMgr r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            TPInnerAdListener r2 = this.a.e;
            if (r2 == null) goto L5;
            r2.onAdClosed();
        L5:
            this.a.h.removeAllViews();
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ InnerBannerMgr a;

        public d(InnerBannerMgr r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            this.a.a(r5.getContext(), JumpUtils.getJumpPrivacyUrl(r5.getContext()), "", this.a.b);
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ InnerBannerMgr a;

        public e(InnerBannerMgr r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            this.a.a(r5.getContext(), JumpUtils.getJumpPrivacyUrl(r5.getContext()), "", this.a.b);
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ InnerBannerMgr a;

        public f(InnerBannerMgr r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r6) {
            InnerBannerMgr r1 = this.a;
            FrameLayout r2 = r1.h;
            if (r2 != null) goto L5;
            return;
        L5:
            if (r1.a(r2, r1.t) == false) goto L33;
            Object r3 = r6.getTag();     // Catch: Exception -> L29
            if ((r3 instanceof String) == true) goto L10;
        L13:
            InnerSendEventMessage r4 = this.a.s;     // Catch: Exception -> L29
            if (r4 == null) goto L16;
            r4.sendClickAdStart();     // Catch: Exception -> L29
        L16:
            ArrayList r5 = new ArrayList();     // Catch: Exception -> L29
            InnerBannerMgr r7 = this.a;     // Catch: Exception -> L29
            InnerBannerMgr.a(r7, r7.v, r5);     // Catch: Exception -> L29
            if (r5.size() != 0) goto L19;
            return;
        L19:
            Log.v("InnerSDK", "onClick");     // Catch: Exception -> L29
            InnerLog.v("InnerSDK", "onClick :" + ((String) r5.get(0)));     // Catch: Exception -> L29
            boolean r8 = this.a.a(r6.getContext(), (String) r5.get(0), this.a.s.getRequestId(), this.a.b);     // Catch: Exception -> L29
            TPInnerAdListener r0 = this.a.e;     // Catch: Exception -> L29
            if (r0 == null) goto L22;
            r0.onAdClicked();     // Catch: Exception -> L29
        L22:
            h0.a().d(this.a.u.getVastVideoConfig());     // Catch: Exception -> L29
            InnerBannerMgr r9 = this.a;     // Catch: Exception -> L29
            g0.b(r9.t, r9.s, VastManager.getVastNetworkMediaUrl(r9.u.getVastVideoConfig()));     // Catch: Exception -> L29
            InnerSendEventMessage r10 = this.a.s;     // Catch: Exception -> L29
            if (r10 == null) goto L32;
            if (r8 == false) goto L26;
            int r11 = 1;
        L27:
            r10.sendClickAdEnd(r11);     // Catch: Exception -> L29
            return;
        L26:
            r11 = 32;
            goto L27
        L32:
            return;
        L10:
            if ("tp_inner_privacy_tag".equals(String.valueOf(r3)) == false) goto L13;
            this.a.a(r6.getContext(), JumpUtils.getJumpPrivacyUrl(r6.getContext()), "", this.a.b);     // Catch: Exception -> L29
            return;
        L34:
            return;
        }
    }

    public class g implements com.tp.adx.sdk.ui.a.InterfaceC0641a {
        public final /* synthetic */ InnerBannerMgr a;

        public g(InnerBannerMgr r1) {
            this.a = r1;
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void a() {
            InnerBannerMgr r0 = this.a;
            r0.a(r0.s.getRequestId());
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void a(String r5) {
            InnerLog.v("InnerSDK", "onJump :" + r5);
            if (r5.startsWith(":data:text") == false) goto L5;
            return;
        L5:
            TPPayloadInfo r0 = this.a.r;
            int r1 = 0;
            if (r0 != null) goto L8;
        L12:
            int r2 = 0;
        L14:
            if (r2 < 100) goto L17;
        L19:
            r1 = 1;
        L20:
            InnerBannerMgr r3 = this.a;
            if (r3.A == false) goto L23;
            InnerBannerMgr.a(r3, r5);
            return;
        L23:
            if (r1 != 0) goto L25;
            InnerBannerMgr.a(r3, r5);
        L25:
            this.a.s.sendAutoJumpAction(this.a.t.getPrice() + "", r1);
            return;
        L17:
            if (new Random().nextInt(100) < r2) goto L19;
        L8:
            if (r0.getExt() == null) goto L12;
            TPPayloadInfo.Ext.AutoRedirect r4 = r0.getExt().getAuto_redirect();
            if (r4 == null) goto L12;
            r2 = r4.getFilter_ratio();
            goto L14
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void a(boolean r1) {
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void b() {
            InnerBannerMgr.b(this.a, true);
            TPInnerAdListener r0 = this.a.e;
            if (r0 == null) goto L5;
            r0.onAdClicked();
        L5:
            InnerSendEventMessage r1 = this.a.s;
            if (r1 == null) goto L8;
            r1.sendClickAdStart();
        L8:
            InnerBannerMgr r2 = this.a;
            g0.b(r2.t, r2.s, "");
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void c() {
            AdSession r0 = this.a.p;
            if (r0 == null) goto L6;
            r0.finish();
            this.a.p = null;
            return;
        }
    }

    public InnerBannerMgr(String r1, FrameLayout r2, String r3) {
        super(r1, r3);
        this.j = false;
        this.m = false;
        this.x = true;
        this.y = new b(this);
        this.z = new f(this);
        this.h = r2;
    }

    public static void a(InnerBannerMgr r3, int r4) {
        r3.getClass();
        h0 r0 = h0.a();
        if (r3.c() != 1) goto L7;
        TPInnerNativeAd r5 = r3.u;
        if (r5 == null) goto L7;
        VastVideoConfig r6 = r5.getVastVideoConfig();
    L8:
        r0.c(r4, r6);
        return;
    L7:
        r6 = null;
        goto L8
    }

    public static void a(InnerBannerMgr r2, ViewGroup r3) {
        if ((r2.i instanceof com.tp.adx.sdk.ui.b) == false) goto L9;
        if (r2.n == true) goto L17;
        InnerTaskManager.getInstance().getThreadHandler().postDelayed(new r(r2, r3), 1000);
        return;
    L17:
        return;
    L9:
        if (r2.a(r2.h, r2.t) == true) goto L11;
        return;
    L11:
        if (ViewUtils.isCover(r2.h) == true) goto L16;
        r2.e();
        return;
    }

    public static void a(InnerBannerMgr r1, TPNativeInfo r2, ArrayList r3) {
        r1.getClass();
        TPNativeInfo.Link r4 = r2.getLink();
        if (r4 != null) goto L5;
    L10:
        TPInnerNativeAd r5 = r1.u;
        if (r5 != null) goto L13;
        return;
    L13:
        if (r5.getVastVideoConfig() != null) goto L15;
        return;
    L15:
        if (TextUtils.isEmpty(r1.u.getVastVideoConfig().getClickThroughUrl()) == true) goto L20;
        r3.add(r1.u.getVastVideoConfig().getClickThroughUrl());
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

    public static void a(InnerBannerMgr r3, String r4) {
        boolean r5 = r3.a(r3.h.getContext(), r4, r3.s.getRequestId(), r3.s.getPid());
        InnerSendEventMessage r6 = r3.s;
        if (r6 == null) goto L9;
        if (r5 == false) goto L6;
        int r7 = 1;
    L7:
        r6.sendClickAdEnd(r7);
        return;
    L6:
        r7 = 32;
        goto L7
    }

    public static /* synthetic */ boolean a(InnerBannerMgr r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    public static /* synthetic */ boolean b(InnerBannerMgr r0, boolean r1) {
        r0.A = r1;
        return r1;
    }

    public static /* synthetic */ boolean c(InnerBannerMgr r0, boolean r1) {
        r0.w = r1;
        return r1;
    }

    public final void a() {
        ArrayList r0 = new ArrayList();
        Context r1 = this.h.getContext();
        TPInnerNativeAd r2 = this.u;
        int r3 = this.k;
        int r4 = this.l;
        LayoutInflater r5 = (LayoutInflater) r1.getSystemService("layout_inflater");
        if (r3 != 320) goto L8;
        if (r4 != 50) goto L8;
    L18:
        String r8 = "tp_innerlayout_native_banner_ad";
    L19:
        ViewGroup r9 = null;
        ImageView r10 = null;
        ViewGroup r6 = (ViewGroup) r5.inflate(ResourceUtils.getLayoutIdByName(r1, r8), null);
        if (r6 != null) goto L23;
    L68:
        a(r9);
        registerView(r9, r0, this.u, true);
        return;
    L23:
        if (r6.getParent() == null) goto L25;
        ((ViewGroup) r6.getParent()).removeView(r6);
    L25:
        Resources r11 = r1.getResources();
        String r12 = r1.getPackageName();
        int r13 = r11.getIdentifier("tp_innernative_title", "id", r12);
        if (r13 <= 0) goto L31;
        TextView r14 = (TextView) r6.findViewById(r13);
        if (TextUtils.isEmpty(r2.getTitle()) == true) goto L30;
        r14.setText(r2.getTitle());
    L30:
        r0.add(r14);
    L31:
        int r15 = r11.getIdentifier("tp_innernative_text", "id", r12);
        if (r15 <= 0) goto L37;
        TextView r16 = (TextView) r6.findViewById(r15);
        if (TextUtils.isEmpty(r2.getSubTitle()) == true) goto L36;
        r16.setText(r2.getSubTitle());
    L36:
        r0.add(r16);
    L37:
        int r17 = r11.getIdentifier("tp_innernative_cta_btn", "id", r12);
        if (r17 <= 0) goto L43;
        TextView r18 = (TextView) r6.findViewById(r17);
        if (TextUtils.isEmpty(r2.getCallToAction()) == true) goto L42;
        r18.setText(r2.getCallToAction());
    L42:
        r0.add(r18);
    L43:
        int r19 = r11.getIdentifier("tp_innernative_icon_image", "id", r12);
        if (r19 <= 0) goto L49;
        ImageView r110 = (ImageView) r6.findViewById(r19);
        if (TextUtils.isEmpty(r2.getIconUrl()) == true) goto L48;
        InnerImageLoader.getInstance().loadImage(r110, r2.getIconUrl());
    L48:
        r0.add(r110);
    L49:
        if (r3 != 300) goto L67;
        if (r4 != 250) goto L67;
        int r7 = r11.getIdentifier("tp_innernative_main_image", "id", r12);
        if (r7 <= 0) goto L58;
        r10 = (ImageView) r6.findViewById(r7);
        if (TextUtils.isEmpty(r2.getImageUrl()) == true) goto L56;
        InnerImageLoader.getInstance().loadImage(r10, r2.getImageUrl());
    L56:
        r0.add(r10);
    L58:
        if (r2.getVastVideoConfig() == null) goto L67;
        TPInnerMediaView r20 = new TPInnerMediaView(r1);
        ViewGroup.LayoutParams r21 = r10.getLayoutParams();
        ViewParent r22 = r10.getParent();
        if (r22 == null) goto L67;
        ViewGroup r23 = (ViewGroup) r22;
        r23.removeView(r10);
        if (r20.getParent() == null) goto L64;
        ((ViewGroup) r20.getParent()).removeView(r20);
    L64:
        r23.addView(r20, r21);
        if (r0.contains(r10) == false) goto L67;
        r0.remove(r10);
        r0.add(r20);
    L67:
        r9 = r6;
    L8:
        if (r3 != 320) goto L11;
        if (r4 != 90) goto L11;
    L17:
        r8 = "tp_innerlayout_native_banner_90_ad";
    L11:
        if (r3 != 300) goto L15;
        if (r4 != 250) goto L15;
        r8 = "tp_innerlayout_native_banner_250_ad";
    L15:
        if (r3 != 728) goto L18;
        if (r4 != 90) goto L18;
        goto L17
    }

    public final void a(Context r3, String r4) {
    L6:
        th = move-exception;
        th.printStackTrace();
        return;
    L3:
        if (TextUtils.isEmpty(r4) == true) goto L11;
        Uri r5 = Uri.parse(r4);     // Catch: Throwable -> L6
        Intent r0 = new Intent("android.intent.action.VIEW", r5);     // Catch: Throwable -> L6
        r0.setData(r5);     // Catch: Throwable -> L6
        r0.setFlags(268435456);     // Catch: Throwable -> L6
        r3.startActivity(r0);     // Catch: Throwable -> L6
        return;
    }

    public final void a(ViewGroup r6) {
        if (this.k > 0) goto L5;
    L7:
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -2);
    L8:
        r0.gravity = 17;
        if (this.m == false) goto L11;
        r0.rightMargin = ViewUtils.dp2px(this.h.getContext(), 15);
    L11:
        this.h.addView(r6, r0);
        if (this.m == false) goto L15;
        ImageView r1 = new ImageView(this.h.getContext());
        r1.setOnClickListener(new c(this));
        r1.setBackgroundResource(R.drawable.tp_adx_close_bg);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(ViewUtils.dp2px(this.h.getContext(), 15), ViewUtils.dp2px(this.h.getContext(), 15));
        r2.gravity = 53;
        this.h.addView(r1, r2);
    L15:
        if (this.o == false) goto L18;
        ImageView r3 = new ImageView(r6.getContext());
        r3.setTag("tp_inner_privacy_tag");
        r3.setImageResource(R.drawable.tp_inner_ad_privacy);
        r3.setOnClickListener(new d(this));
        ViewGroup.LayoutParams r7 = ViewUtils.generateLayoutParamsByViewGroup(r6, ViewUtils.dp2px(r6.getContext(), 15), ViewUtils.dp2px(r6.getContext(), 15), 2);
        this.h.addView(r3, r7);
        return;
    L18:
        return;
    L5:
        if (this.l <= 0) goto L7;
        r0 = new FrameLayout.LayoutParams(ViewUtils.dp2px(this.h.getContext(), this.k), ViewUtils.dp2px(this.h.getContext(), this.l));
        goto L8
    }

    public final void a(ViewGroup r4, ArrayList<View> r5) {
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

    public final void a(String r6, String r7, String r8) {
        Uri r9 = Uri.parse(r6);
        HashMap r0 = new HashMap();
        Iterator<String> r1 = r9.getQueryParameterNames().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        r0.put(r2, TextUtils.join(",", r9.getQueryParameters(r2)));
        goto L4
    L6:
        String r10 = (String) r0.get(RemoteMessageConst.Notification.URL);
        if (r10.contains("deeplink") == false) goto L9;
        a(this.h.getContext(), r10);
    L10:
        com.tp.adx.sdk.ui.c r11 = (com.tp.adx.sdk.ui.c) this.i;
        r11.getClass();
        r11.c("window.mraidbridge.nativeCallComplete(" + JSONObject.quote("open") + ")");
        return;
    L9:
        b(this.h.getContext(), r10, r7, r8);
        goto L10
    }

    public final boolean a(Context r3, String r4, String r5, String r6) {
    L16:
        th = move-exception;
        StringBuilder r7 = com.tp.ads.b.a("onJumpAction:");
        r7.append(th.getMessage());
        InnerLog.v("InnerSDK", r7.toString());
        return false;
    L4:
        if (r4.startsWith("market:") == false) goto L7;
        Intent r8 = new Intent("android.intent.action.VIEW");     // Catch: Throwable -> L16
        r8.setData(Uri.parse(r4));     // Catch: Throwable -> L16
        r8.setFlags(268435456);     // Catch: Throwable -> L16
        r3.startActivity(r8);     // Catch: Throwable -> L16
    L19:
        return true;
    L7:
        if (r4.contains("mraid://open") == false) goto L12;
        if (c() == 1) goto L12;
        a(r4, r5, r6);     // Catch: Throwable -> L16
    L12:
        if (r4.startsWith("http") == false) goto L14;
        b(r3, r4, r5, r6);     // Catch: Throwable -> L16
        goto L19
    L14:
        a(r3, r4);     // Catch: Throwable -> L16
        goto L19
    }

    public final boolean a(View r4, TPPayloadInfo.SeatBid.Bid r5) {
        if (r4.getVisibility() == 0) goto L5;
    L18:
        InnerLog.v("InnerSDK", "view is not visible");
        return false;
    L5:
        if (r4.isShown() == false) goto L18;
        if (r4.getWidth() > r5.getW()) goto L10;
    L17:
        return false;
    L10:
        if (r4.getHeight() <= r5.getH()) goto L17;
        if (r4.getGlobalVisibleRect(new Rect()) == true) goto L15;
        return false;
    L15:
        return true;
    }

    public final boolean a(TPInnerNativeAd r4) {
        if (r4 != null) goto L5;
        boolean r5 = false;
    L8:
        if (r5 == true) goto L10;
        q.a(1100, "no fill, parse assets no matched resource", this.e);
        this.s.sendLoadAdNetworkEnd(17);
    L10:
        return r5;
    L5:
        if (TextUtils.isEmpty(r4.getCallToAction()) == false) goto L7;
        r4.setCallToAction("GET");
    L7:
        r5 = true;
        goto L8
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
        r0.putExtra("inner_adx_tp", this.r);
        if (r5 == null) goto L9;
        if (r6 == null) goto L9;
        r0.putExtra("inner_adx_request_id", r5);
        r0.putExtra("inner_adx_pid", r6);
    L9:
        r7 = r0;
        goto L10
    }

    public final boolean b() {
        if (this.e != null) goto L5;
        this.e = new TPInnerAdListener();
    L5:
        String r0 = this.b;
        if (r0 != null) goto L8;
    L59:
        q.a(1000, "adUnitId is null", this.e);
        return false;
    L8:
        if (r0.length() <= 0) goto L59;
        String r1 = this.c;
        if (r1 != null) goto L13;
    L57:
        q.a(1001, "payload is null", this.e);
        return false;
    L13:
        if (r1.length() <= 0) goto L57;
        InnerLog.v("InnerSDK", "payload:" + this.c + " adUnitId:" + this.b);
        this.r = (TPPayloadInfo) new com.google.gson.e().l(this.c, TPPayloadInfo.class);
        InnerSendEventMessage r2 = new InnerSendEventMessage(GlobalInner.getInstance().getContext(), this.b, this.r);
        this.s = r2;
        r2.sendLoadAdNetworkStart();
        if ((this instanceof InnerNativeMgr) == true) goto L61;
    L40:
        boolean r3 = false;
    L41:
        if (r3 == false) goto L43;
        return false;
    L43:
        TPPayloadInfo r4 = this.r;
        if (r4 != null) goto L46;
    L55:
        q.a(1100, "no fill, payload is null", this.e);
        this.s.sendLoadAdNetworkEnd(12);
        return false;
    L46:
        if (r4.getSeatBid() == null) goto L55;
        if (this.r.getSeatBid().size() <= 0) goto L55;
        if (this.r.getSeatBid().get(0).getBid() == null) goto L55;
        if (this.r.getSeatBid().get(0).getBid().size() <= 0) goto L55;
        return true;
    L61:
        TPPayloadInfo.SeatBid r5 = this.r.getSeatBid().get(0);     // Catch: Throwable -> L35
        if (r5 != null) goto L23;
        TPInnerAdListener r6 = this.e;     // Catch: Throwable -> L35
        if (r6 == null) goto L29;
        AdError r7 = new AdError(1001, "payload is null");     // Catch: Throwable -> L35
    L22:
        r6.onAdLoadFailed(r7);     // Catch: Throwable -> L35
    L29:
        this.s.sendLoadAdNetworkEnd(12);     // Catch: Throwable -> L35
    L39:
        r3 = true;
        goto L41
    L23:
        int r8 = r5.getIscn();     // Catch: Throwable -> L35
        TPPayloadInfo.SeatBid.BidCn r9 = r5.getBidcn();     // Catch: Throwable -> L35
        this.a = r9;     // Catch: Throwable -> L35
        if (r8 != 1) goto L40;
        if (r9 != null) goto L30;
        r6 = this.e;     // Catch: Throwable -> L35
        if (r6 == null) goto L29;
        r7 = new AdError(1001, "payload is null");     // Catch: Throwable -> L35
        goto L22
    L30:
        this.w = true;     // Catch: Throwable -> L35
        TPInnerAdListener r10 = this.e;     // Catch: Throwable -> L35
        if (r10 == null) goto L33;
        r10.onAdLoaded();     // Catch: Throwable -> L35
    L33:
        this.s.sendLoadAdNetworkEnd(1);     // Catch: Throwable -> L35
    L35:
        TPInnerAdListener r11 = this.e;
        if (r11 == null) goto L38;
        q.a(1001, "Exception,payload is null", r11);
    L38:
        this.s.sendLoadAdNetworkEnd(12);
        goto L39
    }

    public final int c() {
        TPPayloadInfo r0 = this.r;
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

    public final void d() {
        TPPayloadInfo.SeatBid.Bid r0 = this.t;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.v != null) goto L8;
        return;
    L8:
        if (r0.getExt() != null) goto L11;
        this.t.setExt(new TPPayloadInfo.SeatBid.Bid.Ext());
    L11:
        if (this.v.getLink() == null) goto L21;
        ArrayList<String> r1 = this.v.getLink().getClicktrackers();
        if (r1 == null) goto L21;
        Iterator<String> r2 = r1.iterator();
    L16:
        if (r2.hasNext() == false) goto L21;
        String r3 = r2.next();
        if (TextUtils.isEmpty(r3) == true) goto L16;
        this.t.getExt().getClkurl().add(r3);
    L21:
        if (this.v.getEventTrackers() == null) goto L31;
        Iterator<TPNativeInfo.EventTracker> r4 = this.v.getEventTrackers().iterator();
    L24:
        if (r4.hasNext() == false) goto L31;
        TPNativeInfo.EventTracker r5 = r4.next();
        if (r5.getEvent() != 1) goto L24;
        if (TextUtils.isEmpty(r5.getUrl()) == true) goto L24;
        this.t.getExt().getImpurl().add(r5.getUrl());
    L31:
        if (this.v.getImptrackers() == null) goto L58;
        ArrayList<String> r6 = this.v.getImptrackers();
        if (r6 == null) goto L59;
        Iterator<String> r7 = r6.iterator();
    L36:
        if (r7.hasNext() == false) goto L61;
        String r8 = r7.next();
        if (TextUtils.isEmpty(r8) == true) goto L36;
        this.t.getExt().getImpurl().add(r8);
        goto L36
    L61:
        return;
    L59:
        return;
    }

    public final void e() {
    L11:
        th = move-exception;
        th.printStackTrace();
    L13:
        InnerTaskManager.getInstance().runOnMainThread(new s(this));
        this.s.sendShowEndAd(1);
        TPInnerAdListener r1 = this.e;
        if (r1 == null) goto L17;
        r1.onAdImpression();
    L17:
        if (this.s != null) goto L19;
    L21:
        g0.f(this.t, this.s, "");
        return;
    L19:
        if (c() == 1) goto L21;
        this.s.sendShowAdStart();
        goto L21
    L4:
        if (this.p == null) goto L13;
        if (this.B == true) goto L13;
        AdEvents r2 = this.q;     // Catch: Throwable -> L11
        if (r2 == null) goto L13;
        this.B = true;     // Catch: Throwable -> L11
        r2.impressionOccurred();     // Catch: Throwable -> L11
        goto L13
    }

    public final TPInnerNativeAd f() {
        TPInnerNativeAd r0 = new TPInnerNativeAd();
        Iterator<TPNativeInfo.Asset> r1 = this.v.getAssets().iterator();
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
        TPNativeInfo.Link r3 = this.v.getLink();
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

    public final boolean g() {
        TPPayloadInfo.SeatBid.Bid r0 = this.r.getSeatBid().get(0).getBid().get(0);
        this.t = r0;
        if (TextUtils.isEmpty(r0.getAdm()) == false) goto L8;
        q.a(1100, "no fill，adm is null", this.e);
        InnerSendEventMessage r1 = this.s;
        int r2 = 12;
    L5:
        r1.sendLoadAdNetworkEnd(r2);
        return false;
    L8:
        if (DeviceUtils.isNetworkAvailable(GlobalInner.getInstance().getContext()) == true) goto L11;
        q.a(1002, "network is not connection", this.e);
        r1 = this.s;
        r2 = 7;
        goto L5
    L11:
        if (a(this.t) == false) goto L13;
        q.a(1004, "payload is timeout", this.e);
        r1 = this.s;
        r2 = 16;
        goto L5
    L13:
        return true;
    }

    public final void h() {
        long r0 = System.currentTimeMillis();
        a(this.s);
        VastManagerFactory.create(GlobalInner.getInstance().getContext(), true).prepareVastVideoConfiguration(this.u.getVideoVast(), new a(this, r0), this.t.getCrid(), GlobalInner.getInstance().getContext());
    }

    public final void i() {
        g0.c(this.t, "");
    }

    public boolean isReady() {
        return this.w;
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public void loadAd() {
    L10:
        q.a(1005, "payload parse error", this.e);
        return;
    L3:
        if (b() == true) goto L6;
        return;
    L6:
        if (g() == true) goto L8;
        return;
    L8:
        parseAdm();     // Catch: Exception -> L10
    }

    public void needPrivacyIcon(boolean r1) {
        this.o = r1;
    }

    public void onDestroy() {
        com.tp.adx.sdk.ui.a r0 = this.i;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.n = true;
    }

    public boolean parseAdm() {
        if (c() == 1) goto L30;
        a(this.s);
        i();
        InnerTaskManager.getInstance().runOnMainThread(new t(this));
    L29:
        return true;
    L30:
        JSONObject r5 = new JSONObject(this.t.getAdm());     // Catch: Throwable -> L24
        if (TextUtils.isEmpty(r5.optString("native")) == false) goto L8;
        TPInnerAdListener r0 = this.e;     // Catch: Throwable -> L24
        AdError r6 = new AdError(1100, "no fill，adm parse error");     // Catch: Throwable -> L24
    L22:
        r0.onAdLoadFailed(r6);     // Catch: Throwable -> L24
        this.s.sendLoadAdNetworkEnd(17);     // Catch: Throwable -> L24
    L25:
        boolean r1 = false;
    L26:
        if (r1 == true) goto L29;
        return false;
    L8:
        TPNativeInfo r2 = (TPNativeInfo) new com.google.gson.e().l(r5.optJSONObject("native").toString(), TPNativeInfo.class);     // Catch: Throwable -> L24
        this.v = r2;     // Catch: Throwable -> L24
        if (r2 != null) goto L11;
    L21:
        r0 = this.e;     // Catch: Throwable -> L24
        r6 = new AdError(1100, "no fill, native is null");     // Catch: Throwable -> L24
        goto L22
    L11:
        if (r2.getAssets().size() <= 0) goto L21;
        TPInnerNativeAd r3 = f();     // Catch: Throwable -> L24
        this.u = r3;     // Catch: Throwable -> L24
        if (a(r3) == false) goto L25;
        d();     // Catch: Throwable -> L24
        this.s.sendLoadAdNetworkEnd(1);     // Catch: Throwable -> L24
        if (this.u.getVideoVast() != null) goto L19;
        this.w = true;     // Catch: Throwable -> L24
        i();     // Catch: Throwable -> L24
        this.e.onAdLoaded();     // Catch: Throwable -> L24
        InnerTaskManager.getInstance().runOnMainThread(new t(this));     // Catch: Throwable -> L24
    L20:
        r1 = true;
        goto L26
    L19:
        h();     // Catch: Throwable -> L24
        i();     // Catch: Throwable -> L24
    L24:
        q.a(1100, "no fill，Exception,adm parse error", this.e);
        this.s.sendLoadAdNetworkEnd(17);
        goto L25
    }

    public void prepareView() {
        com.tp.adx.sdk.ui.a r0 = this.i;
        if (r0 == null) goto L5;
        r0.setLoadListener(new g(this));
        return;
    L5:
        TPInnerAdListener r1 = this.e;
        if (r1 == null) goto L10;
        r1.onAdshowFailed(new AdError(1008, "WebView is null"));
        return;
    }

    public void prepareView(ViewGroup r5, List<View> r6) {
        if (this.o == false) goto L5;
        ImageView r0 = new ImageView(r5.getContext());     // Catch: Exception -> L30
        r0.setTag("tp_inner_privacy_tag");     // Catch: Exception -> L30
        r0.setOnClickListener(new e(this));     // Catch: Exception -> L30
        r0.setImageResource(R.drawable.tp_inner_ad_privacy);     // Catch: Exception -> L30
        r5.addView(r0, ViewUtils.generateLayoutParamsByViewGroup(r5, ViewUtils.dp2px(r5.getContext(), 15), ViewUtils.dp2px(r5.getContext(), 15), 2));     // Catch: Exception -> L30
    L5:
        ArrayList<View> r1 = new ArrayList();     // Catch: Exception -> L30
        a(r5, r1);     // Catch: Exception -> L30
        if (this.k == 300) goto L8;
    L15:
        View.OnClickListener r7 = this.z;     // Catch: Exception -> L30
        if (r6 == null) goto L24;
        Iterator<View> r8 = r6.iterator();     // Catch: Exception -> L30
    L19:
        if (r8.hasNext() == false) goto L42;
        View r2 = r8.next();     // Catch: Exception -> L30
        if (r1.contains(r2) == false) goto L19;
        r2.setOnClickListener(r7);     // Catch: Exception -> L30
        goto L19
    L42:
        return;
    L24:
        Iterator<View> r9 = r1.iterator();     // Catch: Exception -> L30
    L26:
        if (r9.hasNext() == false) goto L43;
        r9.next().setOnClickListener(r7);     // Catch: Exception -> L30
        goto L26
    L43:
        return;
    L8:
        if (this.l != 250) goto L15;
        Iterator<View> r10 = r1.iterator();     // Catch: Exception -> L30
    L11:
        if (r10.hasNext() == false) goto L15;
        View r3 = r10.next();     // Catch: Exception -> L30
        if ((r3 instanceof TPInnerMediaView) == false) goto L11;
        ((TPInnerMediaView) r3).setIsMute(this.x);     // Catch: Exception -> L30
        ((TPInnerMediaView) r3).setVastVideoConfig(this.u);     // Catch: Exception -> L30
        ((TPInnerMediaView) r3).setOnPlayerListener(this.y);     // Catch: Exception -> L30
        goto L15
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public void registerView(ViewGroup r5, List<View> r6, TPInnerNativeAd r7, boolean r8) {
        if (this.s != null) goto L5;
        this.s = new InnerSendEventMessage(GlobalInner.getInstance().getContext(), this.b, "", this.r);
    L5:
        this.s.sendShowAdStart();
        if (a(this.t) == false) goto L9;
    L7:
        this.s.sendShowEndAd(14);
        return;
    L9:
        if (r5 == null) goto L7;
        if (a(r7) == false) goto L7;
        if (r7 != this.u) goto L7;
        if (this.v == null) goto L7;
        prepareView(r5, r6);
    }

    @Override // com.tp.adx.sdk.InnerBaseMgr
    public void setAdOption(TPAdOptions r2) {
        super.setAdOption(r2);
        this.k = r2.getWidth();
        this.l = r2.getHeight();
        this.x = r2.isMute();
        this.m = r2.isShowCloseBtn();
    }

    public void showAd() {
        if (c() != 1) goto L5;
    L30:
        ViewTreeObserver r0 = this.h.getViewTreeObserver();
        if (r0.isAlive() == false) goto L38;
        r0.addOnGlobalLayoutListener(new u(this, r0));
        return;
    L38:
        return;
    L5:
        if (TextUtils.isEmpty(this.t.getAdm()) == false) goto L10;
        TPInnerAdListener r1 = this.e;
        if (r1 == null) goto L37;
        r1.onAdshowFailed(new AdError(1008, "adm is Empty"));
        return;
    L37:
        return;
    L10:
        this.j = false;
        this.i.loadHtmlResponse(this.t.getAdm());
        if (this.p == null) goto L14;
    L29:
        a(this.i);
        goto L30
    L14:
        if (this.t.getAdm().contains("omid-validation-verification-script") == false) goto L29;
        Context r2 = GlobalInner.getInstance().getContext();     // Catch: Throwable -> L27
        if (PrivacyDataInfo.getInstance().getOSVersion() < 19) goto L19;
        String r3 = OmidJsLoader.getOmidJs(r2);     // Catch: Throwable -> L27
        this.i.evaluateJavascript(r3, null);     // Catch: Throwable -> L27
    L19:
        AdSession r4 = AdSessionUtil.getJsAdSession(r2, this.i, "", CreativeType.HTML_DISPLAY);     // Catch: Throwable -> L27
        this.p = r4;     // Catch: Throwable -> L27
        if (r4 == null) goto L29;
        r4.registerAdView(this.i);     // Catch: Throwable -> L27
        this.p.start();     // Catch: Throwable -> L27
        AdEvents r5 = AdEvents.createAdEvents(this.p);     // Catch: Throwable -> L27
        this.q = r5;     // Catch: Throwable -> L27
        if (r5 == null) goto L29;
        r5.loaded();     // Catch: Throwable -> L27
        if (this.B == true) goto L29;
        this.B = true;     // Catch: Throwable -> L27
        this.q.impressionOccurred();     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        th.printStackTrace();
        goto L29
    }
}
