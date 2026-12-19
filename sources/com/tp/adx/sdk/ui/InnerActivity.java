package com.tp.adx.sdk.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.iab.omid.library.tradplus.adsession.AdEvents;
import com.iab.omid.library.tradplus.adsession.AdSession;
import com.iab.omid.library.tradplus.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.tradplus.adsession.media.MediaEvents;
import com.live.party.R;
import com.tp.ads.d0;
import com.tp.ads.g0;
import com.tp.ads.h0;
import com.tp.ads.l;
import com.tp.ads.n;
import com.tp.ads.p;
import com.tp.ads.v;
import com.tp.adx.open.InnerSdk;
import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.open.TPInnerMediaView;
import com.tp.adx.sdk.InnerFullScreenMgr;
import com.tp.adx.sdk.bean.TPFullScreenInfo;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import com.tp.adx.sdk.common.InnerImageLoader;
import com.tp.adx.sdk.common.InnerTaskManager;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.adx.sdk.ui.views.InnerAppDetailView;
import com.tp.adx.sdk.ui.views.InnerConductView;
import com.tp.adx.sdk.ui.views.InnerProgressView;
import com.tp.adx.sdk.ui.views.InnerScrollDetailView;
import com.tp.adx.sdk.ui.views.InnerSecondEndCardView;
import com.tp.adx.sdk.ui.views.f;
import com.tp.adx.sdk.ui.views.g;
import com.tp.adx.sdk.util.Audio;
import com.tp.adx.sdk.util.BitmapUtil;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.JumpUtils;
import com.tp.adx.sdk.util.ResourceUtils;
import com.tp.adx.sdk.util.ViewUtils;
import com.tp.common.InnerImpressionUtils;
import com.tp.vast.VastManager;
import com.tp.vast.VastTracker;
import com.tp.vast.VastVideoConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class InnerActivity extends Activity implements View.OnClickListener {
    public static final /* synthetic */ int b0 = 0;
    public boolean A;
    public TPPayloadInfo B;
    public int C;
    public int D;
    public boolean E;
    public int F;
    public InnerSecondEndCardView G;
    public boolean H;
    public String I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public String f855J;
    public int K;
    public AdSession L;
    public AdEvents M;
    public MediaEvents N;
    public String O;
    public InnerAppDetailView P;
    public InnerConductView Q;
    public InnerProgressView R;
    public InnerProgressView S;
    public int T;
    public String U;
    public Bitmap V;
    public int W;
    public float X;
    public float Y;
    public boolean Z;
    public TPInnerMediaView a;
    public boolean a0;
    public TPPayloadInfo.SeatBid.Bid b;
    public VastVideoConfig c;
    public InnerSendEventMessage d;
    public String f;
    public ImageView g;
    public ImageView h;
    public LinearLayout i;
    public LinearLayout j;
    public TextView k;
    public TextView l;
    public TextView m;
    public boolean n;
    public TPInnerAdListener o;
    public ImageView p;
    public ImageView q;
    public String r;
    public int s;
    public boolean t;
    public boolean u;
    public LinearLayout v;
    public ViewGroup w;
    public com.tp.adx.sdk.ui.a x;
    public int y;
    public boolean z;

    public class a implements com.tp.adx.sdk.ui.a.InterfaceC0641a {
        public final /* synthetic */ InnerSendEventMessage a;
        public final /* synthetic */ TPPayloadInfo.SeatBid.Bid b;
        public final /* synthetic */ InnerActivity c;

        public a(InnerActivity r1, InnerSendEventMessage r2, TPPayloadInfo.SeatBid.Bid r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void a() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void a(String r7) {
            InnerLog.v("InnerSDK", "onJump :" + r7);
            if (r7 == null) goto L5;
            InnerActivity r0 = this.c;
            String r1 = this.a.getRequestId();
            String r2 = this.a.getPid();
            int r3 = InnerActivity.b0;
            boolean r8 = r0.g(r0, r7, r1, r2);
        L6:
            InnerSendEventMessage r4 = this.a;
            if (r4 == null) goto L13;
            if (r8 == false) goto L10;
            int r5 = 1;
        L11:
            InnerActivity r9 = this.c;
            r4.sendClickAdEnd(r5, r9.X, r9.Y, r9.O, "background");
            return;
        L10:
            r5 = 32;
            goto L11
        L13:
            return;
        L5:
            r8 = false;
            goto L6
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void a(boolean r1) {
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void b() {
            TPInnerAdListener r0 = this.c.o;
            if (r0 == null) goto L5;
            r0.onAdClicked();
        L5:
            InnerSendEventMessage r1 = this.a;
            if (r1 == null) goto L8;
            InnerActivity r2 = this.c;
            r1.sendClickAdStart(r2.X, r2.Y);
        L8:
            h0.a().d(this.c.c);
            g0.b(this.b, this.a, VastManager.getVastNetworkMediaUrl(this.c.c));
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void c() {
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ InnerActivity a;

        public class a implements Runnable {
            public final /* synthetic */ b a;

            public a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                StringBuilder r0 = com.tp.ads.b.a("valid count  = ");
                r0.append(InnerImpressionUtils.getValidCount(this.a.a.B));
                Log.i("InnerSDK", r0.toString());
                InnerActivity r1 = this.a.a;
                if (r1.W < InnerImpressionUtils.getValidCount(r1.B)) goto L6;
                this.a.a.h.setVisibility(0);
                this.a.a.i.setVisibility(0);
                return;
            }
        }

        public b(InnerActivity r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            InnerTaskManager.getInstance().runOnMainThread(new a(this));
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ InnerActivity a;

        public c(InnerActivity r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdEvents r0 = this.a.M;
            if (r0 == null) goto L6;
            r0.impressionOccurred();
            return;
        }
    }

    public class d implements InnerSecondEndCardView.f {
        public final /* synthetic */ InnerActivity a;

        public d(InnerActivity r1) {
            this.a = r1;
        }

        @Override // com.tp.adx.sdk.ui.views.InnerSecondEndCardView.f
        public void a() {
            InnerActivity r0 = this.a;
            r0.d.sendUnClickable(r0.X, r0.Y, "appdetail", "close");
            this.a.P.setVisibility(8);
        }

        @Override // com.tp.adx.sdk.ui.views.InnerSecondEndCardView.f
        public void a(String r4, String r5) {
            if ("background".equals(r5) == true) goto L5;
            InnerActivity r6 = this.a;
            int r0 = InnerActivity.b0;
            r6.f(r5);
        L5:
            InnerActivity r7 = this.a;
            r7.d.sendUnClickable(r7.X, r7.Y, "appdetail", r5);
        }
    }

    public class e implements InnerSecondEndCardView.f {
        public final /* synthetic */ InnerActivity a;

        public e(InnerActivity r1) {
            this.a = r1;
        }

        @Override // com.tp.adx.sdk.ui.views.InnerSecondEndCardView.f
        public void a() {
            InnerActivity r0 = this.a;
            r0.d.sendUnClickable(r0.X, r0.Y, r0.O, "close");
            this.a.b();
        }

        @Override // com.tp.adx.sdk.ui.views.InnerSecondEndCardView.f
        public void a(String r4, String r5) {
            InnerActivity r6 = this.a;
            int r0 = InnerActivity.b0;
            r6.f(r5);
            InnerActivity r7 = this.a;
            r7.d.sendUnClickable(r7.X, r7.Y, r7.O, r5);
        }
    }

    public InnerActivity() {
        this.z = true;
        this.O = "play01";
        this.T = 1;
        this.U = "";
    }

    public static void d(InnerActivity r4) {
        r4.getClass();
        InnerLog.v("InnerSDK", "checkVisible:");
        InnerTaskManager.getInstance().getThreadHandler().postDelayed(new l(r4), 1000);
    }

    public static void e(InnerActivity r1, int r2) {
        if (r1.c == null) goto L7;
        h0.a().c(r2, r1.c);
        return;
    }

    public static /* synthetic */ boolean h(InnerActivity r0, boolean r1) {
        r0.t = r1;
        return r1;
    }

    public static void k(InnerActivity r5) {
        r5.getClass();
        ArrayList r0 = new ArrayList();
        r0.add(r5.g);
        r0.add(r5.h);
        r0.add(r5.i);
        r0.add(r5.m);
        r0.add(r5.l);
        r0.add(r5.k);
        r0.add(r5.P);
        r0.add(r5.Q);
        r0.add(r5.p);
        r0.add(r5.G);
        r0.add(r5.w);
        r0.add(r5.R);
        r0.add(r5.S);
        r0.add(r5.j);
        r0.add(r5.findViewById(R.id.tp_layout_mute));
        r0.add(r5.findViewById(R.id.tp_layout_ad));
        r0.add(r5.findViewById(R.id.tp_tv_tips));
        r0.add(r5.q);
        r0.add(r5.v);
        if (r5.L == null) goto L10;
        Iterator r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        View r2 = (View) r1.next();
        if (r2 == null) goto L6;
        r5.L.addFriendlyObstruction(r2, FriendlyObstructionPurpose.OTHER, null);
        goto L6
    L16:
        return;
    }

    public static /* synthetic */ boolean m(InnerActivity r0, boolean r1) {
        r0.A = r1;
        return r1;
    }

    public final double a(int r3, int r4) {
        return new Double((new Integer(r4).doubleValue() - new Integer(r3).doubleValue()) / 1000.0d).doubleValue();
    L4:
        th = move-exception;
        th.printStackTrace();
        return 0.0d;
    }

    public final void b() {
        TPInnerAdListener r0 = this.o;
        if (r0 != null) goto L5;
    L19:
        finish();
        return;
    L5:
        if (this.t == true) goto L7;
    L9:
        this.d.sendCloseAd(this.X, this.Y);
        h0 r1 = h0.a();
        VastVideoConfig r2 = this.c;
        r1.getClass();
        if (r2 == null) goto L18;
        ArrayList<VastTracker> r3 = r2.getCloseTrackers();
        if (r3 == null) goto L18;
        int r4 = 0;
    L16:
        if (r4 >= r3.size()) goto L18;
        Log.i("InnerVastNotification", "sendCloseNotification close i = " + r4 + " url = " + r3.get(r4).getContent());
        g0.d(r3.get(r4).getContent(), VastManager.getVastNetworkMediaUrl(r2));
        r4 = r4 + 1;
    L18:
        this.o.onAdClosed();
        goto L19
    L7:
        if (this.s != 1) goto L9;
        r0.onReward();
        goto L9
    }

    public final void c(InnerSendEventMessage r4, TPPayloadInfo.SeatBid.Bid r5) {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -1);
        r0.gravity = 17;
        this.v.addView(this.x, r0);
        this.x.setLoadListener(new a(this, r4, r5));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent r3) {
        StringBuilder r0 = com.tp.ads.b.a("You click at x = ");
        r0.append(r3.getX());
        r0.append(" and y = ");
        r0.append(r3.getY());
        String r1 = r0.toString();
        this.X = r3.getX();
        this.Y = r3.getY();
        InnerLog.v(r1);
        return super.dispatchTouchEvent(r3);
    }

    public final void f(String r8) {
        VastVideoConfig r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        String r1 = r0.getClickThroughUrl();
        if (TextUtils.isEmpty(r1) == false) goto L8;
        return;
    L8:
        this.a.setClickEvent();
        TPInnerAdListener r2 = this.o;
        if (r2 == null) goto L11;
        r2.onAdClicked();
    L11:
        this.d.sendClickAdStart(this.X, this.Y, this.O, r8);
        boolean r3 = g(this, r1, "", this.f);
        InnerSendEventMessage r4 = this.d;
        if (r4 == null) goto L17;
        if (r3 == false) goto L15;
        int r5 = 1;
    L16:
        r4.sendClickAdEnd(r5, this.X, this.Y, this.O, r8);
        goto L17
    L15:
        r5 = 32;
    L17:
        h0.a().d(this.c);
        g0.b(this.b, this.d, VastManager.getVastNetworkMediaUrl(this.c));
    }

    public final boolean g(Context r4, String r5, String r6, String r7) {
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
        j(r4, r5, r6, r7);     // Catch: Throwable -> L14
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

    public final void i() {
        if (InnerImpressionUtils.isDefaultImpressionSetting(this.B) == false) goto L5;
        n();
        return;
    L5:
        InnerLog.v("InnerSDK", "checkVisible:");
        InnerTaskManager.getInstance().getThreadHandler().postDelayed(new l(this), 1000);
    }

    public final void j(Context r3, String r4, String r5, String r6) {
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
        r0.putExtra("inner_adx_tp", this.d.getTpPayloadInfo());
        if (r5 == null) goto L9;
        if (r6 == null) goto L9;
        r0.putExtra("inner_adx_request_id", r5);
        r0.putExtra("inner_adx_pid", r6);
    L9:
        r7 = r0;
        goto L10
    }

    public final void l(String r5) {
        InnerSendEventMessage r0 = this.d;
        if (r0 == null) goto L6;
        r0.sendShowEndAd(24);
    L6:
        if (this.c == null) goto L20;
        HashSet r1 = new HashSet();
        Iterator<VastTracker> r2 = this.c.getErrorTrackers().iterator();
    L9:
        if (r2.hasNext() == false) goto L13;
        VastTracker r3 = r2.next();
        if (TextUtils.isEmpty(r3.getContent()) == true) goto L9;
        r1.add(r3.getContent());
        goto L9
    L13:
        g0.e(r1, r5, VastManager.getVastNetworkMediaUrl(this.c));
        return;
    }

    public final void n() {
        h0.a().e(this.c);
        g0.f(this.b, this.d, VastManager.getVastNetworkMediaUrl(this.c));
        TPInnerAdListener r0 = this.o;
        if (r0 == null) goto L5;
        r0.onAdImpression();
    L5:
        InnerTaskManager.getInstance().runOnMainThread(new c(this));
        InnerTaskManager.getInstance().runOnMainThread(new n(this));
    }

    public final void o() {
        if (this.n == false) goto L5;
        ImageView r0 = this.g;
        int r1 = R.drawable.tp_inner_video_mute;
    L6:
        r0.setBackgroundResource(r1);
        TPInnerMediaView r2 = this.a;
        if (r2 == null) goto L10;
        r2.setMute(this.n);
        return;
    L10:
        return;
    L5:
        r0 = this.g;
        r1 = R.drawable.tp_inner_video_no_mute;
        goto L6
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r17) {
        int r1 = r17.getId();
        if (r1 != ResourceUtils.getViewIdByName(this, "tp_tv_countdown")) goto L7;
        InnerSendEventMessage r2 = this.d;
        float r3 = this.X;
        float r4 = this.Y;
        String r5 = this.O;
        String r6 = CrashHianalyticsData.TIME;
    L5:
        r2.sendUnClickable(r3, r4, r5, r6);
        return;
    L7:
        if (r1 != ResourceUtils.getViewIdByName(this, "tp_img_mute")) goto L10;
        this.n = !this.n;
        o();
        r2 = this.d;
        r3 = this.X;
        r4 = this.Y;
        r5 = this.O;
        r6 = "mute";
        goto L5
    L10:
        if (r1 == ResourceUtils.getViewIdByName(this, "tp_layout_close")) goto L53;
        if (r1 == ResourceUtils.getViewIdByName(this, "tp_img_close")) goto L53;
        if (r1 != ResourceUtils.getViewIdByName(this, "tp_img_skip")) goto L39;
        this.A = true;
        TPInnerMediaView r7 = this.a;
        if (r7 == null) goto L19;
        r7.setSkipped(true);
    L19:
        this.l.setVisibility(8);
        r();
        MediaEvents r8 = this.N;
        if (r8 == null) goto L23;
        r8.skipped();
    L23:
        if (this.s == 1) goto L25;
    L32:
        TPInnerMediaView r9 = this.a;
        if (r9 != null) goto L35;
    L37:
        this.d.sendUnClickable(this.X, this.Y, this.O, "skip");
        return;
    L35:
        if (r9.isPlaying() == false) goto L37;
        this.a.seekToEnd();
        this.a.pause();
        q();
        h0.a().h(this.c);
        goto L37
    L25:
        if (this.t == true) goto L32;
        TPInnerMediaView r10 = this.a;
        if (r10 != null) goto L29;
    L31:
        new d0(this, new p(this)).show();
        goto L37
    L29:
        if (r10.isPlaying() == false) goto L31;
        this.a.pause();
        goto L31
    L39:
        if (r1 != ResourceUtils.getViewIdByName(this, "tp_inner_mediaview")) goto L42;
    L48:
        f("background");
        this.d.sendUnClickable(this.X, this.Y, this.O, "background");
        return;
    L42:
        if (r1 == ResourceUtils.getViewIdByName(this, "tp_img_endcard")) goto L48;
        if (r1 != ResourceUtils.getViewIdByName(this, "tp_img_blur")) goto L50;
        if (this.E == true) goto L48;
        return;
    L50:
        if (r1 != ResourceUtils.getViewIdByName(this, "tp_layout_ad")) goto L112;
        g(this, JumpUtils.getJumpPrivacyUrl(r17.getContext()), "", this.f);
        r2 = this.d;
        r3 = this.X;
        r4 = this.Y;
        r5 = this.O;
        r6 = "chose";
        goto L5
    L112:
        return;
    L53:
        if (this.H == true) goto L55;
        this.d.sendUnClickable(this.X, this.Y, this.O, "close");
        b();
        return;
    L55:
        this.P.setOnSecondEndCardClickListener(new d(this));
        InnerAppDetailView r11 = this.P;
        TPPayloadInfo r12 = this.B;
        String r13 = this.I;
        String r14 = this.f855J;
        int r15 = this.F;
        r11.getClass();
        TPPayloadInfo.Ext r16 = r12.getExt();
        if (r16 == null) goto L94;
        TPPayloadInfo.Ext.AppRenderStye r18 = r16.getRender_style();
        if (r18 == null) goto L94;
        if (r18.getEndcard2_show_app() != 0) goto L64;
        r11.setVisibility(8);
        goto L94
    L64:
        r11.setVisibility(0);
        Button r19 = r11.b;
        if (r15 == 100) goto L74;
        if (r15 <= 0) goto L74;
        if (r19 == null) goto L74;
        ViewGroup.LayoutParams r110 = r19.getLayoutParams();
        if (r110 == null) goto L74;
        float r20 = new Float(r15).floatValue() / 100.0f;
        int r111 = r110.width;
        r110.width = new Float(r110.height * r20).intValue();
        r110.height = new Float(r20 * r111).intValue();
    L74:
        if (r11.f == null) goto L87;
        ArrayList<String> r21 = r18.getEndcard2_screenshots();
        InnerScrollDetailView r22 = r11.f;
        InnerSecondEndCardView.f r112 = r11.a;
        r22.getClass();
        if (r21 == null) goto L87;
        int r113 = 0;
    L80:
        if (r113 >= r21.size()) goto L87;
        String r114 = r21.get(r113);
        if (TextUtils.isEmpty(r114) == true) goto L85;
        v r115 = new v(r22.a);
        r115.setImageUrl(r114);
        r115.setOnClickListener(new com.tp.adx.sdk.ui.views.e(r22, r112));
        r22.addView(r115);
        Button r116 = new Button(r22.getContext());
        r116.setOnClickListener(new f(r22, r112));
        RelativeLayout.LayoutParams r117 = new RelativeLayout.LayoutParams(ViewUtils.dp2px(r22.getContext(), 10), ViewUtils.dp2px(r22.getContext(), 10));
        r116.setVisibility(4);
        r22.addView(r116, r117);
    L85:
        r113 = r113 + 1;
    L87:
        if (r11.c != null) goto L89;
    L91:
        TextView r23 = r11.d;
        if (r23 == null) goto L94;
        r23.setText(r13);
        goto L94
    L89:
        if (TextUtils.isEmpty(r14) == true) goto L91;
        InnerImageLoader.getInstance().loadImage(r11.c, r14);
    L94:
        this.Q.setVisibility(8);
        this.i.setVisibility(8);
        this.d.sendUnClickable(this.X, this.Y, this.O, "skip");
        this.O = "endcard02";
        InnerSecondEndCardView r24 = this.G;
        String r25 = this.f855J;
        String r26 = this.I;
        int r27 = this.K;
        int r28 = this.F;
        e r29 = new e(this);
        r24.getClass();
        InnerImageLoader.getInstance().loadImage(r24.a, r25);
        r24.c.setText(r26);
        r24.d = r29;
        ImageView r30 = r24.b;
        if (r28 == 100) goto L103;
        if (r28 <= 0) goto L103;
        if (r30 == null) goto L103;
        ViewGroup.LayoutParams r31 = r30.getLayoutParams();
        if (r31 == null) goto L103;
        float r32 = new Float(r28).floatValue() / 100.0f;
        int r33 = r31.width;
        r31.width = new Float(r31.height * r32).intValue();
        r31.height = new Float(r32 * r33).intValue();
    L103:
        InnerTaskManager.getInstance().getThreadHandler().postDelayed(new g(r24), r27 * 1000);
        this.G.setVisibility(0);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle r6) {
        super.onCreate(r6);
        setContentView(ResourceUtils.getLayoutIdByName(this, "tp_activity_layout_inner_fullscreen"));
        DisplayMetrics r7 = getResources().getDisplayMetrics();
        if (r7.widthPixels <= r7.heightPixels) goto L5;
        setRequestedOrientation(6);
    L6:
        this.f = getIntent().getStringExtra("adUnitId");
        TPFullScreenInfo r8 = InnerFullScreenMgr.InnerFullscreenAdMessager.getInstance().getListener(this.f);
        if (r8 == null) goto L71;
        this.B = r8.getTpPayloadInfo();
        this.b = r8.getBidInfo();
        this.c = r8.getVastVideoConfig();
        this.f = r8.getAdUnitId();
        boolean r0 = r8.isMute();
        this.n = r0;
        if (r0 == true) goto L11;
        this.n = Audio.isAudioSilent(this);
    L11:
        this.s = r8.getIsRewared();
        this.u = r8.isHtml();
        this.d = r8.getInnerSendEventMessage();
        this.o = r8.getTpInnerAdListener();
        this.y = r8.getSkipTime();
        this.D = r8.getInterstitial_video_skip_time();
        this.C = r8.getEndcard_close_time();
        this.E = r8.isCanFullClick();
        this.H = r8.isNeedSecondEndCard();
        this.I = r8.getEndcard2_title();
        this.f855J = r8.getEndcard2_icon();
        this.K = r8.getEndcard2_close_time();
        this.F = r8.getSkip_btn_ratio();
        this.T = r8.getCountdown_style();
        this.U = r8.getCountdown_color();
        ImageView r9 = (ImageView) findViewById(ResourceUtils.getViewIdByName(this, "tp_img_mute"));
        this.g = r9;
        r9.setOnClickListener(this);
        resizeView(this.g);
        this.h = (ImageView) findViewById(ResourceUtils.getViewIdByName(this, "tp_img_close"));
        this.i = (LinearLayout) findViewById(ResourceUtils.getViewIdByName(this, "tp_layout_close"));
        this.h.setOnClickListener(this);
        this.i.setOnClickListener(this);
        resizeView(this.i);
        resizeView(this.h);
        this.Q = (InnerConductView) findViewById(ResourceUtils.getViewIdByName(this, "tp_inner_conduct"));
        this.P = (InnerAppDetailView) findViewById(ResourceUtils.getViewIdByName(this, "tp_inner_app_detail"));
        this.m = (TextView) findViewById(ResourceUtils.getViewIdByName(this, "tp_tv_ad"));
        TextView r10 = (TextView) findViewById(ResourceUtils.getViewIdByName(this, "tp_img_skip"));
        this.l = r10;
        r10.setOnClickListener(this);
        if (this.H == false) goto L14;
        this.h.setBackgroundResource(ResourceUtils.getDrawableByName(this, "tp_inner_endcard2_skip"));
    L14:
        resizeView(this.l);
        this.j = (LinearLayout) findViewById(ResourceUtils.getViewIdByName(this, "tp_layout_countdown"));
        TextView r11 = (TextView) findViewById(ResourceUtils.getViewIdByName(this, "tp_tv_countdown"));
        this.k = r11;
        r11.setOnClickListener(this);
        this.p = (ImageView) findViewById(ResourceUtils.getViewIdByName(this, "tp_img_endcard"));
        this.q = (ImageView) findViewById(ResourceUtils.getViewIdByName(this, "tp_img_blur"));
        this.w = (ViewGroup) findViewById(ResourceUtils.getViewIdByName(this, "tp_inner_activity_main"));
        this.p.setOnClickListener(this);
        findViewById(ResourceUtils.getViewIdByName(this, "tp_layout_ad")).setOnClickListener(this);
        this.q.setOnClickListener(this);
        this.a = (TPInnerMediaView) findViewById(ResourceUtils.getViewIdByName(this, "tp_inner_mediaview"));
        this.v = (LinearLayout) findViewById(ResourceUtils.getViewIdByName(this, "tp_layout_intersittial_webview"));
        this.G = (InnerSecondEndCardView) findViewById(ResourceUtils.getViewIdByName(this, "tp_inner_second_endcard"));
        this.R = (InnerProgressView) findViewById(ResourceUtils.getViewIdByName(this, "tp_top_progress"));
        this.S = (InnerProgressView) findViewById(ResourceUtils.getViewIdByName(this, "tp_bottom_progress"));
        this.m.setText(getResources().getString(ResourceUtils.getStringByName(this, "tp_ad")));
        if (this.u == true) goto L76;
        VastVideoConfig r12 = this.c;
        if (r12 == null) goto L22;
        if (r12.getVastCompanionAdConfigs().iterator().hasNext() == false) goto L22;
        this.r = this.c.getVastCompanionAdConfigs().iterator().next().getVastResource().getResource();
    L22:
        if (TextUtils.isEmpty(this.r) == false) goto L24;
    L41:
        this.d.sendShowAdStart();
        if (this.u == true) goto L70;
        VastVideoConfig r13 = this.c;
        if (r13 != null) goto L46;
        l("100");
    L69:
        finish();
        goto L70
    L46:
        if (TextUtils.isEmpty(r13.getDiskMediaFileUrl()) == false) goto L51;
        this.d.sendShowEndAd(1);
        if (q() == true) goto L50;
        l("401");
        goto L69
    L50:
        i();
        goto L70
    L51:
        this.a.setVastVideoConfig(this.b, this.c);
        VastVideoConfig r14 = this.c;     // Catch: Throwable -> L65
        if (r14 == null) goto L55;
        String r15 = r14.getDiskMediaFileUrl();     // Catch: Throwable -> L65
    L57:
        if (TextUtils.isEmpty(r15) == false) goto L59;
        Bitmap r16 = null;
    L60:
        if (r16 == null) goto L67;
        Bitmap r17 = BitmapUtil.blurBitmap(this, r16);     // Catch: Throwable -> L65
        this.V = r17;     // Catch: Throwable -> L65
        if (r17 == null) goto L67;
        this.q.setImageBitmap(r17);     // Catch: Throwable -> L65
    L67:
        this.a.setIsMute(this.n);
        o();
        this.a.setOnPlayerListener(new com.tp.ads.g(this));
        this.a.setOnClickListener(this);
        goto L70
    L59:
        MediaMetadataRetriever r1 = new MediaMetadataRetriever();     // Catch: Throwable -> L65
        r1.setDataSource(r15);     // Catch: Throwable -> L65
        r16 = r1.getFrameAtTime();     // Catch: Throwable -> L65
        r1.release();     // Catch: Throwable -> L65
        goto L60
    L55:
        r15 = "";
    L65:
        th = move-exception;
        th.printStackTrace();
    L70:
        InnerTaskManager.getInstance().runOnMainThread(new com.tp.ads.f(this));
        return;
    L24:
        if (this.r.startsWith("<") == false) goto L26;
    L29:
        this.Z = true;
        goto L41
    L26:
        if (this.r.contains("mraid.js") == true) goto L29;
        InnerImageLoader.getInstance().loadImage(this.r, new com.tp.ads.d(this));
        goto L41
    L76:
    L37:
        TPInnerAdListener r18 = this.o;
        if (r18 == null) goto L40;
        r18.onAdClosed();
    L40:
        l("401");
        finish();
        goto L41
    L31:
        if (this.b.getAdm().contains("mraid.js") == false) goto L34;
        InnerSendEventMessage r19 = this.d;     // Catch: Throwable -> L37
        TPPayloadInfo.SeatBid.Bid r2 = this.b;     // Catch: Throwable -> L37
        this.x = new com.tp.adx.sdk.ui.c(this);     // Catch: Throwable -> L37
    L33:
        c(r19, r2);     // Catch: Throwable -> L37
        this.x.loadHtmlResponse(this.b.getAdm());     // Catch: Throwable -> L37
        p();     // Catch: Throwable -> L37
        i();     // Catch: Throwable -> L37
        goto L41
    L34:
        r19 = this.d;     // Catch: Throwable -> L37
        r2 = this.b;     // Catch: Throwable -> L37
        this.x = new com.tp.adx.sdk.ui.b(this, false);     // Catch: Throwable -> L37
        goto L33
    L71:
        TPInnerAdListener r20 = this.o;
        if (r20 == null) goto L74;
        r20.onAdClosed();
    L74:
        l("900");
        finish();
        return;
    L5:
        setRequestedOrientation(1);
        goto L6
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.z = false;
        AdSession r0 = this.L;
        if (r0 == null) goto L5;
        r0.removeAllFriendlyObstructions();
        this.L.finish();
        this.L = null;
    L5:
        InnerFullScreenMgr.InnerFullscreenAdMessager.getInstance().unRegister(this.f);
        TPInnerMediaView r1 = this.a;
        if (r1 == null) goto L8;
        r1.release();
    L8:
        Bitmap r2 = this.V;
        if (r2 == null) goto L11;
        r2.recycle();
        this.V = null;
    L11:
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, KeyEvent r3) {
        if (4 != r2) goto L7;
        return true;
    L7:
        return super.onKeyDown(r2, r3);
    }

    @Override // android.app.Activity
    public void onPause() {
        this.a0 = true;
        TPInnerMediaView r0 = this.a;
        if (r0 == null) goto L5;
        r0.pause();
        h0.a().f(this.c);
    L5:
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        this.a0 = false;
        TPInnerMediaView r0 = this.a;
        if (r0 != null) goto L5;
    L9:
        super.onResume();
        return;
    L5:
        if (r0.isPlaying() == true) goto L9;
        if (this.A == true) goto L9;
        this.a.start();
        h0.a().g(this.c);
        goto L9
    }

    public final void p() {
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        this.g.setVisibility(8);
        InnerTaskManager.getInstance().getThreadHandler().postDelayed(new b(this), this.C * 1000);
    }

    public final boolean q() {
        p();
        this.O = "endcard01";
        if (this.Z == false) goto L10;
        if (this.r.contains("mraid.js") == false) goto L7;
        InnerSendEventMessage r0 = this.d;
        TPPayloadInfo.SeatBid.Bid r2 = this.b;
        com.tp.adx.sdk.ui.a r3 = new com.tp.adx.sdk.ui.c(this);
    L8:
        this.x = r3;
        c(r0, r2);
        this.x.loadHtmlResponse(this.r);
        goto L10
    L7:
        r0 = this.d;
        r2 = this.b;
        r3 = new com.tp.adx.sdk.ui.b(this, false);
    L10:
        if (TextUtils.isEmpty(this.r) == true) goto L16;
        this.p.setVisibility(0);
        this.a.setVisibility(8);
        Bitmap r1 = this.V;
        if (r1 == null) goto L17;
        this.q.setImageBitmap(r1);
        return true;
    L17:
        return true;
    L16:
        return false;
    }

    public final void r() {
        int r0 = this.T;
        if (r0 != 1) goto L7;
        this.k.setVisibility(8);
        View r1 = this.j;
    L5:
        r1.setVisibility(8);
        return;
    L7:
        if (r0 != 2) goto L9;
        r1 = this.R;
        goto L5
    L9:
        r1 = this.S;
        goto L5
    }

    public void resizeView(View r5) {
        int r0 = this.F;
        if (r0 == 100) goto L12;
        if (r0 <= 0) goto L14;
        if (r5 != null) goto L8;
        return;
    L8:
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        if (r6 == null) goto L13;
        float r1 = new Float(this.F).floatValue() / 100.0f;
        int r2 = r6.width;
        r6.width = new Float(r6.height * r1).intValue();
        r6.height = new Float(r1 * r2).intValue();
        return;
    L13:
        return;
    L14:
        return;
    }
}
