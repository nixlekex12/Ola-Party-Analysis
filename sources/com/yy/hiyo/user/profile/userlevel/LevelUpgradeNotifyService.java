package com.yy.hiyo.user.profile.userlevel;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.proto.r;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.rec.srv.userlevel.UserLevelNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class LevelUpgradeNotifyService implements com.hgrouter.service.b {

    @NotNull
    public static final a c = null;

    @NotNull
    private final m a;

    @NotNull
    private final kotlin.j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public LevelUpgradeNotifyService(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        this.b = k.b(new LevelUpgradeNotifyService$handler$2(this));
        kotlin.j r3 = k.b(new LevelUpgradeNotifyService$mCommonNotify$2(this));
        r.o().B(b(r3));
    }

    private static final com.yy.hiyo.proto.callback.f<UserLevelNotify> b(kotlin.j<LevelUpgradeNotifyService$mCommonNotify$2.a> r0) {
        return r0.getValue();
    }

    public static final /* synthetic */ void c(LevelUpgradeNotifyService r0, UserLevelNotify r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ void d(LevelUpgradeNotifyService r0, UserLevelNotify r1) {
        r0.i(r1);
    }

    public static final /* synthetic */ void e(LevelUpgradeNotifyService r0) {
        r0.l();
    }

    private final Handler f() {
        return (Handler) this.b.getValue();
    }

    private final void h(UserLevelNotify r4) {
        com.yy.base.logger.m.l("LevelUpgradeNotifyService", "handleLevelUpgrade notify = " + r4, new Object[0]);
        f().removeMessages(1);
        Message r0 = Message.obtain();
        r0.what = 1;
        r0.obj = r4;
        f().sendMessageDelayed(r0, CrashConfig.DEFAULT_ANR_WATCHDOG_INTERVAL);
    }

    private final void i(UserLevelNotify r5) {
        com.yy.base.logger.m.l("LevelUpgradeNotifyService", "handleTaskAccomplish notify = " + r5, new Object[0]);
        Context r0 = com.yy.base.g.b;
        f.a r2 = f.a;
        Integer r6 = r5.add_score_for_new.add_score;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.add_score_for_new.add_score");
        ToastUtils.q(r0, r2.f(r6.intValue()), 0);
    }

    private final void l() {
        if (((l) ServiceManagerProxy.getService(l.class)).T0() == null) goto L5;
        boolean r0 = true;
    L6:
        AbstractWindow r3 = this.a.k2().f();
        if (r3 == null) goto L9;
        String r4 = r3.getName();
    L10:
        boolean r5 = com.yy.appbase.constant.b.c(r4);
        com.yy.base.logger.m.l("LevelUpgradeNotifyService", "isInChannel = " + r0 + ", isHomePage = " + r5, new Object[0]);
        if (r0 == true) goto L13;
        if (r5 == true) goto L13;
        return;
    L13:
        String r1 = UriProvider.s1();
        WebEnvSettings r6 = new WebEnvSettings();
        r6.url = r1;
        r6.isShowBackBtn = false;
        r6.isFullScreen = true;
        r6.disablePullRefresh = true;
        r6.usePageTitle = false;
        r6.webViewBackgroundColor = x0.b(R.color.transparent);
        r6.webWindowAnimator = false;
        r6.hideLastWindow = false;
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        ((h0) r2.U(h0.class)).loadUrl(r6);
        return;
    L9:
        r4 = null;
        goto L10
    L5:
        r0 = false;
        goto L6
    }
}
