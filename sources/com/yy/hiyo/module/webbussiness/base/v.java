package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class v implements JsEvent {

    private static final class a {

        @SerializedName("uids")
        @NotNull
        private final ArrayList<Long> a;

        public a() {
            this.a = new ArrayList();
        }

        @NotNull
        public final ArrayList<Long> a() {
            return this.a;
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ v a;
        final /* synthetic */ IJsEventCallback b;

        b(v r1, IJsEventCallback r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void c(v r0, List r1, IJsEventCallback r2) {
            d(r0, r1, r2);
        }

        private static final void d(v r1, List r2, IJsEventCallback r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$userInfo");
            v.b(r1, r2, r3);
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r5, long r6) {
            IJsEventCallback r0 = this.b;
            if (r0 == null) goto L6;
            r0.callJs(BaseJsParam.errorParam(-3, "request error code: " + r6 + ", reason: " + r5));
            return;
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull final List<UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            final v r0 = this.a;
            final IJsEventCallback r1 = this.b;
            com.yy.base.taskexecutor.u.q(new w(r0, r4, r1));
        }
    }

    public v() {
    }

    public static /* synthetic */ void a(v r0, String r1, IJsEventCallback r2) {
        e(r0, r1, r2);
    }

    public static final /* synthetic */ void b(v r0, List r1, IJsEventCallback r2) {
        r0.c(r1, r2);
    }

    private final void c(List<? extends UserInfoKS> r4, IJsEventCallback r5) {
        com.yy.base.logger.m.l("GetUserInfoJsEvent", "callbackSuccess userInfo.size: %d", new Object[]{Integer.valueOf(r4.size())});
        String r6 = com.yy.base.utils.json.a.o(r4);
        if (r5 == null) goto L6;
        r5.callJs(BaseJsParam.dataParam(r6));
        return;
    }

    private final void d(String r5, IJsEventCallback r6) {
        a r0 = (a) com.yy.base.utils.json.a.j(r5, a.class);
        if (r0 != null) goto L7;
        if (r6 == null) goto L20;
        r6.callJs(BaseJsParam.errorParam(-1, "parse json param error " + r5));
        return;
    L20:
        return;
    L7:
        ArrayList<Long> r1 = r0.a();
        if (r1 != null) goto L10;
    L13:
        boolean r2 = true;
    L14:
        if (r2 == false) goto L18;
        if (r6 == null) goto L21;
        r6.callJs(BaseJsParam.errorParam(-2, "uid list is null or empty " + r5));
        return;
    L21:
        return;
    L18:
        com.yy.base.logger.m.l("GetUserInfoJsEvent", "getUserInfo param.uids.size: %d", new Object[]{Integer.valueOf(r0.a().size())});
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).O6(r0.a(), new b(this, r6));
        return;
    L10:
        if (r1.isEmpty() == true) goto L13;
        r2 = false;
        goto L14
    }

    private static final void e(v r1, String r2, IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$param");
        r1.d(r2, r3);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull final String r4, @Nullable final IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("GetUserInfoJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new u(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.T;
        Intrinsics.checkNotNullExpressionValue(r0, "getUserInfo");
        return r0;
    }
}
