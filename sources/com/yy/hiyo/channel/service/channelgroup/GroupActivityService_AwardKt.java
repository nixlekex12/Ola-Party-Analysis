package com.yy.hiyo.channel.service.channelgroup;

import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h;
import com.yy.appbase.service.h0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.hiyo.channel.c;
import com.yy.webservice.WebEnvSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActMsg;
import net.ihago.channel.srv.callact.AwardSettleMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GroupActivityService_AwardKt {

    @SourceDebugExtension
    public static final class a implements DefaultWindow.a {
        final /* synthetic */ Function0<Unit> a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.channelgroup.GroupActivityService_AwardKt$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1673a implements Runnable {
            final /* synthetic */ DefaultWindow a;
            final /* synthetic */ Function0 b;
            final /* synthetic */ a c;

            public RunnableC1673a(DefaultWindow r1, Function0 r2, a r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                m.l("GroupActivityService.Award", "waitGameEnd window onDetach, " + this.a, new Object[0]);
                this.b.invoke();
                DefaultWindow.removeGlobalMonitor(this.c);
            }
        }

        a(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void e(DefaultWindow r1) {
            q.i(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void n(@Nullable DefaultWindow r5) {
            q.d(this, r5);
            if (r5 == null) goto L5;
            String r0 = r5.getName();
        L7:
            if (Intrinsics.c(r0, "Game") == false) goto L10;
            u.X(new RunnableC1673a(r5, this.a, this), 0);
            return;
        L10:
            return;
        L5:
            r0 = null;
            goto L7
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            q.j(this, r1);
        }
    }

    public static final /* synthetic */ void a(String r0) {
        d(r0);
    }

    private static final String b(AwardSettleMsg r2) {
        return "AwardSettleMsg(jump_url=" + r2.jump_url + ')';
    }

    public static final void c(@NotNull GroupActivityService r7, @NotNull ActMsg r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "notify");
        StringBuilder r9 = new StringBuilder();
        r9.append("onReceiveAwardNotify notify = ");
        AwardSettleMsg r0 = r8.award_settle_msg;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.award_settle_msg");
        r9.append(b(r0));
        m.l("GroupActivityService.Award", r9.toString(), new Object[0]);
        final String r10 = r8.award_settle_msg.jump_url;
        String r11 = "";
        if (r10 != null) goto L5;
        r10 = "";
    L5:
        int r1 = r10.hashCode();
        boolean r6 = true;
        if (c.a().e().getBoolean("show_award_h5_id_" + r1, true) == true) goto L8;
    L13:
        r6 = false;
    L14:
        m.l("GroupActivityService.Award", "onReceiveAwardNotify hashCode = " + r1 + ", show = " + r6, new Object[0]);
        if (r6 == true) goto L17;
        return;
    L17:
        c.a().e().putBoolean("show_award_h5_id_" + r1, false).apply();
        AbstractWindow r2 = ((h) ServiceManagerProxy.getService(h.class)).mN().k2().f();
        if (r2 == null) goto L20;
        String r3 = r2.getName();
    L21:
        if (r3 == null) goto L25;
        r11 = r3;
    L25:
        if (Intrinsics.c(r11, "Game") == false) goto L27;
        e(new GroupActivityService_AwardKt$onReceiveAwardNotify$1(r10));
        return;
    L27:
        d(r10);
        return;
    L20:
        r3 = null;
        goto L21
    L8:
        if (r10.length() <= 0) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == false) goto L13;
    L10:
        r4 = false;
        goto L11
    }

    private static final void d(String r6) {
        m.l("GroupActivityService.Award", "openH5Dialog url = " + r6, new Object[0]);
        WebEnvSettings r0 = new WebEnvSettings();
        StringBuilder r2 = new StringBuilder();
        r2.append(r6);
        String r3 = "?";
        if (kotlin.text.h.U(r6, "?", false, 2, null) == false) goto L5;
        r3 = ContainerUtils.FIELD_DELIMITER;
    L5:
        r2.append(r3);
        r2.append(UriProvider.e());
        r0.url = r2.toString();
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = 838860800;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r0);
    }

    private static final void e(Function0<Unit> r3) {
        m.l("GroupActivityService.Award", "waitGameEnd", new Object[0]);
        DefaultWindow.addGlobalMonitor(new a(r3));
    }
}
