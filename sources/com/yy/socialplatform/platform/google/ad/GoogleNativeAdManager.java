package com.yy.socialplatform.platform.google.ad;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.socialplatform.platform.appsflyer.AppsFlyerAdRevenueManager;
import com.yy.socialplatform.platform.common.ad.AdLayoutType;
import com.yy.socialplatform.platform.google.ad.nativetemplates.TemplateView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class GoogleNativeAdManager {

    @NotNull
    public static final GoogleNativeAdManager a = null;

    @NotNull
    private static final ConcurrentHashMap<String, List<NativeAd>> b = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AdLayoutType.values().length];
            r0[AdLayoutType.SMALL_BANNER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[AdLayoutType.MEDIUM_BANNER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[AdLayoutType.PORTRAIT_RECTANGLE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[AdLayoutType.GAME_CARD.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[AdLayoutType.GAME_LOADING_BANNER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ String a;

        public b(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GoogleNativeAdManager r0 = GoogleNativeAdManager.a;
            int r1 = GoogleNativeAdManager.e(r0);
            List r2 = (List) GoogleNativeAdManager.d().get(this.a);
            if (r2 == null) goto L5;
            int r3 = r2.size();
        L6:
            int r4 = r1 - r3;
            StringBuilder r5 = new StringBuilder();
            r5.append("autoRequestAd: ");
            r5.append(this.a);
            r5.append(", local cache ");
            List r6 = (List) GoogleNativeAdManager.d().get(this.a);
            if (r6 == null) goto L9;
            Integer r7 = Integer.valueOf(r6.size());
        L10:
            r5.append(r7);
            r5.append(", preCacheSize ");
            r5.append(GoogleNativeAdManager.e(r0));
            r5.append(", requestSize ");
            r5.append(r4);
            com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", r5.toString(), new Object[0]);
            c r8 = new c(this.a, "autoRequestAd " + this.a);
            com.yy.socialplatform.platform.google.ad.a r9 = new com.yy.socialplatform.platform.google.ad.a(this.a);
            r9.b(r8);
            GoogleNativeAdManager.f(r0, this.a, r9, r4);
            return;
        L9:
            r7 = null;
            goto L10
        L5:
            r3 = 0;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.socialplatform.platform.google.ad.b {
        final /* synthetic */ String b;

        c(String r1, String r2) {
            this.b = r1;
            super(r2);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@NotNull com.yy.socialplatformbase.data.a r4) {
            Intrinsics.checkNotNullParameter(r4, "entity");
            Object r5 = r4.f();
            Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.socialplatform.platform.google.ad.NativeAdWrapper");
            a0 r6 = (a0) r5;
            ConcurrentHashMap r0 = GoogleNativeAdManager.d();
            String r1 = this.b;
            Object r2 = r0.get(r1);
            if (r2 != null) goto L8;
            r2 = new ArrayList();
            Object r3 = r0.putIfAbsent(r1, r2);
            if (r3 == null) goto L8;
            r2 = r3;
        L8:
            ((List) r2).add(r6.b());
            StringBuilder r7 = new StringBuilder();
            r7.append("autoRequestAd: ");
            r7.append(this.b);
            r7.append(", add to cache, size: ");
            List r8 = (List) GoogleNativeAdManager.d().get(this.b);
            if (r8 == null) goto L11;
            Integer r9 = Integer.valueOf(r8.size());
        L12:
            r7.append(r9);
            r7.append(", ");
            r7.append(z.a(r6.b()));
            com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", r7.toString(), new Object[0]);
            return;
        L11:
            r9 = null;
            goto L12
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.socialplatformbase.callback.a b;

        public d(String r1, com.yy.socialplatformbase.callback.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.socialplatform.platform.google.ad.a r0 = new com.yy.socialplatform.platform.google.ad.a(this.a);
            r0.b(this.b);
            List r1 = (List) GoogleNativeAdManager.d().get(this.a);
            Integer r2 = null;
            int r3 = 0;
            if (r1 == null) goto L5;
            Intrinsics.checkNotNullExpressionValue(r1, "cache[placementId]");
            NativeAd r4 = (NativeAd) kotlin.collections.r.k0(r1, 0);
        L6:
            StringBuilder r5 = new StringBuilder();
            r5.append("cacheAd: ");
            r5.append(this.a);
            r5.append(", preCacheSize ");
            GoogleNativeAdManager r6 = GoogleNativeAdManager.a;
            r5.append(GoogleNativeAdManager.e(r6));
            r5.append(", local cache size: ");
            List r7 = (List) GoogleNativeAdManager.d().get(this.a);
            if (r7 == null) goto L9;
            r2 = Integer.valueOf(r7.size());
        L9:
            r5.append(r2);
            com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", r5.toString(), new Object[0]);
            if (r4 == null) goto L22;
            com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", "cacheAd: " + this.a + ", local cache hit, " + z.a(r4), new Object[0]);
            this.b.n(new com.yy.socialplatformbase.data.a(this.a, new a0(r0, r4)));
            List r8 = (List) GoogleNativeAdManager.d().get(this.a);
            if (r8 == null) goto L15;
            r8.remove(r4);
        L15:
            if (GoogleNativeAdManager.e(r6) <= 0) goto L24;
            List r9 = (List) GoogleNativeAdManager.d().get(this.a);
            if (r9 == null) goto L20;
            r3 = r9.size();
        L20:
            if (r3 >= GoogleNativeAdManager.e(r6)) goto L25;
            GoogleNativeAdManager.c(r6, this.a);
            return;
        L25:
            return;
        L24:
            return;
        L22:
            GoogleNativeAdManager.f(r6, this.a, r0, GoogleNativeAdManager.e(r6));
            return;
        L5:
            r4 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.socialplatform.platform.google.ad.a c;

        public e(String r1, int r2, com.yy.socialplatform.platform.google.ad.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", "requestAd: " + this.a + ", requestSize " + this.b + ", start", new Object[0]);
            final AdLoader r0 = new AdLoader.Builder(com.yy.base.g.b, this.a).forNativeAd(new f(this.a, new Ref$BooleanRef(), this.c)).withAdListener(this.c).withNativeAdOptions(new NativeAdOptions.Builder().setAdChoicesPlacement(1).setMediaAspectRatio(1).setRequestCustomMuteThisAd(false).setVideoOptions(new VideoOptions.Builder().build()).setRequestMultipleImages(true).build()).build();
            Intrinsics.checkNotNullExpressionValue(r0, "placementId: String,\n   …   )\n            .build()");
            final int r2 = this.b;
            GoogleAdHelperKt.b(new GoogleNativeAdManager$requestAd$1$1(r0, r2));
        }
    }

    @SourceDebugExtension
    static final class f implements NativeAd.OnNativeAdLoadedListener {
        final /* synthetic */ String a;
        final /* synthetic */ Ref$BooleanRef b;
        final /* synthetic */ com.yy.socialplatform.platform.google.ad.a c;

        static final class a implements OnPaidEventListener {
            final /* synthetic */ com.yy.socialplatformbase.data.a a;
            final /* synthetic */ NativeAd b;

            a(com.yy.socialplatformbase.data.a r1, NativeAd r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.google.android.gms.ads.OnPaidEventListener
            public final void onPaidEvent(@NotNull AdValue r3) {
                Intrinsics.checkNotNullParameter(r3, "adValue");
                GoogleAdHelperKt.a(r3, this.a, this.b.getResponseInfo());
            }
        }

        f(String r1, Ref$BooleanRef r2, com.yy.socialplatform.platform.google.ad.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
        public final void onNativeAdLoaded(@NotNull NativeAd r7) {
            Intrinsics.checkNotNullParameter(r7, "it");
            com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", "requestAd: " + this.a + ", forNativeAd, load success, " + z.a(r7), new Object[0]);
            Ref$BooleanRef r0 = this.b;
            if (r0.element == true) goto L7;
            r0.element = true;
            com.yy.socialplatformbase.data.a r1 = new com.yy.socialplatformbase.data.a(this.a, new a0(this.c, r7));
            r1.l(true);
            r7.setOnPaidEventListener(new a(r1, r7));
            com.yy.socialplatformbase.callback.a r8 = this.c.a();
            if (r8 == null) goto L19;
            r8.n(r1);
            return;
        L19:
            return;
        L7:
            ConcurrentHashMap r2 = GoogleNativeAdManager.d();
            String r3 = this.a;
            Object r5 = r2.get(r3);
            if (r5 != null) goto L13;
            r5 = new ArrayList();
            Object r4 = r2.putIfAbsent(r3, r5);
            if (r4 == null) goto L13;
            r5 = r4;
        L13:
            ((List) r5).add(r7);
            StringBuilder r6 = new StringBuilder();
            r6.append("requestAd: ");
            r6.append(this.a);
            r6.append(", add to cache, size: ");
            List r9 = (List) GoogleNativeAdManager.d().get(this.a);
            if (r9 == null) goto L16;
            Integer r10 = Integer.valueOf(r9.size());
        L17:
            r6.append(r10);
            r6.append(", ");
            r6.append(z.a(r7));
            com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", r6.toString(), new Object[0]);
            return;
        L16:
            r10 = null;
            goto L17
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ com.yy.socialplatformbase.callback.c a;
        final /* synthetic */ com.yy.socialplatformbase.data.a b;

        public g(com.yy.socialplatformbase.callback.c r1, com.yy.socialplatformbase.data.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.n(this.b);
        }
    }

    static {
        a = new GoogleNativeAdManager();
        b = new ConcurrentHashMap();
    }

    private GoogleNativeAdManager() {
    }

    public static /* synthetic */ void a(String r0, com.yy.socialplatformbase.callback.c r1) {
        n(r0, r1);
    }

    public static /* synthetic */ void b(com.yy.socialplatformbase.data.a r0, a0 r1, String r2, AdValue r3) {
        m(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void c(GoogleNativeAdManager r0, String r1) {
        r0.g(r1);
    }

    public static final /* synthetic */ ConcurrentHashMap d() {
        return b;
    }

    public static final /* synthetic */ int e(GoogleNativeAdManager r0) {
        return r0.j();
    }

    public static final /* synthetic */ void f(GoogleNativeAdManager r0, String r1, com.yy.socialplatform.platform.google.ad.a r2, int r3) {
        r0.k(r1, r2, r3);
    }

    private final void g(String r4) {
        com.yy.base.taskexecutor.u.X(new b(r4), 0);
    }

    private final TemplateView i(ViewGroup r8) {
        Object r0 = r8.getTag();
        if ((r0 instanceof String) == false) goto L5;
        String r1 = (String) r0;
    L6:
        AdLayoutType.a r2 = AdLayoutType.Companion;
        if (r1 != null) goto L9;
        String r3 = "";
    L10:
        AdLayoutType r4 = r2.b(r3);
        if (r4 != null) goto L13;
        r4 = r2.a(r8);
    L13:
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", "createTemplateView: tag " + r1 + ", " + r4, new Object[0]);
        int r5 = a.a[r4.ordinal()];
        if (r5 != 1) goto L16;
        Context r6 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "container.context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L55
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L55
        com.yy.socialplatform.databinding.b r9 = com.yy.socialplatform.databinding.b.c(r7, r8, true);     // Catch: Exception -> L55
    L57:
        TemplateView r10 = r9.b;
    L58:
        Intrinsics.checkNotNullExpressionValue(r10, "{\n                bindin…emplateView\n            }");
        return r10;
    L55:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = com.yy.socialplatform.databinding.b.c(r11, r8, true);
        goto L57
    L16:
        if (r5 != 2) goto L18;
        Context r12 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "container.context");
        LayoutInflater r13 = LayoutInflater.from(r12);     // Catch: Exception -> L49
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");     // Catch: Exception -> L49
        com.yy.socialplatform.databinding.a r14 = com.yy.socialplatform.databinding.a.c(r13, r8, true);     // Catch: Exception -> L49
    L51:
        r10 = r14.b;
    L49:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r12, e);
        LayoutInflater r15 = LayoutInflater.from(r12);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r14 = com.yy.socialplatform.databinding.a.c(r15, r8, true);
        goto L51
    L18:
        if (r5 != 3) goto L20;
        Context r16 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "container.context");
        LayoutInflater r17 = LayoutInflater.from(r16);     // Catch: Exception -> L42
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");     // Catch: Exception -> L42
        com.yy.socialplatform.databinding.e r18 = com.yy.socialplatform.databinding.e.c(r17, r8, true);     // Catch: Exception -> L42
    L44:
        TemplateView r19 = r18.b;
        Intrinsics.checkNotNullExpressionValue(r19, "bindingInflate(\n        …     ).nativeTemplateView");
        ((MediaView) r19.getNativeAdView().findViewById(R.id.media_view)).setImageScaleType(ImageView.ScaleType.CENTER_CROP);
        return r19;
    L42:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r16, e);
        LayoutInflater r20 = LayoutInflater.from(r16);
        Intrinsics.checkNotNullExpressionValue(r20, "from(context)");
        r18 = com.yy.socialplatform.databinding.e.c(r20, r8, true);
        goto L44
    L20:
        if (r5 != 4) goto L22;
        Context r21 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r21, "container.context");
        LayoutInflater r22 = LayoutInflater.from(r21);     // Catch: Exception -> L35
        Intrinsics.checkNotNullExpressionValue(r22, "from(context)");     // Catch: Exception -> L35
        com.yy.socialplatform.databinding.c r23 = com.yy.socialplatform.databinding.c.c(r22, r8, true);     // Catch: Exception -> L35
    L37:
        TemplateView r24 = r23.b;
        Intrinsics.checkNotNullExpressionValue(r24, "bindingInflate(\n        …     ).nativeTemplateView");
        return r24;
    L35:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r21, e);
        LayoutInflater r25 = LayoutInflater.from(r21);
        Intrinsics.checkNotNullExpressionValue(r25, "from(context)");
        r23 = com.yy.socialplatform.databinding.c.c(r25, r8, true);
        goto L37
    L22:
        if (r5 != 5) goto L31;
        Context r26 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r26, "container.context");
        LayoutInflater r27 = LayoutInflater.from(r26);     // Catch: Exception -> L26
        Intrinsics.checkNotNullExpressionValue(r27, "from(context)");     // Catch: Exception -> L26
        com.yy.socialplatform.databinding.d r28 = com.yy.socialplatform.databinding.d.c(r27, r8, true);     // Catch: Exception -> L26
    L28:
        Intrinsics.checkNotNullExpressionValue(r28, "bindingInflate(\n        …inflate\n                )");
        NativeAdView r29 = r28.b.getNativeAdView();
        Intrinsics.checkNotNullExpressionValue(r29, "binding.nativeTemplateView.nativeAdView");
        com.yy.weight.extensions.k.A(r29, 0.0f, 0.0f, 0.0f, 7, null);
        TemplateView r30 = r28.b;
        Intrinsics.checkNotNullExpressionValue(r30, "binding.nativeTemplateView");
        return r30;
    L26:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r26, e);
        LayoutInflater r31 = LayoutInflater.from(r26);
        Intrinsics.checkNotNullExpressionValue(r31, "from(context)");
        r28 = com.yy.socialplatform.databinding.d.c(r31, r8, true);
        goto L28
    L31:
        throw new NoWhenBranchMatchedException();
    L9:
        r3 = r1;
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    private final int j() {
        com.yy.appbase.unifyconfig.config.g r0 = (com.yy.appbase.unifyconfig.config.g) UnifyConfig.INSTANCE.getConfigData(BssCode.AD_CONFIG);
        if (r0 == null) goto L7;
        com.yy.appbase.unifyconfig.config.h r1 = r0.b();
        if (r1 == null) goto L7;
        int r2 = r1.d();
    L9:
        return Math.max(0, r2);
    L7:
        r2 = 0;
        goto L9
    }

    private final void k(String r2, com.yy.socialplatform.platform.google.ad.a r3, int r4) {
        com.yy.base.taskexecutor.u.r(new e(r2, r4, r3), 0);
    }

    private static final void m(com.yy.socialplatformbase.data.a r2, final a0 r3, final String r4, final AdValue r5) {
        Intrinsics.checkNotNullParameter(r2, "$entity");
        Intrinsics.checkNotNullParameter(r3, "$nativeAd");
        Intrinsics.checkNotNullParameter(r4, "$placementId");
        AppsFlyerAdRevenueManager.a.c(new GoogleNativeAdManager$showAd$1$1(r3, r4, r5));
        GoogleAdHelperKt.a(r5, r2, r3.b().getResponseInfo());
    }

    private static final void n(String r2, com.yy.socialplatformbase.callback.c r3) {
        Intrinsics.checkNotNullParameter(r2, "$placementId");
        Intrinsics.checkNotNullParameter(r3, "$callback");
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", "setMuteThisAdListener: " + r2, new Object[0]);
        r3.a();
    }

    public final void h(@NotNull String r2, @NotNull com.yy.socialplatformbase.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "placementId");
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.base.taskexecutor.u.X(new d(r2, r3), 0);
    }

    public final void l(@NotNull final String r6, @NotNull ViewGroup r7, @NotNull final com.yy.socialplatformbase.callback.c r8, @NotNull final com.yy.socialplatformbase.data.a r9) {
        Intrinsics.checkNotNullParameter(r6, "placementId");
        Intrinsics.checkNotNullParameter(r7, "adContainer");
        Intrinsics.checkNotNullParameter(r8, "callback");
        Intrinsics.checkNotNullParameter(r9, "entity");
        com.yy.socialplatform.platform.google.ad.nativetemplates.a r0 = new com.yy.socialplatform.platform.google.ad.nativetemplates.a.C2697a().a();
        Object r1 = r9.f();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.socialplatform.platform.google.ad.NativeAdWrapper");
        final a0 r2 = (a0) r1;
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", "showAd: " + r6 + ", " + z.a(r2.b()), new Object[0]);
        r2.a().c(r8);
        r9.l(true);
        r2.b().setOnPaidEventListener(new x(r9, r2, r6));
        r2.b().setMuteThisAdListener(new y(r6, r8));
        TemplateView r10 = i(r7);
        r10.setStyles(r0);
        r10.setNativeAd(r2.b());
        com.yy.base.taskexecutor.u.X(new g(r8, r9), 0);
    }
}
