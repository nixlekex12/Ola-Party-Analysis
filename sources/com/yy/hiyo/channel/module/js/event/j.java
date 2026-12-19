package com.yy.hiyo.channel.module.js.event;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements JsEvent {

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

    public j() {
    }

    private final void a(com.yy.hiyo.channel.base.service.j r5, IJsEventCallback r6) {
        com.yy.appbase.data.f r0 = com.yy.appbase.data.f.e().f("cid", r5.e()).f("mode", Integer.valueOf(r5.R2().yf().mode)).f("pluginId", r5.R2().yf().getPluginId()).f("joinFrom", Integer.valueOf(r5.v().entry)).f("role", Integer.valueOf(r5.t3().d4())).f("seatIndex", Integer.valueOf(r5.T2().Eb(com.yy.appbase.account.b.n()))).f("radioAnchorUid", Long.valueOf(r5.t3().lc()));
        ChannelDetailInfo r1 = r5.x().a1();
        if (r1 == null) goto L7;
        ChannelInfo r2 = r1.baseInfo;
        if (r2 == null) goto L7;
        String r3 = r2.name;
    L8:
        com.yy.appbase.data.f r4 = r0.f("name", r3);
        if (r5.R2().yf().mode != 14) goto L11;
        r4.f("isVideo", Boolean.valueOf(r5.R2().yf().isVideoMode()));
    L11:
        ChannelDetailInfo r7 = r5.x().a1();
        if (r7 == null) goto L16;
        ChannelInfo r8 = r7.baseInfo;
        if (r8 == null) goto L16;
        r4.f("isOffcial", Boolean.valueOf(r8.isOffcial));
        r4.f("isPrivate", Boolean.valueOf(r8.isPrivate));
        r4.f("ownerUid", Long.valueOf(r8.ownerUid));
        r4.f("showUid", Long.valueOf(r8.showUid));
    L16:
        BaseJsParam r9 = BaseJsParam.dataParam(r4.a());
        if (r6 == null) goto L20;
        r6.callJs(r9);
        return;
    L20:
        return;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull String r4, @Nullable IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L7;
        com.yy.hiyo.channel.base.l r7 = (com.yy.hiyo.channel.base.l) r6.U(com.yy.hiyo.channel.base.l.class);
        if (r7 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r8 = r7.T0();
    L9:
        if (r8 != null) goto L21;
        com.yy.base.logger.m.d("ChannelInfoJsEvent", "不在频道中", new Object[0]);
        BaseJsParam r9 = BaseJsParam.errorParam(0, "not in channel now");
        if (r5 == null) goto L23;
        r5.callJs(r9);
        return;
    L23:
        return;
    L21:
        a(r8, r5);     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("ChannelInfoJsEvent", e);
        BaseJsParam r10 = BaseJsParam.errorParam(-1, e.getMessage());
        if (r5 == null) goto L24;
        r5.callJs(r10);
        return;
    L24:
        return;
    L7:
        r8 = null;
        goto L9
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.b;
        Intrinsics.checkNotNullExpressionValue(r0, "getCurChannelInfo");
        return r0;
    }
}
