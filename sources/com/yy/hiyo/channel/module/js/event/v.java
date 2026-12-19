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
public final class v implements JsEvent {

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

    public v() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r5, @NotNull String r6, @Nullable IJsEventCallback r7) {
        Intrinsics.checkNotNullParameter(r5, "webHandler");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        boolean r0 = false;
        com.yy.base.logger.m.l("ChannelSecretCallSpeakerEvent", "secret call:" + r6, new Object[0]);
        if (TextUtils.isEmpty(r6) == false) goto L17;
        com.yy.base.logger.m.d("ChannelSecretCallSpeakerEvent", "msg 是空字符串", new Object[0]);
        BaseJsParam r8 = BaseJsParam.errorParam(0, "param is null");
        Intrinsics.e(r7);
        r7.callJs(r8);
        return;
    L17:
        JSONObject r9 = com.yy.base.utils.json.a.f(r6);     // Catch: Exception -> L12
        if (r9 != null) goto L8;
    L10:
        Message r10 = Message.obtain();
        r10.what = com.yy.appbase.a.d.S0;
        Bundle r11 = new Bundle();
        r11.putBoolean("open", r0);
        r10.setData(r11);
        com.yy.framework.core.v.r().v(r10);
        return;
    L8:
        if (r9.has("open") == false) goto L10;
        r0 = r9.getBoolean("open");     // Catch: Exception -> L12
    L12:
        e = move-exception;
        com.yy.base.logger.m.c("ChannelSecretCallSpeakerEvent", "解析msg出现问题 msg:%s", e, new Object[]{r6});
        BaseJsParam r12 = BaseJsParam.errorParam(0, "parse error: " + r6);
        Intrinsics.e(r7);
        r7.callJs(r12);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.o;
        Intrinsics.checkNotNullExpressionValue(r0, "secretCallSpeaker");
        return r0;
    }
}
