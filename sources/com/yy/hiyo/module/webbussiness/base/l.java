package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements JsEvent {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public l() {
    }

    private final void a(long r10) {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IRelationService::class.java)");
        com.yy.hiyo.relation.base.a.C2277a.f((com.yy.hiyo.relation.base.a) r0, r10, null, null, 6, null);
        c(r10);
    }

    private final void c(long r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_click").p("follow_uid", String.valueOf(r4)).p("follow_enter_type", "46"));
    }

    public final void b(@NotNull String r4, @Nullable IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.d("DeleteFriendJsEvent", "param error:" + r4, new Object[0]);
        BaseJsParam r6 = BaseJsParam.errorParam(0, "param error");
        Intrinsics.e(r5);
        r5.callJs(r6);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull String r5, @Nullable IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("DeleteFriendJsEvent", "param:" + r5, new Object[0]);
        if (TextUtils.isEmpty(r5) == false) goto L16;
        b(r5, r6);
        return;
    L16:
        JSONObject r7 = com.yy.base.utils.json.a.f(r5);     // Catch: Exception -> L12
        if (r7 != null) goto L7;
    L10:
        b(r5, r6);     // Catch: Exception -> L12
        return;
    L7:
        if (r7.has("uid") == false) goto L10;
        a(r7.getLong("uid"));     // Catch: Exception -> L12
        return;
    L12:
        b(r5, r6);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.S;
        Intrinsics.checkNotNullExpressionValue(r0, "deleteFriend");
        return r0;
    }
}
