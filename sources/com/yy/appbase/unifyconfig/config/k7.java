package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k7 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private LoginCommon a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final boolean a() {
            return com.yy.base.utils.d1.g("enable_select_country_china", true);
        }

        @JvmStatic
        public final boolean b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOGIN_COMMON);
            if ((r0 instanceof k7) == true) goto L5;
            return false;
        L5:
            return ((k7) r0).d().getBannedConfig().a();
        }

        @JvmStatic
        public final int c(int r2) {
            int r0 = com.yy.base.utils.d1.l("fast_login_max_count", r2);
            if (r0 > 0) goto L6;
            return r2;
        L6:
            return r0;
        }

        @JvmStatic
        public final long d() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOGIN_COMMON);
            if ((r0 instanceof k7) == true) goto L5;
            return 500;
        L5:
            return ((k7) r0).d().getBannedConfig().b();
        }

        @JvmStatic
        public final int e() {
            int r0 = com.yy.base.utils.d1.l("wait_main_approve_interval_seconds", 2);
            if (r0 > 0) goto L6;
            return 5;
        L6:
            return r0;
        }

        @JvmStatic
        public final boolean f() {
            return com.yy.base.utils.d1.g("device_manage_enable", true);
        }

        @JvmStatic
        public final boolean g() {
            return com.yy.base.utils.d1.g("remove_fast_login_by_kick_off", true);
        }
    }

    static {
        b = new a(null);
    }

    public k7() {
        this.a = new LoginCommon();
    }

    public static /* synthetic */ void a(String r0, k7 r1) {
        h(r0, r1);
    }

    @JvmStatic
    public static final boolean b() {
        return b.a();
    }

    @JvmStatic
    public static final boolean c() {
        return b.b();
    }

    @JvmStatic
    public static final int e(int r1) {
        return b.c(r1);
    }

    @JvmStatic
    public static final long f() {
        return b.d();
    }

    @JvmStatic
    public static final boolean g() {
        return b.f();
    }

    private static final void h(String r3, k7 r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("LoginCommon", "json " + r3, new Object[0]);
        LoginCommon r5 = (LoginCommon) com.yy.base.utils.json.a.b(r3, LoginCommon.class);
        if (r5 != null) goto L5;
        r5 = new LoginCommon();
    L5:
        r4.a = r5;
        com.yy.base.utils.d1.w("fast_login_max_count", r5.getFastLoginMaxCount());
        com.yy.base.utils.d1.w("wait_main_approve_time_out_seconds", r4.a.getWaitMainDeviceApproveTimeoutSeconds());
        com.yy.base.utils.d1.w("wait_main_approve_interval_seconds", r4.a.getWaitMainDeviceApproveIntervalSeconds());
        com.yy.base.utils.d1.u("remove_fast_login_by_kick_off", r4.a.getRemoveKickOff());
        com.yy.base.utils.d1.u("device_manage_enable", r4.a.isDeviceManageEnable());
        com.yy.base.utils.d1.u("enable_select_country_china", r4.a.getEnableSelectCountryChina());
    }

    @JvmStatic
    public static final boolean i() {
        return b.g();
    }

    @NotNull
    public final LoginCommon d() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.LOGIN_COMMON;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable final String r2) {
        com.yy.base.taskexecutor.u.q(new j7(r2, this));
    }
}
