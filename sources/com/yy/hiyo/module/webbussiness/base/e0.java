package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 implements JsEvent {

    @NotNull
    private final String a;

    @NotNull
    private final List<String> b;

    @NotNull
    private final List<Long> c;

    public static final class a implements com.yy.hiyo.share.base.g {
        final /* synthetic */ int a;
        final /* synthetic */ e0 b;
        final /* synthetic */ IJsEventCallback c;

        a(int r1, e0 r2, IJsEventCallback r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull com.yy.hiyo.share.base.g.a r12) {
            Intrinsics.checkNotNullParameter(r12, "result");
            BaseJsParam.DataBuilder r0 = BaseJsParam.builder();
            int r6 = 0;
            if (this.a == 13) goto L5;
            BaseJsParam.DataBuilder r1 = BaseJsParam.builder();
            if (CommonExtensionsKt.k(r12.c()) == false) goto L30;
            e0.b(this.b).add(r12.c());
        L30:
            if (r12.d() <= 0) goto L33;
            e0.d(this.b).add(Long.valueOf(r12.d()));
        L33:
            if (r12.a() != 1) goto L35;
            r6 = 1;
        L35:
            r1.put("shareCode", Integer.valueOf(r6));
            r1.put("toUid", e0.d(this.b));
            r1.put("toChannelId", e0.b(this.b));
            IJsEventCallback r13 = this.c;
            if (r13 == null) goto L43;
            r13.callJs(r1.build());
            return;
        L43:
            return;
        L5:
            if (r12.a() != 5) goto L19;
            if ((!e0.b(this.b).isEmpty()) == false) goto L9;
        L14:
            r0.put("shareCode", 1);
            r0.put("toUid", e0.d(this.b));
            r0.put("toChannelId", e0.b(this.b));
            BaseJsParam r14 = r0.build();
            com.yy.base.logger.m.l(e0.c(this.b), "onResult json " + r14, new Object[0]);
            IJsEventCallback r2 = this.c;
            if (r2 == null) goto L17;
            r2.callJs(r14);
        L17:
            e0.b(this.b).clear();
            e0.d(this.b).clear();
            return;
        L9:
            if ((!e0.d(this.b).isEmpty()) == true) goto L14;
            r0.put("shareCode", 0);
            IJsEventCallback r15 = this.c;
            if (r15 == null) goto L17;
            r15.callJs(r0.build());
            goto L17
        L19:
            if (r12.a() == 1) goto L21;
            return;
        L21:
            if (CommonExtensionsKt.k(r12.c()) == false) goto L24;
            e0.b(this.b).add(r12.c());
        L24:
            if (r12.d() <= 0) goto L41;
            e0.d(this.b).add(Long.valueOf(r12.d()));
            return;
        }
    }

    public e0() {
        this.a = "InnerShareJsEvent";
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public static /* synthetic */ void a(e0 r0, String r1, IJsEventCallback r2) {
        f(r0, r1, r2);
    }

    public static final /* synthetic */ List b(e0 r0) {
        return r0.b;
    }

    public static final /* synthetic */ String c(e0 r0) {
        return r0.a;
    }

    public static final /* synthetic */ List d(e0 r0) {
        return r0.c;
    }

    private final void e(String r4, IJsEventCallback r5) {
        HagoShareData r6 = (HagoShareData) com.yy.base.utils.json.a.j(r4, HagoShareData.class);
        if (r6 != null) goto L8;
        com.yy.base.logger.m.d(this.a, "innerShare parse param json failed", new Object[0]);
        if (r5 == null) goto L17;
        r5.callJs(BaseJsParam.errorParam(0, "innerShare parse param json failed"));
        return;
    L17:
        return;
    L8:
        ShareData r0 = ShareData.builder().d(r6).b();
        if (r6.getSharePlatform() != 2) goto L11;
    L14:
        int r7 = 16;
    L15:
        this.b.clear();
        this.c.clear();
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).IC(r7, r0, new a(r7, this, r5));
        return;
    L11:
        if (r6.getSharePlatform() == 1) goto L14;
        r7 = 13;
        goto L15
    }

    private static final void f(e0 r1, String r2, IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$param");
        r1.e(r2, r3);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull final String r4, @Nullable final IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d(this.a, "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new d0(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.n;
        Intrinsics.checkNotNullExpressionValue(r0, "innerShare");
        return r0;
    }
}
