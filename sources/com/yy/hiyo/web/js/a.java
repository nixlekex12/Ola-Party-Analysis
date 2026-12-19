package com.yy.hiyo.web.js;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.web.c;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements JsEvent {

    @NotNull
    public static final C2554a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.web.js.a$a, reason: collision with other inner class name */
    public static final class C2554a {
        private C2554a() {
        }

        public /* synthetic */ C2554a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C2554a(null);
    }

    public a() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull String r4, @Nullable IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        String r6 = com.yy.base.utils.json.a.f(r4).optString("gid");     // Catch: Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r6, "gid");     // Catch: Exception -> L20
        if (r6.length() <= 0) goto L6;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L17;
        i r1 = (i) ServiceManagerProxy.getService(i.class);     // Catch: Exception -> L20
        if (r1 == null) goto L11;
        GameInfo r2 = r1.getGameInfoByGid(r6);     // Catch: Exception -> L20
    L12:
        if (r2 == null) goto L17;
        z.i().l(y.b(a0.f0, r6));     // Catch: Exception -> L20
        if (r5 == null) goto L26;
        r5.callJs(BaseJsParam.successParam("invoke"));     // Catch: Exception -> L20
        return;
    L26:
        return;
    L11:
        r2 = null;
    L17:
        if (r5 == null) goto L27;
        r5.callJs(BaseJsParam.errorParam(0, "game info not found"));     // Catch: Exception -> L20
        return;
    L27:
        return;
    L6:
        r0 = false;
    L20:
        e = move-exception;
        e.printStackTrace();
        if (r5 == null) goto L28;
        r5.callJs(BaseJsParam.errorParam(0, "json parse error"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = c.M;
        Intrinsics.checkNotNullExpressionValue(r0, "addRecentPlayItem");
        return r0;
    }
}
