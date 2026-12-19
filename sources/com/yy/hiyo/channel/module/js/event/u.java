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
public final class u implements JsEvent {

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

    public u() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r7, @NotNull String r8, @Nullable IJsEventCallback r9) {
        Intrinsics.checkNotNullParameter(r7, "webHandler");
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("ChannelSecretCallPlaySoundEvent", "secret call:" + r8, new Object[0]);
        if (TextUtils.isEmpty(r8) == false) goto L19;
        com.yy.base.logger.m.d("ChannelSecretCallPlaySoundEvent", "msg 是空字符串", new Object[0]);
        BaseJsParam r10 = BaseJsParam.errorParam(0, "param is null");
        Intrinsics.e(r9);
        r9.callJs(r10);
        return;
    L19:
        JSONObject r3 = com.yy.base.utils.json.a.f(r8);     // Catch: Exception -> L14
        if (r3 != null) goto L8;
    L12:
        com.yy.base.logger.m.d("ChannelSecretCallPlaySoundEvent", "解析参数缺失或不正确", new Object[]{r8});     // Catch: Exception -> L14
        BaseJsParam r0 = BaseJsParam.errorParam(0, "parse error: " + r8);     // Catch: Exception -> L14
        Intrinsics.e(r9);     // Catch: Exception -> L14
        r9.callJs(r0);     // Catch: Exception -> L14
        return;
    L8:
        if (r3.has("type") == false) goto L12;
        String r1 = r3.getString("type");     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r1, "msgJson.getString(\"type\")");     // Catch: Exception -> L14
        Message r11 = Message.obtain();
        r11.what = com.yy.appbase.a.d.T0;
        Bundle r12 = new Bundle();
        r12.putString("soundType", r1);
        r11.setData(r12);
        com.yy.framework.core.v.r().v(r11);
        return;
    L14:
        e = move-exception;
        com.yy.base.logger.m.c("ChannelSecretCallPlaySoundEvent", "解析msg出现问题 msg:%s", e, new Object[]{r8});
        BaseJsParam r13 = BaseJsParam.errorParam(0, "parse error: " + r8);
        Intrinsics.e(r9);
        r9.callJs(r13);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.p;
        Intrinsics.checkNotNullExpressionValue(r0, "secretCallPlaySound");
        return r0;
    }
}
