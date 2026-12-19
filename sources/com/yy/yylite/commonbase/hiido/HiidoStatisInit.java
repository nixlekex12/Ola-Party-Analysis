package com.yy.yylite.commonbase.hiido;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.yylite.hiido.HiidoStatisticHelper;

/* JADX INFO: loaded from: classes10.dex */
public final enum HiidoStatisInit extends Enum<HiidoStatisInit> {
    private static final /* synthetic */ HiidoStatisInit[] $VALUES = null;
    public static final HiidoStatisInit INSTANCE = null;
    public static String STATISTIC_HIIDO_TEST_SERVER;
    private com.yy.hiidostatis.api.dns.a dnsBridge;
    private com.yy.yylite.hiido.bridge.a mConfig;
    private final com.yy.hiidostatis.api.f mOnStatisListener;
    private String mPushToken;
    private long mUid;

    class a implements com.yy.hiidostatis.api.f {
        final /* synthetic */ HiidoStatisInit a;

        a(HiidoStatisInit r1) {
            this.a = r1;
        }

        @Override // com.yy.hiidostatis.defs.interf.c
        public long a() {
            return HiidoStatisInit.b(this.a);
        }
    }

    static {
        HiidoStatisInit r0 = new HiidoStatisInit("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new HiidoStatisInit[]{r0};
        STATISTIC_HIIDO_TEST_SERVER = "http://datatest.hiido.com/c.gif";
    }

    private HiidoStatisInit(String r1, int r2) {
        super(r1, r2);
        this.mPushToken = "";
        this.mOnStatisListener = new a(this);
    }

    public static /* synthetic */ void a(HiidoStatisInit r0, com.yy.yylite.hiido.bridge.a r1) {
        r0.lambda$init$0(r1);
    }

    static /* bridge */ /* synthetic */ long b(HiidoStatisInit r2) {
        return r2.mUid;
    }

    private com.yy.yylite.hiido.b buildParam() {
        String r0 = getHiidoConfig().b();
        if (getHiidoConfig().g() == false) goto L5;
        com.yy.base.a.l("HiidoStatisInit", "init hiido with test env, test-appkey: %s, test-server: %s", new Object[]{r0, hiidoTestUrl()});
        String r1 = hiidoTestUrl();
    L6:
        boolean r6 = com.yy.base.g.f;
        String r7 = d1.p("hiido_report_host", "");
        String r4 = d1.p("hiido_backup_report_host", "");
        com.yy.base.a.l("HiidoStatisInit", "SensorMonitor: true", new Object[0]);
        return com.yy.yylite.hiido.b.u(com.yy.base.g.b).c(r0).m(this.mUid).b(getHiidoConfig().a()).k(this.mOnStatisListener).a(null).f(true).h(true).g(r6).l(r1).j(true).i(r7).d(r4).e();
    L5:
        r1 = "";
        goto L6
    }

    private void iniHiidoSdk(boolean r4, @Nullable com.yy.hiidostatis.api.dns.a r5) {
        com.yy.base.a.l("HiidoStatisInit", "iniHiidoSdk immediately: %s, mPushToken: %s", new Object[]{Boolean.valueOf(r4), this.mPushToken});
        if (r4 == false) goto L12;
        if (r5 != null) goto L8;
        com.yy.hiidostatis.api.dns.a r6 = this.dnsBridge;
        if (r6 == null) goto L8;
        r5 = r6;
    L8:
        initHiidoSdkImmediately(null, r5);
        if (com.yy.base.g.w == false) goto L13;
        onLogin(getUid());
        return;
    L13:
        return;
    }

    private void initHiidoOptions() {
        com.yy.yylite.hiido.b r0 = buildParam();
        com.yy.base.a.l("HiidoStatisInit", "initCrashSdkImmediately, mPushToken: %s, HiidoInitParam: %s", new Object[]{this.mPushToken, r0});
        HiidoStatisticHelper.INSTANCE.initHiidoOptions(r0);
    }

    private void initHiidoSdkImmediately(@Nullable String r2, @Nullable com.yy.hiidostatis.api.dns.a r3) {
        HiidoStatisticHelper.INSTANCE.initHiidoSdk(r2, r3);
        i.z();
    }

    private /* synthetic */ void lambda$init$0(com.yy.yylite.hiido.bridge.a r2) {
        iniHiidoSdk(true, r2.d());
    }

    public static HiidoStatisInit valueOf(String r1) {
        return (HiidoStatisInit) Enum.valueOf(HiidoStatisInit.class, r1);
    }

    public static HiidoStatisInit[] values() {
        return (HiidoStatisInit[]) $VALUES.clone();
    }

    public void configHiidoSdk(i.m r4, i.n r5, m r6) {
        com.yy.base.a.l("HiidoStatisInit", "configHiidoSdk %s %s %s", new Object[]{r4, r5, r6});
        if (r4 == null) goto L5;
        i.Y(r4);
    L5:
        if (r5 == null) goto L7;
        i.X(r5);
    L7:
        i.Z(r6);
    }

    public String getHiidoAppkey() {
        if (TextUtils.isEmpty(HiidoSDK.o().i()) == false) goto L7;
        return getHiidoConfig().b();
    L7:
        return HiidoSDK.o().i();
    }

    public com.yy.yylite.hiido.bridge.a getHiidoConfig() {
        com.yy.yylite.hiido.bridge.a r0 = this.mConfig;
        if (r0 != null) goto L6;
        com.yy.base.a.f("HiidoStatisInit", "config is null, please call init first!");
        return new com.yy.yylite.hiido.bridge.a.C2735a().c();
    L6:
        return r0;
    }

    public long getUid() {
        long r0 = this.mUid;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        return getHiidoConfig().f();
    }

    public String hiidoTestUrl() {
        String r0 = d1.o("STATISTIC_HIIDO_TEST_SERVER_KEY");
        if (TextUtils.isEmpty(r0) == true) goto L5;
        return r0;
    L5:
        return STATISTIC_HIIDO_TEST_SERVER;
    }

    public void init(final com.yy.yylite.hiido.bridge.a r4) {
        this.mConfig = r4;
        i.a = r4.e();
        initHiidoOptions();
        u.r(new k(this, r4), 3000);
    }

    public void onKickOff() {
        this.mUid = 0;
    }

    public void onLogin(long r4) {
        if (this.mUid == r4) goto L6;
        this.mUid = r4;
        reportPushToken(this.mPushToken);
        HiidoStatisticHelper.INSTANCE.updateUid(r4);
        return;
    }

    public void onLogout() {
        this.mUid = 0;
        reportPushToken(this.mPushToken);
    }

    public void reportPushToken(String r2) {
        this.mPushToken = r2;
        HiidoStatisticHelper.INSTANCE.updatePushToken(r2);
    }

    public void setDnsBridge(com.yy.hiidostatis.api.dns.a r1) {
        this.dnsBridge = r1;
    }

    public void setHiidoTestUrl(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        d1.y("STATISTIC_HIIDO_TEST_SERVER_KEY", r2);
        return;
    }
}
