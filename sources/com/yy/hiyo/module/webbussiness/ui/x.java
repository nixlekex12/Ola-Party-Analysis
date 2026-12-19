package com.yy.hiyo.module.webbussiness.ui;

import android.os.Bundle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements JsEvent {
    public x() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull String r4, @Nullable IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        long r0 = com.yy.base.utils.json.a.f(r4).optLong("uid", 0);
        Bundle r6 = new Bundle();
        r6.putLong("uid", r0);
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.p, -1, -1, r6);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.y;
        Intrinsics.checkNotNullExpressionValue(r0, "openLeaderBoardPage");
        return r0;
    }
}
