package com.yy.hiyo.tools.revenue.adremove;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e extends com.yy.hiyo.channel.base.js.b {

    @NotNull
    public static final a c = null;

    @NotNull
    private final com.yy.appbase.web.b b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public e(@NotNull com.yy.appbase.web.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        super(r2);
        this.b = r2;
    }

    @Override // com.yy.hiyo.channel.base.js.b
    public void d(@Nullable Object r3, @Nullable String r4, @Nullable IWebBusinessHandler r5) {
        com.yy.appbase.web.b r0 = this.b;
        if ((r0 instanceof com.yy.hiyo.channel.component.act.webact.data.b) == false) goto L13;
        if (r4 == null) goto L15;
        com.yy.hiyo.channel.component.act.webact.data.b r1 = (com.yy.hiyo.channel.component.act.webact.data.b) r0;
        if (r5 == null) goto L8;
        String r6 = r5.getWeId();
    L9:
        if (r6 != null) goto L11;
        r6 = "";
    L12:
        r1.lg(r4, r6);
        return;
    L11:
        Intrinsics.checkNotNullExpressionValue(r6, "webHandler?.weId ?: \"\"");
        goto L12
    L8:
        r6 = null;
        goto L9
    L15:
        return;
    L13:
        super.d(r3, r4, r5);
    }

    @Override // com.yy.hiyo.channel.base.js.b, com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull String r3, @Nullable IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        super.jsCall(r2, r3, r4);
        m.l("AdWebJumpUrlEvent", "jsCall", new Object[0]);
    }
}
