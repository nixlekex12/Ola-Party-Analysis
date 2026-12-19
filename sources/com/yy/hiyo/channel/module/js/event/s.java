package com.yy.hiyo.channel.module.js.event;

import android.os.Bundle;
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
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class s implements JsEvent {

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

    public s() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r11, @NotNull String r12, @Nullable IJsEventCallback r13) {
        Intrinsics.checkNotNullParameter(r11, "webHandler");
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("ChannelSecretCallMatchEvent", "secret call:" + r12, new Object[0]);
        if (TextUtils.isEmpty(r12) == false) goto L33;
        com.yy.base.logger.m.d("ChannelSecretCallMatchEvent", "msg 是空字符串", new Object[0]);
        BaseJsParam r14 = BaseJsParam.errorParam(0, "param is null");
        Intrinsics.e(r13);
        r13.callJs(r14);
        return;
    L33:
        JSONObject r4 = com.yy.base.utils.json.a.f(r12);     // Catch: Exception -> L28
        if (r4 != null) goto L9;
    L26:
        com.yy.base.logger.m.d("ChannelSecretCallMatchEvent", "解析参数缺失或不正确", new Object[]{r12});     // Catch: Exception -> L28
        BaseJsParam r0 = BaseJsParam.errorParam(0, "parse error: " + r12);     // Catch: Exception -> L28
        Intrinsics.e(r13);     // Catch: Exception -> L28
        r13.callJs(r0);     // Catch: Exception -> L28
        return;
    L9:
        if (r4.has("targetUid") == false) goto L26;
        if (r4.has("open") == false) goto L26;
        boolean r7 = r4.getBoolean("open");     // Catch: Exception -> L28
        if (r7 == true) goto L16;
    L19:
        if (r7 == false) goto L22;
        String r6 = r4.getString("sid");     // Catch: Exception -> L28
        Intrinsics.checkNotNullExpressionValue(r6, "msgJson.getString(\"sid\")");     // Catch: Exception -> L28
    L23:
        long r15 = r4.getLong("targetUid");     // Catch: Exception -> L28
        Message r16 = Message.obtain();
        r16.what = com.yy.appbase.a.d.Q0;
        Bundle r2 = new Bundle();
        r2.putLong("targetUid", r15);
        r2.putBoolean("open", r7);
        r2.putString("sid", r6);
        r16.setData(r2);
        com.yy.framework.core.v.r().v(r16);
        return;
    L22:
        r6 = "";
        goto L23
    L16:
        if (r4.has("sid") == true) goto L19;
        com.yy.base.logger.m.d("ChannelSecretCallMatchEvent", "解析参数缺失或不正确", new Object[]{r12});     // Catch: Exception -> L28
        BaseJsParam r1 = BaseJsParam.errorParam(0, "parse error: " + r12);     // Catch: Exception -> L28
        Intrinsics.e(r13);     // Catch: Exception -> L28
        r13.callJs(r1);     // Catch: Exception -> L28
        return;
    L28:
        e = move-exception;
        com.yy.base.logger.m.c("ChannelSecretCallMatchEvent", "解析msg出现问题 msg:%s", e, new Object[]{r12});
        BaseJsParam r17 = BaseJsParam.errorParam(0, "parse error: " + r12);
        Intrinsics.e(r13);
        r13.callJs(r17);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.m;
        Intrinsics.checkNotNullExpressionValue(r0, "secretCallMatch");
        return r0;
    }
}
