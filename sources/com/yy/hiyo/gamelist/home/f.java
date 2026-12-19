package com.yy.hiyo.gamelist.home;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.deeplink.InnerDLSource;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.push.tips.PushPermissionTipManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.config.y0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.x;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople.BbsDiscoverPeopleModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.coingradegame.CoinGradeModuleData;
import com.yy.hiyo.gamelist.home.data.HomeMainModelCenter;
import com.yy.hiyo.gamelist.home.gamelisttop.GameListTopUserInfoService;
import com.yy.hiyo.gamelist.home.presenter.collect.GameCollectPresenter;
import com.yy.hiyo.im.base.ImRecommendGameInfoManager;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import common.Header;
import ikxd.nearby.ULbs;
import ikxd.nearby.ULbsReportLocationReq;
import ikxd.nearby.ULbsUri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.ihago.money.api.rechargepage.RechargeScene;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f extends com.yy.framework.core.k implements com.yy.hiyo.gamelist.home.listener.c, com.yy.location.a, IHomeTabModule {
    private static long DELAY_INIT_TASK = 2000;
    private boolean destroyed;
    private boolean hasSetShowVRItemTestGuide;
    private boolean isHomeWindowShow;
    private final com.yy.base.event.kvo.helper.a mBinder;
    private ArrayList<com.yy.hiyo.gamelist.home.route.a> mClickRoutes;
    private int mCurSex;
    private GameListTopUserInfoService mGameListTopUserInfoService;
    private HomeGameStartController mGameStartController;
    private int mGuideScene;
    private boolean mHasClickCoinGo;
    private com.yy.hiyo.gamelist.base.listener.a mHomeDataChangedOneListener;
    private List<? extends com.yy.hiyo.gamelist.base.bean.d> mHomeDatas;
    private HomeDialogCallbackWrap mHomeDialogCallbackWrap;
    protected u mHomeMainPage;
    private long mLastClickStamp;
    private o mLifeCycleManager;
    private com.yy.location.e mLocationInfo;

    @Nullable
    private s mMainContainer;
    private com.yy.hiyo.gamelist.home.inflater.core.b mModuleDataInflaterCtrl;
    private PageMvpContext mMvpContext;
    private boolean mNeedCheckToShowPushDialog;
    private com.yy.hiyo.gamelist.base.bean.e mOpenGameListParam;
    private Runnable mReportNoLocation;
    private com.yy.hiyo.gamelist.home.route.n mRoomListRoute;
    private boolean mShowCoinUnlockAnim;
    private com.yy.hiyo.gamelist.home.presenter.usertaganim.b mUserTagAnimPresenter;
    private UserInfoKS myselfInfo;
    private com.yy.appbase.callback.b<Map<String, ABConfig>> userAbTestCallback;

    class a implements h0 {
        final /* synthetic */ Activity a;
        final /* synthetic */ f b;

        a(f r1, Activity r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            if (x.h(this.a) == true) goto L11;
            x.d(this.a, "market://details?id=com.live.party");     // Catch: Exception -> L6
            return;
        L6:
            e = move-exception;
            com.yy.base.logger.m.w("FTHomePage.List.AbsMain", "open google play error %s", new Object[]{e});
            x.d(this.a, "https://play.google.com/store/apps/details?id=com.live.party");
            return;
        }
    }

    class b implements r.a {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public /* synthetic */ void a(List r1) {
            q.d(this, r1);
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public /* synthetic */ void d() {
            q.f(this);
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public /* synthetic */ void f(boolean r1) {
            q.g(this, r1);
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public void g(com.yy.hiyo.gamelist.base.bean.d r4) {
            Iterator r0 = f.access$900(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L12;
            com.yy.hiyo.gamelist.home.route.a r1 = (com.yy.hiyo.gamelist.home.route.a) r0.next();
            if (r1.a(r4) == false) goto L4;
            r1.d(r4);
            return;
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public /* synthetic */ void h() {
            q.e(this);
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public /* synthetic */ void onBindViewHolder(com.yy.hiyo.gamelist.home.adapter.c r1, int r2) {
            q.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public /* synthetic */ void onCreateViewHolder(com.yy.hiyo.gamelist.home.adapter.c r1) {
            q.b(this, r1);
        }
    }

    class c implements com.yy.appbase.callback.b<Map<String, ABConfig>> {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Map<String, ABConfig> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(Map<String, ABConfig> r1, Object... r2) {
            if (f.access$000(this.a) == false) goto L5;
            return;
        L5:
            ABConfig r3 = r1.get("vr_recom_list");
            f.access$100(this.a, r3);
        }
    }

    class d implements com.yy.hiyo.gamelist.base.listener.a<com.yy.hiyo.gamelist.base.bean.d> {
        final /* synthetic */ f a;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (f.access$200(this.a.a) == null) goto L6;
                f.access$200(this.a.a).e();
                return;
            }
        }

        d(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.base.listener.a
        public void onHomeDataChanged(@Nullable List<? extends com.yy.hiyo.gamelist.base.bean.d> r8, boolean r9) {
            if (com.yy.base.utils.r.f(r8) == true) goto L44;
            Iterator<? extends com.yy.hiyo.gamelist.base.bean.d> r10 = r8.iterator();
        L5:
            int r1 = -1;
            if (r10.hasNext() == false) goto L25;
            com.yy.hiyo.gamelist.base.bean.d r0 = r10.next();
            if ((r0 instanceof AModuleData) == false) goto L5;
            AModuleData r2 = (AModuleData) r0;
            if (com.yy.base.utils.r.f(r2.itemList) == true) goto L5;
            Iterator<AItemData> r3 = r2.itemList.iterator();
        L15:
            if (r3.hasNext() == false) goto L5;
            AItemData r4 = r3.next();
            if ((r4 instanceof AGameItemData) == false) goto L15;
            AGameItemData r5 = (AGameItemData) r4;
            if (r5.getUserTag() == null) goto L15;
            if (TextUtils.isEmpty(r5.getUserTag().id) == true) goto L15;
            int r11 = r8.indexOf(r0);
            int r6 = r2.itemList.indexOf(r4);
            r1 = r11;
            int r12 = r6;
        L26:
            if (r1 < 0) goto L28;
            this.a.getMainContainer().getMainPage().O0(r1, r12);
            com.yy.base.taskexecutor.u.X(new a(this), 500);
        L28:
            HomeMainModelCenter.INSTANCE.removeHomeDataListener(this);
            return;
        L25:
            r12 = -1;
            goto L26
        }
    }

    class e implements Runnable {
        final /* synthetic */ f a;

        e(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImRecommendGameInfoManager.INSTANCE.init();
            if (com.yy.base.env.a.c() == false) goto L8;
            if (com.yy.base.g.q == false) goto L11;
        L9:
            f.access$300(this.a);
            return;
        L11:
            return;
        L8:
            if (com.yy.base.g.p == true) goto L9;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.f$f, reason: collision with other inner class name */
    class C1908f implements p {
        final /* synthetic */ f a;

        C1908f(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.p
        public boolean a(@org.jetbrains.annotations.Nullable String r2) {
            return this.a.scrollToTargetGame(r2);
        }

        @Override // com.yy.hiyo.gamelist.home.p
        public boolean b() {
            return f.access$400(this.a);
        }
    }

    class g implements Runnable {
        final /* synthetic */ f a;

        g(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.access$500(this.a);
        }
    }

    class h implements Runnable {
        final /* synthetic */ f a;

        class a implements com.yy.socialplatformbase.callback.c {
            final /* synthetic */ h a;

            a(h r1) {
                this.a = r1;
            }

            @Override // com.yy.socialplatformbase.callback.c
            public void a() {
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
            public void n(com.yy.socialplatformbase.data.a r2) {
                u r3 = this.a.a.mHomeMainPage;
                if (r3 == null) goto L6;
                r3.getHomeAdContainer().setVisibility(0);
                return;
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void onAdClicked() {
                com.yy.socialplatformbase.callback.b.j(this);
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void onError(int r1, String r2) {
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

        h(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            f r1 = this.a;
            if (r1.mHomeMainPage != null) goto L5;
            return;
        L5:
            if (r1.getServiceManager().U(com.yy.hiyo.wallet.base.h.class) == null) goto L10;
            ((com.yy.hiyo.wallet.base.h) this.a.getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).s5(2, this.a.mHomeMainPage.getHomeAdContainer(), new a(this));
            return;
        }
    }

    class i implements Runnable {
        final /* synthetic */ f a;

        i(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.location.e r1 = com.yy.location.d.f(false);
            StringBuilder r2 = new StringBuilder();
            r2.append("mReportNoLocation : ");
            if (r1 != null) goto L5;
            String r3 = "null";
        L6:
            r2.append(r3);
            com.yy.base.logger.m.l("FTHomePage.List.AbsMain", r2.toString(), new Object[0]);
            if (r1 != null) goto L13;
            f r0 = this.a;
            f.access$602(r0, f.access$700(r0).sex);
            if (com.yy.location.d.d() == false) goto L11;
            f r4 = this.a;
            f.access$800(r4, f.access$600(r4), 0.0f, 0.0f, "hago", "", "");
            return;
        L11:
            f r8 = this.a;
            f.access$800(r8, f.access$600(r8), 0.0f, 0.0f, "", "", "");
            return;
        L13:
            return;
        L5:
            r3 = r1.toString();
            goto L6
        }
    }

    class j implements Runnable {
        final /* synthetic */ f a;

        j(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            u r0 = this.a.mHomeMainPage;
            if (r0 == null) goto L6;
            r0.M();
            return;
        }
    }

    class k extends com.yy.hiyo.proto.callback.d<ULbs> {
        final /* synthetic */ f d;

        k(f r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.logger.m.d("FTHomePage.List.AbsMain", "uploadLocationInfo retryWhenError reason: %s, code: %s", new Object[]{r3, Integer.valueOf(r4)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.w("FTHomePage.List.AbsMain", "uploadLocationInfo retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull @NotNull ULbs r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull @NotNull ULbs r1, long r2, String r4) {
            super.l(r1, r2, r4);
            com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "uploadLocationInfo code: " + r2, new Object[0]);
        }
    }

    static {
    }

    public f(com.yy.framework.core.m r3) {
        super(r3);
        this.mCurSex = -1;
        this.isHomeWindowShow = true;
        this.mClickRoutes = new ArrayList(16);
        this.mHomeDialogCallbackWrap = null;
        this.mOpenGameListParam = null;
        this.destroyed = false;
        this.userAbTestCallback = new c(this);
        this.mBinder = new com.yy.base.event.kvo.helper.a(this);
        z.i().p(com.yy.framework.core.e.h, this);
        z.i().p(com.yy.framework.core.e.i, this);
        z.i().p(com.yy.framework.core.e.j, this);
        z.i().p(com.yy.framework.core.e.k, this);
        z.i().p(com.yy.framework.core.e.l, this);
        z.i().p(com.yy.framework.core.e.e, this);
        z.i().p(a0.A, this);
        z.i().p(a0.w, this);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.r, this);
        z.i().p(com.yy.framework.core.e.s, this);
        z.i().p(com.yy.framework.core.e.p, this);
        z.i().p(com.yy.appbase.notify.a.g, this);
        z.i().p(com.yy.appbase.notify.a.j, this);
        z.i().p(com.yy.appbase.notify.a.k, this);
        z.i().p(com.yy.appbase.notify.a.h, this);
        z.i().p(a0.D, this);
        z.i().p(com.yy.framework.core.e.g, this);
        com.yy.location.d.c(this);
        this.mGameStartController = new HomeGameStartController(r3);
        this.mLifeCycleManager = new o();
        initMvpContext();
        registerMessages();
        this.mRoomListRoute = (com.yy.hiyo.gamelist.home.route.n) new com.yy.hiyo.gamelist.home.route.n().e(this);
    }

    static /* synthetic */ boolean access$000(f r0) {
        return r0.destroyed;
    }

    static /* synthetic */ void access$100(f r0, ABConfig r1) {
        r0.setVRItemGuide(r1);
    }

    static /* synthetic */ com.yy.hiyo.gamelist.home.presenter.usertaganim.b access$200(f r0) {
        return r0.mUserTagAnimPresenter;
    }

    static /* synthetic */ void access$300(f r0) {
        r0.sendRequestRoomGameListMsg();
    }

    static /* synthetic */ boolean access$400(f r0) {
        return r0.isInHomePage();
    }

    static /* synthetic */ void access$500(f r0) {
        r0.loadBottomBannerAd();
    }

    static /* synthetic */ int access$600(f r0) {
        return r0.mCurSex;
    }

    static /* synthetic */ int access$602(f r0, int r1) {
        r0.mCurSex = r1;
        return r1;
    }

    static /* synthetic */ UserInfoKS access$700(f r0) {
        return r0.myselfInfo;
    }

    static /* synthetic */ void access$800(f r0, int r1, float r2, float r3, String r4, String r5, String r6) {
        r0.uploadLocationInfo(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ ArrayList access$900(f r0) {
        return r0.mClickRoutes;
    }

    private void autoJumpToGameTest(Object r9) {
        if (com.yy.base.g.f == true) goto L6;
        return;
    L6:
        if (d1.g("gameautofirstpagerandom", false) == false) goto L26;
        List<GameInfo> r1 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getHomeGameInfoList();
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.size() <= 0) goto L31;
        int r4 = new Random().nextInt(r1.size());
        if (r4 < r1.size()) goto L14;
        r4 = 0;
    L14:
        GameInfo r5 = r1.get(r4);
        if (r5 != null) goto L17;
    L24:
        autoJumpToGameTest(r9);
        return;
    L17:
        if (r5.getGameMode() == 3) goto L24;
        if (r5.getGameMode() == 2) goto L24;
        String r10 = r1.get(r4).getGid();
        GameInfo r11 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r10);
        if (r11 == null) goto L32;
        getHomeDialogCallbackWrap().i(r11, null, false);
        return;
    L32:
        return;
    L31:
        return;
    L26:
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        GameInfo r12 = r0.getGameInfoByGid((String) r9);
        if (r12 == null) goto L34;
        getHomeDialogCallbackWrap().i(r12, null, false);
        return;
    }

    private void checkOpenGameListParam(boolean r4) {
        com.yy.hiyo.gamelist.base.bean.e r0 = this.mOpenGameListParam;
        if (r0 == null) goto L10;
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "checkOpenGameListParam %s, cache=%b", new Object[]{r0.toString(), Boolean.valueOf(r4)});
        if (this.mOpenGameListParam.b() == false) goto L8;
        if (r4 == false) goto L8;
        return;
    L8:
        openGameList(this.mOpenGameListParam);
        this.mOpenGameListParam = null;
        return;
    }

    private void checkUserAbTest() {
        if (com.yy.base.g.o == true) goto L5;
        return;
    L5:
        boolean r1 = ((com.yy.appbase.abtest.m) getServiceManager().U(com.yy.appbase.abtest.m.class)).X0();
        com.yy.base.logger.m.l("UserAbTestController", "isFinish:%b", new Object[]{Boolean.valueOf(r1)});
        if (r1 == false) goto L10;
        ABConfig r0 = ((com.yy.appbase.abtest.m) getServiceManager().U(com.yy.appbase.abtest.m.class)).Ii("vr_recom_list");
        if (r0 == null) goto L12;
        setVRItemGuide(r0);
        return;
    L12:
        return;
    L10:
        ((com.yy.appbase.abtest.m) getServiceManager().U(com.yy.appbase.abtest.m.class)).ug(this.userAbTestCallback);
    }

    private void collectTutorialsFinish(Message r3) {
        if ((r3.obj instanceof String) == true) goto L5;
        return;
    L5:
        ((GameCollectPresenter) this.mMvpContext.getPresenter(GameCollectPresenter.class)).wf((String) r3.obj);
    }

    private void deleteModule(AModuleData r4) {
        List<? super com.yy.hiyo.gamelist.base.bean.d> r0 = getMainContainer().getMainPage().getHomeListData();
        if (com.yy.base.utils.r.f(r0) == false) goto L5;
        return;
    L5:
        int r1 = r0.indexOf(r4);
        if (r1 == (-1)) goto L9;
        r0.remove(r1);
        getMainContainer().getMainPage().notifyItemRemoved(r1);
        HomeMainModelCenter.INSTANCE.onModuleDeleted(r4);
        return;
    }

    private void homeWindowFirstShowInner() {
        com.yy.framework.core.ui.f r0 = this.mWindowMgr;
        if (r0 == null) goto L7;
        AbstractWindow r1 = r0.f();
        if ((r1 instanceof DefaultWindow) == false) goto L7;
        com.yy.yylite.commonbase.hiido.i.C(r1.getName());
    L7:
        z.i().l(y.a(com.yy.hiyo.im.a.a));
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "homeWindowFirstShowInner: " + com.yy.appbase.account.b.n(), new Object[0]);
        updateUserInfo();
        if (this.mClickRoutes.isEmpty() == false) goto L10;
        initClickRouteList();
    L10:
        onHomeMainShown(true, false);
        if (com.yy.appbase.kvomodule.e.o() == false) goto L13;
        com.yy.appbase.kvomodule.e.b(com.yy.appbase.kvomodule.module.b.class, this);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).F();
        return;
    L13:
        com.yy.appbase.kvomodule.e.a(new com.yy.hiyo.gamelist.home.b(this));
    }

    private void initDelayTask() {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "initDelayTask", new Object[0]);
        if (com.yy.base.g.p == false) goto L5;
        PushPermissionTipManager.e(PushPermissionTipManager.Source.HOME_PAGE);
    L6:
        com.yy.base.taskexecutor.u.X(new g(this), 3000);
        return;
    L5:
        this.mNeedCheckToShowPushDialog = true;
        goto L6
    }

    private void initFinal() {
        onStartUpFinished();
        initUserTagAnimPresenter();
    }

    private void initMvpContext() {
        if (this.mMvpContext != null) goto L6;
        this.mMvpContext = PageMvpContext.k.a(this.mContext);
        return;
    }

    private void initOnFirstShown() {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "initOnFirstShown", new Object[0]);
        com.yy.base.taskexecutor.u.X(new e(this), 3000);
        com.yy.base.taskexecutor.u.r(new com.yy.hiyo.gamelist.home.c(this), 10000);
    }

    private void initUserTagAnimPresenter() {
        if (d1.g("key_has_shown_interest_label_guide", false) == false) goto L6;
        return;
    L6:
        if (this.mUserTagAnimPresenter == null) goto L8;
        return;
    L8:
        if (this.mHomeMainPage == null) goto L12;
        com.yy.hiyo.gamelist.home.presenter.usertaganim.a r0 = new com.yy.hiyo.gamelist.home.presenter.usertaganim.a();
        this.mUserTagAnimPresenter = r0;
        r0.b(this.mHomeMainPage.getRecyclerView());
        this.mLifeCycleManager.addHomeListObserver(this.mUserTagAnimPresenter);
        return;
    }

    private boolean isInHomePage() {
        return com.yy.appbase.constant.b.c(this.mWindowMgr.f().getName());
    }

    private /* synthetic */ void lambda$homeWindowFirstShowInner$2() {
        com.yy.appbase.kvomodule.e.b(com.yy.appbase.kvomodule.module.b.class, this);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).F();
    }

    private static /* synthetic */ void lambda$initOnFirstShown$0(com.yy.hiyo.wallet.base.l r1) {
        r1.Kw(RechargeScene.RechargeSceneFirstPage);
    }

    private /* synthetic */ void lambda$initOnFirstShown$1() {
        getServiceManager().d(com.yy.hiyo.wallet.base.l.class, new com.yy.hiyo.gamelist.home.d());
    }

    private /* synthetic */ void lambda$updateUserInfo$3() {
        UserInfoKS r0 = this.myselfInfo;
        if (r0 != null) goto L5;
    L6:
        this.myselfInfo = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
    L7:
        this.mBinder.d(this.myselfInfo);
        UserInfoKS r1 = this.myselfInfo;
        if (r1 != null) goto L10;
        return;
    L10:
        if (com.yy.base.utils.r.e(r1.birthday) == true) goto L12;
        d1.w("key_myself_age", com.yy.base.utils.m.e(this.myselfInfo.birthday));
    L12:
        d1.w("key_myself_sex", this.myselfInfo.sex);
        return;
    L5:
        if (r0.uid == com.yy.appbase.account.b.n()) goto L7;
        goto L6
    }

    private void loadBottomBannerAd() {
        if (com.yy.base.env.a.e() == false) goto L5;
        return;
    L5:
        h r0 = new h(this);
        if (com.yy.base.g.p == false) goto L8;
        r0.run();
        return;
    L8:
        com.yy.base.taskexecutor.u.X(r0, 1000);
    }

    private void onStartUpFinished() {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "onStartUpFinished", new Object[0]);
        onInitPage();
        this.mLifeCycleManager.d();
    }

    private void registerMessages() {
        if (com.yy.base.g.f == false) goto L5;
        registerMessage(com.yy.framework.core.d.MSG_GAME_FIRST_PAGE_AUTO_TEST);
    L5:
        registerMessage(com.yy.framework.core.d.SHOW_GUIDE_DIALOG);
        registerMessage(com.yy.framework.core.d.SHOW_ROOM_GAME_MATCH_PAGE);
        registerMessage(com.yy.framework.core.d.MSG_PRCESS_HOT_OPEN);
        registerMessage(com.yy.framework.core.d.MSG_HOME_SCROLL_POSITION);
        registerMessage(com.yy.framework.core.d.MSG_CLEAR_AUTO_DOWNLOAD_GAMEID);
        registerMessage(com.yy.framework.core.d.HOME_START_GAME);
        registerMessage(com.yy.framework.core.d.REFRESH_HOME_PAGE);
        registerMessage(com.yy.hiyo.gamelist.base.constants.b.h);
        registerMessage(com.yy.framework.core.d.HOME_PAGE_SCROLL_TO_INTEREST_LABEL);
        registerMessage(com.yy.framework.core.d.HOME_PAGE_SCROLL_TO_COIN_GRADE_MODULE);
        registerMessage(com.yy.hiyo.gamelist.base.constants.b.g);
    }

    private void scrollToCoinModule(CoinGradeInfo r4) {
        if (com.yy.base.utils.r.f(this.mHomeDatas) == true) goto L19;
        int r0 = -1;
        int r1 = 0;
    L6:
        if (r1 >= this.mHomeDatas.size()) goto L14;
        if ((this.mHomeDatas.get(r1) instanceof CoinGradeModuleData) == true) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        CoinGradeModuleData r2 = (CoinGradeModuleData) this.mHomeDatas.get(r1);
        if (r4 == null) goto L12;
        r2.setSelectedCoinGrade(r4);
    L12:
        r0 = r1;
    L14:
        if (r0 < 0) goto L20;
        getMainContainer().getMainPage().a(r0);
        return;
    L20:
        return;
    }

    private void scrollToInterestLabel() {
        requestData();
        if (this.mHomeDataChangedOneListener != null) goto L5;
        this.mHomeDataChangedOneListener = new d(this);
    L5:
        HomeMainModelCenter.INSTANCE.addHomeDataListener(this.mHomeDataChangedOneListener, false);
    }

    private void sendRequestRoomGameListMsg() {
        sendMessage(com.yy.hiyo.voice.base.roomvoice.g.a);
    }

    @SuppressLint({"LoopUsage"})
    private void setVRItemGuide(ABConfig r10) {
        long r0 = d1.m("key_user_today_lunch_times" + com.yy.appbase.account.b.n());
        Object[] r2 = new Object[4];
        r2[0] = Long.valueOf(r0);
        r2[1] = r10;
        List<? extends com.yy.hiyo.gamelist.base.bean.d> r5 = this.mHomeDatas;
        if (r5 == null) goto L5;
        int r6 = r5.size();
    L6:
        r2[2] = Integer.valueOf(r6);
        r2[3] = Boolean.valueOf(this.hasSetShowVRItemTestGuide);
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "on user ab test back, launch count:%d, abTest:%s, homeDataSize:%d, hasShow:%b", r2);
        if (this.hasSetShowVRItemTestGuide == false) goto L9;
        return;
    L9:
        if (this.mHomeDatas != null) goto L11;
        return;
    L11:
        if (r0 != 1) goto L45;
        if (r10 != null) goto L14;
        return;
    L14:
        if (r10.getTest() != null) goto L16;
        return;
    L16:
        if (com.yy.appbase.abtest.oldab.a.d.getHiidoValue().equals(r10.getTest().getHiidoValue()) == true) goto L18;
        return;
    L18:
        if (this.mHomeMainPage == null) goto L49;
        Iterator r11 = new ArrayList(this.mHomeDatas).iterator();
    L21:
        if (r11.hasNext() == false) goto L53;
        com.yy.hiyo.gamelist.base.bean.d r1 = (com.yy.hiyo.gamelist.base.bean.d) r11.next();
        if ((r1 instanceof AModuleData) == false) goto L21;
        AModuleData r3 = (AModuleData) r1;
        if (r3.tabUiType != TabUIType.TabUITypeBannerRoom.getValue()) goto L21;
        String r12 = r3.extendInfo;
        if (p1.G(r12) == false) goto L50;
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "json:%s", new Object[]{r12});     // Catch: Exception -> L32
        if (com.yy.base.utils.json.a.f(r12).optBoolean("vrGuideUser", false) == false) goto L51;
        this.hasSetShowVRItemTestGuide = true;     // Catch: Exception -> L32
        this.mHomeMainPage.A2();     // Catch: Exception -> L32
        return;
    L51:
        return;
    L32:
        e = move-exception;
        com.yy.base.logger.m.d("FTHomePage.List.AbsMain", "setVRItemGuide exception!!!" + e, new Object[0]);
        return;
    L50:
        return;
    L53:
        return;
    L49:
        return;
    L45:
        return;
    L5:
        r6 = 0;
        goto L6
    }

    public static /* synthetic */ void tO(f r0) {
        r0.lambda$initOnFirstShown$1();
    }

    public static /* synthetic */ void uO(f r0) {
        r0.lambda$homeWindowFirstShowInner$2();
    }

    private void updateUserInfo() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.gamelist.home.a(this));
    }

    private void uploadLocationInfo(int r6, float r7, float r8, String r9, String r10, String r11) {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "uploadLocationInfo sex: %s, mCurSex: %s, longitude: %s, latitude: %s, country: %s, province: %s, city: %s", new Object[]{Integer.valueOf(r6), Integer.valueOf(this.mCurSex), Float.valueOf(r7), Float.valueOf(r8), r9, r10, r11});
        com.yy.base.taskexecutor.u.Y(this.mReportNoLocation);
        UserInfoKS r0 = this.myselfInfo;
        if (r0 != null) goto L5;
    L9:
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "user info in null or avatar is empty, not upload location info", new Object[0]);
        return;
    L5:
        if (TextUtils.isEmpty(r0.avatar) == true) goto L9;
        com.yy.hiyo.proto.r.o().G(new ULbs.Builder().header(new Header.Builder().sname("ikxd_nearby_d").code(0L).lang(SystemUtils.g()).back_ground(Boolean.valueOf(!com.yy.base.g.t)).build()).uri(ULbsUri.kUriULbsReportLocationReq).report_location_req(new ULbsReportLocationReq.Builder().longitude(Float.valueOf(r7)).latitude(Float.valueOf(r8)).country(r9).province(r10).city(r11).sex(Long.valueOf(r6)).build()).build(), new k(this));
    }

    private void uploadMySelfInfo(UserInfoKS r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        com.yy.location.e r1 = com.yy.location.d.f(false);
        StringBuilder r2 = new StringBuilder();
        r2.append("uploadMySelfInfo : ");
        if (r1 != null) goto L7;
        String r3 = "null";
    L8:
        r2.append(r3);
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", r2.toString(), new Object[0]);
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "uploadMySelfInfo curSex: " + this.mCurSex + ", info.sex: " + r10.sex, new Object[0]);
        if (r1 != null) goto L15;
        Runnable r11 = this.mReportNoLocation;
        if (r11 != null) goto L13;
        this.mReportNoLocation = new i(this);
    L14:
        com.yy.base.taskexecutor.u.X(this.mReportNoLocation, 10000);
        return;
    L13:
        com.yy.base.taskexecutor.u.Y(r11);
        goto L14
    L15:
        int r0 = this.mCurSex;
        int r4 = r10.sex;
        if (r0 == r4) goto L20;
        this.mCurSex = r4;
        uploadLocationInfo(r4, (float) r1.f(), (float) r1.e(), r1.b(), r1.g(), r1.a());
        return;
    L20:
        return;
    L7:
        r3 = r1.toString();
        goto L8
    }

    public static /* synthetic */ void vO(f r0) {
        r0.lambda$updateUserInfo$3();
    }

    public static /* synthetic */ void wO(f r0) {
        r0.initDelayTask();
    }

    public static /* synthetic */ void xO(com.yy.hiyo.wallet.base.l r0) {
        lambda$initOnFirstShown$0(r0);
    }

    public void addClickRoute(com.yy.hiyo.gamelist.home.route.a r2) {
        this.mClickRoutes.add(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.r
    public void addHomeListObserver(r.a r2) {
        this.mLifeCycleManager.addHomeListObserver(r2);
    }

    protected abstract boolean checkMinSupportVersion(com.yy.hiyo.gamelist.base.bean.d r1);

    @NotNull
    protected abstract u createPage();

    protected s createPageContainer() {
        HomeMainPagerContainer r0 = new HomeMainPagerContainer(this.mContext);
        r0.setMainPage(createPage());
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.listener.c
    public void enterGameMiddlePage(GameInfo r8, boolean r9, int r10, int r11) {
        int r0 = r8.getGameMode();
        if (r0 != 2) goto L5;
        this.mGameStartController.QO(r8, true, r9, r10, r11);
        return;
    L5:
        if (r0 != 3) goto L11;
        this.mGameStartController.SO(r8, r9, r10, r11);
        return;
    }

    @Override // com.yy.framework.core.k, com.yy.hiyo.home.base.startup.j.b
    public FragmentActivity getActivity() {
        return super.getActivity();
    }

    protected GameListTopUserInfoService getGameListTopUserInfoService() {
        if (this.mGameListTopUserInfoService != null) goto L6;
        this.mGameListTopUserInfoService = (GameListTopUserInfoService) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.a.class);
    L6:
        return this.mGameListTopUserInfoService;
    }

    protected HomeDialogCallbackWrap getHomeDialogCallbackWrap() {
        if (this.mHomeDialogCallbackWrap != null) goto L6;
        this.mHomeDialogCallbackWrap = new HomeDialogCallbackWrap(this.mMvpContext, this.mGameStartController, new C1908f(this));
    L6:
        return this.mHomeDialogCallbackWrap;
    }

    @Override // com.yy.hiyo.gamelist.home.listener.c
    public s getMainContainer() {
        return this.mMainContainer;
    }

    protected <T extends BasePresenter> T getPresenter(Class<T> r2) {
        return (T) this.mMvpContext.getPresenter(r2);
    }

    public int guideScene() {
        return this.mGuideScene;
    }

    public void handleJumpMainPage(Message r22) {
        Object r1 = r22.obj;
        if ((r1 instanceof String) == true) goto L5;
        return;
    L5:
        String r2 = (String) r1;
        Bundle r3 = r22.getData();
        GameExtraInfo r4 = new GameExtraInfo();
        if (r3 == null) goto L84;
        String r0 = r3.getString("first_ent_type");
        if (r0 != null) goto L10;
        int r5 = 0;
    L11:
        r4.setGameFirstEntType(r5);
        String r6 = r3.getString("second_ent_type");
        if (r6 != null) goto L14;
        int r7 = 0;
    L15:
        r4.setGameSecondEntType(r7);
        String r8 = r3.getString("third_ent_type");
        if (r8 != null) goto L18;
        int r9 = 0;
    L19:
        r4.setGameThirdEntType(r9);
        String r10 = r3.getString("comment_field", "");
        if (r10 != null) goto L22;
        r10 = "";
    L22:
        r4.setGameEntCommentField(r10);
        String r11 = r3.getString("game_ent_deep_uri");
        if (r11 != null) goto L25;
        r11 = "";
    L25:
        r4.setGameEntDeepUri(r11);
        r4.setMatchAi(r3.getBoolean("isMatchAi"));
        r4.setTargetUid(r3.getLong("matchTargetUid", 0));
        r4.setCheckStartGame(r3.getBoolean("checkStartGame", true));
        int r12 = r3.getInt("matchAiSex", -1);
        if (r12 < 0) goto L28;
        r4.setMatchAiSex(r12);
    L28:
        String r13 = r3.getString("game_extra_from", null);
        if (p1.G(r13) == false) goto L31;
        r4.setFrom(p1.O(r13, 0));
    L31:
        boolean r14 = r3.getBoolean("scrollTo", false);
        boolean r15 = r3.getBoolean("autoStart", false);
        boolean r16 = r3.getBoolean("autoMatch", false);
        boolean r17 = r3.getBoolean("createNewIfNoRoom", false);
        String r18 = r3.getString("roomId", "");
        String r19 = r3.getString("extend", "");
        String r110 = r3.getString("gameSource");
        String r111 = r3.getString("openGameSource");
        String r112 = r3.getString("exitGameAction");
        String r113 = r3.getString("sourceGameId");
        int r20 = p1.V(r3.getString("coinGrade"));
        if (r3.containsKey("jumpHome") == false) goto L34;
        r4.setForceToHome(r3.getBoolean("jumpHome", true));
    L34:
        String r21 = r3.getString("in_ddl_source");
        String r23 = r3.getString("dl_param_1");
        String r24 = r3.getString("dl_param_2");
        long r114 = -1;
        r114 = p1.X(r3.getString("dl_param_1"));     // Catch: Exception -> L37
    L40:
        if (TextUtils.isEmpty(r21) == true) goto L43;
        r4.setFirstEntType(p1.V(r21));
    L43:
        if (TextUtils.isEmpty(r23) == true) goto L46;
        r4.setSecEntType(r23);
    L46:
        if (InnerDLSource.GAME_TAB.getValue().equalsIgnoreCase(r21) == false) goto L50;
        FirstEntType r25 = FirstEntType.GAME_TAB;
    L48:
        r4.setFirstEntType(r25.getValue());
        r4.setSecEntType(String.valueOf(r114));
    L74:
        if (TextUtils.isEmpty(r24) == true) goto L77;
        r4.setThirdEntType(r24);
    L77:
        if (r4.getFirstEntType() <= 0) goto L79;
    L81:
        r4.setAutoMatch(r16);
        r4.setAutoStart(r15);
        r4.setScrollTo(r14);
        r4.setRoomId(r18);
        r4.setExtend(r19);
        r4.setCreateNewIfNoRoom(r17);
        r4.setGameSource(r110);
        r4.setOpenGameSource(r111);
        r4.setExitAction(r112);
        r4.setGameSourceGid(r113);
        r4.setBackToChannelList(r3.getBoolean("back_to_channel_list", false));
        r4.setBackHandleUri(r3.getString("back_handle_uri"));
        r4.setCoinGradeInfo(((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).EF(r20));
        goto L84
    L79:
        if (com.yy.base.utils.r.e(r3.getString("firstEntType")) == true) goto L81;
        r4.setFirstEntType(p1.V(r3.getString("firstEntType")));
        goto L81
    L50:
        if (InnerDLSource.TODAY_TAB.getValue().equalsIgnoreCase(r21) == false) goto L53;
        r25 = FirstEntType.TODAY_TAB;
        goto L48
    L53:
        if (InnerDLSource.PROFILE.getValue().equalsIgnoreCase(r21) == false) goto L56;
        r25 = FirstEntType.BIG_PROFILE_CARD;
        goto L48
    L56:
        if (((com.yy.appbase.service.home.a) ServiceManagerProxy.getService(com.yy.appbase.service.home.a.class)).Ta() != PageType.PLAY) goto L74;
        HomeNaviType r26 = ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).M().getSelectedItem().getType();
        if (r26 != HomeNaviType.CHANNEL) goto L62;
        FirstEntType r27 = FirstEntType.V5_CHANNEL_LIST;
    L60:
        r4.setFirstEntType(r27.getValue());
        goto L74
    L62:
        if (r26 != HomeNaviType.GAME) goto L65;
        r27 = FirstEntType.GAME_TAB;
        goto L60
    L65:
        if (r26 != HomeNaviType.DISCOVER) goto L68;
        r27 = FirstEntType.DISCOVER_TAB;
        goto L60
    L68:
        if (r26 != HomeNaviType.CHAT) goto L71;
        r27 = FirstEntType.IM;
        goto L60
    L71:
        if (r26 != HomeNaviType.ME) goto L74;
        r27 = FirstEntType.ME_PAGE;
    L37:
        e = move-exception;
        com.yy.base.logger.m.e("FTHomePage.List.AbsMain", e);
        goto L40
    L18:
        r9 = p1.V(r8);
        goto L19
    L14:
        r7 = p1.V(r6);
        goto L15
    L10:
        r5 = p1.V(r0);
    L84:
        if (TextUtils.isEmpty(r2) == true) goto L89;
        startGame(r2, r4);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r7) {
        super.handleMessage(r7);
        int r0 = r7.what;
        if (r0 != com.yy.framework.core.d.MSG_GAME_FIRST_PAGE_AUTO_TEST) goto L12;
        if (com.yy.base.g.f == false) goto L60;
        boolean r1 = d1.g("gameautofirstpagerandom", false);
        boolean r2 = d1.g("gameautofirstpage", false);
        boolean r3 = d1.g("gameautoopen", false);
        if (r2 == true) goto L10;
        if (r3 == true) goto L10;
        if (r1 == true) goto L10;
        return;
    L10:
        autoJumpToGameTest(r7.obj);
        return;
    L60:
        return;
    L12:
        if (r0 != com.yy.framework.core.d.SHOW_GUIDE_DIALOG) goto L15;
        showLoginGuideDialog(6);
        return;
    L15:
        if (r0 != com.yy.framework.core.d.SHOW_ROOM_GAME_MATCH_PAGE) goto L23;
        Object r4 = r7.obj;
        if ((r4 instanceof GameInfo) == false) goto L64;
        GameInfo r5 = (GameInfo) r4;
        GameExtraInfo r6 = new GameExtraInfo();
        Bundle r8 = r7.getData();
        int r9 = 2;
        if (r8 == null) goto L21;
        r9 = r8.getInt("key_game_ent_from", 2);
        r6.setFirstEntType(r8.getInt("key_first_ent_type", -1));
        r6.setSecEntType(r8.getString("key_sec_ent_type", "-1"));
        r6.setThirdEntType(r8.getString("key_third_ent_type", "-1"));
    L21:
        r6.setFrom(r9);
        getHomeDialogCallbackWrap().m(r5, r6);
        return;
    L64:
        return;
    L23:
        if (com.yy.framework.core.d.MSG_PRCESS_HOT_OPEN != r0) goto L26;
        onProcessHotOpen();
        return;
    L26:
        if (com.yy.framework.core.d.MSG_HOME_SCROLL_POSITION != r0) goto L29;
        scrollToTargetPosition(r7.arg1);
        return;
    L29:
        if (com.yy.framework.core.d.MSG_CLEAR_AUTO_DOWNLOAD_GAMEID != r0) goto L31;
        getHomeDialogCallbackWrap().j(r7);
        return;
    L31:
        CoinGradeInfo r10 = null;
        GameExtraInfo r11 = null;
        if (r0 != com.yy.framework.core.d.HOME_START_GAME) goto L40;
        Bundle r12 = r7.getData();
        if (r12.containsKey("gid") == false) goto L69;
        String r13 = r12.getString("gid", "");
        GameInfo r14 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r13);
        if ((r12.getSerializable("game_ext") instanceof GameExtraInfo) == false) goto L38;
        r11 = (GameExtraInfo) r12.getSerializable("game_ext");
    L38:
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "HOME_START_GAME gid %s", new Object[]{r13});
        getHomeDialogCallbackWrap().m(r14, r11);
        return;
    L69:
        return;
    L40:
        if (r0 != com.yy.hiyo.gamelist.base.constants.b.h) goto L45;
        Object r15 = r7.obj;
        if ((r15 instanceof BbsDiscoverPeopleModuleData) == false) goto L71;
        deleteModule((BbsDiscoverPeopleModuleData) r15);
        return;
    L71:
        return;
    L45:
        if (r0 != com.yy.hiyo.gamelist.base.constants.b.g) goto L48;
        collectTutorialsFinish(r7);
        return;
    L48:
        if (r0 != com.yy.framework.core.d.REFRESH_HOME_PAGE) goto L51;
        requestData();
        return;
    L51:
        if (r0 != com.yy.framework.core.d.HOME_PAGE_SCROLL_TO_INTEREST_LABEL) goto L54;
        scrollToInterestLabel();
        return;
    L54:
        if (r0 != com.yy.framework.core.d.HOME_PAGE_SCROLL_TO_COIN_GRADE_MODULE) goto L76;
        Object r16 = r7.obj;
        if ((r16 instanceof CoinGradeInfo) == false) goto L58;
        r10 = (CoinGradeInfo) r16;
    L58:
        scrollToCoinModule(r10);
        return;
    }

    protected void initClickRouteList() {
        addClickRoute(this.mRoomListRoute);
        this.mLifeCycleManager.addHomeListObserver(new b(this));
    }

    protected void initPresenter() {
        this.mModuleDataInflaterCtrl = new com.yy.hiyo.gamelist.home.inflater.core.b(this);
        if (this.mHomeMainPage == null) goto L6;
        ((GameCollectPresenter) this.mMvpContext.getPresenter(GameCollectPresenter.class)).Hf(this.mHomeMainPage);
        return;
    }

    public void initView() {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "initView", new Object[0]);
        checkUserAbTest();
        initMvpContext();
        s r1 = createPageContainer();
        this.mMainContainer = r1;
        this.mHomeMainPage = r1.getMainPage();
        this.destroyed = false;
        onViewCreated();
        initPresenter();
        initFinal();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r10) {
        super.notify(r10);
        int r2 = r10.a;
        Object r11 = r10.b;
        if (r2 != a0.w) goto L6;
        initOnFirstShown();
        return;
    L6:
        if (r2 != a0.A) goto L9;
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(com.yy.appbase.account.b.n(), null);
        return;
    L9:
        if (r2 != com.yy.framework.core.e.s) goto L18;
        u r12 = this.mHomeMainPage;
        if (r12 == null) goto L13;
        r12.a(0);
    L13:
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "N_LOGIN_ACCOUNT_CHANGED: " + com.yy.appbase.account.b.n(), new Object[0]);
        if (com.yy.appbase.account.b.n() <= 0) goto L75;
        updateUserInfo();
    L16:
        getGameListTopUserInfoService().l();
        return;
    L75:
        return;
    L18:
        if (r2 != com.yy.framework.core.e.q) goto L28;
        onLogin();
        if (com.yy.base.env.a.c() == false) goto L25;
        if (com.yy.base.g.q == false) goto L16;
    L26:
        sendRequestRoomGameListMsg();
        goto L16
    L25:
        if (com.yy.base.g.p == false) goto L16;
    L28:
        if (r2 != com.yy.framework.core.e.r) goto L31;
        onLoginOut();
        return;
    L31:
        if (r2 != com.yy.framework.core.e.j) goto L45;
        ((com.yy.hiyo.game.service.r) ServiceManagerProxy.getService(com.yy.hiyo.game.service.r.class)).Qz();
        if (com.yy.appbase.account.b.n() <= 0) goto L36;
        ((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).Pw();
        ((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).Ib();
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).Nj(6, null, false);
    L36:
        if (com.yy.base.env.a.e() == true) goto L39;
        ((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).YC(2, null);
        ((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).YC(1, null);
    L39:
        if (com.yy.appbase.account.b.n() > 0) goto L41;
    L43:
        ((com.yy.hiyo.channel.anchorfansclub.b) getServiceManager().U(com.yy.hiyo.channel.anchorfansclub.b.class)).Zf(null);
        return;
    L41:
        if (com.yy.base.env.a.c() == false) goto L43;
        sendRequestRoomGameListMsg();
        goto L43
    L45:
        if (r2 != com.yy.framework.core.e.k) goto L48;
        com.yy.hiyo.gamelist.home.statistics.j.g();
        return;
    L48:
        if (r2 != com.yy.framework.core.e.e) goto L63;
        if ((r11 instanceof Boolean) == true) goto L52;
        return;
    L52:
        if (((Boolean) r11).booleanValue() == false) goto L59;
        u r13 = this.mHomeMainPage;
        if (r13 != null) goto L56;
    L58:
        startAnimation();
        return;
    L56:
        if (this.isHomeWindowShow == false) goto L58;
        r13.M();
        this.mHomeMainPage.N();
        goto L58
    L59:
        u r14 = this.mHomeMainPage;
        if (r14 == null) goto L82;
        r14.d0(1);
        return;
    L82:
        return;
    L63:
        if (r2 != com.yy.framework.core.e.i) goto L84;
        startAnimation();
        if (com.yy.appbase.account.b.n() <= 0) goto L70;
        if (com.yy.base.env.a.c() == true) goto L70;
        sendRequestRoomGameListMsg();
    L70:
        if (this.mNeedCheckToShowPushDialog == false) goto L85;
        PushPermissionTipManager.e(PushPermissionTipManager.Source.HOME_PAGE);
        this.mNeedCheckToShowPushDialog = false;
        return;
    L85:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.listener.c
    public void onBindViewHolder(com.yy.hiyo.gamelist.home.adapter.c r2, int r3) {
        this.mLifeCycleManager.onBindViewHolder(r2, r3);
    }

    @CallSuper
    public void onCardClick(com.yy.hiyo.gamelist.base.bean.d r8) {
        if (r8 != null) goto L7;
        com.yy.base.logger.m.d("FTHomePage.List.AbsMain", "onCardClick item is null", new Object[0]);
        return;
    L7:
        if (Math.abs(System.currentTimeMillis() - this.mLastClickStamp) >= ViewConfiguration.getDoubleTapTimeout()) goto L11;
        com.yy.base.logger.m.w("FTHomePage.List.AbsMain", "onCardClick click card interval less 500ms", new Object[0]);
        return;
    L11:
        if (checkMinSupportVersion(r8) == false) goto L13;
        this.mLastClickStamp = System.currentTimeMillis();
        this.mLifeCycleManager.g(r8);
        return;
    L13:
        com.yy.base.logger.m.d("FTHomePage.List.AbsMain", "onCardClick 不支持当前app版本", new Object[0]);
    }

    @Override // com.yy.hiyo.gamelist.home.listener.c
    public void onCreateViewHolder(com.yy.hiyo.gamelist.home.adapter.c r2) {
        this.mLifeCycleManager.onCreateViewHolder(r2);
    }

    public void onGuideHide() {
        com.yy.base.taskexecutor.u.X(new j(this), 100);
        com.yy.hiyo.gamelist.home.presenter.usertaganim.b r0 = this.mUserTagAnimPresenter;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.listener.c
    public void onHomeDataChanged(@Nullable List<? extends com.yy.hiyo.gamelist.base.bean.d> r2, boolean r3) {
        this.mHomeDatas = r2;
        u r0 = this.mHomeMainPage;
        if (r0 == null) goto L5;
        r0.setHomeListData(r2);
    L5:
        this.mLifeCycleManager.a(r2);
        checkUserAbTest();
        checkOpenGameListParam(r3);
    }

    public void onHomeMainHidden() {
        this.isHomeWindowShow = false;
        s r1 = this.mMainContainer;
        if (r1 == null) goto L5;
        r1.K();
    L13:
        this.mMainContainer.y3(1);
    L14:
        HomeMainModelCenter.INSTANCE.onHomeWindowHidden();
        HomeDialogCallbackWrap r0 = this.mHomeDialogCallbackWrap;
        if (r0 == null) goto L17;
        r0.k();
    L17:
        this.mLifeCycleManager.h();
        this.mMvpContext.E0(Lifecycle.Event.ON_STOP);
        stopAnimation(1);
        return;
    L5:
        if (this.destroyed == true) goto L14;
        int r2 = d1.l("game_home_crash", 1);
        com.yy.base.logger.m.d("FTHomePage.List.AbsMain", "onHomeMainHidden mMainContainer is null, type: %d", new Object[]{Integer.valueOf(r2)});
        if (r2 != 2) goto L10;
        initView();
    L9:
        this.mMainContainer.K();
        goto L13
    L10:
        if (r2 == 1) goto L14;
        goto L14
    }

    @Override // com.yy.hiyo.gamelist.home.listener.c
    public void onHomeMainShow() {
        this.mGameStartController.NO();
    }

    public void onHomeMainShown(boolean r5, boolean r6) {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "onHomeMainShown " + r5, new Object[0]);
        this.isHomeWindowShow = true;
        if (this.mMainContainer != null) goto L5;
        return;
    L5:
        HomeMainModelCenter.INSTANCE.onHomeWindowShown(r5, r6);
        this.mMainContainer.C7(r5, r6);
        com.yy.hiyo.gamelist.home.presenter.e.b(getCurrentWindow());
        z.i().l(y.a(com.yy.appbase.notify.a.B));
        this.mLifeCycleManager.f(r5);
        this.mMvpContext.E0(Lifecycle.Event.ON_RESUME);
        startAnimation();
        if (this.mShowCoinUnlockAnim == true) goto L8;
    L10:
        if (r5 == false) goto L12;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.gamelist.home.e(this), DELAY_INIT_TASK);
    L12:
        com.yy.yylite.commonbase.hiido.i.C("HomePage");
        getGameListTopUserInfoService().l();
        return;
    L8:
        if (this.mHasClickCoinGo == true) goto L10;
        this.mShowCoinUnlockAnim = false;
        this.mHasClickCoinGo = true;
        goto L10
    }

    public void onHomeWindowFirstShow() {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "onHomeWindowFirstShow", new Object[0]);
        initOnFirstShown();
        homeWindowFirstShowInner();
    }

    protected abstract void onInitPage();

    @Override // com.yy.location.a
    public void onLocationChanged(com.yy.location.e r8, boolean r9) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onLocationChanged isCache: ");
        r0.append(r9);
        r0.append(", locationInfo: ");
        String r1 = "null";
        if (r8 != null) goto L5;
        String r2 = "null";
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", r0.toString(), new Object[0]);
        if (r8 != null) goto L9;
        return;
    L9:
        if (r9 == true) goto L11;
        this.mLocationInfo = r8;
    L11:
        StringBuilder r10 = new StringBuilder();
        r10.append("onLocationChanged mLocationInfo: ");
        com.yy.location.e r11 = this.mLocationInfo;
        if (r11 != null) goto L14;
        String r12 = "null";
    L15:
        r10.append(r12);
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", r10.toString(), new Object[0]);
        StringBuilder r13 = new StringBuilder();
        r13.append("onLocationChanged myselfInfo: ");
        UserInfoKS r14 = this.myselfInfo;
        if (r14 == null) goto L19;
        r1 = String.valueOf(r14.uid);
    L19:
        r13.append(r1);
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", r13.toString(), new Object[0]);
        com.yy.location.e r15 = this.mLocationInfo;
        if (r15 == null) goto L25;
        UserInfoKS r16 = this.myselfInfo;
        if (r16 == null) goto L26;
        int r3 = r16.sex;
        this.mCurSex = r3;
        uploadLocationInfo(r3, (float) r15.f(), (float) this.mLocationInfo.e(), this.mLocationInfo.b(), this.mLocationInfo.g(), this.mLocationInfo.a());
        return;
    L26:
        return;
    L25:
        return;
    L14:
        r12 = r11.toString();
        goto L15
    L5:
        r2 = r8.toString();
        goto L6
    }

    public void onLocationFailed(int r3, String r4) {
        com.yy.base.logger.m.d("FTHomePage.List.AbsMain", "onLocationFailed errorCode: %s, errorMsg: %s。 had location permission: %s", new Object[]{Integer.valueOf(r3), r4, Boolean.valueOf(com.yy.location.d.d())});
    }

    protected void onLogin() {
        if (com.yy.base.g.q == false) goto L5;
        ((com.yy.hiyo.game.service.r) ServiceManagerProxy.getService(com.yy.hiyo.game.service.r.class)).Qz();
        ((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).Pw();
        ((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).Ib();
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).Nj(6, null, false);
    L5:
        z.i().l(y.a(com.yy.hiyo.im.a.a));
    }

    protected void onLoginOut() {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "onLoginOut clear home data", new Object[0]);
    }

    protected void onProcessHotOpen() {
    }

    @KvoMethodAnnotation(name = "sex", sourceClass = UserInfoKS.class)
    public void onSexUpdate(com.yy.base.event.kvo.b r3) {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "onSexUpdate:" + this.myselfInfo.sex, new Object[0]);
        uploadMySelfInfo(this.myselfInfo);
    }

    public void onTabHide(boolean r3) {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "onTabHide", new Object[0]);
        this.mOpenGameListParam = null;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabShow(boolean r3) {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "onTabShow", new Object[0]);
    }

    protected void onViewCreated() {
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        ((com.yy.appbase.abtest.m) getServiceManager().U(com.yy.appbase.abtest.m.class)).GN(this.userAbTestCallback);
    }

    public void openGameList(@NotNull com.yy.hiyo.gamelist.base.bean.e r7) {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "openGameList %s", new Object[]{r7.toString()});
        if (this.mHomeDatas != null) goto L7;
        this.mOpenGameListParam = r7;
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "openGameList game list is empty, cache param", new Object[0]);
        return;
    L7:
        if (r7.e() == false) goto L23;
        if (r7.d() < 0) goto L12;
        scrollToTargetPosition(r7.d());
        goto L23
    L12:
        if (r7.h() < 0) goto L15;
        scrollToTargetModule(r7.h());
        goto L23
    L15:
        if (r7.c() == null) goto L18;
        scrollToTargetGame(r7.c());
        goto L23
    L18:
        if (TextUtils.isEmpty(r7.a()) == true) goto L23;
        if (TextUtils.isEmpty(r7.g()) == true) goto L23;
        scrollByType(r7.g(), r7.a());
    L23:
        if (r7.f() == true) goto L25;
        return;
    L25:
        if (r7.c() != null) goto L27;
        return;
    L27:
        if (((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)) != null) goto L29;
        return;
    L29:
        GameExtraInfo r0 = new GameExtraInfo();
        if (r7.j() != null) goto L32;
        r0.setFirstEntType(FirstEntType.UNKNOWN.getValue());
    L44:
        r0.setSecEntType("-1");
        startGame(r7.c(), r0);
        return;
    L32:
        if (r7.j().getBooleanQueryParameter("fromH5", false) == false) goto L36;
        FirstEntType r1 = FirstEntType.H5;
    L34:
        r0.setFirstEntType(r1.getValue());
        r0.setThirdEntType(r7.j().toString());
        goto L44
    L36:
        if (r7.j().getBooleanQueryParameter("fromPush", false) == false) goto L39;
        r1 = FirstEntType.PUSH;
        goto L34
    L39:
        if (r7.j().getBooleanQueryParameter("fromBuy", false) == false) goto L41;
        r1 = FirstEntType.BUY;
        goto L34
    L41:
        r1 = FirstEntType.DDL;
        goto L34
    }

    public abstract void performClick(String r1);

    public void release() {
        com.yy.base.logger.m.l("FTHomePage.List.AbsMain", "release", new Object[0]);
        com.yy.location.d.i(this);
        if (this.userAbTestCallback == null) goto L5;
        ((com.yy.appbase.abtest.m) getServiceManager().U(com.yy.appbase.abtest.m.class)).GN(this.userAbTestCallback);
    L5:
        com.yy.hiyo.gamelist.base.listener.a r0 = this.mHomeDataChangedOneListener;
        if (r0 == null) goto L8;
        HomeMainModelCenter.INSTANCE.removeHomeDataListener(r0);
    L8:
        ((GameCollectPresenter) this.mMvpContext.getPresenter(GameCollectPresenter.class)).Pf();
        this.mMainContainer = null;
        this.mHomeMainPage = null;
        this.destroyed = true;
        if (y0.g() == true) goto L12;
        z.i().t(a0.w, this);
        z.i().t(a0.A, this);
        z.i().t(com.yy.framework.core.e.q, this);
        z.i().t(com.yy.framework.core.e.s, this);
        z.i().t(com.yy.framework.core.e.r, this);
        z.i().t(com.yy.framework.core.e.e, this);
        z.i().t(com.yy.framework.core.e.k, this);
        unregisterFromMsgDispatcher();
        return;
    }

    public void removeHomeListObserver(r.a r2) {
        this.mLifeCycleManager.j(r2);
    }

    public abstract void requestData();

    public abstract boolean scrollToTargetGame(String r1);

    public void scrollToTargetPosition(int r2) {
        u r0 = this.mHomeMainPage;
        if (r0 == null) goto L7;
        if (r2 < 0) goto L8;
        r0.a(r2);
        return;
    L8:
        return;
    }

    public void setClickIntercept(@Nullable com.yy.hiyo.gamelist.home.route.n.b r2) {
        this.mRoomListRoute.h(r2);
    }

    public void setOpenGameListParam(@NotNull com.yy.hiyo.gamelist.base.bean.e r1) {
        this.mOpenGameListParam = r1;
    }

    public void showDialog(com.yy.framework.core.ui.dialog.frame.f r2) {
        this.mDialogLinkManager.x(r2);
    }

    public void showGameCollectPanel(@NotNull com.yy.hiyo.gamelist.base.bean.a r3) {
        ((GameCollectPresenter) this.mMvpContext.getPresenter(GameCollectPresenter.class)).Uf(r3);
    }

    public void showLoginGuideDialog(int r2) {
        com.yy.hiyo.gamelist.home.presenter.e.a(getCurrentWindow(), r2);
    }

    protected void showUpdateDialog(Activity r9, String r10) {
        showDialog(new f0(x0.l(R.string.short_summary_min_support_version, new Object[]{r10}), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new a(this, r9)));
    }

    public void startAnimation() {
        u r0 = this.mHomeMainPage;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.isHomeWindowShow == false) goto L9;
        r0.M();
        return;
    }

    public void startGame(String r2) {
        startGame(r2, null);
    }

    @Override // com.yy.hiyo.gamelist.home.listener.c
    public void startGame(String r2, GameExtraInfo r3) {
        getHomeDialogCallbackWrap().n(r2, r3);
    }

    public void stopAnimation(int r2) {
        u r0 = this.mHomeMainPage;
        if (r0 == null) goto L6;
        r0.d0(r2);
        return;
    }
}
