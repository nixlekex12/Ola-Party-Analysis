package com.yy.hiyo.module.webbussiness.base;

import android.app.Activity;
import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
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
public final class u0 implements JsEvent {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ IJsEventCallback a;

        b(IJsEventCallback r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            BaseJsParam.DataBuilder r4 = BaseJsParam.builder();
            r4.put("hasPermission", Boolean.FALSE);
            IJsEventCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.callJs(r4.build());
            return;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            BaseJsParam.DataBuilder r4 = BaseJsParam.builder();
            r4.put("hasPermission", Boolean.TRUE);
            IJsEventCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.callJs(r4.build());
            return;
        }
    }

    static {
        a = new a(null);
    }

    public u0() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull String r3, @Nullable IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Context r5 = r2.getContext();
        if ((r5 instanceof Activity) == false) goto L6;
        com.yy.appbase.permission.helper.e.H((Activity) r5, new b(r4), true);
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.I;
        Intrinsics.checkNotNullExpressionValue(r0, "requestLocationPermission");
        return r0;
    }
}
