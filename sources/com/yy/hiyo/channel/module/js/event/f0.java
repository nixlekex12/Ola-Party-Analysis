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
public final class f0 implements JsEvent {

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
        final /* synthetic */ f0 a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;

        public b(f0 r1, String r2, IJsEventCallback r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f0.a(this.a, this.b, this.c);
        }
    }

    static {
        a = new a(null);
    }

    public f0() {
    }

    public static final /* synthetic */ void a(f0 r0, String r1, IJsEventCallback r2) {
        r0.b(r1, r2);
    }

    private final void b(String r3, IJsEventCallback r4) {
        com.yy.hiyo.channel.cbase.module.audiopk.a r0 = (com.yy.hiyo.channel.cbase.module.audiopk.a) com.yy.base.utils.json.a.j(r3, com.yy.hiyo.channel.cbase.module.audiopk.a.class);
        if (r0 != null) goto L8;
        com.yy.base.logger.m.d("AudioPkInviteListJsEvent", "param illegal %s", new Object[]{r3});
        BaseJsParam r5 = BaseJsParam.errorParam(4, "param illegal");
        if (r4 == null) goto L10;
        r4.callJs(r5);
        return;
    L10:
        return;
    L8:
        r0.d(r4);
        Message r6 = new Message();
        r6.what = com.yy.hiyo.channel.cbase.d.k;
        r6.obj = r0;
        com.yy.framework.core.v.r().v(r6);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r6, @NotNull String r7, @Nullable IJsEventCallback r8) {
        Intrinsics.checkNotNullParameter(r6, "webHandler");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        com.yy.appbase.service.c0 r9 = ServiceManagerProxy.d();
        if (r9 == null) goto L7;
        com.yy.hiyo.channel.base.l r10 = (com.yy.hiyo.channel.base.l) r9.U(com.yy.hiyo.channel.base.l.class);
        if (r10 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r11 = r10.T0();
    L9:
        if (r11 != null) goto L14;
        com.yy.base.logger.m.d("AudioPkInviteListJsEvent", "not in channel", new Object[0]);
        BaseJsParam r12 = BaseJsParam.errorParam(4, "not in channel");
        if (r8 == null) goto L26;
        r8.callJs(r12);
        return;
    L26:
        return;
    L14:
        int r2 = r11.R2().yf().mode;
        boolean r13 = r11.t3().O(com.yy.appbase.account.b.n());
        if (r2 != 10) goto L22;
        if (r13 == false) goto L22;
        if (com.yy.base.taskexecutor.u.O() == false) goto L20;
        com.yy.base.taskexecutor.u.S(new b(this, r7, r8));
        return;
    L20:
        a(this, r7, r8);
        return;
    L22:
        com.yy.base.logger.m.d("AudioPkInviteListJsEvent", "not chat room", new Object[0]);
        BaseJsParam r14 = BaseJsParam.errorParam(3, "pluginMode: " + r2 + ", ownerOrManager: " + r13 + " not support");
        if (r8 == null) goto L28;
        r8.callJs(r14);
        return;
    L28:
        return;
    L7:
        r11 = null;
        goto L9
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.h;
        Intrinsics.checkNotNullExpressionValue(r0, "openAudioPkInviteList");
        return r0;
    }
}
