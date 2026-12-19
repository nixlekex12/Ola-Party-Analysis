package com.yy.hiyo.module.webbussiness.ui;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements JsEvent {

    @NotNull
    public static final b a = null;

    public final class a {

        @SerializedName("top")
        private int a;

        @SerializedName("bottom")
        private int b;

        @SerializedName("left")
        private int c;

        @SerializedName("right")
        private int d;
        final /* synthetic */ d e;

        public a(d r1) {
            this.e = r1;
            this.a = -1;
            this.b = -1;
            this.c = -1;
            this.d = -1;
        }

        public final void a(int r1) {
            this.a = r1;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new b(null);
    }

    public d() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull String r3, @Nullable IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        a r5 = new a(this);
        r5.a(CommonExtensionsKt.q(Integer.valueOf(StatusBarManager.INSTANCE.getStatusBarHeightWithDefault(com.yy.base.g.b))).intValue());
        String r6 = com.yy.base.utils.json.a.o(r5);
        if (r4 == null) goto L5;
        r4.callJs(BaseJsParam.dataParam(r6));
    L5:
        com.yy.base.logger.m.l("GetScreenSafeArea", "jsCall json " + r6, new Object[0]);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.O;
        Intrinsics.checkNotNullExpressionValue(r0, "getScreenSafeArea");
        return r0;
    }
}
