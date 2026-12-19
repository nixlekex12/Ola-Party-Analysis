package com.yy.hiyo.module.webbussiness.ui;

import android.graphics.Rect;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class v0 implements JsEvent {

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

    public v0() {
    }

    public static /* synthetic */ void a(String r0, IWebBusinessHandler r1, IJsEventCallback r2) {
        b(r0, r1, r2);
    }

    private static final void b(String r8, IWebBusinessHandler r9, IJsEventCallback r10) {
        Intrinsics.checkNotNullParameter(r8, "$param");
        Intrinsics.checkNotNullParameter(r9, "$webHandler");
        com.yy.hiyo.module.webbussiness.data.a r11 = (com.yy.hiyo.module.webbussiness.data.a) com.yy.base.utils.json.a.j(r8, com.yy.hiyo.module.webbussiness.data.a.class);
        if (r11 == null) goto L13;
        ArrayList r0 = new ArrayList();
        List<com.yy.hiyo.module.webbussiness.data.a.C2164a> r1 = r11.b();
        if (r1 == null) goto L10;
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        com.yy.hiyo.module.webbussiness.data.a.C2164a r3 = (com.yy.hiyo.module.webbussiness.data.a.C2164a) r2.next();
        r0.add(new Rect((int) r3.b(), (int) r3.c(), (int) (r3.b() + r3.d()), (int) (r3.c() + r3.a())));
    L10:
        r9.setTouchAreas(r0, r11.a());
        if (r10 == null) goto L18;
        BaseJsParam r12 = BaseJsParam.successParam("success");
    L15:
        r10.callJs(r12);
        return;
    L18:
        return;
    L13:
        if (r10 == null) goto L19;
        r12 = BaseJsParam.errorParam(-1, "parse json  data is null");
        goto L15
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull final IWebBusinessHandler r4, @NotNull final String r5, @Nullable final IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("WebTouchAreaJsEvent", "jsCall " + r5, new Object[0]);
        if (TextUtils.isEmpty(r5) == false) goto L7;
        if (r6 == null) goto L9;
        r6.callJs(BaseJsParam.errorParam(-1, "paramJson is empty"));
        return;
    L9:
        return;
    L7:
        com.yy.base.taskexecutor.u.q(new u0(r5, r4, r6));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.D;
        Intrinsics.checkNotNullExpressionValue(r0, "touchEventArea");
        return r0;
    }
}
