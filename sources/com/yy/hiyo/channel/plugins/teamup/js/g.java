package com.yy.hiyo.channel.plugins.teamup.js;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.cc;
import com.yy.base.logger.m;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.room.srv.teamupmatch.GangUpPlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class g implements JsEvent {
    public g() {
    }

    public static /* synthetic */ void a(IJsEventCallback r0, Throwable r1) {
        j(r0, r1);
    }

    public static /* synthetic */ GetUserGameProfileParam b(String r0) {
        return g(r0);
    }

    public static /* synthetic */ GangUpPlayer c(GetUserGameProfileParam r0) {
        return h(r0);
    }

    public static /* synthetic */ void d(GangUpPlayer r0) {
        k(r0);
    }

    public static /* synthetic */ void e(Throwable r0) {
        l(r0);
    }

    public static /* synthetic */ void f(IJsEventCallback r0, GangUpPlayer r1) {
        i(r0, r1);
    }

    private static final GetUserGameProfileParam g(String r1) {
        Intrinsics.checkNotNullExpressionValue(r1, "input");
        if (r1.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        return (GetUserGameProfileParam) com.yy.base.utils.json.a.j(r1, GetUserGameProfileParam.class);
    L10:
        throw new IllegalStateException("Check failed.".toString());
    L5:
        r0 = false;
        goto L6
    }

    private static final GangUpPlayer h(GetUserGameProfileParam r9) {
        if (r9 == null) goto L27;
        if (r9.getUid() == 0) goto L6;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L25;
        Iterator<GangUpPlayer> r1 = ((com.yy.hiyo.teamup.list.base.c) ServiceManagerProxy.getService(com.yy.hiyo.teamup.list.base.c.class)).getData().getPlayerList().iterator();
    L10:
        if (r1.hasNext() == false) goto L23;
        GangUpPlayer r2 = r1.next();
        Long r3 = r2.uid;
        long r6 = r9.getUid();
        if (r3 != null) goto L15;
    L19:
        boolean r4 = false;
    L20:
        if (r4 == false) goto L10;
        return r2;
    L15:
        if (r3.longValue() != r6) goto L19;
        if (Intrinsics.c(r2.gid, r9.getGid()) == false) goto L19;
        r4 = true;
        goto L20
    L23:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    L25:
        throw new IllegalStateException("Check failed.".toString());
    L6:
        r0 = false;
        goto L7
    L27:
        throw new IllegalStateException("Required value was null.".toString());
    }

    private static final void i(IJsEventCallback r6, GangUpPlayer r7) {
        String r0 = com.yy.base.utils.json.a.o(r7);
        boolean r1 = false;
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L10:
        if ((!r3) == false) goto L24;
        GetUserGameProfileCallback r4 = new GetUserGameProfileCallback();
        Intrinsics.checkNotNullExpressionValue(r0, "playerJson");
        r4.setGangUpPlayer(r0);
        cc.a r2 = cc.b;
        String r8 = r7.gid;
        Intrinsics.checkNotNullExpressionValue(r8, "player.gid");
        r4.setGameLogo(r2.a(r8));
        String r9 = com.yy.base.utils.json.a.o(r4);
        if (r9 != null) goto L14;
    L15:
        r1 = true;
    L17:
        if ((!r1) == false) goto L22;
        if (r6 == null) goto L25;
        r6.callJs(BaseJsParam.dataParam(r9));
        return;
    L25:
        return;
    L22:
        throw new IllegalStateException("Check failed.".toString());
    L14:
        if (h.C(r9) == false) goto L17;
    L24:
        throw new IllegalStateException("Check failed.".toString());
    L5:
        if (h.C(r0) == true) goto L8;
        r3 = false;
        goto L10
    }

    private static final void j(IJsEventCallback r1, Throwable r2) {
        if (r1 == null) goto L5;
        r1.callJs(BaseJsParam.errorParam(1, r2.getMessage()));
        return;
    }

    private static final void k(GangUpPlayer r2) {
        m.l("GetUserGameProfileEvent", "jsCall success", new Object[0]);
    }

    private static final void l(Throwable r2) {
        m.l("GetUserGameProfileEvent", "jsCall onError " + r2, new Object[0]);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull String r3, @Nullable final IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.taskexecutor.job.a.e(r3).j().f(new a()).i().f(new b()).j().c(new c(r4)).b(new d(r4)).c(new e()).b(new f()).g();
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.W;
        Intrinsics.checkNotNullExpressionValue(r0, "getUserGameProfile");
        return r0;
    }
}
