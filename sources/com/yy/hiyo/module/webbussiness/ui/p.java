package com.yy.hiyo.module.webbussiness.ui;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class p implements JsEvent {

    public static final class a implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ p a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;
        final /* synthetic */ String c;
        final /* synthetic */ IJsEventCallback d;

        a(p r1, com.yy.hiyo.channel.base.service.j r2, String r3, IJsEventCallback r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.d("OpenChannelSpaceJsEvent", "OpenChannelSpaceJsEvent fetchChannelDetailInfo error code = " + r2, new Object[0]);
            IJsEventCallback r5 = this.d;
            if (r5 == null) goto L6;
            r5.callJs(BaseJsParam.errorParam(0, "fetchChannelDetailInfo error"));
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r6, @Nullable ChannelDetailInfo r7) {
            if (r7 == null) goto L7;
            p r8 = this.a;
            com.yy.hiyo.channel.base.service.j r0 = this.b;
            String r1 = this.c;
            IJsEventCallback r2 = this.d;
            boolean r9 = p.a(r8, r0.t3().d4());
            Bundle r3 = new Bundle();
            r3.putBoolean("is_show_join", r9);
            Message r10 = Message.obtain();
            r10.what = com.yy.appbase.a.C0726a.c;
            r10.arg1 = r0.t3().d4();
            r10.arg2 = 0;
            r10.obj = r7;
            r10.setData(r3);
            com.yy.framework.core.v.r().v(r10);
            com.yy.base.logger.m.l("OpenChannelSpaceJsEvent", "OpenChannelSpaceJsEvent success cid = " + r1, new Object[0]);
            if (r2 == null) goto L8;
            r2.callJs(BaseJsParam.successParam("success"));
            return;
        L8:
            return;
        }
    }

    public p() {
    }

    public static final /* synthetic */ boolean a(p r0, int r1) {
        return r0.b(r1);
    }

    private final boolean b(int r3) {
        if (r3 != 1) goto L5;
        return true;
    L5:
        if (r3 == (-1)) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull String r5, @Nullable IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("OpenChannelSpaceJsEvent", "jsCall param: " + r5, new Object[0]);
        String r7 = com.yy.base.utils.json.a.f(r5).optString("cid");
        if (TextUtils.isEmpty(r7) == false) goto L8;
        com.yy.base.logger.m.d("OpenChannelSpaceJsEvent", "OpenChannelSpaceJsEvent cid is empty", new Object[0]);
        if (r6 == null) goto L10;
        r6.callJs(BaseJsParam.errorParam(0, "cid is empty"));
        return;
    L10:
        return;
    L8:
        com.yy.hiyo.channel.base.service.j r8 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r7);
        r8.x().zb(new a(this, r8, r7, r6));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.H;
        Intrinsics.checkNotNullExpressionValue(r0, "openChannelSpaceJsEvent");
        return r0;
    }
}
