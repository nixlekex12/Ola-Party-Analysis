package com.yy.hiyo.matchlist.js;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.web.g;
import com.yy.base.logger.m;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a implements JsEvent {

    @NotNull
    public static final C2081a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.matchlist.js.a$a, reason: collision with other inner class name */
    public static final class C2081a {
        private C2081a() {
        }

        public /* synthetic */ C2081a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C2081a(null);
    }

    public a() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r1, @NotNull String r2, @Nullable IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "webHandler");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        m.l("MatchJsEvent", "match call:" + r2, new Object[0]);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = g.b;
        Intrinsics.checkNotNullExpressionValue(r0, "openMatchModule");
        return r0;
    }
}
