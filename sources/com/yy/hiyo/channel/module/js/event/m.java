package com.yy.hiyo.channel.module.js.event;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements JsEvent {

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

    public m() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r1, @NotNull String r2, @Nullable IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "webHandler");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.d.P0;
        r4.obj = r2;
        com.yy.framework.core.v.r().v(r4);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.l;
        Intrinsics.checkNotNullExpressionValue(r0, "sendMsgFromH5ToGame");
        return r0;
    }
}
