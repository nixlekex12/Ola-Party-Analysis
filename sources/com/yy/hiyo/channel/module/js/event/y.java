package com.yy.hiyo.channel.module.js.event;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class y implements JsEvent {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ y a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;

        public b(y r1, String r2, IJsEventCallback r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            y.a(this.a, this.b, this.c);
        }
    }

    static {
        a = new a(null);
    }

    public y() {
    }

    public static final /* synthetic */ void a(y r0, String r1, IJsEventCallback r2) {
        r0.b(r1, r2);
    }

    private final void b(String r3, IJsEventCallback r4) {
        com.yy.hiyo.channel.cbase.module.videopk.a r0 = (com.yy.hiyo.channel.cbase.module.videopk.a) com.yy.base.utils.json.a.j(r3, com.yy.hiyo.channel.cbase.module.videopk.a.class);
        if (r0 != null) goto L11;
        com.yy.base.logger.m.d("ChannelVideoPkMatchJsEvent", "param illegal %s", new Object[]{r3});
        BaseJsParam r5 = BaseJsParam.errorParam(4, "param illegal");
        if (r4 == null) goto L8;
        r4.callJs(r5);
    L8:
        if (com.yy.base.g.f == false) goto L10;
        r0 = new com.yy.hiyo.channel.cbase.module.videopk.a();
        goto L11
    L10:
        return;
    L11:
        r0.c(r4);
        Message r6 = new Message();
        r6.what = com.yy.hiyo.channel.cbase.d.j;
        r6.obj = r0;
        com.yy.framework.core.v.r().v(r6);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull String r5, @Nullable IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.appbase.service.c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L7;
        com.yy.hiyo.channel.base.l r8 = (com.yy.hiyo.channel.base.l) r7.U(com.yy.hiyo.channel.base.l.class);
        if (r8 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r9 = r8.T0();
    L9:
        if (r9 != null) goto L15;
        com.yy.base.logger.m.d("ChannelVideoPkMatchJsEvent", "not in channel", new Object[0]);
        BaseJsParam r10 = BaseJsParam.errorParam(4, "not in channel");
        if (r6 == null) goto L25;
        r6.callJs(r10);
        return;
    L25:
        return;
    L15:
        if (r9.R2().yf().isVideoMode() == true) goto L17;
        com.yy.base.logger.m.d("ChannelVideoPkMatchJsEvent", "not in video", new Object[0]);
        BaseJsParam r11 = BaseJsParam.errorParam(4, "not in video");
        if (r6 == null) goto L27;
        r6.callJs(r11);
        return;
    L27:
        return;
    L17:
        if (com.yy.base.taskexecutor.u.O() == false) goto L19;
        com.yy.base.taskexecutor.u.S(new b(this, r5, r6));
        return;
    L19:
        a(this, r5, r6);
        return;
    L7:
        r9 = null;
        goto L9
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.d;
        Intrinsics.checkNotNullExpressionValue(r0, "startVideoPkMatch");
        return r0;
    }
}
