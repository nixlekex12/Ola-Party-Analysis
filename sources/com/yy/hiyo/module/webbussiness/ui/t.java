package com.yy.hiyo.module.webbussiness.ui;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.GetRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class t implements JsEvent {

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.callback.b<GetRes> {
        final /* synthetic */ t a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ IJsEventCallback d;

        a(t r1, String r2, String r3, IJsEventCallback r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            IJsEventCallback r4 = this.d;
            if (r4 == null) goto L6;
            r4.callJs(BaseJsParam.errorParam(2, "request detail error"));
            return;
        }

        public void a(@NotNull GetRes r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r7, "ext");
            t r8 = this.a;
            Long r9 = r6.act_info.start_at;
            Intrinsics.checkNotNullExpressionValue(r9, "data.act_info.start_at");
            if (t.a(r8, r9.longValue()) == false) goto L7;
            com.yy.hiyo.cactivity.base.service.f r10 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).Ht();
            String r0 = this.b;
            Intrinsics.checkNotNullExpressionValue(r0, "actId");
            String r1 = this.c;
            Intrinsics.checkNotNullExpressionValue(r1, "cid");
            r10.e(new com.yy.hiyo.cactivity.base.param.b(r0, r1));
            IJsEventCallback r11 = this.d;
            if (r11 == null) goto L12;
            BaseJsParam r12 = BaseJsParam.successParam("success");
        L10:
            r11.callJs(r12);
            return;
        L12:
            return;
        L7:
            ToastUtils.n(com.yy.base.g.b, x0.l(R.string.ca_activity_modify_time_limited, new Object[]{String.valueOf(com.yy.hiyo.cactivity.base.bean.d.c.a().f())}));
            r11 = this.d;
            if (r11 == null) goto L13;
            r12 = BaseJsParam.errorParam(1, "modify time limit");
            goto L10
        }
    }

    public t() {
    }

    public static final /* synthetic */ boolean a(t r0, long r1) {
        return r0.b(r1);
    }

    private final boolean b(long r7) {
        long r0 = s1.d.d(com.yy.hiyo.cactivity.base.bean.d.c.a().f());
        if ((r7 - (s1.l() / ((long) 1000))) <= r0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r5, @NotNull String r6, @Nullable IJsEventCallback r7) {
        Intrinsics.checkNotNullParameter(r5, "webHandler");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("OpenEditActPageJsEvent", "jsCall param: " + r6, new Object[0]);
        JSONObject r8 = com.yy.base.utils.json.a.f(r6);
        String r9 = r8.optString("cid");
        String r10 = r8.optString("actId");
        if (TextUtils.isEmpty(r9) == false) goto L5;
    L9:
        com.yy.base.logger.m.d("OpenEditActPageJsEvent", "param error", new Object[0]);
        if (r7 == null) goto L13;
        r7.callJs(BaseJsParam.errorParam(0, "param error"));
        return;
    L13:
        return;
    L5:
        if (TextUtils.isEmpty(r10) == true) goto L9;
        com.yy.hiyo.cactivity.base.service.h r0 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG();
        Intrinsics.checkNotNullExpressionValue(r10, "actId");
        r0.k(r10, new a(this, r10, r9, r7));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.N;
        Intrinsics.checkNotNullExpressionValue(r0, "openEditActPage");
        return r0;
    }
}
