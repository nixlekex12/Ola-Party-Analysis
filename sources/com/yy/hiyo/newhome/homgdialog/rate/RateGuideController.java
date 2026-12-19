package com.yy.hiyo.newhome.homgdialog.rate;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.x;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.h1;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.SimpleGameResultBean;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.newhome.homgdialog.rate.ratescene.ChannelSpendTimeScene;
import com.yy.hiyo.newhome.homgdialog.rate.ratescene.GameTypeScene;
import com.yy.hiyo.newhome.homgdialog.rate.ratescene.HighQualityUserScene;
import com.yy.hiyo.newhome.homgdialog.rate.ratescene.StreakWinScene;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.NaviItemV5;
import ikxd.gameresult.PKWinStreakPush;
import ikxd.gameresult.PushProto;
import ikxd.gameresult.PushResultUri;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class RateGuideController extends com.yy.framework.core.k implements com.yy.hiyo.newhome.homgdialog.rate.a {
    private static final long F = 0;
    private boolean A;
    private final Runnable B;
    private final com.yy.appbase.unifyconfig.e<com.yy.appbase.unifyconfig.config.a> C;
    private final Runnable D;
    private final Runnable E;
    private int a;
    private int b;
    private boolean c;
    private int d;
    private boolean f;
    private boolean g;
    private int h;
    private r2 i;
    private int j;
    private int k;
    private com.yy.hiyo.proto.callback.f<PushProto> l;
    private final com.yy.hiyo.home.base.b m;
    private StreakWinScene n;
    private GameTypeScene o;
    private com.yy.hiyo.newhome.homgdialog.rate.ratescene.k p;
    private com.yy.hiyo.newhome.homgdialog.rate.ratescene.j q;
    private ChannelSpendTimeScene r;
    private HighQualityUserScene s;
    private com.yy.hiyo.newhome.homgdialog.rate.ratescene.a t;
    private com.yy.hiyo.newhome.homgdialog.rate.ratescene.b u;
    private com.yy.hiyo.newhome.homgdialog.rate.ratescene.i v;
    private com.yy.hiyo.newhome.homgdialog.rate.ratescene.c w;
    private com.yy.hiyo.newhome.homgdialog.rate.ratescene.h x;
    ReviewManager y;
    private boolean z;

    public @interface PopUpOrder {
    }

    class a implements com.yy.hiyo.newhome.homgdialog.rate.d.a {
        final /* synthetic */ RateGuideController a;

        /* JADX INFO: renamed from: com.yy.hiyo.newhome.homgdialog.rate.RateGuideController$a$a, reason: collision with other inner class name */
        class C2196a implements com.yy.hiyo.wallet.base.feedback.a {
            final /* synthetic */ a a;

            C2196a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.wallet.base.feedback.a
            public void onError(int r1, String r2) {
            }

            @Override // com.yy.hiyo.wallet.base.feedback.a
            public void onSuccess() {
                RateGuideController.DO(this.a.a).W().a();
                ToastUtils.l(com.yy.base.g.b, R.string.toast_dialog_make_complaints_success);
            }
        }

        a(RateGuideController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.newhome.homgdialog.rate.d.a
        public void a(@NotNull String r4) {
            Message r0 = new Message();
            Bundle r1 = new Bundle();
            r1.putString("feedback_content", RateGuideController.CO(this.a, r4));
            r1.putBoolean("feedback_silent", false);
            r0.what = com.yy.framework.core.d.REPORT_FEEDBACK;
            r0.arg1 = 5;
            r0.setData(r1);
            r0.obj = new C2196a(this);
            this.a.sendMessage(r0);
            RateGuideController.EO(this.a, "submit_click");
        }

        @Override // com.yy.hiyo.newhome.homgdialog.rate.d.a
        public void onClose() {
            RateGuideController.DO(this.a).W().a();
            RateGuideController.EO(this.a, "submit_close_click");
        }
    }

    class b implements com.yy.framework.core.ui.dialog.frame.f {
        final /* synthetic */ r2 a;
        final /* synthetic */ RateGuideController b;

        b(RateGuideController r1, r2 r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void a(b r0, DialogInterface r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(DialogInterface r1) {
            this.b.onClose();
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public /* synthetic */ void beforeShow(Dialog r1) {
            com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public int getId() {
            return com.yy.framework.core.ui.dialog.frame.g.x;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public void init(Dialog r3) {
            r3.setOnCancelListener(new p(this));
            RateGuidePage r0 = new RateGuidePage(RateGuideController.FO(this.b));
            r0.setShowScene(RateGuideController.GO(this.b));
            r3.setContentView(r0);
            r3.setCancelable(true);
            r3.setCanceledOnTouchOutside(false);
            r0.setGuideCallback(this.b);
            r0.setIsDefaultText(this.a.F);
        }
    }

    class c implements com.yy.hiyo.proto.callback.f<PushProto> {
        final /* synthetic */ RateGuideController a;

        c(RateGuideController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull PushProto r5) {
        L14:
            e = move-exception;
            com.yy.base.logger.m.e("RateGuideController", e);
            return;
        L4:
            if (r5.uri != PushResultUri.kPKWinStreakPush) goto L19;
            PKWinStreakPush r6 = PKWinStreakPush.ADAPTER.decode(r5.data);     // Catch: Exception -> L14
            if (r6 == null) goto L8;
            int r7 = com.yy.base.utils.r.p(r6.win_streak_count);     // Catch: Exception -> L14
        L10:
            if (RateGuideController.HO(this.a) == null) goto L12;
            RateGuideController.HO(this.a).l(r7);     // Catch: Exception -> L14
        L12:
            com.yy.base.logger.m.l("RateGuideController", "receive WinStreakPush win streak count " + r7, new Object[0]);     // Catch: Exception -> L14
            return;
        L8:
            r7 = 0;
            goto L10
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "ikxd_game";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((PushProto) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static /* synthetic */ class d {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[HomeNaviType.values().length];
            a = r0;
            r0[HomeNaviType.CHANNEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[HomeNaviType.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[HomeNaviType.DISCOVER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public interface e {
        void a(boolean r1, @PopUpOrder int r2);
    }

    static {
        F = TimeUnit.DAYS.toMillis(1);
    }

    public RateGuideController(com.yy.framework.core.m r2, com.yy.hiyo.home.base.b r3) {
        super(r2);
        this.a = 7;
        this.b = 3;
        this.c = true;
        this.j = 99;
        this.k = 1;
        this.z = true;
        this.B = new h(this);
        this.C = new i(this);
        this.D = new j(this);
        this.E = new k(this);
        this.m = r3;
        registerMessage(com.yy.hiyo.mixmodule.base.b.v);
        registerMessage(com.yy.hiyo.mixmodule.base.b.w);
        registerMessage(com.yy.hiyo.mixmodule.base.b.x);
        if (com.yy.base.g.s == true) goto L5;
        z.i().p(com.yy.framework.core.e.l, this);
    L6:
        this.y = ReviewManagerFactory.create(com.yy.base.g.b);
        return;
    L5:
        UO();
        goto L6
    }

    public static /* synthetic */ void AO(RateGuideController r0, Exception r1) {
        r0.iP(r1);
    }

    public static /* synthetic */ void BO(RateGuideController r0, com.yy.appbase.unifyconfig.config.a r1) {
        r0.eP(r1);
    }

    static /* synthetic */ String CO(RateGuideController r0, String r1) {
        return r0.IO(r1);
    }

    static /* synthetic */ com.yy.hiyo.home.base.b DO(RateGuideController r0) {
        return r0.m;
    }

    static /* synthetic */ void EO(RateGuideController r0, String r1) {
        r0.oP(r1);
    }

    static /* synthetic */ Context FO(RateGuideController r0) {
        return r0.mContext;
    }

    static /* synthetic */ int GO(RateGuideController r0) {
        return r0.j;
    }

    static /* synthetic */ StreakWinScene HO(RateGuideController r0) {
        return r0.n;
    }

    private String IO(String r2) {
        return r2 + "(kf)(pf)";
    }

    private boolean JO(@PopUpOrder int r5) {
        if (r5 != 15) goto L5;
    L12:
        boolean r6 = true;
    L13:
        PageType r2 = ((com.yy.appbase.service.home.a) getServiceManager().U(com.yy.appbase.service.home.a.class)).Ta();
        if (r6 == true) goto L16;
        return false;
    L16:
        if (r2 != PageType.DISCOVERY) goto L18;
    L19:
        return true;
    L18:
        if (r2 == PageType.CHAT) goto L19;
        return false;
    L5:
        if (r5 == 16) goto L12;
        if (r5 == 17) goto L12;
        if (r5 == 19) goto L12;
        r6 = false;
        goto L13
    }

    private boolean KO() {
        if (this.d != 0) goto L5;
    L7:
        return false;
    L5:
        if ((NO() - this.d) >= this.a) goto L7;
        return true;
    }

    private boolean LO(int r4) {
        if (r4 < this.b) goto L6;
        com.yy.base.logger.m.l("RateGuideController", "has reach rate limit: " + r4, new Object[0]);
        return true;
    L6:
        return false;
    }

    private int NO() {
        return (int) (System.currentTimeMillis() / F);
    }

    private static String OO() {
        return "rate_guide_never_show" + com.yy.appbase.account.b.n();
    }

    private static String PO() {
        return "rate_guide_click_no_thanks_at" + com.yy.appbase.account.b.n();
    }

    private static String QO() {
        return "key_show_rate_counts" + com.yy.appbase.account.b.n();
    }

    private int RO() {
        return d1.l(PO(), 0);
    }

    private void SO() {
        if (this.h < this.b) goto L5;
        qP(true);
        return;
    L5:
        wP();
        uP();
    }

    private void TO() {
        qP(true);
        r2 r0 = this.i;
        if (r0 != null) goto L6;
        ZO();
        return;
    L6:
        int r1 = r0.O1;
        if (r1 != 2) goto L9;
        rP();
        return;
    L9:
        if (r1 == 3) goto L11;
        ZO();
        return;
    L11:
        aP();
    }

    private void UO() {
        if (this.A == false) goto L5;
        return;
    L5:
        u.X(this.B, 5000);
        UnifyConfig.INSTANCE.registerListener(BssCode.COMMON_CONFIG, this.C);
    }

    private void VO() {
        this.d = RO();
        this.f = YO();
        this.h = d1.l(QO(), 0);
        if (this.c == true) goto L5;
    L17:
        uP();
        return;
    L5:
        if (com.yy.appbase.account.b.r() == true) goto L17;
        if (this.f == true) goto L17;
        if (LO(this.h) == true) goto L17;
        if (KO() == true) goto L17;
        if (this.i == null) goto L19;
        this.n = new StreakWinScene(this.i);
        this.o = new GameTypeScene(this.i);
        this.p = new com.yy.hiyo.newhome.homgdialog.rate.ratescene.k(this.i);
        this.q = new com.yy.hiyo.newhome.homgdialog.rate.ratescene.j(this.i);
        this.r = new ChannelSpendTimeScene(this.i);
        this.s = new HighQualityUserScene(this.i);
        this.t = new com.yy.hiyo.newhome.homgdialog.rate.ratescene.a(this.i);
        this.u = new com.yy.hiyo.newhome.homgdialog.rate.ratescene.b(this.i);
        this.v = new com.yy.hiyo.newhome.homgdialog.rate.ratescene.i(this.i);
        this.w = new com.yy.hiyo.newhome.homgdialog.rate.ratescene.c(this.i);
        this.x = new com.yy.hiyo.newhome.homgdialog.rate.ratescene.h(this.i);
        mP();
        return;
    }

    private void WO() {
        this.l = new c(this);
        com.yy.hiyo.proto.r.o().B(this.l);
    }

    private boolean XO() {
        com.yy.hiyo.newhome.v5.d r0 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        if (r0 != null) goto L5;
        return false;
    L5:
        NaviItemV5 r1 = r0.M().getSelectedItem();
        if (r1 != null) goto L8;
        return false;
    L8:
        int r2 = d.a[r1.getType().ordinal()];
        if (r2 != 1) goto L11;
    L15:
        return true;
    L11:
        if (r2 == 2) goto L15;
        if (r2 == 3) goto L15;
        return false;
    }

    public static boolean YO() {
        boolean r0 = d1.g(OO(), false);
        if (r0 == false) goto L5;
        com.yy.base.logger.m.l("RateGuideController", "isNeverShowRateGuide: " + r0, new Object[0]);
    L5:
        return r0;
    }

    private void ZO() {
        ((h0) getServiceManager().U(h0.class)).sw(UriProvider.M0(this.j, this.k), "");
    }

    private void aP() {
        sendMessage(com.yy.hiyo.mixmodule.base.b.i);
    }

    private /* synthetic */ void bP(com.yy.base.callback.a r2, r2 r3, boolean r4, int r5) {
        if (r2 == null) goto L4;
        r2.onResponse(Boolean.valueOf(r4));
    L4:
        if (r4 == false) goto L7;
        this.j = r5;
        tP(r3);
        return;
    }

    private /* synthetic */ void cP(e r2, Boolean r3) {
        if (r3.booleanValue() == false) goto L55;
        StreakWinScene r4 = this.n;
        if (r4 != null) goto L7;
    L11:
        com.yy.hiyo.newhome.homgdialog.rate.ratescene.k r5 = this.p;
        if (r5 != null) goto L14;
    L16:
        com.yy.hiyo.newhome.homgdialog.rate.ratescene.c r6 = this.w;
        if (r6 != null) goto L19;
    L21:
        com.yy.hiyo.newhome.homgdialog.rate.ratescene.h r7 = this.x;
        if (r7 != null) goto L24;
    L26:
        com.yy.hiyo.newhome.homgdialog.rate.ratescene.j r8 = this.q;
        if (r8 != null) goto L29;
    L31:
        ChannelSpendTimeScene r9 = this.r;
        if (r9 != null) goto L34;
    L36:
        com.yy.hiyo.newhome.homgdialog.rate.ratescene.a r10 = this.t;
        if (r10 != null) goto L39;
    L41:
        com.yy.hiyo.newhome.homgdialog.rate.ratescene.b r11 = this.u;
        if (r11 != null) goto L44;
    L46:
        com.yy.hiyo.newhome.homgdialog.rate.ratescene.i r12 = this.v;
        if (r12 != null) goto L49;
    L51:
        GameTypeScene r13 = this.o;
        if (r13 == null) goto L56;
        r13.f(r2);
        return;
    L56:
        return;
    L49:
        if (r12.d() == false) goto L51;
        int r14 = 16;
    L9:
        r2.a(true, r14);
        return;
    L44:
        if (r11.d() == false) goto L46;
        r14 = 19;
        goto L9
    L39:
        if (r10.d() == false) goto L41;
        r14 = 15;
        goto L9
    L34:
        if (r9.e() == false) goto L36;
        r14 = 13;
        goto L9
    L29:
        if (r8.d() == false) goto L31;
        r14 = 18;
        goto L9
    L24:
        if (r7.d() == false) goto L26;
        r14 = 17;
        goto L9
    L19:
        if (r6.d() == false) goto L21;
        r14 = 20;
        goto L9
    L14:
        if (r5.d() == false) goto L16;
        r14 = 14;
        goto L9
    L7:
        if (r4.d() == false) goto L11;
        r14 = 11;
        goto L9
    }

    private /* synthetic */ void dP() {
        vP(UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG));
        VO();
        com.yy.base.logger.m.l("RateGuideController", "update config data by runnable", new Object[0]);
    }

    private /* synthetic */ void eP(com.yy.appbase.unifyconfig.config.a r3) {
        u.Y(this.B);
        vP(r3);
        VO();
        com.yy.base.logger.m.l("RateGuideController", "requestConfigData update rateDialogSwitch: " + this.c + " isGuest: " + com.yy.appbase.account.b.r() + " isNeverShow: " + this.f + " reachLimit: " + LO(this.h) + " isFreeze: " + KO() + " rateInterval: " + this.a + " ratePopLimit: " + this.b, new Object[0]);
    }

    private /* synthetic */ void fP() {
        this.g = false;
        long r1 = System.currentTimeMillis();
        ChannelSpendTimeScene r3 = this.r;
        if (r3 == null) goto L5;
        r3.d(r1);
    L5:
        HighQualityUserScene r4 = this.s;
        if (r4 == null) goto L8;
        r4.f(r1);
    L8:
        com.yy.base.logger.m.l("RateGuideController", "auto update runnable millis: " + r1, new Object[0]);
    }

    private /* synthetic */ void gP() {
        MO(null);
    }

    private static /* synthetic */ void hP(Task r2) {
        com.yy.base.logger.m.l("RateGuideController", "launchReviewFlow completed", new Object[0]);
    }

    private /* synthetic */ void iP(Exception r3) {
        com.yy.base.logger.m.l("RateGuideController", "launchReviewFlow failed", new Object[0]);
        lP();
    }

    private /* synthetic */ void jP(Task r4) {
        if (r4.isSuccessful() == false) goto L5;
        com.yy.base.logger.m.l("RateGuideController", "requestReviewFlow  successful!", new Object[0]);
        ReviewInfo r5 = (ReviewInfo) r4.getResult();
        Task<Void> r6 = this.y.launchReviewFlow(getActivity(), r5);
        r6.addOnCompleteListener(new n());
        r6.addOnFailureListener(new o(this));
        return;
    L5:
        com.yy.base.logger.m.l("RateGuideController", "requestReviewFlow not successful! ", new Object[0]);
        lP();
    }

    private void kP(final e r2, r2 r3) {
        if (r3 != null) goto L4;
    L14:
        r2.a(false, 99);
        return;
    L4:
        if (r3.E == false) goto L14;
        if (this.f == true) goto L14;
        if (KO() == true) goto L14;
        if (LO(this.h) == true) goto L14;
        HighQualityUserScene r4 = this.s;
        if (r4 == null) goto L14;
        r4.i(new l(this, r2));
        goto L14
    }

    private void lP() {
        if (x.h(this.mContext) == true) goto L11;
        x.d(this.mContext, "market://details?id=com.live.party");     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.w("RateGuideController", "open google play error %s", new Object[]{e});
        x.d(this.mContext, "https://play.google.com/store/apps/details?id=com.live.party");
        return;
    }

    private void mP() {
        z.i().p(GameNotificationDef.GAME_RESULT, this);
        z.i().p(com.yy.appbase.notify.a.e0, this);
        z.i().p(com.yy.appbase.notify.a.f0, this);
        z.i().p(com.yy.appbase.notify.a.H, this);
        z.i().p(com.yy.appbase.notify.a.I, this);
        z.i().p(com.yy.framework.core.e.e, this);
        z.i().p(a1.a.m(), this);
        z.i().p(com.yy.appbase.notify.a.B0, this);
        z.i().p(com.yy.appbase.notify.a.d1, this);
        z.i().p(com.yy.appbase.notify.a.C0, this);
        z.i().p(com.yy.appbase.notify.a.m0, this);
        z.i().p(com.yy.appbase.notify.a.s0, this);
        z.i().p(com.yy.appbase.notify.a.D0, this);
        z.i().p(com.yy.appbase.notify.a.P, this);
        WO();
    }

    private void nP() {
        com.yy.hiyo.proto.r.o().S(this.l);
    }

    private void oP(String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025727").p("function_id", r3).p("source", String.valueOf(this.k)).p("pop_up_order", String.valueOf(this.j)));
    }

    private void qP(boolean r2) {
        this.f = r2;
        d1.u(OO(), r2);
        if (r2 == false) goto L6;
        uP();
        return;
    }

    private void rP() {
        this.m.W().x(new com.yy.hiyo.newhome.homgdialog.rate.d(new a(this)));
    }

    private void sP(r2 r3) {
        if (this.m != null) goto L6;
        return;
    L6:
        if (getCurrentWindow() != null) goto L8;
        return;
    L8:
        if ("HomePageNew".equals(getCurrentWindow().getWindowName()) == true) goto L11;
        return;
    L11:
        if (com.yy.framework.core.ui.dialog.frame.h.n() == false) goto L16;
        if (com.yy.framework.core.ui.dialog.frame.h.i() == com.yy.framework.core.ui.dialog.frame.g.x) goto L16;
        return;
    L16:
        if (XO() == false) goto L18;
    L20:
        this.m.W().x(new b(this, r3));
        com.yy.base.logger.m.l("RateGuideController", "showRateDialog: scene = " + this.j, new Object[0]);
        oP("show");
        return;
    L18:
        if (JO(this.j) == true) goto L20;
    }

    public static /* synthetic */ void tO(RateGuideController r0, e r1, Boolean r2) {
        r0.cP(r1, r2);
    }

    private void tP(r2 r3) {
        if (r3.P1 != RateGuideShowType.DIALOG.getValue()) goto L6;
        sP(r3);
    L8:
        String r4 = QO();
        int r0 = this.h;
        this.h = r0 + 1;
        d1.w(r4, r0);
        return;
    L6:
        if (r3.P1 != RateGuideShowType.IM_OFFICIAL_ACCOUNT.getValue()) goto L8;
        pP();
        goto L8
    }

    public static /* synthetic */ void uO(RateGuideController r0) {
        r0.fP();
    }

    private void uP() {
        com.yy.base.logger.m.l("RateGuideController", "unregisterNotifications", new Object[0]);
        z.i().t(GameNotificationDef.GAME_RESULT, this);
        z.i().t(com.yy.appbase.notify.a.e0, this);
        z.i().t(com.yy.appbase.notify.a.f0, this);
        z.i().t(com.yy.appbase.notify.a.H, this);
        z.i().t(com.yy.appbase.notify.a.I, this);
        z.i().t(com.yy.framework.core.e.e, this);
        z.i().t(a1.a.m(), this);
        z.i().t(com.yy.appbase.notify.a.B0, this);
        z.i().t(com.yy.appbase.notify.a.d1, this);
        z.i().t(com.yy.appbase.notify.a.C0, this);
        z.i().t(com.yy.appbase.notify.a.m0, this);
        z.i().t(com.yy.appbase.notify.a.s0, this);
        z.i().t(com.yy.appbase.notify.a.D0, this);
        z.i().t(com.yy.appbase.notify.a.P, this);
        nP();
    }

    public static /* synthetic */ void vO(RateGuideController r0, Task r1) {
        r0.jP(r1);
    }

    private void vP(com.yy.appbase.unifyconfig.config.a r2) {
        if ((r2 instanceof q2) == false) goto L6;
        r2 r3 = ((q2) r2).a();
        this.i = r3;
        this.a = r3.w1;
        this.b = r3.x1;
        this.c = r3.v1;
        this.k = r3.P1;
        return;
    }

    public static /* synthetic */ void wO(RateGuideController r0) {
        r0.gP();
    }

    private void wP() {
        this.d = NO();
        d1.w(PO(), this.d);
    }

    public static /* synthetic */ void xO(RateGuideController r0, com.yy.base.callback.a r1, r2 r2, boolean r3, int r4) {
        r0.bP(r1, r2, r3, r4);
    }

    public static /* synthetic */ void yO(Task r0) {
        hP(r0);
    }

    public static /* synthetic */ void zO(RateGuideController r0) {
        r0.dP();
    }

    public void MO(final com.yy.base.callback.a<Boolean> r3) {
        if (this.z == false) goto L6;
        if (r3 == null) goto L10;
        r3.onResponse(Boolean.FALSE);
        return;
    L10:
        return;
    L6:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L12;
        final r2 r1 = ((q2) r0).a();
        kP(new g(this, r3, r1), r1);
        return;
    }

    @Override // com.yy.hiyo.newhome.homgdialog.rate.a
    public void W1() {
        oP("complain_click");
        this.m.W().a();
        TO();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r2) {
        int r3 = r2.what;
        if (r3 != com.yy.hiyo.mixmodule.base.b.v) goto L6;
        oP("im_complain_click");
        TO();
        return;
    L6:
        if (r3 != com.yy.hiyo.mixmodule.base.b.w) goto L9;
        oP("im_fivestar_click");
        qP(true);
        lP();
        return;
    L9:
        if (r3 != com.yy.hiyo.mixmodule.base.b.x) goto L14;
        oP("im_show");
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r6) {
        super.notify(r6);
        int r0 = r6.a;
        if (r0 != GameNotificationDef.GAME_RESULT) goto L12;
        SimpleGameResultBean r7 = (SimpleGameResultBean) r6.b;
        if (this.n != null) goto L7;
        return;
    L7:
        if (r7.getResult() != GameDef.GameResult.GAME_WIN) goto L9;
        StreakWinScene r8 = this.n;
        r8.l(r8.e() + 1);
    L10:
        this.w.f();
        return;
    L9:
        this.n.k();
        goto L10
    L12:
        if (r0 == com.yy.framework.core.e.e) goto L14;
        int r1 = com.yy.appbase.notify.a.e0;
        if (r0 != r1) goto L23;
    L85:
        Object r2 = r6.b;
        if ((r2 instanceof com.yy.hiyo.wallet.base.revenue.gift.bean.d) == false) goto L111;
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r3 = (com.yy.hiyo.wallet.base.revenue.gift.bean.d) r2;
        com.yy.hiyo.newhome.homgdialog.rate.ratescene.k r4 = this.p;
        if (r4 == null) goto L90;
        r4.f(r3);
    L90:
        com.yy.hiyo.newhome.homgdialog.rate.ratescene.j r5 = this.q;
        if (r5 != null) goto L93;
        return;
    L93:
        if (r6.a != r1) goto L113;
        r5.g(r3);
        return;
    L113:
        return;
    L111:
        return;
    L23:
        if (r0 == com.yy.appbase.notify.a.f0) goto L85;
        if (r0 != com.yy.appbase.notify.a.H) goto L38;
        long r9 = System.currentTimeMillis();
        ChannelSpendTimeScene r10 = this.r;
        if (r10 == null) goto L30;
        r10.f(r9);
    L30:
        HighQualityUserScene r11 = this.s;
        if (r11 == null) goto L34;
        r11.k(r9);
    L34:
        if (this.g == true) goto L36;
        this.g = true;
        u.X(this.D, 600000);
    L36:
        this.w.e();
        u.Y(this.E);
        return;
    L38:
        if (r0 != com.yy.appbase.notify.a.I) goto L50;
        long r12 = System.currentTimeMillis();
        ChannelSpendTimeScene r13 = this.r;
        if (r13 == null) goto L42;
        r13.g(r12);
    L42:
        HighQualityUserScene r14 = this.s;
        if (r14 == null) goto L46;
        r14.l(r12);
    L46:
        if (this.g == false) goto L48;
        u.Y(this.D);
    L48:
        u.X(this.E, 1000);
        return;
    L50:
        if (r0 != com.yy.framework.core.e.l) goto L53;
        UO();
        return;
    L53:
        if (r0 == a1.a.m()) goto L55;
        int r15 = r6.a;
        if (r15 != com.yy.appbase.notify.a.B0) goto L66;
        PageType r16 = (PageType) r6.b;
        if (r16 != PageType.CHAT) goto L63;
    L67:
        MO(null);
        return;
    L63:
        if (r16 == PageType.DISCOVERY) goto L67;
        return;
    L66:
        if (r15 == com.yy.appbase.notify.a.d1) goto L67;
        if (r15 != com.yy.appbase.notify.a.C0) goto L72;
        this.v.j(((Long) r6.b).longValue());
        return;
    L72:
        if (r15 != com.yy.appbase.notify.a.m0) goto L77;
        Object r17 = r6.b;
        if ((r17 instanceof List) == false) goto L108;
        this.u.h((List) r17);
        return;
    L108:
        return;
    L77:
        if (r15 == com.yy.appbase.notify.a.s0) goto L67;
        if (r15 == com.yy.appbase.notify.a.D0) goto L67;
        if (r15 == com.yy.appbase.notify.a.P) goto L67;
        return;
    L55:
        if (((h1) r6.b).c() != 2) goto L104;
        this.t.i();
        goto L67
    L104:
        return;
    L14:
        if (((Boolean) r6.b).booleanValue() == true) goto L16;
        return;
    L16:
        if (getCurrentWindow() != null) goto L18;
        return;
    L18:
        if ("HomePageNew".equals(getCurrentWindow().getWindowName()) == true) goto L67;
    }

    @Override // com.yy.hiyo.newhome.homgdialog.rate.a
    public void onClose() {
        oP("close_click");
        SO();
        this.m.W().a();
    }

    public void onHomeMainHidden() {
        this.z = false;
    }

    public void pP() {
        ImMessageDBBean r0 = com.yy.hiyo.im.n.a.f(10, t.a(this.j).getSecond(), System.currentTimeMillis(), 66);
        r0.setExtra("sdfasdf");
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).wx().f(r0);
        SO();
        com.yy.base.logger.m.l("RateGuideController", "send offical msg: " + this.j, new Object[0]);
    }

    @Override // com.yy.hiyo.newhome.homgdialog.rate.a
    public void wd() {
        oP("five_star_click");
        qP(true);
        this.m.W().a();
        this.y.requestReviewFlow().addOnCompleteListener(new m(this));
    }
}
