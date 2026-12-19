package com.yy.hiyo.channel.component.act.webact.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.channel.base.js.b {

    @NotNull
    public static final C1243a c = null;

    @NotNull
    private final com.yy.appbase.web.b b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.act.webact.data.a$a, reason: collision with other inner class name */
    public static final class C1243a {
        private C1243a() {
        }

        public /* synthetic */ C1243a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C1243a(null);
    }

    public a(@NotNull com.yy.appbase.web.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        super(r2);
        this.b = r2;
    }

    @Override // com.yy.hiyo.channel.base.js.b
    public void d(@Nullable Object r7, @Nullable String r8, @Nullable IWebBusinessHandler r9) {
        if ((this.b instanceof b) == false) goto L24;
        com.yy.hiyo.channel.cbase.tools.actweb.a r0 = (com.yy.hiyo.channel.cbase.tools.actweb.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.tools.actweb.a.class);
        String r1 = "";
        boolean r2 = true;
        String r3 = null;
        if (r0 == null) goto L14;
        if (r9 == null) goto L8;
        String r5 = r9.getWeId();
    L9:
        if (r5 != null) goto L12;
        r5 = "";
    L12:
        if (r0.DF(r5) != true) goto L14;
    L15:
        if (r2 == false) goto L24;
        if (r8 == null) goto L26;
        b r10 = (b) this.b;
        if (r9 == null) goto L20;
        r3 = r9.getWeId();
    L20:
        if (r3 == null) goto L23;
        Intrinsics.checkNotNullExpressionValue(r3, "webHandler?.weId ?: \"\"");
        r1 = r3;
    L23:
        r10.lg(r8, r1);
        return;
    L26:
        return;
    L8:
        r5 = null;
    L14:
        r2 = false;
    L24:
        super.d(r7, r8, r9);
    }

    @Override // com.yy.hiyo.channel.base.js.b, com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull String r3, @Nullable IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        super.jsCall(r2, r3, r4);
        m.l("ActWebJumpUrlEvent", "jsCall", new Object[0]);
    }
}
