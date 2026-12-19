package com.yy.hiyo.channel.module.js.event;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.AwardRankType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class i0 implements JsEvent {

    @SourceDebugExtension
    public static final class a implements DefaultWindow.a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.js.event.i0$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1405a implements Runnable {
            final /* synthetic */ a a;

            public RunnableC1405a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DefaultWindow.removeGlobalMonitor(this.a);
            }
        }

        a() {
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            com.yy.framework.core.ui.q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            com.yy.framework.core.ui.q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            com.yy.framework.core.ui.q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void e(DefaultWindow r1) {
            com.yy.framework.core.ui.q.i(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            com.yy.framework.core.ui.q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            com.yy.framework.core.ui.q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            com.yy.framework.core.ui.q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            com.yy.framework.core.ui.q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void n(@NotNull DefaultWindow r3) {
            Intrinsics.checkNotNullParameter(r3, "window");
            com.yy.framework.core.ui.q.d(this, r3);
            if (Intrinsics.c(r3.getName(), "ActivityCreateWindow") == false) goto L6;
            com.yy.base.logger.m.l("ChannelCreateActivityAward", "clearJsonOnWindowDetach", new Object[0]);
            c.a().a();
            com.yy.base.taskexecutor.u.X(new RunnableC1405a(this), 0);
            return;
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            com.yy.framework.core.ui.q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            com.yy.framework.core.ui.q.j(this, r1);
        }
    }

    public i0() {
    }

    private final void a() {
        DefaultWindow.addGlobalMonitor(new a());
    }

    private final AwardRankType b(String r4) {
        AwardRankType r0 = AwardRankType.fromValue(new JSONObject(r4).optInt("awardRuleType", AwardRankType.ART_NONE.getValue()));     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue(r0, "{\n            val json =…fromValue(type)\n        }");     // Catch: Exception -> L4
        return r0;
    L4:
        e = move-exception;
        com.yy.base.logger.m.c("ChannelCreateActivityAward", "getRankType " + r4, e, new Object[0]);
        return AwardRankType.ART_NONE;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull String r5, @Nullable IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        AwardRankType r7 = b(r5);
        com.yy.base.logger.m.l("ChannelCreateActivityAward", "setActivityAward, h5AwardRankType " + c.a().c() + ", rankType " + r7 + ", param: " + r5, new Object[0]);
        c.a().d(c.a().c());
        c.a().g(r7, r5);
        if (r6 == null) goto L5;
        r6.callJs(BaseJsParam.successParam("success"));
    L5:
        a();
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.v;
        Intrinsics.checkNotNullExpressionValue(r0, "setActivityAward");
        return r0;
    }
}
