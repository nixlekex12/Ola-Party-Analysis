package com.yy.hiyo.game.framework.module.ads;

import android.content.DialogInterface;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.core.base.BaseGamePresenter;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.wallet.base.h;
import com.yy.socialplatformbase.data.AdvertiseType;
import com.yy.yylite.commonbase.hiido.i;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RewardAdPresent extends BaseGamePresenter {

    @NotNull
    private final String i;

    @Nullable
    private m0 j;

    public final class ShowRewardHandler implements IGameCallAppHandler {
        final /* synthetic */ RewardAdPresent a;

        public static final class a extends u.i {
            final /* synthetic */ RewardAdPresent a;

            a(RewardAdPresent r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if ((getArg() instanceof Boolean) == false) goto L8;
                Object r0 = getArg();
                Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) r0).booleanValue() == false) goto L9;
                RewardAdPresent.tf(this.a);
                return;
            L9:
                return;
            }
        }

        public static final class b extends com.yy.hiyo.game.framework.module.ads.a {
            final /* synthetic */ int b;
            final /* synthetic */ RewardAdPresent c;
            final /* synthetic */ ShowRewardHandler d;
            final /* synthetic */ Function2<Integer, String, Unit> e;
            final /* synthetic */ n<Integer, String, AppNotifyGameDefine, Unit> f;

            /* JADX WARN: Multi-variable type inference failed */
            b(int r1, RewardAdPresent r2, ShowRewardHandler r3, Function2<? super Integer, ? super String, Unit> r4, n<? super Integer, ? super String, ? super AppNotifyGameDefine, Unit> r5, j r6) {
                this.b = r1;
                this.c = r2;
                this.d = r3;
                this.e = r4;
                this.f = r5;
                super(r6);
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void n(@NotNull com.yy.socialplatformbase.data.a r5) {
                Intrinsics.checkNotNullParameter(r5, "adEntity");
                m.l(RewardAdPresent.rf(this.c), p1.p("cache video ad success,adid:%d", new Object[]{Integer.valueOf(this.b)}), new Object[0]);
                ShowRewardHandler.c(this.d, this.b, this.e, this.f, false);
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void onError(int r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r4, "error");
                if (r3 != 0) goto L5;
                r3 = 200000;
            L5:
                String r5 = p1.p("cache video ad fail!!!,code:%d, error:%s, adid:%d", new Object[]{Integer.valueOf(r3), r4, Integer.valueOf(this.b)});
                m.d(RewardAdPresent.rf(this.c), r5, new Object[0]);
                Function2<Integer, String, Unit> r6 = this.e;
                Intrinsics.checkNotNullExpressionValue(r5, "tips");
                r6.invoke(-1, r5);
            }
        }

        public static final class c extends com.yy.hiyo.game.framework.module.ads.a {
            final /* synthetic */ Ref$BooleanRef b;
            final /* synthetic */ RewardAdPresent c;
            final /* synthetic */ int d;
            final /* synthetic */ Function2<Integer, String, Unit> e;
            final /* synthetic */ n<Integer, String, AppNotifyGameDefine, Unit> f;
            final /* synthetic */ boolean g;

            /* JADX WARN: Multi-variable type inference failed */
            c(Ref$BooleanRef r1, RewardAdPresent r2, int r3, Function2<? super Integer, ? super String, Unit> r4, n<? super Integer, ? super String, ? super AppNotifyGameDefine, Unit> r5, boolean r6, j r7) {
                this.b = r1;
                this.c = r2;
                this.d = r3;
                this.e = r4;
                this.f = r5;
                this.g = r6;
                super(r7);
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void n(@Nullable com.yy.socialplatformbase.data.a r5) {
                Ref$BooleanRef r6 = this.b;
                if (r6.element == true) goto L6;
                r6.element = true;
                this.c.zf(this.d, this.e, this.f, this.g);
                return;
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void onError(int r4, @Nullable String r5) {
                Ref$BooleanRef r6 = this.b;
                if (r6.element == true) goto L6;
                r6.element = true;
                this.c.zf(this.d, this.e, this.f, this.g);
                return;
            }
        }

        public ShowRewardHandler(RewardAdPresent r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(ShowRewardHandler r0, int r1, Function0 r2, RewardAdPresent r3, String r4, Function1 r5, IComGameCallAppCallBack r6) {
            e(r0, r1, r2, r3, r4, r5, r6);
        }

        public static /* synthetic */ void b(Object r0, ShowRewardHandler r1, Function0 r2, RewardAdPresent r3, IComGameCallAppCallBack r4) {
            d(r0, r1, r2, r3, r4);
        }

        public static final /* synthetic */ void c(ShowRewardHandler r0, int r1, Function2 r2, n r3, boolean r4) {
            r0.f(r1, r2, r3, r4);
        }

        private static final void d(Object r9, final ShowRewardHandler r10, final Function0 r11, final RewardAdPresent r12, final IComGameCallAppCallBack r13) {
            Intrinsics.checkNotNullParameter(r10, "this$0");
            Intrinsics.checkNotNullParameter(r11, "$hideLoading");
            Intrinsics.checkNotNullParameter(r12, "this$1");
            Intrinsics.checkNotNullParameter(r13, "$callback");
            JSONObject r0 = new JSONObject((String) r9);
            final String r6 = r0.optString("gid");
            final int r3 = r0.optInt("localAdId");
            final RewardAdPresent$ShowRewardHandler$callApp$1$transLuaCode$1 r7 = RewardAdPresent$ShowRewardHandler$callApp$1$transLuaCode$1.INSTANCE;
            u.W(new g(r10, r3, r11, r12, r6, r7, r13));
        }

        private static final void e(ShowRewardHandler r9, final int r10, final Function0 r11, final RewardAdPresent r12, final String r13, final Function1 r14, final IComGameCallAppCallBack r15) {
            Intrinsics.checkNotNullParameter(r9, "this$0");
            Intrinsics.checkNotNullParameter(r11, "$hideLoading");
            Intrinsics.checkNotNullParameter(r12, "this$1");
            Intrinsics.checkNotNullParameter(r14, "$transLuaCode");
            Intrinsics.checkNotNullParameter(r15, "$callback");
            g(r9, r10, new RewardAdPresent$ShowRewardHandler$callApp$1$1$1(r11, r12, r13, r10, r14, r15), new RewardAdPresent$ShowRewardHandler$callApp$1$1$2(r11, r12, r13, r10, r14, r15), false, 8, null);
        }

        private final void f(int r17, Function2<? super Integer, ? super String, Unit> r18, n<? super Integer, ? super String, ? super AppNotifyGameDefine, Unit> r19, boolean r20) {
            m.l(RewardAdPresent.rf(this.a), "show reward video ad params:%s", new Object[]{Integer.valueOf(r17)});
            if (r17 != (-1)) goto L5;
            r18.invoke(-1, "ad id not valid,adid:" + r17);
            return;
        L5:
            if (((h) ServiceManagerProxy.getService(h.class)).z6(r17) == true) goto L7;
            ((h) ServiceManagerProxy.getService(h.class)).el(r17, AdvertiseType.motivation.getValue(), new b(r17, this.a, this, r18, r19, this.a.Ze()));
            return;
        L7:
            Ref$BooleanRef r9 = new Ref$BooleanRef();
            if (r20 == false) goto L10;
            ((h) ServiceManagerProxy.getService(h.class)).G6(r17, AdvertiseType.motivation.getValue(), true, new c(r9, this.a, r17, r18, r19, r20, this.a.Ze()));
            return;
        L10:
            this.a.zf(r17, r18, r19, r20);
        }

        static /* synthetic */ void g(ShowRewardHandler r0, int r1, Function2 r2, n r3, boolean r4, int r5, Object r6) {
            if ((r5 & 8) == 0) goto L5;
            r4 = true;
        L5:
            r0.f(r1, r2, r3, r4);
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public <E> void callApp(final E r14, @NotNull final IComGameCallAppCallBack r15) {
            Intrinsics.checkNotNullParameter(r15, "callback");
            final a r0 = new a(this.a);
            r0.setArg(Boolean.TRUE);
            final RewardAdPresent r1 = this.a;
            final Function0<Unit> r5 = new RewardAdPresent$ShowRewardHandler$callApp$hideLoading$1(r0, r1);
            if ((r14 instanceof String) == false) goto L6;
            final RewardAdPresent r6 = this.a;
            u.q(new f(r14, this, r5, r6, r15));
        L12:
            u.X(r0, 50);
            return;
        L6:
            if ((r14 instanceof Map) == false) goto L12;
            Object r16 = ((Map) r14).get("adUnitId");
            if ((r16 instanceof Long) == false) goto L10;
            int r7 = (int) ((Number) r16).longValue();
        L11:
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028437").p("ad_type_id", String.valueOf(r7)).p("function_id", "ad_rewarded_start"));
            g(this, r7, new RewardAdPresent$ShowRewardHandler$callApp$2(r5, r15), new RewardAdPresent$ShowRewardHandler$callApp$3(r5, r15), false, 8, null);
            goto L12
        L10:
            r7 = -1;
            goto L11
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public CocosProxyType getEvent() {
            return CocosProxyType.showAd;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public CocosProxyType getEventCallback() {
            return CocosProxyType.showAdCallback;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public int getPriority() {
            return IGameCallAppHandler.DefaultImpls.getPriority(this);
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public String getType() {
            return "hg.rewardedVideoAd.show";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public String getTypeCallback() {
            return "hg.rewardedVideoAd.show";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public boolean isBypass() {
            return IGameCallAppHandler.DefaultImpls.isBypass(this);
        }
    }

    public final class a implements IGameCallAppHandler {
        final /* synthetic */ RewardAdPresent a;

        public a(RewardAdPresent r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public <E> void callApp(E r4, @NotNull IComGameCallAppCallBack r5) {
            Intrinsics.checkNotNullParameter(r5, "callback");
            if ((r4 instanceof String) == false) goto L6;
            JSONObject r0 = new JSONObject((String) r4);
            String r1 = r0.optString("gid");
            int r2 = r0.optInt("localAdId");
            RewardAdPresent r3 = this.a;
            Intrinsics.checkNotNullExpressionValue(r1, "gid");
            RewardAdPresent.mf(r3, r2, r1, r5);
            return;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public CocosProxyType getEvent() {
            return CocosProxyType.checkAdCache;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public CocosProxyType getEventCallback() {
            return CocosProxyType.checkAdCacheCallback;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public int getPriority() {
            return IGameCallAppHandler.DefaultImpls.getPriority(this);
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public String getType() {
            return "";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public String getTypeCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public boolean isBypass() {
            return IGameCallAppHandler.DefaultImpls.isBypass(this);
        }
    }

    public final class b implements IGameCallAppHandler {
        final /* synthetic */ RewardAdPresent a;

        public b(RewardAdPresent r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r3, "callback");
            if ((r2 instanceof String) == false) goto L6;
            JSONObject r4 = new JSONObject((String) r2);
            r4.optString("gid");
            int r5 = r4.optInt("localAdId");
            RewardAdPresent.sf(this.a, r5);
            return;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public CocosProxyType getEvent() {
            return CocosProxyType.requestAd;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEventCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public int getPriority() {
            return IGameCallAppHandler.DefaultImpls.getPriority(this);
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public String getType() {
            return "";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public String getTypeCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public boolean isBypass() {
            return IGameCallAppHandler.DefaultImpls.isBypass(this);
        }
    }

    public static final class c implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ int a;
        final /* synthetic */ RewardAdPresent b;

        c(int r1, RewardAdPresent r2) {
            this.a = r1;
            this.b = r2;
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
        public void n(@NotNull com.yy.socialplatformbase.data.a r3) {
            Intrinsics.checkNotNullParameter(r3, "adEntity");
            m.l(RewardAdPresent.rf(this.b), p1.p("preCacheVideoAd success,adid:%d ", new Object[]{Integer.valueOf(this.a)}), new Object[0]);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "error");
            m.d(RewardAdPresent.rf(this.b), p1.p("preCacheVideoAd fail, code:%d, error:%s, adid:%d", new Object[]{Integer.valueOf(r3), r4, Integer.valueOf(this.a)}), new Object[0]);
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

    public static final class d extends com.yy.hiyo.game.framework.module.ads.a {
        final /* synthetic */ RewardAdPresent b;
        final /* synthetic */ Ref$BooleanRef c;
        final /* synthetic */ int d;
        final /* synthetic */ Function2<Integer, String, Unit> e;
        final /* synthetic */ n<Integer, String, AppNotifyGameDefine, Unit> f;

        /* JADX WARN: Multi-variable type inference failed */
        d(RewardAdPresent r1, Ref$BooleanRef r2, int r3, Function2<? super Integer, ? super String, Unit> r4, n<? super Integer, ? super String, ? super AppNotifyGameDefine, Unit> r5, j r6) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
            this.f = r5;
            super(r6);
        }

        @Override // com.yy.hiyo.game.framework.module.ads.a, com.yy.socialplatformbase.callback.c
        public void h() {
            m.l(RewardAdPresent.rf(this.b), "load cache video ad onLoggingImpression,adid:%d, " + this.c.element, new Object[]{Integer.valueOf(this.d)});
            if (this.c.element == false) goto L5;
            return;
        L5:
            this.e.invoke(0, "");
            this.c.element = true;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@NotNull com.yy.socialplatformbase.data.a r6) {
            Intrinsics.checkNotNullParameter(r6, "adEntity");
            m.l(RewardAdPresent.rf(this.b), "load cache video ad success,adid:%d, " + this.c.element, new Object[]{Integer.valueOf(this.d)});
            if (this.c.element == false) goto L5;
            return;
        L5:
            this.e.invoke(0, "");
            this.c.element = true;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "error");
            String r7 = p1.p("load cache video ad fail!!!,code:%d, error:%s , adid:%d, " + this.c.element, new Object[]{Integer.valueOf(r5), r6, Integer.valueOf(this.d)});
            m.d(RewardAdPresent.rf(this.b), r7, new Object[0]);
            if (this.c.element == false) goto L5;
            return;
        L5:
            Function2<Integer, String, Unit> r0 = this.e;
            Intrinsics.checkNotNullExpressionValue(r7, "tips");
            r0.invoke(-1, r7);
            this.c.element = true;
        }

        @Override // com.yy.hiyo.game.framework.module.ads.a, com.yy.socialplatformbase.callback.c
        public void onInterstitialDismissed() {
            m.l(RewardAdPresent.rf(this.b), "onInterstitialDismissed " + this.d + ", " + this.c.element, new Object[0]);
            if (this.c.element == false) goto L5;
            return;
        L5:
            this.e.invoke(0, "");
            this.c.element = true;
        }

        @Override // com.yy.hiyo.game.framework.module.ads.a, com.yy.socialplatformbase.callback.c
        public void onRewardedVideoClosed() {
            new HashMap().put("errCode", 0);
            this.f.invoke(0, "", AppNotifyGameDefine.RewardADClose);
            m.l(RewardAdPresent.rf(this.b), "user watch full ad video cache next %d, " + this.c.element, new Object[]{Integer.valueOf(this.d)});
            RewardAdPresent.nf(this.b, this.d);
        }
    }

    public RewardAdPresent() {
        this.i = "GameRewardAdPresent";
    }

    private final void Af(int r7) {
        m.l(this.i, "requestAd localAdId: %s", new Object[]{Integer.valueOf(r7)});
        if (com.yy.base.g.f == false) goto L5;
        ToastUtils.q(getEnv().getContext(), "requestAd=" + r7, 0);
    L5:
        if (r7 != 0) goto L9;
        m.l(this.i, "requestAd error LocalAdId: %s", new Object[]{Integer.valueOf(r7)});
        return;
    L9:
        if (((h) ServiceManagerProxy.getService(h.class)).z6(r7) == true) goto L12;
        ((h) ServiceManagerProxy.getService(h.class)).el(r7, AdvertiseType.motivation.getValue(), null);
        return;
    }

    private final void Bf() {
        m.l(this.i, "showLoading", new Object[0]);
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r0 = af().a;
        if (r0 == null) goto L5;
        com.yy.framework.core.ui.dialog.frame.h r1 = r0.getDialogLinkManager();
    L7:
        if (this.j != null) goto L9;
        this.j = new m0("", false, false, new e(this));
    L9:
        if (r1 == null) goto L12;
        r1.x(this.j);
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L7
    }

    private static final void Cf(RewardAdPresent r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.j = null;
    }

    public static /* synthetic */ void kf(RewardAdPresent r0) {
        xf(r0);
    }

    public static /* synthetic */ void lf(RewardAdPresent r0, DialogInterface r1) {
        Cf(r0, r1);
    }

    public static final /* synthetic */ void mf(RewardAdPresent r0, int r1, String r2, IComGameCallAppCallBack r3) {
        r0.uf(r1, r2, r3);
    }

    public static final /* synthetic */ void nf(RewardAdPresent r0, int r1) {
        r0.vf(r1);
    }

    public static final /* synthetic */ void pf(RewardAdPresent r0) {
        r0.wf();
    }

    public static final /* synthetic */ String qf(RewardAdPresent r0, Object... r1) {
        return r0.yf(r1);
    }

    public static final /* synthetic */ String rf(RewardAdPresent r0) {
        return r0.i;
    }

    public static final /* synthetic */ void sf(RewardAdPresent r0, int r1) {
        r0.Af(r1);
    }

    public static final /* synthetic */ void tf(RewardAdPresent r0) {
        r0.Bf();
    }

    private final void uf(int r18, String r19, IComGameCallAppCallBack r20) {
        m.l(this.i, "adId: %s", new Object[]{Integer.valueOf(r18)});
        if (r18 != 0) goto L7;
        String r1 = yf(new Object[]{"gid", r19, "localAdId", Integer.valueOf(r18), "result", -1, RemoteMessageConst.MessageBody.MSG, "localAdId is illegal, please  check again"});
        m.l(this.i, "checkAdCache error res: %s", new Object[]{r1});
    L5:
        r20.callGame(r1);
        return;
    L7:
        r1 = yf(new Object[]{"gid", r19, "localAdId", Integer.valueOf(r18), "result", Integer.valueOf(((h) ServiceManagerProxy.getService(h.class)).z6(r18) ? 1 : 0), RemoteMessageConst.MessageBody.MSG, "success"});
        m.l(this.i, "checkAdCache res: %s", new Object[]{r1});
        goto L5
    }

    private final void vf(int r3) {
        if (((h) ServiceManagerProxy.getService(h.class)).z6(r3) == true) goto L6;
        ((h) ServiceManagerProxy.getService(h.class)).YC(r3, new c(r3, this));
        return;
    }

    private final void wf() {
        m.l(this.i, "finishLoading", new Object[0]);
        if (this.j != null) goto L5;
        return;
    L5:
        u.W(new com.yy.hiyo.game.framework.module.ads.d(this));
    }

    private static final void xf(RewardAdPresent r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.j == null) goto L10;
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r2 = r1.af().a;
        if (r2 == null) goto L11;
        com.yy.framework.core.ui.dialog.frame.h r3 = r2.getDialogLinkManager();
        if (r3 == null) goto L12;
        r3.a();
        return;
    L12:
        return;
    L11:
        return;
    }

    private final String yf(Object... r8) {
        if (r8.length != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L10;
        return "{}";
    L10:
        if ((r8.length % 2) != 0) goto L12;
        boolean r1 = true;
    L13:
        if (r1 == false) goto L24;
        JSONObject r2 = new JSONObject();     // Catch: JSONException -> L20
        int r4 = 0;
    L16:
        if (r4 >= (r8.length - 1)) goto L18;
        r2.put(r8[r4].toString(), r8[r4 + 1]);     // Catch: JSONException -> L20
        r4 = r4 + 2;     // Catch: JSONException -> L20
        goto L16
    L18:
        String r9 = r2.toString();     // Catch: JSONException -> L20
        Intrinsics.checkNotNullExpressionValue(r9, "jsonObject.toString()");     // Catch: JSONException -> L20
        return r9;
    L20:
        e = move-exception;
        m.c(this.i, "formatJson", e, new Object[0]);
        return "{}";
    L24:
        throw new IllegalArgumentException("format json params is illegal".toString());
    L12:
        r1 = false;
        goto L13
    L5:
        r0 = false;
        goto L7
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{new ShowRewardHandler(this), new a(this), new b(this)};
    }

    public final void zf(int r9, @NotNull Function2<? super Integer, ? super String, Unit> r10, @NotNull n<? super Integer, ? super String, ? super AppNotifyGameDefine, Unit> r11, boolean r12) {
        Intrinsics.checkNotNullParameter(r10, "callback");
        Intrinsics.checkNotNullParameter(r11, "notify");
        Ref$BooleanRef r2 = new Ref$BooleanRef();
        ((h) ServiceManagerProxy.getService(h.class)).cx(r9, new d(this, r2, r9, r10, r11, Ze()));
    }
}
