package com.yy.hiyo.game.framework.loader;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hago.gamesdk.GameSDK;
import com.yy.hago.gamesdk.remotedebug.RemoteGameDebugService;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.game.base.GameMsgRegister;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.IGameDownloadInterface;
import com.yy.hiyo.game.base.helper.GameReportV1;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.framework.ComDepGameManagerPresenter;
import com.yy.hiyo.game.framework.GameDownloadPresenter;
import com.yy.hiyo.game.framework.bean.ScreenSafeBean;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.hiyo.game.framework.report.GameReport;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class WebGameLoader extends BaseGameLoader {

    @NotNull
    public static final a y = null;

    @Nullable
    private static com.yy.hago.gamesdk.remotedebug.a z;

    @NotNull
    private BaseGameLoader.b l;

    @NotNull
    private final c m;

    @NotNull
    private final t<Boolean> n;

    @NotNull
    private final t<Boolean> o;

    @Nullable
    private GameSDK p;

    @NotNull
    private final kotlin.j q;

    @NotNull
    private i r;

    @NotNull
    private final String s;
    private long t;

    @NotNull
    private final com.yy.hago.gamesdk.interfaces.a<String> u;
    private long v;

    @NotNull
    private final e w;

    @NotNull
    private final d x;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final void c(String r5, String r6) {
            String r0 = UriProvider.q1(com.yy.appbase.account.b.n());
            Intrinsics.checkNotNullExpressionValue(r0, "uidCountry");
            if (r0.length() <= 0) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == true) goto L8;
            return;
        L8:
            if (kotlin.text.h.S(r5, r0, true) == true) goto L10;
        L11:
            StatisContent r2 = new StatisContent();
            r2.h("act", "hagoperf");
            r2.h("perftype", "login_gamehost");
            r2.h("sfield", r0);
            r2.h("sfieldtwo", r5);
            r2.h("sfieldthree", r6);
            com.yy.yylite.commonbase.hiido.i.M(r2);
            return;
        L10:
            if (Intrinsics.c(r6, r0) == false) goto L11;
            return;
        L5:
            r1 = false;
            goto L6
        }

        public final void a() {
            if (WebGameLoader.bP() != null) goto L6;
            WebGameLoader.fP(new com.yy.hago.gamesdk.remotedebug.a());
            return;
        }

        @NotNull
        public final String b() {
            String r0 = UriProvider.A1();
            if (TextUtils.isEmpty(r0) == false) goto L9;
            StringBuilder r1 = new StringBuilder();
            r1.append("https://");
            r1.append("access-api-");
            if (com.yy.base.g.f == false) goto L7;
            String r2 = "test-";
        L8:
            r1.append(r2);
            r1.append(com.yy.appbase.account.b.w());
            r1.append(t1.k(".ihago.net"));
            String r3 = r1.toString();
        L10:
            Intrinsics.checkNotNullExpressionValue(r3, "apiHost");
            String r4 = com.yy.appbase.account.b.w();
            Intrinsics.checkNotNullExpressionValue(r4, "registerCountry()");
            c(r3, r4);
            Intrinsics.checkNotNullExpressionValue(r3, "apiHost");
            return r3;
        L7:
            r2 = "";
            goto L8
        L9:
            r3 = "https://" + r0;
            goto L10
        }

        public final void d() {
            if (WebGameLoader.bP() != null) goto L6;
            WebGameLoader.fP(new com.yy.hago.gamesdk.remotedebug.a());
            return;
        }
    }

    public static final class b implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ int a;
        final /* synthetic */ Ref$ObjectRef<String> b;
        final /* synthetic */ long c;

        b(int r1, Ref$ObjectRef<String> r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void a() {
            com.yy.socialplatformbase.callback.b.i(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@NotNull com.yy.socialplatformbase.data.a r5) {
            Intrinsics.checkNotNullParameter(r5, "adEntity");
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), p1.p("preCacheVideoAd success,adid:%d ", new Object[]{Integer.valueOf(this.a)}), new Object[0]);
            com.yy.yylite.commonbase.hiido.i.S("lianyun_pre_cache_ad/" + this.b.element, System.currentTimeMillis() - this.c, "0");
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r6, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r7, "error");
            com.yy.yylite.commonbase.hiido.i.S("lianyun_pre_cache_ad/" + this.b.element, System.currentTimeMillis() - this.c, String.valueOf(r6));
            com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), p1.p("preCacheVideoAd fail, code:%d, error:%s, adid:%d", new Object[]{Integer.valueOf(r6), r7, Integer.valueOf(this.a)}), new Object[0]);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    public static final class c implements com.yy.hago.gamesdk.interfaces.d {

        @NotNull
        private final com.yy.hiyo.game.framework.loader.d a;

        @Nullable
        private WeakReference<com.yy.hiyo.game.service.c> b;

        @NotNull
        private final a c;

        @NotNull
        private final b d;

        @NotNull
        private final C1832c e;

        public static final class a implements com.yy.hago.gamesdk.interfaces.b {
            a() {
            }

            @Override // com.yy.hago.gamesdk.interfaces.b
            public void a(@NotNull Runnable r2) {
                Intrinsics.checkNotNullParameter(r2, "runnable");
                u.q(r2);
            }

            @Override // com.yy.hago.gamesdk.interfaces.b
            public void b(@NotNull Runnable r2) {
                Intrinsics.checkNotNullParameter(r2, "runnable");
                u.Z(r2);
            }

            @Override // com.yy.hago.gamesdk.interfaces.b
            public void c(long r2, @NotNull Runnable r4) {
                Intrinsics.checkNotNullParameter(r4, "runnable");
                u.r(r4, r2);
            }
        }

        public static final class b implements com.yy.hago.gamesdk.interfaces.e {
            b() {
            }

            @Override // com.yy.hago.gamesdk.interfaces.e
            public void d(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
                Intrinsics.checkNotNullParameter(r3, "log");
                com.yy.base.logger.m.o();
            }

            @Override // com.yy.hago.gamesdk.interfaces.e
            public void e(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
                Intrinsics.checkNotNullParameter(r3, "log");
                com.yy.base.logger.m.d(r2, r3, new Object[0]);
            }

            @Override // com.yy.hago.gamesdk.interfaces.e
            public void i(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
                Intrinsics.checkNotNullParameter(r3, "log");
                com.yy.base.logger.m.l(r2, r3, new Object[0]);
            }

            @Override // com.yy.hago.gamesdk.interfaces.e
            public void v(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
                Intrinsics.checkNotNullParameter(r3, "log");
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.loader.WebGameLoader$c$c, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1832c implements com.yy.hago.gamesdk.interfaces.f {
            C1832c() {
            }

            @Override // com.yy.hago.gamesdk.interfaces.f
            public void a(@NotNull String r4, long r5, @NotNull String r7, @Nullable Map<String, ? extends Object> r8) {
                Intrinsics.checkNotNullParameter(r4, "uri");
                Intrinsics.checkNotNullParameter(r7, "returnCode");
                LinkedHashMap r0 = new LinkedHashMap();
                if (r8 == null) goto L8;
                Iterator<Map.Entry<String, ? extends Object>> r9 = r8.entrySet().iterator();
            L6:
                if (r9.hasNext() == false) goto L8;
                Map.Entry<String, ? extends Object> r1 = r9.next();
                r0.put(r1.getKey(), r1.getValue().toString());
            L8:
                com.yy.base.logger.m.l("IStatic", "reportEvent uri:" + r4 + ", time:" + r5 + ", returnCode:" + r7, new Object[0]);
                com.yy.yylite.commonbase.hiido.i.T(r4, r5, r7, r0);
            }
        }

        c() {
            this.a = new com.yy.hiyo.game.framework.loader.d(new com.yy.hiyo.game.framework.loader.c());
            this.c = new a();
            this.d = new b();
            this.e = new C1832c();
        }

        @Override // com.yy.hago.gamesdk.interfaces.d
        @NotNull
        public String a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "prefix");
            String r5 = com.yy.base.utils.filestorage.b.l().i(r4).getAbsolutePath();
            com.yy.base.logger.m.l("gamesdk", "getCacheDir path:" + r5, new Object[0]);
            Intrinsics.checkNotNullExpressionValue(r5, "path");
            return r5;
        }

        @Override // com.yy.hago.gamesdk.interfaces.d
        @Nullable
        public com.yy.hago.gamesdk.interfaces.f b() {
            return this.e;
        }

        @Override // com.yy.hago.gamesdk.interfaces.d
        @NotNull
        public com.yy.hago.gamesdk.interfaces.c c() {
            return this.a;
        }

        @Override // com.yy.hago.gamesdk.interfaces.d
        @NotNull
        public OkHttpClient d() {
            OkHttpClient r0 = com.yy.base.okhttp.g.x(com.yy.base.okhttp.g.r());
            Intrinsics.checkNotNullExpressionValue(r0, "getLegacyClient(GraceWrapper.getGrace())");
            return r0;
        }

        @Override // com.yy.hago.gamesdk.interfaces.d
        @Nullable
        public com.yy.hago.gamesdk.interfaces.e e() {
            return this.d;
        }

        @Override // com.yy.hago.gamesdk.interfaces.d
        public void f(@NotNull String r2, int r3, @NotNull Map<String, ? extends Object> r4) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r4, "msgObj");
            WeakReference<com.yy.hiyo.game.service.c> r0 = this.b;
            if (r0 == null) goto L8;
            com.yy.hiyo.game.service.c r1 = r0.get();
            if (r1 == null) goto L9;
            r1.F5(r2, r4, r3);
            return;
        L9:
            return;
        }

        @Override // com.yy.hago.gamesdk.interfaces.d
        @NotNull
        public String g() {
            return WebGameLoader.y.b();
        }

        @Override // com.yy.hago.gamesdk.interfaces.d
        @NotNull
        public Context getContext() {
            Context r0 = com.yy.base.g.b.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(r0, "sApplicationContext.applicationContext");
            return r0;
        }

        @Override // com.yy.hago.gamesdk.interfaces.d
        @Nullable
        public String getToken() {
            return CommonHttpHeader.getAuthToken();
        }

        @Override // com.yy.hago.gamesdk.interfaces.d
        @NotNull
        public com.yy.hago.gamesdk.interfaces.b h() {
            return this.c;
        }

        @NotNull
        public final com.yy.hiyo.game.framework.loader.d i() {
            return this.a;
        }

        public final void j(@Nullable com.yy.hiyo.game.service.c r2) {
            this.b = new WeakReference(r2);
        }
    }

    public static final class d implements com.yy.hiyo.game.service.m {
        final /* synthetic */ WebGameLoader a;

        d(WebGameLoader r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.m
        @NotNull
        public String[] a() {
            return new String[]{"hg.setDownloadedFileInCache"};
        }

        @Override // com.yy.hiyo.game.service.m
        public /* synthetic */ void b(String r1, Map r2, int r3) {
            com.yy.hiyo.game.service.l.b(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.game.service.m
        public int c(@Nullable String r1) {
            return -1;
        }

        @Override // com.yy.hiyo.game.service.m
        public void d(@Nullable String r2, @Nullable String r3, int r4, @Nullable Long r5) {
            GameSDK r0 = this.a.pP();
            if (r0 == null) goto L6;
            r0.y(r2, r3, r4, r5);
            return;
        }
    }

    public static final class e implements com.yy.hiyo.game.service.o {
        final /* synthetic */ WebGameLoader a;

        e(WebGameLoader r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.o
        @NotNull
        public String[] a() {
            return new String[]{"hg.apiHost", "hg.code", "hg.getSystemInfoSync", "hg.openid", "hg.gameId", "hg.download"};
        }

        @Override // com.yy.hiyo.game.service.o
        @Nullable
        public Object b(@NotNull String r2, @NotNull Map<String, ? extends Object> r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "type");
            Intrinsics.checkNotNullParameter(r3, "msgObj");
            GameSDK r0 = this.a.pP();
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.v(r2, r3, r4);
        }

        @Override // com.yy.hiyo.game.service.o
        public boolean c() {
            return true;
        }
    }

    public static final class f implements com.yy.hago.gamesdk.interfaces.a<String> {
        final /* synthetic */ WebGameLoader a;

        f(WebGameLoader r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(WebGameLoader r0, int r1) {
            b(r0, r1);
        }

        private static final void b(WebGameLoader r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            WebGameLoader.dP(r2).q(Boolean.FALSE);
            if (r3 != 0) goto L5;
        L7:
            com.yy.hiyo.game.framework.utils.d.b(r2.qP().d());
            return;
        L5:
            if (r3 == 1) goto L7;
        }

        public void c(@NotNull String r9) {
            Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
            this.a.QO(r9);
            if (d1.g("key_game_local_dev", false) == false) goto L7;
            String r10 = d1.o("key_game_local_dev_path");
            if (p1.G(r10) == false) goto L7;
            WebGameLoader r1 = this.a;
            Intrinsics.checkNotNullExpressionValue(r10, "tmpPath");
            r1.QO(r10);
        L7:
            GameReport.m(this.a.qP().e(), 0, System.currentTimeMillis() - WebGameLoader.eP(this.a), null, 4, null);
            GameInfo r11 = this.a.GO();
            boolean r2 = true;
            if (r11 != null) goto L10;
        L12:
            r2 = false;
        L13:
            if (r2 == true) goto L15;
            WebGameLoader r12 = this.a;
            r12.TO(r12.zO(r12.yO()));
        L15:
            WebGameLoader.dP(this.a).n(Boolean.TRUE);
            com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "preZip pkg success", new Object[0]);
            return;
        L10:
            if (r11.isSupportComden() != true) goto L12;
            goto L12
        }

        @Override // com.yy.hago.gamesdk.interfaces.a
        public void onError(final int r6, @Nullable String r7) {
            com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "pre load game error!! code:%d,msg:%s", new Object[]{Integer.valueOf(r6), r7});
            if (com.yy.base.utils.g.e() == false) goto L13;
            com.yy.hiyo.game.service.bean.j r0 = this.a.qP().d();
            if (r0 == null) goto L9;
            GameInfo r1 = r0.getGameInfo();
            if (r1 == null) goto L9;
            String r2 = r1.gid;
        L10:
            if (r2 != null) goto L12;
            r2 = "";
        L12:
            com.yy.appbase.ui.toast.h.d("游戏" + r2 + "解压失败!!!", 1, false);
        L9:
            r2 = null;
        L13:
            this.a.qP().e().l(r6, System.currentTimeMillis() - WebGameLoader.eP(this.a), "unzip_" + r6 + '_' + r7);
            final WebGameLoader r8 = this.a;
            u.W(new o(r8, r6));
        }

        @Override // com.yy.hago.gamesdk.interfaces.a
        public /* bridge */ /* synthetic */ void onSuccess(String r1) {
            c(r1);
        }
    }

    public static final class g implements com.yy.hago.gamesdk.interfaces.a<com.yy.hago.gamesdk.api.c> {
        final /* synthetic */ WebGameLoader a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;

        g(WebGameLoader r1, String r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@NotNull com.yy.hago.gamesdk.api.c r8) {
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "requestToken onSuccess", new Object[0]);
            String.valueOf(System.currentTimeMillis() - this.a.rP());
            this.a.uP().n(0);
            GameReportV1.Companion.reportToken(this.b, "0");
            GameReport.i(this.a.qP().e(), 0, System.currentTimeMillis() - this.c, null, 4, null);
            WebGameLoader.cP(this.a).n(Boolean.TRUE);
        }

        @Override // com.yy.hago.gamesdk.interfaces.a
        public void onError(int r7, @Nullable String r8) {
            com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "requestToken error!! code:%d, msg:%s", new Object[]{Integer.valueOf(r7), r8});
            GameReport r0 = this.a.qP().e();
            long r1 = System.currentTimeMillis() - this.c;
            String r9 = p1.o("requestGameToken_" + r7 + '_' + r8, new Object[0]);
            Intrinsics.checkNotNullExpressionValue(r9, "format(\"requestGameToken_${code}_$msg\")");
            r0.h(r7, r1, r9);
            this.a.uP().n(r7);
            GameReportV1.Companion.reportToken(this.b, String.valueOf(r7));
            WebGameLoader.cP(this.a).n(Boolean.FALSE);
        }

        @Override // com.yy.hago.gamesdk.interfaces.a
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hago.gamesdk.api.c r1) {
            a(r1);
        }
    }

    static {
        y = new a(null);
    }

    public WebGameLoader(@NotNull com.yy.framework.core.m r2, @NotNull BaseGameLoader.b r3) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "iGameloaderCallback");
        super(r2);
        this.l = r3;
        this.m = new c();
        this.n = new t();
        this.o = new t();
        this.q = kotlin.k.b(WebGameLoader$gameMsgRegister$2.INSTANCE);
        this.r = new i();
        this.s = "WebGameLoader";
        this.u = new f(this);
        this.w = new e(this);
        this.x = new d(this);
    }

    private final void AP() {
        com.yy.hiyo.game.service.bean.j r0 = this.l.d();
        if (r0 == null) goto L7;
        GameInfo r1 = r0.getGameInfo();
        if (r1 == null) goto L7;
        String r2 = r1.gid;
    L8:
        if (r2 != null) goto L10;
        r2 = "";
    L10:
        long r3 = System.currentTimeMillis();
        com.yy.base.logger.m.l(this.s, "requestToken", new Object[0]);
        if (r0 == null) goto L16;
        i r4 = this.r;
        String r5 = r0.getGameInfo().getModulerVer();
        Intrinsics.checkNotNullExpressionValue(r5, "it.gameInfo.modulerVer");
        r4.m(r2, r5);
        GameSDK r6 = this.p;
        if (r6 == null) goto L17;
        r6.A(new g(this, r2, r3));
        return;
    L17:
        return;
    L16:
        return;
    L7:
        r2 = null;
        goto L8
    }

    public static /* synthetic */ void VO(WebGameLoader r0, Boolean r1) {
        lP(r0, r1);
    }

    public static /* synthetic */ void WO(WebGameLoader r0, Integer r1) {
        iP(r0, r1);
    }

    public static /* synthetic */ void XO(WebGameLoader r0, Integer r1) {
        kP(r0, r1);
    }

    public static /* synthetic */ void YO(Function1 r0, Object r1) {
        jP(r0, r1);
    }

    public static /* synthetic */ void ZO(WebGameLoader r0, Boolean r1) {
        hP(r0, r1);
    }

    public static final /* synthetic */ void aP(WebGameLoader r0) {
        r0.mP();
    }

    public static final /* synthetic */ com.yy.hago.gamesdk.remotedebug.a bP() {
        return z;
    }

    public static final /* synthetic */ t cP(WebGameLoader r0) {
        return r0.n;
    }

    public static final /* synthetic */ t dP(WebGameLoader r0) {
        return r0.o;
    }

    public static final /* synthetic */ long eP(WebGameLoader r2) {
        return r2.v;
    }

    public static final /* synthetic */ void fP(com.yy.hago.gamesdk.remotedebug.a r0) {
        z = r0;
    }

    private final void gP() {
        boolean r1 = false;
        com.yy.base.logger.m.l(this.s, "bindInit", new Object[0]);
        this.n.j(this, new j(this));
        GameDownloadPresenter r0 = FO();
        if (r0 == null) goto L7;
        t<Integer> r2 = r0.l();
        if (r2 == null) goto L7;
        r2.j(this, new k(this));
    L7:
        GameInfo r3 = GO();
        if (r3 == null) goto L10;
        List<String> r4 = r3.getComDependGids();
    L11:
        if (r4 != null) goto L13;
    L14:
        r1 = true;
    L15:
        if (r1 == true) goto L21;
        ComDepGameManagerPresenter r5 = EO();
        if (r5 == null) goto L21;
        r<Integer> r6 = r5.m();
        if (r6 == null) goto L21;
        final Function1<Integer, Unit> r7 = new WebGameLoader$bindInit$3(this);
        r6.j(this, new l(r7));
    L21:
        GameDownloadPresenter r8 = FO();
        if (r8 == null) goto L26;
        t<Integer> r9 = r8.o();
        if (r9 == null) goto L26;
        r9.j(this, new m(this));
    L26:
        this.o.j(this, new n(this));
        return;
    L13:
        if (r4.isEmpty() == false) goto L15;
    L10:
        r4 = null;
        goto L11
    }

    private static final void hP(WebGameLoader r3, Boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        if (r4.booleanValue() == false) goto L5;
        r3.mP();
        return;
    L5:
        BaseGameLoader.OO(r3, 1002, 0, 2, null);
        r3.LO().q(-1);
    }

    private static final void iP(WebGameLoader r3, Integer r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L9;
        if (r4.intValue() != 2) goto L9;
        r3.mP();
        r3.vP();
        return;
    L9:
        if (r4 != null) goto L12;
        return;
    L12:
        if (r4.intValue() != 3) goto L16;
        BaseGameLoader.OO(r3, 1001, 0, 2, null);
        r3.LO().n(-1);
        return;
    }

    private static final void jP(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void kP(WebGameLoader r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.intValue() != 1) goto L9;
        r1.l.c(1);
        return;
    }

    private static final void lP(WebGameLoader r3, Boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        if (r4.booleanValue() == false) goto L5;
        r3.mP();
        return;
    L5:
        r3.LO().q(-1);
        BaseGameLoader.OO(r3, 1003, 0, 2, null);
    }

    private final void mP() {
        com.yy.base.logger.m.l(this.s, "checkIsInitSuccess", new Object[0]);
        Boolean r0 = this.n.f();
        Boolean r2 = Boolean.TRUE;
        if (Intrinsics.c(r0, r2) == false) goto L45;
        GameDownloadPresenter r1 = FO();
        if (r1 == null) goto L14;
        t<Integer> r3 = r1.l();
        if (r3 == null) goto L14;
        Integer r4 = r3.f();
        if (r4 == null) goto L14;
        if (r4.intValue() != 2) goto L14;
        boolean r5 = true;
    L15:
        if (r5 == true) goto L17;
        return;
    L17:
        if (Intrinsics.c(this.o.f(), r2) == false) goto L47;
        com.yy.base.logger.m.l(this.s, "checkIsInitSuccess completed main pkg", new Object[0]);
        GameInfo r6 = GO();
        if (r6 == null) goto L21;
        List<String> r7 = r6.getComDependGids();
    L22:
        if (r7 != null) goto L24;
    L27:
        boolean r8 = true;
    L28:
        if (r8 == true) goto L42;
        com.yy.base.logger.m.l(this.s, "checkIsInitSuccess has com pkg", new Object[0]);
        ComDepGameManagerPresenter r9 = EO();
        if (r9 == null) goto L39;
        r<Integer> r10 = r9.m();
        if (r10 == null) goto L39;
        Integer r11 = r10.f();
        if (r11 == null) goto L39;
        if (r11.intValue() != 1) goto L39;
        boolean r12 = true;
    L40:
        if (r12 == false) goto L48;
        com.yy.base.logger.m.l(this.s, "checkIsInitSuccess completed com pkg", new Object[0]);
    L43:
        LO().q(1);
        return;
    L48:
        return;
    L39:
        r12 = false;
        goto L40
    L42:
        com.yy.base.logger.m.l(this.s, "checkIsInitSuccess has not com pkg", new Object[0]);
        goto L43
    L24:
        if (r7.isEmpty() == true) goto L27;
        r8 = false;
        goto L28
    L21:
        r7 = null;
        goto L22
    L47:
        return;
    L14:
        r5 = false;
        goto L15
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void nP(int r7) {
        long r1 = System.currentTimeMillis();
        if (((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).z6(r7) == false) goto L5;
        return;
    L5:
        if (((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).Pm(r7) == false) goto L15;
        Ref$ObjectRef r3 = new Ref$ObjectRef();
        com.yy.hiyo.game.service.bean.j r4 = this.l.d();
        if (r4 == null) goto L11;
        GameInfo r5 = r4.getGameInfo();
        if (r5 == null) goto L11;
        T r6 = r5.gid;
    L12:
        r3.element = r6;
        ((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).el(r7, AdvertiseType.motivation.getValue(), new b(r7, r3, r1));
        return;
    L11:
        r6 = 0;
        goto L12
    }

    private final GameMsgRegister oP() {
        return (GameMsgRegister) this.q.getValue();
    }

    private final void vP() {
        this.v = System.currentTimeMillis();
        com.yy.hiyo.game.service.bean.j r0 = this.l.d();
        if (r0 == null) goto L5;
        GameInfo r1 = r0.getGameInfo();
    L6:
        if (r1 != null) goto L8;
        String r2 = "";
    L9:
        String r4 = r2;
        if (r1 == null) goto L16;
        GameVersion r3 = GameVersion.a;
        String r5 = r1.gid;
        Intrinsics.checkNotNullExpressionValue(r5, "gInfo.gid");
        if (TextUtils.isEmpty(r3.H(r5)) == false) goto L14;
        String r6 = r1.getModulerVer();
        Intrinsics.checkNotNullExpressionValue(r6, "gInfo.modulerVer");
    L15:
        boolean r7 = r1.isUnityGame();
    L17:
        GameSDK r8 = this.p;
        if (r8 == null) goto L21;
        Context r9 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r9, "mContext");
        Intrinsics.checkNotNullExpressionValue(r4, "zipPath");
        r8.z(r9, r4, p1.V(r6), this.u, r7);
        return;
    L21:
        return;
    L14:
        String r10 = r1.gid;
        Intrinsics.checkNotNullExpressionValue(r10, "gInfo.gid");
        r6 = r3.H(r10);
        goto L15
    L16:
        r6 = "0";
        r7 = false;
        goto L17
    L8:
        r2 = com.yy.hiyo.game.framework.download.j.h(r1);
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    private final void wP() {
        com.yy.hiyo.game.service.bean.j r0 = this.l.d();
        this.r.l(this.p);
        i r1 = this.r;
        if (r0 == null) goto L5;
        GameInfo r2 = r0.getGameInfo();
    L6:
        r1.k(r2);
        this.r.f("https://open-api.olaparty.com");
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void yP(String r22, String r23) {
        this.p = new GameSDK();
        xP();
        this.t = System.currentTimeMillis();
        this.m.j(this.l.b());
        this.l.b().mF(this.w);
        this.l.b().ft(this.x);
        com.yy.hiyo.game.service.bean.j r1 = this.l.d();
        if (r1 == null) goto L5;
        GameInfo r2 = r1.getGameInfo();
    L6:
        if (r2 != null) goto L9;
        LO().q(-1);
        return;
    L9:
        String r3 = r2.getModulerUrl();
        Intrinsics.checkNotNullExpressionValue(r3, "gInfo.modulerUrl");
        String r8 = KO(r3);
        this.l.a().e(r8);
        UserInfoKS r4 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r4, "getService(\n            …ntUtil.getUid()\n        )");
        String r5 = com.yy.hiyo.game.framework.engine.b.d(r2);
        String r10 = r4.nick;
        Intrinsics.checkNotNullExpressionValue(r10, "userInfoKS.nick");
        String r11 = r4.avatar;
        Intrinsics.checkNotNullExpressionValue(r11, "userInfoKS.avatar");
        com.yy.hago.gamesdk.bean.e r20 = new com.yy.hago.gamesdk.bean.e(r10, r11, r4.sex, "", "", "", r5, r4.uid);
        FragmentActivity r6 = getEnvironment().getActivity();
        Intrinsics.checkNotNullExpressionValue(r6, "environment.activity");
        String r7 = com.yy.appbase.account.b.w();
        Intrinsics.checkNotNullExpressionValue(r7, "registerCountry()");
        com.yy.hago.gamesdk.bean.d r12 = new com.yy.hago.gamesdk.bean.d(r6, r5, r7, com.yy.appbase.envsetting.a.j().h().name());
        int r9 = p1.N(r2.getModulerVer());
        if (com.yy.base.g.f == true) goto L12;
    L14:
        com.yy.base.logger.m.l(this.s, "resourceUrl:%s, apiHost:%s, pkUrl:%s, roomId:%s ", new Object[]{r8, y.b(), r22, r23});
        String r13 = "";
        if ((this.l.d() instanceof IndieGamePlayContext) == false) goto L20;
        com.yy.hiyo.game.service.bean.j r14 = this.l.d();
        Intrinsics.f(r14, "null cannot be cast to non-null type com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext");
        String r15 = ((IndieGamePlayContext) r14).getPayload();
        if (r15 != null) goto L19;
        r15 = "";
    L19:
        String r17 = r15;
    L21:
        JSONObject r16 = sP(this.l.getActivity(), r2.getScreenDire());
        LinkedHashMap r18 = new LinkedHashMap();
        r18.put("screenSafe", r16);
        r18.put("hagoVersion", Integer.valueOf(p1.N(CommonHttpHeader.getHagoAppVer())));
        if ((this.l.d() instanceof com.yy.hiyo.game.service.bean.n) == false) goto L28;
        com.yy.hiyo.game.service.bean.j r19 = this.l.d();
        Intrinsics.f(r19, "null cannot be cast to non-null type com.yy.hiyo.game.service.bean.OpenGameContext");
        String r21 = ((com.yy.hiyo.game.service.bean.n) r19).d;
        if (r21 == null) goto L27;
        r13 = r21;
    L27:
        r18.put("sceneId", r13);
    L28:
        String r24 = r2.getGid();
        Intrinsics.checkNotNullExpressionValue(r24, "gInfo.getGid()");
        String r25 = com.yy.hiyo.game.framework.engine.b.e(r2);
        com.yy.hago.gamesdk.remotedebug.a r110 = z;
        Context r26 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r26, "mContext");
        com.yy.hago.gamesdk.bean.c r27 = new com.yy.hago.gamesdk.bean.c(r24, r9, r25, r8, r20, r12, r110, r26, r23, r22, null, Uri.encode(x1.t(75, false), "?=%"), r17, oP().getCreateObjectByPass(), kotlin.collections.r.A0(oP().getFunctionByPass(), kotlin.collections.r.U0(oP().getFunctionByPassSet())), r18);
        GameSDK r28 = this.p;
        if (r28 == null) goto L32;
        r28.x(r27);
        return;
    L32:
        return;
    L20:
        r17 = "";
        goto L21
    L12:
        if (RemoteGameDebugService.k.f(r2.gid) == false) goto L14;
        int r29 = (int) System.currentTimeMillis();
        com.yy.base.logger.m.l(this.s, "RemoteGameDebugger increase version number %d %s", new Object[]{Integer.valueOf(r29), r8});
        r9 = r29;
        goto L14
    L5:
        r2 = null;
        goto L6
    }

    private final void zP() {
        GameSDK r0 = this.p;     // Catch: NullPointerException -> L11
        if (r0 == null) goto L5;
        List<Integer> r1 = r0.q();     // Catch: NullPointerException -> L11
    L6:
        Intrinsics.e(r1);     // Catch: NullPointerException -> L11
        Iterator<Integer> r2 = r1.iterator();     // Catch: NullPointerException -> L11
    L7:
        if (r2.hasNext() == false) goto L17;
        nP(r2.next().intValue());     // Catch: NullPointerException -> L11
        goto L7
    L17:
        return;
    L5:
        r1 = null;
    L11:
        e = move-exception;
        com.yy.base.logger.m.e(this.s, e);
    }

    @Override // com.yy.hiyo.game.framework.loader.e
    @NotNull
    public i Ao() {
        return this.r;
    }

    @Override // com.yy.hiyo.game.framework.loader.BaseGameLoader
    public void MO(@Nullable String r2, @Nullable String r3, @NotNull GameInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        yP(r2, r3);
        super.MO(r2, r3, r4);
        AP();
        wP();
        gP();
    }

    @Override // com.yy.hiyo.game.framework.loader.BaseGameLoader
    public void PO(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        if (this.p == null) goto L13;
        com.yy.hiyo.game.service.bean.j r0 = this.l.d();
        if (r0 == null) goto L7;
        GameInfo r1 = r0.getGameInfo();
    L8:
        if (r1 == null) goto L14;
        GameSDK r4 = this.p;
        if (r4 == null) goto L15;
        r4.m(r2, r3);
        return;
    L15:
        return;
    L14:
        return;
    L7:
        r1 = null;
        goto L8
    }

    @Override // com.yy.hiyo.game.framework.loader.BaseGameLoader
    public void UO(@Nullable IGameDownloadInterface r3) {
        com.yy.hago.gamesdk.interfaces.c r0 = this.m.i().c();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.game.framework.loader.GameFileFunction");
        ((com.yy.hiyo.game.framework.loader.c) r0).e(r3);
    }

    @Override // com.yy.hiyo.game.framework.loader.e
    @Nullable
    public String co(long r4) {
        if (r4 != 0) goto L6;
        zP();
    L6:
        return this.r.d((int) r4);
    }

    @Nullable
    public final GameSDK pP() {
        return this.p;
    }

    @NotNull
    public final BaseGameLoader.b qP() {
        return this.l;
    }

    public final long rP() {
        return this.t;
    }

    @NotNull
    public JSONObject sP(@Nullable Context r5, int r6) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        ScreenSafeBean r1 = new ScreenSafeBean();
        if (a1.f().n(getActivity()) == false) goto L5;
    L6:
        int r7 = SystemUtils.m(r5);
        if (r6 != 2) goto L9;
        r1.setLeft(r7);
    L10:
        r0.put("top", r1.getTop());
        r0.put("left", r1.getLeft());
        r0.put("bottom", r1.getBottom());
        r0.put("right", r1.getRight());
        Intrinsics.checkNotNullExpressionValue(r0, "safeAreaInsetData");
        return r0;
    L9:
        r1.setTop(r7);
        goto L10
    L5:
        if (StatusBarManager.INSTANCE.isStatusBarVisible(getActivity()) == false) goto L10;
        goto L6
    }

    @NotNull
    public final String tP() {
        return this.s;
    }

    @Override // com.yy.hiyo.game.framework.loader.BaseGameLoader
    public void uO(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "path");
        GameSDK r0 = this.p;
        if (r0 == null) goto L6;
        r0.j(r2, r3);
        return;
    }

    @NotNull
    public final i uP() {
        return this.r;
    }

    @Override // com.yy.hiyo.game.framework.loader.e
    public boolean vC() {
        GameSDK r0 = this.p;
        if (r0 == null) goto L9;
        com.yy.hago.gamesdk.statics.a r1 = r0.s();
        if (r1 == null) goto L9;
        if (r1.g() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.game.framework.loader.BaseGameLoader
    public void wO() {
        super.wO();
        this.l.b().rp(this.w);
        this.l.b().Vv(this.x);
    }

    public final void xP() {
        GameSDK r0 = this.p;
        if (r0 == null) goto L6;
        r0.w(com.yy.base.g.f, this.m);
        return;
    }
}
