package com.yy.socialplatform;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.MobileAds;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.threadpool.ExecutorTypeEnum;
import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.socialplatform.platform.AppOpenAdExecutor;
import com.yy.socialplatform.platform.google.ad.GoogleAdInitor;
import com.yy.socialplatform.platform.google.ad.appopen.GoogleAppOpenAdManager;
import com.yy.socialplatform.platform.google.ad.w;
import com.yy.socialplatform.platform.snapchat.SnapchatPlatformAdapter;
import com.yy.socialplatform.platform.tiktok.TikTokPlatformAdapter;
import com.yy.socialplatform.platform.topon.TopOnPlatformAdapter;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.callback.o;
import com.yy.socialplatformbase.callback.p;
import com.yy.socialplatformbase.callback.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DontProguardClass
public class SocialPlatformModuleLoader implements o, t {
    private static com.yy.socialplatformbase.platform.b sInterceptor;
    private static Activity sMainActivity;
    private static final ArrayList<com.yy.socialplatformbase.a> sPlatformAdapters = null;
    private final String TAG;

    class a implements com.yy.socialplatformbase.c.a {
        final /* synthetic */ SocialPlatformModuleLoader a;

        /* JADX INFO: renamed from: com.yy.socialplatform.SocialPlatformModuleLoader$a$a, reason: collision with other inner class name */
        class C2695a extends com.yy.socialplatformbase.a {
            final /* synthetic */ a d;

            C2695a(a r1, Context r2, int r3) {
                this.d = r1;
                super(r2, r3);
            }

            @Override // com.yy.socialplatformbase.a
            public String g() {
                return "";
            }

            @Override // com.yy.socialplatformbase.a
            public void p(i r1) {
            }

            @Override // com.yy.socialplatformbase.a
            public void q() {
            }
        }

        a(SocialPlatformModuleLoader r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.c.a
        public com.yy.socialplatformbase.a a(int r3) {
            if (l.T == true) goto L5;
            com.yy.socialplatformbase.a r0 = SocialPlatformModuleLoader.access$100(this.a, r3);
            if (r0 == null) goto L10;
            return r0;
        L10:
            if (r3 != 5) goto L13;
            r0 = new com.yy.socialplatform.platform.facebook.d(SocialPlatformModuleLoader.access$000(), r3);
        L45:
            if (r0 == null) goto L47;
            SocialPlatformModuleLoader.access$200().add(r0);
            r0.z(SocialPlatformModuleLoader.access$300());
        L47:
            return r0;
        L13:
            if (r3 != 2) goto L16;
            r0 = new com.yy.socialplatform.platform.whatsapp.a(SocialPlatformModuleLoader.access$000(), r3);
            goto L45
        L16:
            if (r3 != 1) goto L19;
            r0 = new com.yy.socialplatform.platform.line.b(SocialPlatformModuleLoader.access$000(), r3);
            goto L45
        L19:
            if (r3 != 3) goto L22;
            r0 = new com.yy.socialplatform.platform.instagram.a(SocialPlatformModuleLoader.access$000(), r3);
            goto L45
        L22:
            if (r3 != 6) goto L25;
            r0 = new com.yy.socialplatform.platform.google.b(SocialPlatformModuleLoader.access$000(), r3);
            goto L45
        L25:
            if (r3 != 7) goto L28;
            r0 = new com.yy.socialplatform.platform.line.b(SocialPlatformModuleLoader.access$000(), r3);
            goto L45
        L28:
            if (r3 != 8) goto L31;
            r0 = new com.yy.socialplatform.platform.vk.c(SocialPlatformModuleLoader.access$000(), r3);
            goto L45
        L31:
            if (r3 != 9) goto L34;
            r0 = new com.yy.socialplatform.platform.zalo.e(SocialPlatformModuleLoader.access$000(), r3);
            goto L45
        L34:
            if (r3 != 14) goto L37;
            r0 = new SnapchatPlatformAdapter(SocialPlatformModuleLoader.access$000(), r3);
            goto L45
        L37:
            if (r3 != 31) goto L40;
            r0 = new TikTokPlatformAdapter(SocialPlatformModuleLoader.access$000());
            goto L45
        L40:
            if (r3 != 41) goto L43;
            r0 = new TopOnPlatformAdapter(SocialPlatformModuleLoader.access$000(), r3);
            goto L45
        L43:
            if (r3 != 103) goto L45;
            r0 = new com.yy.socialplatform.platform.tradplus.e(SocialPlatformModuleLoader.access$000(), r3);
            goto L45
        L5:
            return new C2695a(this, SocialPlatformModuleLoader.access$000(), r3);
        }
    }

    class b implements w.g {
        final /* synthetic */ p a;
        final /* synthetic */ SocialPlatformModuleLoader b;

        b(SocialPlatformModuleLoader r1, p r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.socialplatform.platform.google.ad.w.g
        public void onError(Throwable r3) {
            p r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(6, r3);
            return;
        }
    }

    class c implements r {
        final /* synthetic */ SocialPlatformModuleLoader a;

        class a implements com.yy.socialplatform.platform.appsflyer.f.a {
            final /* synthetic */ r.a a;
            final /* synthetic */ c b;

            a(c r1, r.a r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.socialplatform.platform.appsflyer.f.a
            public void a() {
                r.a r0 = this.a;
                if (r0 == null) goto L6;
                r0.a(0);
                return;
            }

            @Override // com.yy.socialplatform.platform.appsflyer.f.a
            public void b(@Nullable Map<String, String> r3) {
                r.a r0 = this.a;
                if (r0 == null) goto L6;
                r0.b(0, r3);
                return;
            }

            @Override // com.yy.socialplatform.platform.appsflyer.f.a
            public void c(@Nullable Map<String, ?> r3) {
                r.a r0 = this.a;
                if (r0 == null) goto L6;
                r0.c(0, r3);
                return;
            }
        }

        class b implements com.yy.socialplatform.platform.google.firebase.b.c {
            final /* synthetic */ r.a a;
            final /* synthetic */ c b;

            b(c r1, r.a r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.socialplatform.platform.google.firebase.b.c
            public void a() {
                r.a r0 = this.a;
                if (r0 == null) goto L6;
                r0.a(1);
                return;
            }
        }

        c(SocialPlatformModuleLoader r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.r
        public void a(@NotNull Activity r2) {
            com.yy.socialplatform.platform.appsflyer.f.a.n(r2);
        }

        @Override // com.yy.socialplatformbase.callback.r
        public void b(int r9, @NotNull String r10, @Nullable Map<String, ?> r11) {
            l.F();
            if (r9 != 0) goto L5;
            com.yy.socialplatform.platform.appsflyer.f.a.q(r10, r11);
            HashMap r12 = new HashMap();
            if (r11 != null) goto L27;
        L38:
            com.yy.yylite.commonbase.hiido.a r13 = com.yy.yylite.commonbase.hiido.a.o().d("60131095").e(r10).p("campaign_platform", "1").p("noCheckFirebase", "1").q(r12);
        L39:
            com.yy.yylite.commonbase.hiido.i.O(r13);
            return;
        L27:
            if (r11.isEmpty() == true) goto L38;
            Iterator<Map.Entry<String, ?>> r14 = r11.entrySet().iterator();
        L30:
            if (r14.hasNext() == false) goto L38;
            Map.Entry<String, ?> r4 = r14.next();
            if ((r4.getValue() instanceof String) == true) goto L33;
            if (r4.getValue() == null) goto L30;
            String r5 = r4.getKey();
            String r6 = String.valueOf(r4.getValue());
        L34:
            r12.put(r5, r6);
            goto L30
        L33:
            r5 = r4.getKey();
            r6 = (String) r4.getValue();
            goto L34
        L5:
            if (r9 != 1) goto L54;
            Bundle r15 = null;
            HashMap r7 = new HashMap();
            if (r11 != null) goto L10;
        L23:
            com.yy.socialplatform.platform.google.firebase.b.l().p(r10, r15);
            r13 = com.yy.yylite.commonbase.hiido.a.o().d("60131095").e(r10).p("campaign_platform", "2").p("noCheckFirebase", "1").q(r7);
            goto L39
        L10:
            if (r11.isEmpty() == true) goto L23;
            Iterator<Map.Entry<String, ?>> r16 = r11.entrySet().iterator();
            Bundle r17 = new Bundle();
        L13:
            if (r16.hasNext() == false) goto L22;
            Map.Entry<String, ?> r8 = r16.next();
            String r18 = r8.getKey();
            Object r19 = r8.getValue();
            if (r18 == null) goto L13;
            if (r19 == null) goto L13;
            if ((r19 instanceof String) == false) goto L20;
            String r20 = (String) r19;
            r17.putString(r18, r20);
        L21:
            r7.put(r18, r20);
            goto L13
        L20:
            r17.putString(r18, String.valueOf(r19));
            r20 = String.valueOf(r19);
            goto L21
        L22:
            r15 = r17;
            goto L23
        }

        @Override // com.yy.socialplatformbase.callback.r
        public void c(@NotNull String r7, @NotNull String r8, double r9, @NotNull String r11) {
            com.yy.socialplatform.platform.appsflyer.f.a.p(r7, r8, r9, r11);
        }

        @Override // com.yy.socialplatformbase.callback.r
        public void d(@NotNull Application r3, @Nullable String r4, @Nullable String r5, @Nullable r.a r6) {
            com.yy.socialplatform.platform.appsflyer.f.a.h(r3, r4, r5, new a(this, r6));
            if (com.yy.base.g.d == false) goto L6;
            com.yy.socialplatform.platform.google.firebase.b.l().m(r3, new b(this, r6));
            return;
        }

        @Override // com.yy.socialplatformbase.callback.r
        public void e(@Nullable String r2) {
            com.yy.socialplatform.platform.appsflyer.f.a.j(r2);
        }
    }

    static {
        sPlatformAdapters = new ArrayList(10);
    }

    public SocialPlatformModuleLoader() {
        this.TAG = "SocialPlatformModuleLoader";
        m.l("SocialPlatformModuleLoader", "new instance", new Object[0]);
        TikTokPlatformAdapter.h.a();
    }

    public static /* synthetic */ void a(Activity r0, AdInspectorError r1) {
        lambda$openAdInspector$4(r0, r1);
    }

    static /* synthetic */ Activity access$000() {
        return sMainActivity;
    }

    static /* synthetic */ com.yy.socialplatformbase.a access$100(SocialPlatformModuleLoader r0, int r1) {
        return r0.findPlatformAdapter(r1);
    }

    static /* synthetic */ ArrayList access$200() {
        return sPlatformAdapters;
    }

    static /* synthetic */ com.yy.socialplatformbase.platform.b access$300() {
        return sInterceptor;
    }

    public static /* synthetic */ void b(SocialPlatformModuleLoader r0) {
        r0.lambda$preInitAdSdk$0();
    }

    public static /* synthetic */ Unit c(Boolean r0) {
        return lambda$preInitAdSdk$2(r0);
    }

    public static /* synthetic */ Unit d(Boolean r0) {
        return lambda$preInitAdSdk$1(r0);
    }

    private void doPreInit(final Activity r7) {
        final boolean r0 = d1.g("disable_pre_init_ad_sdk_google", true);
        final boolean r2 = d1.g("disable_pre_init_ad_sdk_pangle", true);
        m.l("SocialPlatformModuleLoader", "doPreInit isDisableGoogle %b, isDisablePangle %b", new Object[]{Boolean.valueOf(r0), Boolean.valueOf(r2)});
        if (r0 == false) goto L6;
        if (r2 == false) goto L6;
        return;
    L6:
        AppOpenAdExecutor.a.a(20000, new com.yy.socialplatform.b(r0, r7, r2));
    }

    public static /* synthetic */ void e(boolean r0, Activity r1, boolean r2) {
        lambda$doPreInit$3(r0, r1, r2);
    }

    public static /* synthetic */ Unit f(Activity r0, Boolean r1) {
        return lambda$openAdInspector$5(r0, r1);
    }

    private com.yy.socialplatformbase.a findPlatformAdapter(int r4) {
        Iterator<com.yy.socialplatformbase.a> r0 = sPlatformAdapters.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        com.yy.socialplatformbase.a r1 = r0.next();
        if (r1 == null) goto L4;
        if (r1.e() != r4) goto L4;
        return r1;
    L10:
        return null;
    }

    private static /* synthetic */ void lambda$doPreInit$3(boolean r0, Activity r1, boolean r2) {
        if (r0 == true) goto L4;
        GoogleAdInitor.a.g(r1);
    L4:
        if (r2 == true) goto L7;
        com.yy.socialplatform.platform.tiktok.ad.f.a.g(r1);
        return;
    }

    private static /* synthetic */ void lambda$openAdInspector$4(Activity r2, AdInspectorError r3) {
        Toast.makeText(r2, "Ad inspector closed with error: " + r3, 1).show();
    }

    private static /* synthetic */ Unit lambda$openAdInspector$5(final Activity r0, Boolean r1) {
        MobileAds.openAdInspector(r0, new com.yy.socialplatform.a(r0));
        return null;
    }

    private /* synthetic */ void lambda$preInitAdSdk$0() {
        m.l("SocialPlatformModuleLoader", "preInitAdSdk init AppOpenAdExecutor", new Object[0]);
    }

    private static /* synthetic */ Unit lambda$preInitAdSdk$1(Boolean r0) {
        GoogleAppOpenAdManager.a.s();
        return null;
    }

    private static /* synthetic */ Unit lambda$preInitAdSdk$2(Boolean r0) {
        GoogleAppOpenAdManager.a.s();
        return null;
    }

    private void openAdInspector(final Activity r3) {
        GoogleAdInitor r0 = GoogleAdInitor.a;
        r0.g(r3);
        r0.f(new f(r3));
    }

    private void preInitAdSdk(Activity r10) {
        int r0 = d1.l("flag_splash_ad_id", 0);
        int r2 = d1.l("splash_ad_platform_id", 0);
        long r6 = d1.n("flag_splash_ad_time", 0);
        m.l("SocialPlatformModuleLoader", "preInitAdSdk adId = " + r0 + ", platformId = " + r2 + ", time = " + r6, new Object[0]);
        if (r0 <= 0) goto L15;
        if ((System.currentTimeMillis() - r6) >= 86400000) goto L15;
        AppOpenAdExecutor.a.a(0, new com.yy.socialplatform.c(this));
        if (r2 != 31) goto L10;
        com.yy.socialplatform.platform.tiktok.ad.f.a.g(r10);
        return;
    L10:
        if (r2 != 6) goto L12;
        GoogleAdInitor r1 = GoogleAdInitor.a;
        r1.g(r10);
        Function1<? super Boolean, Unit> r11 = new d();
    L13:
        r1.f(r11);
        return;
    L12:
        r1 = GoogleAdInitor.a;
        r1.g(r10);
        com.yy.socialplatform.platform.tiktok.ad.f.a.g(r10);
        r11 = new e();
    L15:
        if (com.yy.appbase.account.b.n() <= 0) goto L17;
        doPreInit(r10);
        return;
    L17:
        z.i().p(com.yy.framework.core.e.q, this);
    }

    public void fbSdkInitialize(Application r4) {
    L8:
        e = move-exception;
        m.l("StartUpBridge", "Failed to auto initialize the Facebook SDK", new Object[]{e});
        return;
    L4:
        if (d1.g("key_set_fb_executor", true) == false) goto L6;
        com.facebook.w.Y(ThreadPoolManager.m().p(ExecutorTypeEnum.NORMAL_EXECUTOR.getType()));     // Catch: Exception -> L8
    L6:
        com.facebook.w.O(r4);     // Catch: Exception -> L8
    }

    @Override // com.yy.socialplatformbase.callback.o
    public r getThirdTrackHandler() {
        return new c(this);
    }

    @Override // com.yy.socialplatformbase.callback.o
    public void init(Activity r4, p r5) {
        m.l("SocialPlatformModuleLoader", "init", new Object[0]);
        sMainActivity = r4;
        com.yy.socialplatformbase.c.e(r4, new a(this));
        w.R(new b(this, r5));
        preInitAdSdk(r4);
        z.i().p(a0.F0, this);
    }

    @Override // com.yy.socialplatformbase.callback.o
    public void initAudienceNetwork() {
        com.yy.socialplatform.platform.facebook.g.a();
    }

    @Override // com.yy.socialplatformbase.callback.o
    public void isInAdsProcess(Application r1) {
        com.yy.socialplatform.platform.facebook.g.b(r1);
    }

    @Override // com.yy.framework.core.t
    public void notify(y r4) {
        int r5 = r4.a;
        if (r5 != com.yy.framework.core.e.q) goto L10;
        if (sMainActivity == null) goto L10;
        m.l("SocialPlatformModuleLoader", "login success", new Object[0]);
        if (com.yy.base.g.e == 1) goto L10;
        doPreInit(sMainActivity);
    L10:
        if (r5 != a0.F0) goto L13;
        openAdInspector(sMainActivity);
        return;
    }

    @Override // com.yy.socialplatformbase.callback.o
    public void onActivityCreate() {
        Iterator<com.yy.socialplatformbase.a> r0 = sPlatformAdapters.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.socialplatformbase.a r1 = r0.next();
        if (r1 == null) goto L4;
        r1.r();
        goto L4
    }

    @Override // com.yy.socialplatformbase.callback.o
    public void onActivityResult(int r3, int r4, Intent r5) {
        Iterator<com.yy.socialplatformbase.a> r0 = sPlatformAdapters.iterator();     // Catch: Exception -> L9
    L4:
        if (r0.hasNext() == false) goto L21;
        com.yy.socialplatformbase.a r1 = r0.next();     // Catch: Exception -> L9
        if (r1 == null) goto L4;
        r1.s(r3, r4, r5);     // Catch: Exception -> L9
        goto L4
    L21:
        return;
    L9:
        e = move-exception;
        m.e("PlatformAdapter", e);
        if (l.F() == true) goto L13;
        return;
    L13:
        throw e;
    }

    @Override // com.yy.socialplatformbase.callback.o
    public void onAppDestroy() {
        Iterator<com.yy.socialplatformbase.a> r0 = sPlatformAdapters.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.socialplatformbase.a r1 = r0.next();
        if (r1 == null) goto L4;
        r1.t();
        goto L4
    L8:
        sPlatformAdapters.clear();
        sMainActivity = null;
        sInterceptor = null;
    }

    @Override // com.yy.socialplatformbase.callback.o
    public void preInitSdk() {
        com.yy.socialplatform.utils.c.c(com.yy.base.g.b);
    }

    public void setInterceptor(com.yy.socialplatformbase.platform.b r3) {
        sInterceptor = r3;
        Iterator<com.yy.socialplatformbase.a> r4 = sPlatformAdapters.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        com.yy.socialplatformbase.a r0 = r4.next();
        if (r0 == null) goto L4;
        r0.z(sInterceptor);
        goto L4
    }
}
