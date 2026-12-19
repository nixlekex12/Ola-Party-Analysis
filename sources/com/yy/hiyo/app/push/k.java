package com.yy.hiyo.app.push;

import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.push.PushNotification;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.pushsvc.IAcquireAppState;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.facknotification.FakeNotificationConfig;
import com.yy.pushsvc.facknotification.FakeNotificationManager;
import com.yy.pushsvc.grouping.GroupingEntity;
import com.yy.pushsvc.locknotification.LockNotificationManager;
import com.yy.pushsvc.receiver.YYPushKitErrorCodes;
import com.yy.pushsvc.receiver.YYPushMsgDispatcher;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.template.TemplateConfig;
import com.yy.pushsvc.template.TemplateManager;
import com.yy.pushsvc.undisturb.UndisturbEntity;
import com.yy.pushsvc.util.ReportThirdTokenOption;
import com.yy.yylite.commonbase.hiido.HiidoStatisInit;
import common.Header;
import ikxd.msg.IM;
import ikxd.msg.OsType;
import ikxd.msg.RegTokenReq;
import ikxd.msg.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class k {
    private static final AtomicBoolean a = null;
    private static final AtomicBoolean b = null;
    private static volatile int c;
    private static volatile String d;
    private static volatile com.yy.base.taskexecutor.j e;
    private static final ArrayList<Runnable> f = null;
    private static final AtomicBoolean g = null;
    private static final Runnable h = null;

    class a implements com.yy.hiyo.push.c.a {

        /* JADX INFO: renamed from: com.yy.hiyo.app.push.k$a$a, reason: collision with other inner class name */
        class C1036a implements YYPush.IYYPushTokenCallback {
            final /* synthetic */ a a;

            C1036a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.pushsvc.YYPush.IYYPushTokenCallback
            public void onFailed(YYPushKitErrorCodes r4) {
                com.yy.base.logger.m.d("PushHelper", "push TokenCallback fail:" + r4, new Object[0]);
                k.F(r4.ordinal());
            }

            @Override // com.yy.pushsvc.YYPush.IYYPushTokenCallback
            public void onSuccess(String r5) {
                com.yy.base.logger.m.l("PushHelper", "push TokenCallback success:" + r5, new Object[0]);
                k.G(r5);
                if (p1.E(k.g()) == true) goto L5;
            L7:
                k.h(r5);
                k.I();
                k.n();
                return;
            L5:
                if (p1.G(r5) == false) goto L7;
                k.j(0);
                k.l().set(false);
                k.m().set(false);
                goto L7
            }

            @Override // com.yy.pushsvc.YYPush.IYYPushTokenCallback
            public void onUpdateServerUninstallFcmToken(String r2) {
                com.yy.appbase.thirdreport.h.a.k(r2);
            }
        }

        class b implements IAcquireAppState {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // com.yy.pushsvc.IAcquireAppState
            public List<GroupingEntity> getGroupingEntitys() {
                return PushParamUtil.a.a();
            }

            @Override // com.yy.pushsvc.IAcquireAppState
            public UndisturbEntity getUndisturbEntity() {
                UndisturbEntity r0 = PushParamUtil.b();
                com.yy.base.logger.m.l("PushHelper", "getUnDisturbEntity " + r0.toString(), new Object[0]);
                return r0;
            }

            @Override // com.yy.pushsvc.IAcquireAppState
            public boolean isOpenApp() {
                if (com.yy.base.env.l.y() >= 1) goto L7;
                return false;
            L7:
                return true;
            }

            @Override // com.yy.pushsvc.IAcquireAppState
            public boolean isTodayClick() {
                boolean r0 = p1.k(d1.p("key_push_click_data", ""), com.yy.base.utils.l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd"));
                com.yy.base.logger.m.l("PushHelper", "isTodayClick: " + r0, new Object[0]);
                return r0;
            }

            @Override // com.yy.pushsvc.IAcquireAppState
            public boolean isUnDisturb() {
                return com.yy.appbase.push.l.h();
            }
        }

        a() {
        }

        @Override // com.yy.hiyo.push.c.a
        public void onFinish() {
            YYPush.getInstance().init(com.yy.base.g.b, new C1036a(this), "2882303761518466440", "5781846654440", VersionUtils.a.f(), com.yy.hiyo.module.push.g.h());
            YYPush.getInstance().setAcquireAppState(new b(this));
            FakeNotificationManager.getInstance().init(com.yy.base.g.b).setFakeConfig(new FakeNotificationConfig(true, false, true, 3000));
            LockNotificationManager.getInstance().init(com.yy.base.g.b, true);
            com.yy.base.logger.m.l("PushHelper", "initPush end", new Object[0]);
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<IM> {
        b() {
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IM) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.logger.m.d("PushHelper", "更新pushToken失败", new Object[0]);
            k.k();
            k.m().set(false);
            if (k.i() >= 5) goto L5;
            k.n();
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            if (r5 == true) goto L6;
            com.yy.base.logger.m.d("PushHelper", "更新pushToken超时", new Object[0]);
            k.k();
            k.m().set(false);
            if (k.i() >= 5) goto L6;
            k.n();
        L6:
            return r5;
        }

        public void m(@Nullable IM r7) {
            k.m().set(false);
            if (r7 != null) goto L5;
            return;
        L5:
            Header r8 = r7.header;
            if (r8 != null) goto L8;
            return;
        L8:
            if (r8.code.longValue() != 0) goto L12;
            k.j(0);
            k.l().set(true);
            com.yy.base.logger.m.l("PushHelper", "更新pushToken成功，code: " + r8.code + ", lang:" + r8.lang, new Object[0]);
            return;
        }
    }

    static {
        a = new AtomicBoolean(false);
        b = new AtomicBoolean(false);
        c = 0;
        f = new ArrayList(5);
        g = new AtomicBoolean(false);
        h = new e();
    }

    private k() {
    }

    private static /* synthetic */ void A(long r1) {
        com.yy.base.logger.m.l("PushHelper", "call unBindAccount code = " + YYPush.getInstance().unBindAccount(String.valueOf(r1)), new Object[0]);
    }

    public static void B() {
        com.yy.base.logger.m.l("PushHelper", "pre init push msg callback", new Object[0]);
        YYPushMsgDispatcher.getInstance().init(com.yy.base.g.b, com.yy.hiyo.module.push.g.h());
    }

    public static void C() {
        p();
    }

    public static void D() {
        String r0 = com.yy.base.utils.filestorage.b.l().d(true, com.yy.base.env.b.a).getAbsolutePath() + File.separator + "sdklog";
        com.yy.base.logger.m.l("PushHelper", "set push log path: " + r0, new Object[0]);
        AppPushInfo.setLogPath(com.yy.base.g.b, r0);
        YYPush.getInstance().setLogHandle(new i());
    }

    public static void E() {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("ifield", "1");
        r0.h("perftype", "hago_push_init");
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    public static void F(int r3) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.f("ifield", r3);
        r0.h("perftype", "hago_push_init_fail");
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    public static void G(String r3) {
        if (r3 != null) goto L4;
        r3 = "";
    L4:
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("sfield", r3);
        r0.h("perftype", "hago_push_init_success");
        com.yy.yylite.commonbase.hiido.i.M(r0);
        HiidoStatisInit.INSTANCE.reportPushToken(r3);
    }

    public static void H(final long r4) {
        if (g.get() == false) goto L5;
        com.yy.base.logger.m.l("PushHelper", "call unBindAccount code = " + YYPush.getInstance().unBindAccount(String.valueOf(r4)) + " uid=" + r4, new Object[0]);
        return;
    L5:
        ArrayList<Runnable> r0 = f;
        monitor-enter(r0);
        r0.add(new j(r4));     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public static void I() {
        com.yy.base.logger.m.l("PushHelper", "update tag", new Object[0]);
        com.yy.hiyo.im.base.q.f();
    }

    public static /* synthetic */ void a(String r0) {
        z(r0);
    }

    public static /* synthetic */ void b(long r0) {
        A(r0);
    }

    public static /* synthetic */ void c(long r0) {
        w(r0);
    }

    public static /* synthetic */ void d() {
        v();
    }

    public static /* synthetic */ void e() {
        y();
    }

    public static /* synthetic */ void f(long r0) {
        x(r0);
    }

    static /* synthetic */ String g() {
        return d;
    }

    static /* synthetic */ String h(String r0) {
        d = r0;
        return r0;
    }

    static /* synthetic */ int i() {
        return c;
    }

    static /* synthetic */ int j(int r0) {
        c = r0;
        return r0;
    }

    static /* synthetic */ int k() {
        int r0 = c;
        c = r0 + 1;
        return r0;
    }

    static /* synthetic */ AtomicBoolean l() {
        return a;
    }

    static /* synthetic */ AtomicBoolean m() {
        return b;
    }

    static /* synthetic */ void n() {
        p();
    }

    public static void o(final long r2) {
        if (g.get() == false) goto L5;
        com.yy.base.taskexecutor.u.q(new f(r2));
    L9:
        p();
        return;
    L5:
        ArrayList<Runnable> r0 = f;
        monitor-enter(r0);
        r0.add(new g(r2));     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    private static void p() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        if (a.get() == false) goto L7;
        return;
    L7:
        if (b.compareAndSet(false, true) == false) goto L15;
        long r0 = ((long) c) * 1000;
        if (r0 <= 5000) goto L11;
        r0 = 5000;
    L11:
        com.yy.base.logger.m.l("PushHelper", "checkNeedSendToken delay: " + r0, new Object[0]);
        com.yy.base.taskexecutor.u.r(h, r0);
        return;
    }

    public static void q() {
        com.yy.base.logger.m.l("PushHelper", "clear tag", new Object[0]);
        com.yy.hiyo.im.base.q.b();
    }

    private static com.yy.base.taskexecutor.j r() {
        if (e != null) goto L15;
        monitor-enter(k.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (e != null) goto L9;
        e = com.yy.base.taskexecutor.u.k();     // Catch: Throwable -> L11
    L9:
        monitor-exit(k.class);     // Catch: Throwable -> L11
    L15:
        return e;
    }

    public static void s() {
        if (g.compareAndSet(false, true) == false) goto L6;
        t();
        com.yy.base.taskexecutor.u.X(new h(), 2000);
        return;
    }

    private static void t() {
        com.yy.base.logger.m.l("PushHelper", "initPush begin", new Object[0]);
        D();
        if (com.yy.base.utils.g.e() == false) goto L9;
        com.yy.appbase.envsetting.a r1 = com.yy.appbase.envsetting.a.j();
        if (r1 == null) goto L9;
        if (r1.h() != EnvSettingType.Test) goto L9;
        com.yy.base.logger.m.l("PushHelper", "setPushTestEnv", new Object[0]);
        boolean r2 = true;
    L10:
        AppPushInfo.setTestEnv(com.yy.base.g.b, r2);
        if (r2 == false) goto L13;
        String r3 = "push_sdk_domain_test";
    L14:
        String r4 = d1.p(r3, "olaparty.com");
        com.yy.base.logger.m.l("PushHelper", "new push host: " + r4, new Object[0]);
        AppPushInfo.setPushDomain(com.yy.base.g.b, r4);
        if (com.yy.base.g.f == false) goto L20;
        com.yy.appbase.unifyconfig.config.a r5 = UnifyConfig.INSTANCE.getConfigData(BssCode.ACCOUNT_ASYNC_TIME);
        int r6 = 86400;
        if ((r5 instanceof com.yy.appbase.unifyconfig.config.f) == false) goto L19;
        r6 = ((com.yy.appbase.unifyconfig.config.f) r5).a();
    L19:
        AppPushInfo.setAccountSyncPeriod(r6);
        AppPushInfo.setIsNeedAccountSync(true);
    L20:
        boolean r7 = d1.g("push_oppo_passthrough_enable", true);
        com.yy.base.logger.m.l("PushHelper", "push oppo passthrough enable: " + r7, new Object[0]);
        AppPushInfo.setOppoPassthroughEnable(com.yy.base.g.b, r7);
        int r8 = d1.l("push_sdk_new_stat_sample", 100);
        com.yy.base.logger.m.l("PushHelper", "push lifecycle stat sample: " + r8, new Object[0]);
        AppPushInfo.setPushLifecycleStatSample(com.yy.base.g.b, r8);
        AppPushInfo.setStatisticsReportEnable(d1.g("push_statistic_enable", false));
        boolean r9 = d1.g("push_fetch_msg", true);
        boolean r10 = d1.g("push_fetch_use_http", true);
        YYPush.getInstance().setFetchOutlineMsgEnable(r9);
        YYPush.getInstance().setFetchOutlineUseHttp(r10);
        boolean r11 = d1.g("push_fetch_service_use_bind", true);
        com.yy.base.logger.m.l("PushHelper", "outline fetch enable: " + r9 + ", use http: " + r10 + ", service bind: " + r11, new Object[0]);
        AppPushInfo.setUseBindFetchOutlineService(r11);
        boolean r12 = d1.g("key_push_sdk_ext_report_switch", false);
        YYPush.getInstance().setExtReportEnble(r12);
        StringBuilder r13 = new StringBuilder();
        r13.append("ext report enable: ");
        r13.append(r12);
        com.yy.base.logger.m.l("PushHelper", r13.toString(), new Object[0]);
        ReportThirdTokenOption r14 = AppPushInfo.getThirdTokenReportOption();
        r14.setEnableOptimize(d1.g("push_token_report_opt", true));
        r14.setReportInterval((int) d1.n("push_token_report_interval", 86400));
        com.yy.base.logger.m.l("PushHelper", "report third token opt: %b, interval: %d", new Object[]{Boolean.valueOf(r14.isEnableOptimize()), Integer.valueOf(r14.getReportInterval())});
        TemplateConfig r0 = new TemplateConfig();
        r0.setSmallIconResourceId(PushNotification.e.f());
        r0.setLargeIconResourceId(R.drawable.ico_hago);
        r0.setEfoxAppid("HagoParty");
        r0.setLargeImgPriority(true);
        r0.setGlideListener(new d());
        TemplateManager.getInstance().setConfig(r0);
        com.yy.hiyo.push.c.a(YYPush.getInstance(), new a());
        E();
        return;
    L13:
        r3 = "push_sdk_domain";
    L9:
        r2 = false;
        goto L10
    }

    public static void u() {
        com.yy.base.logger.m.l("PushHelper", "init tag", new Object[0]);
        com.yy.hiyo.im.base.q.d();
    }

    private static void v() {
        if (p1.E(d) == true) goto L5;
        String r0 = d;
        String r1 = "send 非空token";
    L6:
        RegTokenReq r2 = new RegTokenReq.Builder().token(r0).ostype(OsType.ANDROID).build();
        Header r3 = com.yy.hiyo.proto.r.o().l("ikxd_msg_d");
        IM r4 = new IM.Builder().header(r3).uri(Uri.kUriRegTokenReq).reg_token_req(r2).build();
        if (r3 == null) goto L9;
        com.yy.base.logger.m.l("PushHelper", r1 + ", 客户端上报的语言: %s, seqId: %d", new Object[]{r3.lang, r3.seqid});
    L9:
        com.yy.hiyo.proto.r.o().G(r4, new b());
        return;
    L5:
        r0 = "0";
        r1 = "send 空token";
        goto L6
    }

    private static /* synthetic */ void w(long r3) {
        com.yy.base.logger.m.l("PushHelper", "call bindAccount code = " + YYPush.getInstance().bindAccount(String.valueOf(r3)) + " uid=" + r3, new Object[0]);
    }

    private static /* synthetic */ void x(long r1) {
        com.yy.base.logger.m.l("PushHelper", "call bindAccount code = " + YYPush.getInstance().bindAccount(String.valueOf(r1)), new Object[0]);
    }

    private static /* synthetic */ void y() {
        ArrayList<Runnable> r0 = f;
        monitor-enter(r0);
        Iterator<Runnable> r1 = r0.iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        Runnable r2 = r1.next();     // Catch: Throwable -> L11
        r().execute(r2, 0);     // Catch: Throwable -> L11
        goto L6
    L8:
        f.clear();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private static /* synthetic */ void z(String r2) {
        com.yy.base.logger.m.l("PushHelper", r2, new Object[0]);
    }
}
