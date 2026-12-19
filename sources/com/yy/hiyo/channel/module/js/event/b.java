package com.yy.hiyo.channel.module.js.event;

import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements JsEvent {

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

    public b() {
    }

    public static /* synthetic */ void a(String r0, IWebBusinessHandler r1, IJsEventCallback r2) {
        b(r0, r1, r2);
    }

    private static final void b(String r3, IWebBusinessHandler r4, IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "$param");
        Intrinsics.checkNotNullParameter(r4, "$webHandler");
        com.yy.hiyo.channel.module.js.a r0 = (com.yy.hiyo.channel.module.js.a) com.yy.base.utils.json.a.j(r3, com.yy.hiyo.channel.module.js.a.class);
        if (r0 == null) goto L7;
        Message r1 = new Message();
        String r6 = r4.getWeId();
        Intrinsics.checkNotNullExpressionValue(r6, "webHandler.weId");
        r0.g(r6);
        r0.f(r3);
        r1.what = com.yy.hiyo.channel.cbase.d.x;
        r1.obj = r0;
        com.yy.framework.core.v.r().v(r1);
        if (r5 == null) goto L11;
        BaseJsParam r7 = BaseJsParam.successParam("success");
    L9:
        r5.callJs(r7);
        return;
    L11:
        return;
    L7:
        if (r5 == null) goto L12;
        r7 = BaseJsParam.errorParam(-1, "parse json  data is null");
        goto L9
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull final IWebBusinessHandler r4, @NotNull final String r5, @Nullable final IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("ChannelActJsEvent", "jsCall " + r5 + " weId " + r4.getWeId(), new Object[0]);
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L9:
        if (r6 == null) goto L12;
        r6.callJs(BaseJsParam.errorParam(-1, "paramJson is empty"));
        return;
    L12:
        return;
    L5:
        if (r4.getWeId() == null) goto L9;
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.channel.module.js.event.a(r5, r4, r6));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.g;
        Intrinsics.checkNotNullExpressionValue(r0, "channelAct");
        return r0;
    }
}
