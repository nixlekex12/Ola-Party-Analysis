package com.yy.hiyo.module.splash;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.y;
import com.yy.hiyo.app.ServiceManager;
import com.yy.hiyo.app.x;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.callback.u;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import net.ihago.base.srv.splash.RedirectTargetType;
import net.ihago.base.srv.splash.UserSplashConfig;

/* JADX INFO: loaded from: classes8.dex */
public class SplashController extends com.yy.framework.core.l implements m.b {
    private DefaultWindow a;
    private m b;
    private long c;
    private UserSplashConfig d;
    private boolean f;
    private boolean g;
    private boolean h;
    private String i;
    private boolean j;
    private final u k;

    @Nullable
    @Keep
    private OnAdLoadListener onAdLoadListener;

    class a implements u {
        final /* synthetic */ SplashController a;

        a(SplashController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.callback.u
        public void j2(GameInfoSource r1, List<GameInfo> r2) {
            SplashController.vO(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ SplashController a;

        class a implements Animator.AnimatorListener {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator r1) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator r4) {
                if (SplashController.wO(this.a.a) == null) goto L6;
                com.yy.base.logger.m.l("SplashController", "splash view anim end", new Object[0]);
                SplashController.wO(this.a.a).setLayerType(0, null);
                SplashController.yO(this.a.a).t(SplashController.wO(this.a.a));
                SplashController.xO(this.a.a, null);
                SplashController.zO(this.a.a, -1);
                return;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator r1) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator r3) {
                if (SplashController.wO(this.a.a) == null) goto L6;
                com.yy.base.logger.m.l("SplashController", "splash view anim start", new Object[0]);
                SplashController.wO(this.a.a).setLayerType(2, null);
                return;
            }
        }

        b(SplashController r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SplashController.wO(this.a) == null) goto L5;
            ObjectAnimator r0 = com.yy.base.ani.g.b(SplashController.wO(this.a), "alpha", new float[]{1.0f, 0.0f});
            r0.setDuration(150);
            r0.addListener(new a(this));
            r0.start();
        L5:
            SplashController.AO(this.a);
        }
    }

    class c implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ int a;
        final /* synthetic */ UserSplashConfig b;
        final /* synthetic */ SplashController c;

        c(SplashController r1, int r2, UserSplashConfig r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void o(c r0) {
            r0.p();
        }

        private /* synthetic */ void p() {
            SplashController.BO(this.c, false);
            SplashController.AO(this.c);
        }

        private void q(String r6) {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("startup_id", SplashController.CO(this.c).theme_id).p("function_id", r6).p("startup_sub_id", SplashController.CO(this.c).splash_id).p("type_id", "" + SplashController.CO(this.c).business_type).p("jump_target", "" + SplashController.CO(this.c).redirect_type).p("action_url", "" + SplashController.CO(this.c).action_url).p("stard_time", "" + SplashController.CO(this.c).start_time).p("end_time", "" + SplashController.CO(this.c).end_time).p("show_time", "" + ((SplashController.CO(this.c).end_time.longValue() - SplashController.CO(this.c).start_time.longValue()) / 60000)));
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void a() {
            q("startup_jump_click");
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
        public void n(com.yy.socialplatformbase.data.a r3) {
            com.yy.base.logger.m.l("SplashController", "showAppOpenAd onAdLoadSuccess adId: " + this.a, new Object[0]);
            com.yy.base.taskexecutor.u.X(new com.yy.hiyo.module.splash.c(this), this.b.resource_load_limit.longValue());
            q("show_startup");
            q("startup_jump_show");
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onAdClicked() {
            q("click_startup");
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, String r4) {
            com.yy.base.logger.m.d("SplashController", "showAppOpenAd onError adId: " + this.a + ", code: " + r3 + ", error: " + r4, new Object[0]);
            SplashController.BO(this.c, false);
            SplashController.AO(this.c);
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

    public SplashController(com.yy.framework.core.m r1) {
        super(r1);
        this.k = new a(this);
    }

    static /* synthetic */ void AO(SplashController r0) {
        r0.GO();
    }

    static /* synthetic */ boolean BO(SplashController r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ UserSplashConfig CO(SplashController r0) {
        return r0.d;
    }

    private void DO() {
        String r0 = this.i;
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() > 0) goto L8;
        return;
    L8:
        if (this.d == null) goto L10;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("startup_id", this.d.theme_id).p("function_id", "click_startup").p("startup_sub_id", this.d.splash_id).p("gid", this.d.game_id).p("type_id", "" + this.d.business_type).p("jump_target", "" + this.d.redirect_type).p("action_url", "" + this.d.action_url).p("stard_time", "" + this.d.start_time).p("end_time", "" + this.d.end_time).p("show_time", "" + ((this.d.end_time.longValue() - this.d.start_time.longValue()) / 60000)));
    L10:
        com.yy.base.logger.m.o();
        if (r0.startsWith("http://") == false) goto L13;
    L16:
        ((h0) getServiceManager().U(h0.class)).sw(r0, null);
    L17:
        this.i = null;
        return;
    L13:
        if (r0.startsWith("https://") == true) goto L16;
        Uri r1 = Uri.parse(r0);
        com.yy.appbase.kvomodule.e.m();
        x.e();
        ((i0) getServiceManager().U(i0.class)).FI(r1);
        goto L17
    }

    private void EO() {
        com.yy.base.logger.m.l("SplashController", "hideSplash %s, %s, isShowingAd %s", new Object[]{this.a, this.b, Boolean.valueOf(this.j)});
        this.f = true;
        if (this.j == false) goto L5;
        sendMessageSync(com.yy.hiyo.main.msg.a.g);
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.module.splash.b(this), this.d.resource_load_limit.longValue() + 1000);
        return;
    L5:
        sendMessageSync(com.yy.hiyo.main.msg.a.g);
        if (this.b == null) goto L8;
        LO();
        return;
    L8:
        GO();
    }

    private /* synthetic */ Unit FO(UserSplashConfig r5) {
        com.yy.base.logger.m.l("SplashController", "showAppOpenAd afterLoaded", new Object[0]);
        int r0 = p1.N(r5.advertise_id);
        ((com.yy.hiyo.wallet.base.h) ServiceManager.v().U(com.yy.hiyo.wallet.base.h.class)).b4(r0, null, AdvertiseType.AppOpen.type, new c(this, r0, r5));
        this.onAdLoadListener = null;
        return null;
    }

    private void GO() {
        if (p1.E(this.i) == true) goto L5;
        DO();
    L5:
        com.yy.base.env.l.E = false;
        com.yy.base.env.l.w0 = false;
        com.yy.appbase.useractionstat.a.k();
        sendMessage(com.yy.hiyo.main.msg.a.h);
        SplashManager r1 = SplashManager.INSTANCE;
        r1.setSplashViewShowIng(false);
        r1.releaseData();
        this.a = null;
    }

    private void HO() {
        List<GameInfo> r0 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getAllGameInfoList();
        SplashManager.INSTANCE.setGameIds(r0);
    }

    private boolean IO(boolean r9) {
        com.yy.base.logger.m.l("SplashController", "shouldShow isRestart: " + r9, new Object[0]);
        boolean r0 = com.yy.appbase.account.b.s();
        com.yy.base.logger.m.l("SplashController", "shouldShow isNewRegister : " + r0, new Object[0]);
        if (r0 == false) goto L5;
        return false;
    L5:
        int r1 = com.yy.base.g.a();
        com.yy.base.logger.m.l("SplashController", "shouldShow phoneType: " + r1, new Object[0]);
        if (r1 == 1) goto L19;
        if (r9 == false) goto L9;
    L11:
        long r4 = com.yy.appbase.account.b.n();
        com.yy.base.logger.m.l("SplashController", "shouldShow uid : " + r4, new Object[0]);
        if (r4 > 0) goto L14;
        return true;
    L14:
        boolean r10 = com.yy.appbase.e.h();
        com.yy.base.logger.m.l("SplashController", "shouldShow isDiskNotEnough : " + r10, new Object[0]);
        if (r10 == false) goto L17;
        return true;
    L17:
        boolean r11 = SplashManager.INSTANCE.needShowSplash();
        com.yy.base.logger.m.l("SplashController", "shouldShow needShowSplash: " + r11, new Object[0]);
        return r11;
    L9:
        if (r1 != 2) goto L11;
    L19:
        return true;
    }

    private void JO(final UserSplashConfig r4) {
        com.yy.base.logger.m.l("SplashController", "showAppOpenAd adId: " + r4.advertise_id, new Object[0]);
        if (com.yy.base.g.f == false) goto L5;
        ToastUtils.n(com.yy.base.g.b, "dev:Splash Ad " + r4.splash_id);
    L5:
        this.j = true;
        OnAdLoadListener r0 = new OnAdLoadListener();
        this.onAdLoadListener = r0;
        r0.c(new com.yy.hiyo.module.splash.a(this, r4));
    }

    private void KO(UserSplashConfig r6) {
        com.yy.base.logger.m.l("SplashController", "showSplashPage %s", new Object[]{r6});
        com.yy.base.env.l.w0 = true;
        if (r6.redirect_type.intValue() != RedirectTargetType.TargetAdvertise.getValue()) goto L5;
        JO(r6);
    L6:
        this.c = System.currentTimeMillis();
        com.yy.appbase.useractionstat.a.l();
        com.yy.appbase.useractionstat.a.n(this.d.resource_type.intValue());
        SplashManager r1 = SplashManager.INSTANCE;
        r1.setSplashViewShowIng(true);
        r1.recordShowData(this.d.splash_id);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("startup_id", r6.theme_id).p("function_id", "show_startup").p("startup_sub_id", r6.splash_id).p("gid", r6.game_id).p("type_id", "" + r6.business_type).p("jump_target", "" + this.d.redirect_type).p("action_url", "" + this.d.action_url).p("stard_time", "" + this.d.start_time).p("end_time", "" + this.d.end_time).p("show_time", "" + ((this.d.end_time.longValue() - this.d.start_time.longValue()) / 60000)));
        com.yy.appbase.useractionstat.b.B();
        return;
    L5:
        m r2 = new m(this.mContext, r6, this);
        this.b = r2;
        this.mWindowMgr.a(r2);
        StatusBarManager.INSTANCE.offsetView(this.mContext, this.b.getOffsetView(), this.a);
        goto L6
    }

    private void LO() {
        com.yy.base.logger.m.l("SplashController", "tryHideSplash, initSuccess: %b, countDownComplete: %b, postpone: %b", new Object[]{Boolean.valueOf(this.f), Boolean.valueOf(this.g), Boolean.valueOf(this.h)});
        if (this.f == true) goto L5;
        return;
    L5:
        if (this.g == true) goto L7;
        return;
    L7:
        if (this.h == true) goto L17;
        long r3 = System.currentTimeMillis() - this.c;
        com.yy.base.logger.m.l("SplashController", "try remove splash anim, delay: " + r3, new Object[0]);
        b r0 = new b(this);
        if (r3 <= 1000) goto L12;
        long r1 = 100;
    L13:
        com.yy.base.taskexecutor.u.X(r0, r1);
        return;
    L12:
        r1 = 1000 - r3;
        goto L13
    }

    private void MO(DefaultWindow r1) {
        this.a = r1;
    }

    public static /* synthetic */ void tO(SplashController r0) {
        r0.GO();
    }

    public static /* synthetic */ Unit uO(SplashController r0, UserSplashConfig r1) {
        return r0.FO(r1);
    }

    static /* synthetic */ void vO(SplashController r0) {
        r0.HO();
    }

    static /* synthetic */ m wO(SplashController r0) {
        return r0.b;
    }

    static /* synthetic */ m xO(SplashController r0, m r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ com.yy.framework.core.ui.f yO(SplashController r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ long zO(SplashController r0, long r1) {
        r0.c = r1;
        return r1;
    }

    @Override // com.yy.hiyo.module.splash.m.b
    public void Bg() {
        this.g = true;
        LO();
    }

    @Override // com.yy.hiyo.module.splash.m.b
    public void Qi() {
        this.g = true;
        LO();
        UserSplashConfig r0 = this.d;
        if (r0 == null) goto L5;
        String r1 = r0.splash_id;
    L6:
        com.yy.appbase.useractionstat.b.z(r1);
        return;
    L5:
        r1 = "";
        goto L6
    }

    @Override // com.yy.hiyo.module.splash.m.b
    public void ea(UserSplashConfig r5) {
        com.yy.base.logger.m.l("SplashController", "splashClick %s", new Object[]{r5});
        String r1 = r5.action_url;
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        SplashManager.INSTANCE.clickSplash(r5.splash_id);
        this.i = r1;
        this.g = true;
        LO();
        com.yy.appbase.useractionstat.b.A(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        int r5 = r4.what;
        if (r5 != com.yy.hiyo.main.msg.a.f) goto L6;
        com.yy.base.logger.m.l("SplashController", "SPLASH_POSTPONE_START", new Object[0]);
        this.h = true;
        Message r6 = Message.obtain();
        r6.what = com.yy.hiyo.main.msg.a.a;
        handleMessageSync(r6);
        return;
    L6:
        if (r5 != com.yy.hiyo.main.msg.a.e) goto L12;
        com.yy.base.logger.m.l("SplashController", "SPLASH_POSTPONE_FINISH", new Object[0]);
        if (this.h == false) goto L13;
        this.h = false;
        LO();
        return;
    L13:
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r5) {
        int r0 = r5.what;
        if (r0 != com.yy.hiyo.main.msg.a.a) goto L26;
        StringBuilder r6 = new StringBuilder();
        r6.append("SPLASH_SHOW, splashView is null: ");
        if (this.b != null) goto L7;
        boolean r1 = true;
    L8:
        r6.append(r1);
        com.yy.base.logger.m.b("SplashController", r6.toString(), new Object[0]);
        if (this.b != null) goto L38;
        if (com.yy.appbase.account.b.n() > 0) goto L13;
    L16:
        UserSplashConfig r7 = null;
    L17:
        this.d = r7;
        UserSplashConfig r8 = this.d;
        if (this.a == null) goto L24;
        if (r8 == null) goto L24;
        if (SplashManager.INSTANCE.needShowSplash() == false) goto L24;
        KO(r8);
        return Boolean.TRUE;
    L24:
        Bg();
        goto L38
    L13:
        if (DeepLinkService.a.u() != null) goto L16;
        r7 = SplashManager.INSTANCE.getWillLoadSplashData();
    L38:
        return Boolean.FALSE;
    L7:
        r1 = false;
        goto L8
    L26:
        if (r0 != com.yy.hiyo.main.msg.a.c) goto L30;
        return Boolean.valueOf(IO(((Boolean) r5.obj).booleanValue()));
    L30:
        if (r0 != com.yy.hiyo.main.msg.a.d) goto L35;
        Object r9 = r5.obj;
        if ((r9 instanceof DefaultWindow) == false) goto L38;
        MO((DefaultWindow) r9);
        goto L38
    L35:
        if (r0 != com.yy.hiyo.main.msg.a.b) goto L38;
        EO();
        goto L38
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r4 = r3.a;
        if (r4 != com.yy.framework.core.e.b) goto L8;
        this.a = null;
        this.b = null;
        this.d = null;
        return;
    L8:
        if (r4 != com.yy.framework.core.e.q) goto L13;
        if (p1.E(this.i) == true) goto L17;
        DO();
        return;
    L17:
        return;
    L13:
        if (r4 != com.yy.framework.core.e.i) goto L19;
        ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).addGameInfoListener(this.k, false);
        HO();
        return;
    }
}
