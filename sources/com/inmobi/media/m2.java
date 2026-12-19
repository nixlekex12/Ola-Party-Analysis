package com.inmobi.media;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class m2 implements u2.e {

    @NotNull
    public static final m2 a = null;

    @Nullable
    public static ExecutorService b;

    @Nullable
    public static a c;

    @Nullable
    public static HandlerThread d;

    @NotNull
    public static List<k2> e;

    @NotNull
    public static final AtomicBoolean f = null;

    @Nullable
    public static AdConfig.ImaiConfig g;

    @NotNull
    public static final AtomicBoolean h = null;

    @NotNull
    public static final Object i = null;

    @NotNull
    public static final Map<Integer, z1> j = null;

    @NotNull
    public static final d k = null;

    public static final class a extends Handler {

        @Nullable
        public l5 a;

        /* JADX INFO: renamed from: com.inmobi.media.m2$a$a, reason: collision with other inner class name */
        public static final class C0564a implements d {
            public final /* synthetic */ a a;

            public C0564a(a r1) {
                this.a = r1;
            }

            @Override // com.inmobi.media.m2.d
            public void a(@NotNull k2 r4) {
                Intrinsics.checkNotNullParameter(r4, "click");
                a r0 = this.a;
                r0.getClass();
                Message r1 = Message.obtain();
                r1.what = 4;
                r1.obj = r4;
                r0.sendMessage(r1);
            }

            @Override // com.inmobi.media.m2.d
            public void a(@NotNull k2 r4, @NotNull g4 r5) {
                Intrinsics.checkNotNullParameter(r4, "click");
                Intrinsics.checkNotNullParameter(r5, "errorCode");
                l5 r6 = this.a.a;
                if (r6 == null) goto L6;
                String r0 = m2.f();
                Intrinsics.checkNotNullExpressionValue(r0, "TAG");
                r6.b(r0, "Pinging click (" + r4.b + ") via HTTP failed ...");
            L6:
                m2.c(m2.a, r4);
                this.a.b(r4);
            }
        }

        public static final class b implements d {
            public final /* synthetic */ a a;

            public b(a r1) {
                this.a = r1;
            }

            @Override // com.inmobi.media.m2.d
            public void a(@NotNull k2 r4) {
                Intrinsics.checkNotNullParameter(r4, "click");
                a r0 = this.a;
                r0.getClass();
                Message r1 = Message.obtain();
                r1.what = 4;
                r1.obj = r4;
                r0.sendMessage(r1);
            }

            @Override // com.inmobi.media.m2.d
            public void a(@NotNull k2 r4, @NotNull g4 r5) {
                Intrinsics.checkNotNullParameter(r4, "click");
                Intrinsics.checkNotNullParameter(r5, "errorCode");
                l5 r6 = this.a.a;
                if (r6 == null) goto L6;
                String r0 = m2.f();
                Intrinsics.checkNotNullExpressionValue(r0, "TAG");
                r6.b(r0, "Pinging click (" + r4.b + ") via WebView failed ...");
            L6:
                m2.c(m2.a, r4);
                this.a.b(r4);
            }
        }

        public a(@NotNull Looper r2) {
            Intrinsics.checkNotNullParameter(r2, "looper");
            super(r2);
        }

        public final void a(k2 r5) {
            l5 r0 = this.a;
            if (r0 == null) goto L6;
            String r1 = m2.f();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.c(r1, "Retry attemps exhausted for click (" + r5.b + ')');
        L6:
            b(r5);
            m2.a.a(r5, "RETRY_EXHAUSTED");
            nc.a.b().a(r5);
            m2.b().remove(r5);
        }

        public final void b(k2 r7) {
            int r8 = kotlin.collections.r.m0(m2.b(), r7);
            if ((-1) == r8) goto L21;
            int r1 = 0;
            if (r8 != (m2.b().size() - 1)) goto L7;
            int r9 = 0;
        L8:
            k2 r10 = (k2) m2.b().get(r9);
            Message r0 = Message.obtain();
            if (r10.e == false) goto L11;
            int r2 = 3;
        L12:
            r0.what = r2;
            r0.obj = r10;
            AdConfig.ImaiConfig r3 = m2.c();
            if (r3 == null) goto L16;
            r1 = r3.getPingInterval();
        L16:
            long r4 = r1 * 1000;
            if ((System.currentTimeMillis() - r10.g) >= r4) goto L19;
            sendMessageDelayed(r0, r4);
            return;
        L19:
            sendMessage(r0);
            return;
        L11:
            r2 = 2;
            goto L12
        L7:
            r9 = r8 + 1;
            goto L8
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r11) {
            Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
            if (m2.e().get() == true) goto L148;
            return;
        L148:
            int r1 = r11.what;     // Catch: Exception -> L142
            int r3 = 3;
            boolean r5 = false;
            if (r1 == 1) goto L110;
            if (r1 == 2) goto L78;
            if (r1 == 3) goto L47;
            if (r1 == 4) goto L17;
            l5 r2 = this.a;     // Catch: Exception -> L142
            if (r2 == null) goto L153;
            String r4 = m2.f();     // Catch: Exception -> L142
            Intrinsics.checkNotNullExpressionValue(r4, "TAG");     // Catch: Exception -> L142
            r2.b(r4, "Unhandled message ( " + r11.what + " ) in pingHandler");     // Catch: Exception -> L142
            return;
        L153:
            return;
        L17:
            Object r12 = r11.obj;     // Catch: Exception -> L142
            if (r12 == null) goto L45;
            k2 r13 = (k2) r12;     // Catch: Exception -> L142
            l5 r6 = this.a;     // Catch: Exception -> L142
            if (r6 == null) goto L23;
            String r7 = m2.f();     // Catch: Exception -> L142
            Intrinsics.checkNotNullExpressionValue(r7, "TAG");     // Catch: Exception -> L142
            r6.c(r7, "Processing click (" + r13.b + ") completed");     // Catch: Exception -> L142
        L23:
            m2.b(m2.a, r13);     // Catch: Exception -> L142
            nc r8 = nc.a;     // Catch: Exception -> L142
            r8.b().a(r13);     // Catch: Exception -> L142
            m2.b().remove(r13);     // Catch: Exception -> L142
            if (m2.b().isEmpty() == true) goto L26;
            k2 r14 = (k2) m2.b().get(0);     // Catch: Exception -> L142
            Message r9 = Message.obtain();     // Catch: Exception -> L142
            if (r14 != null) goto L38;
        L40:
            if (r5 == true) goto L43;
            r3 = 2;
        L43:
            r9.what = r3;     // Catch: Exception -> L142
            r9.obj = r14;     // Catch: Exception -> L142
            sendMessage(r9);     // Catch: Exception -> L142
            return;
        L38:
            if (r14.e != true) goto L40;
            r5 = true;
            goto L40
        L26:
            if (r8.b().a() == false) goto L33;
            l5 r15 = this.a;     // Catch: Exception -> L142
            if (r15 == null) goto L31;
            String r10 = m2.f();     // Catch: Exception -> L142
            Intrinsics.checkNotNullExpressionValue(r10, "TAG");     // Catch: Exception -> L142
            r15.c(r10, "Done processing all clicks!");     // Catch: Exception -> L142
        L31:
            AtomicBoolean r16 = m2.d();     // Catch: Exception -> L142
        L32:
            r16.set(false);     // Catch: Exception -> L142
            return;
        L33:
            Message r17 = Message.obtain();     // Catch: Exception -> L142
            r17.what = 1;     // Catch: Exception -> L142
            sendMessage(r17);     // Catch: Exception -> L142
            return;
        L45:
            throw new NullPointerException("null cannot be cast to non-null type com.inmobi.ads.core.Click");     // Catch: Exception -> L142
        L47:
            if (ha.a.a() != null) goto L75;
            Object r18 = r11.obj;     // Catch: Exception -> L142
            AdConfig.ImaiConfig r19 = m2.c();     // Catch: Exception -> L142
            if ((r18 instanceof k2) == false) goto L70;
            if (r19 == null) goto L70;
            if (((k2) r18).f != 0) goto L55;
        L68:
            a((k2) r18);     // Catch: Exception -> L142
            return;
        L55:
            if (((k2) r18).a(r19.getPingCacheExpiry()) == true) goto L68;
            int r20 = (r19.getMaxRetries() - ((k2) r18).f) + 1;     // Catch: Exception -> L142
            if (r20 != 0) goto L63;
            l5 r21 = this.a;     // Catch: Exception -> L142
            if (r21 == null) goto L67;
            String r22 = m2.f();     // Catch: Exception -> L142
            Intrinsics.checkNotNullExpressionValue(r22, "TAG");     // Catch: Exception -> L142
            r21.c(r22, "Pinging click (" + ((k2) r18).b + ") in WebView");     // Catch: Exception -> L142
        L67:
            new b(new b(this), this.a).a((k2) r18);     // Catch: Exception -> L142
            return;
        L63:
            l5 r23 = this.a;     // Catch: Exception -> L142
            if (r23 == null) goto L67;
            String r24 = m2.f();     // Catch: Exception -> L142
            Intrinsics.checkNotNullExpressionValue(r24, "TAG");     // Catch: Exception -> L142
            r23.b(r24, "Retry attempt #" + r20 + " for click (" + ((k2) r18).b + ") using WebView");     // Catch: Exception -> L142
        L70:
            l5 r110 = this.a;     // Catch: Exception -> L142
            if (r110 == null) goto L150;
            String r25 = m2.f();     // Catch: Exception -> L142
            Intrinsics.checkNotNullExpressionValue(r25, "TAG");     // Catch: Exception -> L142
            r110.b(r25, "Unhandled message due to ImaiConfig Null");     // Catch: Exception -> L142
            return;
        L150:
            return;
        L75:
            m2.d().set(false);     // Catch: Exception -> L142
            m2.a(m2.a);     // Catch: Exception -> L142
            return;
        L78:
            if (ha.a.a() != null) goto L107;
            Object r111 = r11.obj;     // Catch: Exception -> L142
            AdConfig.ImaiConfig r26 = m2.c();     // Catch: Exception -> L142
            if ((r111 instanceof k2) == false) goto L102;
            if (r26 == null) goto L102;
            if (((k2) r111).f != 0) goto L86;
        L100:
            a((k2) r111);     // Catch: Exception -> L142
            return;
        L86:
            if (((k2) r111).a(r26.getPingCacheExpiry()) == true) goto L100;
            int r27 = (r26.getMaxRetries() - ((k2) r111).f) + 1;
            if (r27 != 0) goto L95;
            l5 r28 = this.a;     // Catch: Exception -> L142
            if (r28 == null) goto L99;
            String r29 = m2.f();     // Catch: Exception -> L142
            Intrinsics.checkNotNullExpressionValue(r29, "TAG");     // Catch: Exception -> L142
            r28.c(r29, "Pinging click (" + ((k2) r111).b + ") over HTTP");     // Catch: Exception -> L142
        L99:
            new c(new C0564a(this), this.a).a((k2) r111);     // Catch: Exception -> L142
            return;
        L95:
            l5 r30 = this.a;     // Catch: Exception -> L142
            if (r30 == null) goto L99;
            String r31 = m2.f();     // Catch: Exception -> L142
            Intrinsics.checkNotNullExpressionValue(r31, "TAG");     // Catch: Exception -> L142
            r30.c(r31, "Retry attempt #" + r27 + " for click (" + ((k2) r111).b + ") over HTTP");     // Catch: Exception -> L142
        L102:
            l5 r112 = this.a;     // Catch: Exception -> L142
            if (r112 == null) goto L151;
            String r32 = m2.f();     // Catch: Exception -> L142
            Intrinsics.checkNotNullExpressionValue(r32, "TAG");     // Catch: Exception -> L142
            r112.b(r32, "Unhandled message due to ImaiConfig Null");     // Catch: Exception -> L142
            return;
        L151:
            return;
        L107:
            m2.d().set(false);     // Catch: Exception -> L142
            m2.a(m2.a);     // Catch: Exception -> L142
            return;
        L110:
            if (((RootConfig) u2.a.a("root", vc.b(), null)).isMonetizationDisabled() == false) goto L112;
            return;
        L112:
            AdConfig.ImaiConfig r113 = m2.c();     // Catch: Exception -> L142
            l2 r33 = nc.a.b();     // Catch: Exception -> L142
            if (r113 != null) goto L119;
            l5 r114 = this.a;     // Catch: Exception -> L142
            if (r114 == null) goto L152;
            String r34 = m2.f();     // Catch: Exception -> L142
            Intrinsics.checkNotNullExpressionValue(r34, "TAG");     // Catch: Exception -> L142
            r114.b(r34, "Unhandled message due to ImaiConfig Null");     // Catch: Exception -> L142
            return;
        L152:
            return;
        L119:
            m2.a(r33.a(r113.getMaxEventBatch(), r113.getPingInterval()));     // Catch: Exception -> L142
            if (m2.b().isEmpty() == true) goto L122;
            l5 r35 = this.a;     // Catch: Exception -> L142
            if (r35 == null) goto L129;
            String r36 = m2.f();     // Catch: Exception -> L142
            Intrinsics.checkNotNullExpressionValue(r36, "TAG");     // Catch: Exception -> L142
            r35.c(r36, "Processing following click batch");     // Catch: Exception -> L142
        L129:
            Iterator r37 = m2.b().iterator();     // Catch: Exception -> L142
        L131:
            if (r37.hasNext() == false) goto L133;
            k2 r38 = (k2) r37.next();     // Catch: Exception -> L142
            Intrinsics.checkNotNullExpressionValue(m2.f(), "TAG");     // Catch: Exception -> L142
            String r39 = r38.b;     // Catch: Exception -> L142
            goto L131
        L133:
            k2 r40 = (k2) m2.b().get(0);     // Catch: Exception -> L142
            Message r41 = Message.obtain();     // Catch: Exception -> L142
            if (r40.e == true) goto L137;
            r3 = 2;
        L137:
            r41.what = r3;     // Catch: Exception -> L142
            r41.obj = r40;     // Catch: Exception -> L142
            long r42 = System.currentTimeMillis() - r40.g;     // Catch: Exception -> L142
            if (r42 >= (r113.getPingInterval() * 1000)) goto L140;
            sendMessageDelayed(r41, ((long) (r113.getPingInterval() * 1000)) - r42);     // Catch: Exception -> L142
            return;
        L140:
            sendMessage(r41);     // Catch: Exception -> L142
            return;
        L122:
            if (r33.a() == false) goto L124;
            r16 = m2.d();     // Catch: Exception -> L142
            goto L32
        L124:
            Message r43 = Message.obtain();     // Catch: Exception -> L142
            r43.what = 1;     // Catch: Exception -> L142
            sendMessageDelayed(r43, r113.getPingInterval() * 1000);     // Catch: Exception -> L142
            return;
        L142:
            e = move-exception;
            l5 r44 = this.a;
            if (r44 == null) goto L163;
            String r45 = m2.f();
            Intrinsics.checkNotNullExpressionValue(r45, "TAG");
            r44.b(r45, Intrinsics.o("SDK encountered unexpected error in processing ping; ", e.getMessage()));
            return;
        }
    }

    public static final class b {

        @NotNull
        public final d a;

        @Nullable
        public final l5 b;

        public static final class a extends WebViewClient {

            @NotNull
            public AtomicBoolean a;
            public boolean b;
            public final /* synthetic */ k2 c;
            public final /* synthetic */ Handler d;
            public final /* synthetic */ b e;

            public a(k2 r1, Handler r2, b r3) {
                this.c = r1;
                this.d = r2;
                this.e = r3;
                this.a = new AtomicBoolean(false);
            }

            public static final void a(WebView r2) {
            L11:
                th = move-exception;
                w5.a.a(new g2(th));
                return;
            L3:
                if ((r2 instanceof Cif.a) == false) goto L5;
                Cif.a r0 = (Cif.a) r2;     // Catch: Throwable -> L11
            L6:
                if (r0 != null) goto L8;
                return;
            L8:
                if (r0.a == true) goto L17;
                ((Cif.a) r2).stopLoading();     // Catch: Throwable -> L11
                return;
            L17:
                return;
            L5:
                r0 = null;
                goto L6
            }

            public static final void a(a r2, k2 r3, Handler r4, b r5, final WebView r6) {
                Intrinsics.checkNotNullParameter(r2, "this$0");
                Intrinsics.checkNotNullParameter(r3, "$click");
                Intrinsics.checkNotNullParameter(r4, "$handler");
                Intrinsics.checkNotNullParameter(r5, "this$1");
                AdConfig.ImaiConfig r0 = m2.c();     // Catch: InterruptedException -> L9
                if (r0 != null) goto L6;
                int r1 = 0;
            L7:
                Thread.sleep(r1 * 1000);     // Catch: InterruptedException -> L9
                goto L11
            L6:
                r1 = r0.getPingInterval();     // Catch: InterruptedException -> L9
            L11:
                if (r2.a.get() == true) goto L16;
                Intrinsics.checkNotNullExpressionValue(m2.f(), "TAG");
                String r7 = r3.b;
                r3.i.set(true);
                r4.post(new uh(r6));
                r5.a.a(r3, g4.e);
                return;
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(@Nullable WebView r1, @Nullable String r2) {
                this.a.set(true);
                if (this.b == false) goto L5;
                return;
            L5:
                if (this.c.i.get() == true) goto L9;
                this.e.a.a(this.c);
                return;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(@Nullable final WebView r7, @Nullable String r8, @Nullable Bitmap r9) {
                this.b = false;
                ScheduledThreadPoolExecutor r10 = n4.a.b();
                final k2 r2 = this.c;
                final Handler r3 = this.d;
                final b r4 = this.e;
                r10.submit(new vh(this, r2, r3, r4, r7));
            }

            @Override // android.webkit.WebViewClient
            @Deprecated
            @TargetApi(Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
            public void onReceivedError(@NotNull WebView r1, int r2, @NotNull String r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r1, "view");
                Intrinsics.checkNotNullParameter(r3, "description");
                Intrinsics.checkNotNullParameter(r4, "failingUrl");
                this.b = true;
                this.e.a.a(this.c, g4.e);
            }

            @Override // android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(@NotNull WebView r2, @NotNull WebResourceRequest r3, @NotNull WebResourceError r4) {
                Intrinsics.checkNotNullParameter(r2, "view");
                Intrinsics.checkNotNullParameter(r3, "request");
                Intrinsics.checkNotNullParameter(r4, "error");
                this.b = true;
                this.e.a.a(this.c, g4.e);
            }

            @Override // android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedHttpError(@NotNull WebView r2, @NotNull WebResourceRequest r3, @NotNull WebResourceResponse r4) {
                Intrinsics.checkNotNullParameter(r2, "view");
                Intrinsics.checkNotNullParameter(r3, "request");
                Intrinsics.checkNotNullParameter(r4, "errorResponse");
                this.b = true;
                this.e.a.a(this.c, g4.e);
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(@NotNull WebView r7, @NotNull RenderProcessGoneDetail r8) {
                Intrinsics.checkNotNullParameter(r7, "view");
                Intrinsics.checkNotNullParameter(r8, "detail");
                Intrinsics.checkNotNullParameter(r7, "view");
                Intrinsics.checkNotNullParameter("click_mgr", "source");
                boolean r4 = false;
                if (Build.VERSION.SDK_INT >= 26) goto L5;
                return false;
            L5:
                Pair[] r2 = new Pair[2];
                r2[0] = kotlin.o.a("source", "click_mgr");
                if (r8 == null) goto L9;
                r4 = com.applovin.impl.adview.f0.a(r8);
            L9:
                r2[1] = kotlin.o.a("isCrashed", Boolean.valueOf(r4));
                fd.a("WebViewRenderProcessGoneEvent", kotlin.collections.j0.m(r2), null, 4);
                r7.destroy();
                return true;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(@NotNull WebView r2, @NotNull WebResourceRequest r3) {
                Intrinsics.checkNotNullParameter(r2, "view");
                Intrinsics.checkNotNullParameter(r3, "request");
                if (this.c.d == false) goto L5;
            L7:
                return false;
            L5:
                if (Intrinsics.c(r3.getUrl().toString(), this.c.b) == true) goto L7;
                return true;
            }

            @Override // android.webkit.WebViewClient
            @Deprecated
            public boolean shouldOverrideUrlLoading(@NotNull WebView r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, "view");
                Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
                k2 r4 = this.c;
                if (r4.d == false) goto L5;
            L7:
                return false;
            L5:
                if (Intrinsics.c(r3, r4.b) == true) goto L7;
                return true;
            }
        }

        public b(@NotNull d r2, @Nullable l5 r3) {
            Intrinsics.checkNotNullParameter(r2, "mEventHandler");
            this.a = r2;
            this.b = r3;
        }

        public static final void a(k2 r7, b r8, Handler r9) {
            Intrinsics.checkNotNullParameter(r7, "$click");
            Intrinsics.checkNotNullParameter(r8, "this$0");
            Intrinsics.checkNotNullParameter(r9, "$handler");
            ea r0 = new ea("GET", r7.b, false, r8.b, null);
            r0.x = false;
            r0.t = false;
            r0.u = false;
            HashMap r1 = m2.a(m2.a, r7);
            if ((!r1.isEmpty()) == false) goto L5;
            r0.a(r1);
        L5:
            Cif r2 = new Cif(r0, new a(r7, r9, r8));
            Context r10 = vc.d();     // Catch: Exception -> L15
            if (r10 == null) goto L10;
            Cif.a r11 = new Cif.a(r2, r10);     // Catch: Exception -> L15
            r11.setWebViewClient(r2.b);     // Catch: Exception -> L15
            r11.getSettings().setJavaScriptEnabled(true);     // Catch: Exception -> L15
            r11.getSettings().setCacheMode(2);     // Catch: Exception -> L15
            Unit r12 = Unit.a;     // Catch: Exception -> L15
            r2.c = r11;     // Catch: Exception -> L15
        L10:
            Cif.a r13 = r2.c;     // Catch: Exception -> L15
            if (r13 == null) goto L20;
            String r14 = r2.a.d();     // Catch: Exception -> L15
            ea r15 = r2.a;     // Catch: Exception -> L15
            r15.getClass();     // Catch: Exception -> L15
            ha.a.a(r15.i);     // Catch: Exception -> L15
            r13.loadUrl(r14, r15.i);     // Catch: Exception -> L15
            return;
        L20:
            return;
        L15:
            e = move-exception;
            Intrinsics.checkNotNullExpressionValue("if", "TAG");
            Intrinsics.o("SDK encountered unexpected error in WebViewNetworkTask.execute() method; ", e.getMessage());
        }

        public final void a(@NotNull final k2 r3) {
            Intrinsics.checkNotNullParameter(r3, "click");
            r3.i.set(false);
            final Handler r0 = new Handler(Looper.getMainLooper());
            r0.post(new th(r3, this, r0));
        }
    }

    public static final class c {

        @NotNull
        public final d a;

        @Nullable
        public final l5 b;

        public c(@NotNull d r2, @Nullable l5 r3) {
            Intrinsics.checkNotNullParameter(r2, "mEventHandler");
            this.a = r2;
            this.b = r3;
        }

        public final void a(@NotNull k2 r11) {
            Intrinsics.checkNotNullParameter(r11, "click");
            l5 r1 = this.b;     // Catch: Exception -> L42
            if (r1 == null) goto L7;
            String r2 = m2.f();     // Catch: Exception -> L42
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");     // Catch: Exception -> L42
            r1.a(r2, Intrinsics.o("ping - ", Integer.valueOf(r11.a)));     // Catch: Exception -> L42
        L7:
            ea r3 = new ea("GET", r11.b, false, this.b, null);     // Catch: Exception -> L42
            HashMap r4 = m2.a(m2.a, r11);     // Catch: Exception -> L42
            if ((!r4.isEmpty()) == false) goto L10;
            r3.a(r4);     // Catch: Exception -> L42
        L10:
            r3.x = false;     // Catch: Exception -> L42
            r3.t = false;     // Catch: Exception -> L42
            r3.u = false;     // Catch: Exception -> L42
            Map<String, String> r5 = r11.c;     // Catch: Exception -> L42
            if (r5 == null) goto L16;
            Map<String, String> r6 = r3.j;     // Catch: Exception -> L42
            if (r6 == null) goto L16;
            r6.putAll(r5);     // Catch: Exception -> L42
        L16:
            r3.r = r11.d;     // Catch: Exception -> L42
            AdConfig.ImaiConfig r7 = m2.c();     // Catch: Exception -> L42
            if (r7 == null) goto L20;
            r3.p = r7.getPingTimeout() * 1000;     // Catch: Exception -> L42
            r3.q = r7.getPingTimeout() * 1000;     // Catch: Exception -> L42
        L20:
            Intrinsics.checkNotNullParameter(r3, "mRequest");     // Catch: Exception -> L42
            fa r8 = r3.b();     // Catch: Exception -> L42
            if (r8.d() == false) goto L40;
            ca r9 = r8.c;     // Catch: Exception -> L42
            if (r9 != null) goto L25;
            g4 r10 = null;
        L26:
            if (r10 != null) goto L29;
            r10 = g4.e;     // Catch: Exception -> L42
        L29:
            if (g4.m != r10) goto L33;
            d r12 = this.a;     // Catch: Exception -> L42
        L31:
            r12.a(r11);     // Catch: Exception -> L42
            return;
        L33:
            if (r11.d == false) goto L35;
        L39:
            this.a.a(r11, r10);     // Catch: Exception -> L42
            return;
        L35:
            if (g4.x != r10) goto L37;
        L38:
            r12 = this.a;     // Catch: Exception -> L42
            goto L31
        L37:
            if (g4.z != r10) goto L39;
        L25:
            r10 = r9.a;     // Catch: Exception -> L42
            goto L26
        L40:
            r12 = this.a;     // Catch: Exception -> L42
        L42:
            e = move-exception;
            Intrinsics.checkNotNullExpressionValue(m2.f(), "TAG");
            Intrinsics.o("SDK encountered unexpected error in executing ping over HTTP; ", e.getMessage());
            d r0 = this.a;
            g4 r13 = g4.e;
            Intrinsics.checkNotNullParameter(r13, "errorCode");
            r0.a(r11, r13);
        }
    }

    public interface d {
        void a(@NotNull k2 r1);

        void a(@NotNull k2 r1, @NotNull g4 r2);
    }

    public static final class e implements d {
        public e() {
        }

        @Override // com.inmobi.media.m2.d
        public void a(@NotNull k2 r3) {
            Intrinsics.checkNotNullParameter(r3, "click");
            Intrinsics.checkNotNullExpressionValue(m2.f(), "TAG");
            String r0 = r3.b;
            m2.b(m2.a, r3);
            nc.a.b().a(r3);
        }

        @Override // com.inmobi.media.m2.d
        public void a(@NotNull k2 r3, @NotNull g4 r4) {
            Intrinsics.checkNotNullParameter(r3, "click");
            Intrinsics.checkNotNullParameter(r4, "errorCode");
            Intrinsics.checkNotNullExpressionValue(m2.f(), "TAG");
            String r0 = r3.b;
            if (r3.f != 0) goto L5;
            m2.a.a(r3, r4.name());
        L5:
            m2 r5 = m2.a;
            m2.c(r5, r3);
            r5.g();
        }
    }

    static {
        a = new m2();
        String r0 = m2.class.getSimpleName();
        e = new ArrayList();
        f = new AtomicBoolean(false);
        h = new AtomicBoolean(true);
        i = new Object();
        j = new LinkedHashMap();
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        vc.a(new nh());
        k = new e();
    }

    public m2() {
    }

    public static final HashMap a(m2 r1, k2 r2) {
        r1.getClass();
        HashMap r3 = new HashMap();
        AdConfig.ImaiConfig r0 = g;     // Catch: Exception -> L11
        if (r0 != null) goto L6;
        int r4 = 0;
    L7:
        int r5 = (r4 - r2.f) + 1;     // Catch: Exception -> L11
        if (r5 <= 0) goto L12;
        r3.put("X-im-retry-count", String.valueOf(r5));     // Catch: Exception -> L11
    L12:
        return r3;
    L6:
        r4 = r0.getMaxRetries();     // Catch: Exception -> L11
    L11:
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        goto L12
    }

    public static final void a() {
        m2 r3 = a;
        TimeUnit r9 = TimeUnit.SECONDS;     // Catch: Exception -> L5
        LinkedBlockingQueue r10 = new LinkedBlockingQueue();     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");     // Catch: Exception -> L5
        com.yy.base.taskexecutor.hook.g r14 = new com.yy.base.taskexecutor.hook.g(5, 5, 5, r9, r10, new q5("m2"), "\u200bcom.inmobi.media.m2", "com.inmobi.media.m2#a");     // Catch: Exception -> L5
        r14.allowCoreThreadTimeOut(true);     // Catch: Exception -> L5
        b = r14;     // Catch: Exception -> L5
        com.yy.base.taskexecutor.hook.b r5 = new com.yy.base.taskexecutor.hook.b("pingHandlerThread", "\u200bcom.inmobi.media.m2", "com.inmobi.media.m2#a");     // Catch: Exception -> L5
        d = r5;     // Catch: Exception -> L5
        p4.a(r5, "pingHandlerThread");     // Catch: Exception -> L5
        HandlerThread r6 = d;     // Catch: Exception -> L5
        Intrinsics.e(r6);     // Catch: Exception -> L5
        Looper r7 = r6.getLooper();     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "sPingHandlerThread!!.looper");     // Catch: Exception -> L5
        c = new a(r7);     // Catch: Exception -> L5
        g = ((AdConfig) u2.a.a("ads", vc.b(), r3)).getImaiConfig();     // Catch: Exception -> L5
        vc.f().a(new int[]{10, 11, 2, 1}, n2.a);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        Intrinsics.o("SDK encountered unexpected error in initializing the ping component; ", e.getMessage());
    }

    public static final void a(k2 r3, l5 r4) {
        Intrinsics.checkNotNullParameter(r3, "$click");
        SystemClock.elapsedRealtime();
        if (r3.e == false) goto L8;
        if (r4 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        r4.a("m2", "ping in web view");
    L7:
        new b(k, r4).a(r3);
        return;
    L8:
        if (r4 == null) goto L11;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        r4.a("m2", "ping in http executor");
    L11:
        new c(k, r4).a(r3);
    }

    public static final void a(l5 r17, String r18, boolean r19, z1 r20) {
        Intrinsics.checkNotNullParameter(r18, "$url");
        a r0 = c;     // Catch: Exception -> L19
        if (r0 == null) goto L8;
        r0.a = r17;     // Catch: Exception -> L19
    L8:
        if (((RootConfig) u2.a.a("root", vc.b(), null)).isMonetizationDisabled() == true) goto L26;
        AdConfig.ImaiConfig r1 = g;     // Catch: Exception -> L19
        if (r1 != null) goto L12;
        int r2 = 0;
    L13:
        k2 r15 = new k2(0, r18, null, r19, false, r2 + 1, 0, 0, 197);     // Catch: Exception -> L19
        if (r17 != null) goto L16;
        k2 r4 = r15;
    L17:
        a.a(r4, r20, r17);     // Catch: Exception -> L19
        return;
    L16:
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");     // Catch: Exception -> L19
        StringBuilder r3 = new StringBuilder();     // Catch: Exception -> L19
        r3.append("Received click (");     // Catch: Exception -> L19
        r4 = r15;
        r3.append(r4.b);     // Catch: Exception -> L19
        r3.append(") for pinging over HTTP");     // Catch: Exception -> L19
        r17.c("m2", r3.toString());     // Catch: Exception -> L19
        goto L17
    L12:
        r2 = r1.getMaxRetries();     // Catch: Exception -> L19
        goto L13
    L26:
        return;
    L19:
        e = move-exception;
        if (r17 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        r17.b("m2", Intrinsics.o("SDK encountered unexpected error in pinging click; ", e.getMessage()));
        return;
    }

    public static final /* synthetic */ void a(m2 r0) {
        r0.h();
    }

    public static /* synthetic */ void a(m2 r7, String r8, Map r9, boolean r10, z1 r11, hb r12, l5 r13, int r14, Object r15) {
        if ((r14 & 8) == 0) goto L5;
        r11 = null;
    L5:
        r7.a(r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ void a(m2 r0, String r1, boolean r2, z1 r3, l5 r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.a(r1, r2, r3, r4);
    }

    public static final void a(String r17, Map r18, boolean r19, l5 r20, z1 r21) {
        Intrinsics.checkNotNullParameter(r17, "$url");
    L15:
        e = move-exception;
        if (r20 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        r20.b("m2", Intrinsics.o("SDK encountered unexpected error in pinging click; ", e.getMessage()));
    L19:
        w5.a.a(new g2(e));
        return;
    L4:
        if (((RootConfig) u2.a.a("root", vc.b(), null)).isMonetizationDisabled() == true) goto L23;
        AdConfig.ImaiConfig r0 = g;     // Catch: Exception -> L15
        if (r0 != null) goto L8;
        int r1 = 0;
    L9:
        k2 r15 = new k2(0, r17, r18, r19, false, r1 + 1, 0, 0, 193);     // Catch: Exception -> L15
        if (r20 != null) goto L12;
        k2 r4 = r15;
    L13:
        a.a(r4, r21, r20);     // Catch: Exception -> L15
        return;
    L12:
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");     // Catch: Exception -> L15
        StringBuilder r2 = new StringBuilder();     // Catch: Exception -> L15
        r2.append("Received click (");     // Catch: Exception -> L15
        r4 = r15;
        r2.append(r4.b);     // Catch: Exception -> L15
        r2.append(") for pinging over HTTP");     // Catch: Exception -> L15
        r20.c("m2", r2.toString());     // Catch: Exception -> L15
        goto L13
    L8:
        r1 = r0.getMaxRetries();     // Catch: Exception -> L15
        goto L9
    }

    public static final /* synthetic */ void a(List r0) {
        e = r0;
    }

    public static final /* synthetic */ List b() {
        return e;
    }

    public static final void b(l5 r17, String r18, boolean r19, z1 r20) {
        Intrinsics.checkNotNullParameter(r18, "$url");
        a r0 = c;
        if (r0 == null) goto L23;
        r0.a = r17;
    L23:
    L18:
        e = move-exception;
        if (r17 == null) goto L27;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        r17.b("m2", Intrinsics.o("SDK encountered unexpected error in pinging click; ", e.getMessage()));
        return;
    L27:
        return;
    L7:
        if (((RootConfig) u2.a.a("root", vc.b(), null)).isMonetizationDisabled() == true) goto L25;
        AdConfig.ImaiConfig r1 = g;     // Catch: Exception -> L18
        if (r1 != null) goto L11;
        int r2 = 0;
    L12:
        k2 r15 = new k2(0, r18, null, r19, false, r2 + 1, 0, 0, 197);     // Catch: Exception -> L18
        if (r17 != null) goto L15;
        k2 r4 = r15;
    L16:
        a.a(r4, r20, r17);     // Catch: Exception -> L18
        return;
    L15:
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");     // Catch: Exception -> L18
        StringBuilder r3 = new StringBuilder();     // Catch: Exception -> L18
        r3.append("Received click (");     // Catch: Exception -> L18
        r4 = r15;
        r3.append(r4.b);     // Catch: Exception -> L18
        r3.append(") for pinging over HTTP");     // Catch: Exception -> L18
        r17.c("m2", r3.toString());     // Catch: Exception -> L18
        goto L16
    L11:
        r2 = r1.getMaxRetries();     // Catch: Exception -> L18
        goto L12
    }

    public static final void b(m2 r2, k2 r3) {
        r2.getClass();
        Map<Integer, z1> r4 = j;
        LinkedHashMap r1 = (LinkedHashMap) r4;
        z1 r0 = (z1) r1.get(Integer.valueOf(r3.a));
        if (r0 == null) goto L6;
        r0.a(r3);
    L6:
        r4.remove(Integer.valueOf(r3.a));
    }

    public static /* synthetic */ void b(m2 r0, String r1, boolean r2, z1 r3, l5 r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.b(r1, r2, r3, r4);
    }

    public static final /* synthetic */ AdConfig.ImaiConfig c() {
        return g;
    }

    public static final void c(m2 r3, k2 r4) {
        r3.getClass();
        int r5 = r4.f;
        if (r5 <= 0) goto L6;
        r4.f = r5 - 1;
        r4.g = System.currentTimeMillis();
        l2 r6 = nc.a.b();
        r6.getClass();
        Intrinsics.checkNotNullParameter(r4, "click");
        r6.b(r4, "id = ?", new String[]{String.valueOf(r4.a)});
        return;
    }

    public static final void c(String r19, boolean r20, l5 r21) {
        Intrinsics.checkNotNullParameter(r19, "$url");
    L15:
        e = move-exception;
        if (r21 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        r21.b("m2", Intrinsics.o("SDK encountered unexpected error in pinging click over WebView; ", e.getMessage()));
        return;
    L24:
        return;
    L4:
        if (((RootConfig) u2.a.a("root", vc.b(), null)).isMonetizationDisabled() == true) goto L22;
        AdConfig.ImaiConfig r0 = g;     // Catch: Exception -> L15
        if (r0 != null) goto L8;
        int r1 = 0;
    L9:
        k2 r13 = new k2(0, r19, null, r20, true, r1 + 1, 0, 0, 197);     // Catch: Exception -> L15
        if (r21 != null) goto L12;
        k2 r4 = r13;
    L13:
        a.a(r4, null, r21);     // Catch: Exception -> L15
        return;
    L12:
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");     // Catch: Exception -> L15
        StringBuilder r2 = new StringBuilder();     // Catch: Exception -> L15
        r2.append("Received click (");     // Catch: Exception -> L15
        r4 = r13;
        r2.append(r4.b);     // Catch: Exception -> L15
        r2.append(") for pinging in WebView");     // Catch: Exception -> L15
        r21.a("m2", r2.toString());     // Catch: Exception -> L15
        goto L13
    L8:
        r1 = r0.getMaxRetries();     // Catch: Exception -> L15
        goto L9
    }

    public static final /* synthetic */ AtomicBoolean d() {
        return f;
    }

    public static final /* synthetic */ AtomicBoolean e() {
        return h;
    }

    public static final /* synthetic */ String f() {
        return "m2";
    }

    @Override // com.inmobi.media.u2.e
    public void a(@NotNull Config r3) {
        Intrinsics.checkNotNullParameter(r3, "config");
        AdConfig.ImaiConfig r1 = null;
        if ((r3 instanceof AdConfig) == false) goto L5;
        AdConfig r4 = (AdConfig) r3;
    L6:
        if (r4 == null) goto L9;
        r1 = r4.getImaiConfig();
    L9:
        g = r1;
        return;
    L5:
        r4 = null;
        goto L6
    }

    public final void a(final k2 r13, z1 r14, final l5 r15) {
        a r0 = c;
        if (r0 == null) goto L6;
        r0.a = r15;
    L6:
        if (r15 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        r15.a("m2", "record Click");
    L9:
        AdConfig.ImaiConfig r1 = g;
        Unit r2 = null;
        if (r1 == null) goto L26;
        l2 r3 = nc.a.b();
        int r4 = r1.getMaxDbEvents();
        monitor-enter(r3);
        Intrinsics.checkNotNullParameter(r13, "click");     // Catch: Throwable -> L41
        if (u1.b(r3, null, null, null, null, null, null, 63, null) < r4) goto L20;
        Intrinsics.checkNotNullExpressionValue("l2", "TAG");     // Catch: Throwable -> L41
        k2 r5 = r3.b("ts= (SELECT MIN(ts) FROM click LIMIT 1)", null);     // Catch: Throwable -> L41
        if (r5 == null) goto L20;
        Intrinsics.checkNotNullExpressionValue("l2", "TAG");     // Catch: Throwable -> L41
        a.a(r13, "DB_OVERLOAD");     // Catch: Throwable -> L41
        r3.a(r5);     // Catch: Throwable -> L41
    L20:
        r3.a(r13);     // Catch: Throwable -> L41
        monitor-exit(r3);
        if (r14 == null) goto L26;
        j.put(Integer.valueOf(r13.a), r14);
    L41:
        th = move-exception;
        throw th;
    L26:
        if (ha.a.a() == null) goto L32;
        if (r15 == null) goto L31;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        r15.b("m2", "No network available. Saving click for later processing ...");
    L31:
        f.set(false);
        a.h();
        r2 = Unit.a;
    L32:
        if (r2 != null) goto L46;
        if (r15 == null) goto L36;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        r15.c("m2", Intrinsics.o("submit click - ", Integer.valueOf(r13.a)));
    L36:
        ExecutorService r16 = b;
        if (r16 == null) goto L47;
        r16.submit(new ph(r13, r15));
        return;
    L47:
        return;
    }

    public final void a(@NotNull k2 r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "click");
        Intrinsics.checkNotNullParameter(r5, "error");
        Map<Integer, z1> r0 = j;
        LinkedHashMap r2 = (LinkedHashMap) r0;
        z1 r1 = (z1) r2.get(Integer.valueOf(r4.a));
        if (r1 == null) goto L6;
        r1.a(r4, r5);
    L6:
        r0.remove(Integer.valueOf(r4.a));
    }

    public final void a(@NotNull final String r9, @Nullable final Map<String, String> r10, final boolean r11, @Nullable final z1 r12, @NotNull hb r13, @Nullable final l5 r14) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.Notification.PRIORITY);
        a r0 = c;
        if (r0 == null) goto L6;
        r0.a = r14;
    L6:
        o2.a.a(new oh(r9, r10, r11, r14, r12), r13);
    }

    public final void a(@NotNull String r2, boolean r3, @Nullable l5 r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        a(r2, r3, null, r4);
    }

    public final void a(@NotNull final String r3, final boolean r4, @Nullable final z1 r5, @Nullable final l5 r6) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        o2.a.a(new sh(r6, r3, r4, r5), hb.d);
    }

    public final void b(@NotNull final String r3, final boolean r4, @Nullable final l5 r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        a r0 = c;
        if (r0 == null) goto L6;
        r0.a = r5;
    L6:
        o2.a.a(new rh(r3, r4, r5), hb.d);
    }

    public final void b(@NotNull final String r3, final boolean r4, @Nullable final z1 r5, @Nullable final l5 r6) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        o2.a.a(new qh(r6, r3, r4, r5), hb.b);
    }

    public final void g() {
    L37:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        Intrinsics.o("SDK encountered unexpected error in starting the ping component; ", e.getMessage());
        return;
    L3:
        if (ha.a.a() != null) goto L36;
        Object r0 = i;     // Catch: Exception -> L37
        monitor-enter(r0);     // Catch: Exception -> L37
        AtomicBoolean r1 = f;     // Catch: Throwable -> L33
        if (r1.compareAndSet(false, true) == false) goto L30;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");     // Catch: Throwable -> L33
        if (d != null) goto L12;
        com.yy.base.taskexecutor.hook.b r4 = new com.yy.base.taskexecutor.hook.b("pingHandlerThread", "\u200bcom.inmobi.media.m2", "com.inmobi.media.m2#g");     // Catch: Throwable -> L33
        d = r4;     // Catch: Throwable -> L33
        p4.a(r4, "pingHandlerThread");     // Catch: Throwable -> L33
    L12:
        if (c != null) goto L17;
        HandlerThread r5 = d;     // Catch: Throwable -> L33
        if (r5 == null) goto L17;
        Looper r6 = r5.getLooper();     // Catch: Throwable -> L33
        Intrinsics.checkNotNullExpressionValue(r6, "it.looper");     // Catch: Throwable -> L33
        c = new a(r6);     // Catch: Throwable -> L33
    L17:
        l2 r7 = nc.a.b();     // Catch: Throwable -> L33
        if (r7 != null) goto L20;
    L23:
        boolean r8 = true;
    L24:
        if (r8 == false) goto L26;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");     // Catch: Throwable -> L33
        r1.set(false);     // Catch: Throwable -> L33
        a.h();     // Catch: Throwable -> L33
        goto L30
    L26:
        Message r2 = Message.obtain();     // Catch: Throwable -> L33
        r2.what = 1;     // Catch: Throwable -> L33
        a r3 = c;     // Catch: Throwable -> L33
        if (r3 == null) goto L30;
        r3.sendMessage(r2);     // Catch: Throwable -> L33
        goto L30
    L20:
        if (r7.a() == true) goto L23;
        r8 = false;
    L30:
        Unit r9 = Unit.a;     // Catch: Throwable -> L33
        monitor-exit(r0);     // Catch: Exception -> L37
        return;
    L33:
        th = move-exception;
        throw th;     // Catch: Exception -> L37
    }

    public final void h() {
        AtomicBoolean r0 = f;     // Catch: Exception -> L17
        r0.set(false);     // Catch: Exception -> L17
        Object r1 = i;     // Catch: Exception -> L17
        monitor-enter(r1);     // Catch: Exception -> L17
    L14:
        th = move-exception;
        throw th;     // Catch: Exception -> L17
    L5:
        if (r0.get() == true) goto L11;
        HandlerThread r2 = d;     // Catch: Throwable -> L14
        if (r2 == null) goto L10;
        r2.getLooper().quit();     // Catch: Throwable -> L14
        r2.interrupt();     // Catch: Throwable -> L14
    L10:
        d = null;     // Catch: Throwable -> L14
        c = null;     // Catch: Throwable -> L14
    L11:
        Unit r3 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r1);     // Catch: Exception -> L17
        return;
    L17:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
        Intrinsics.o("SDK encountered unexpected error in stopping the ping component; ", e.getMessage());
    }
}
