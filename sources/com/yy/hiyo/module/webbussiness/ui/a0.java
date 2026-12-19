package com.yy.hiyo.module.webbussiness.ui;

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

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements JsEvent {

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

    public a0() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r1, @NotNull String r2, @Nullable IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "webHandler");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("OpenQuickSendGiftGuideJsEvent", "jsCall " + r2, new Object[0]);
        Message r4 = new Message();
        r4.what = com.yy.hiyo.channel.b.D;
        com.yy.framework.core.v.r().v(r4);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.E;
        Intrinsics.checkNotNullExpressionValue(r0, "openQuickSendGiftGuide");
        return r0;
    }
}
