package com.yy.hiyo.channel.module.js.event;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class z implements JsEvent {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final class b {

        @SerializedName("anchorUid")
        private long a;

        public b() {
        }

        public final long a() {
            return this.a;
        }
    }

    static {
        a = new a(null);
    }

    public z() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r5, @NotNull String r6, @Nullable IJsEventCallback r7) {
        Intrinsics.checkNotNullParameter(r5, "webHandler");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r6) == false) goto L21;
        if (r7 == null) goto L22;
        r7.callJs(BaseJsParam.errorParam(0, "paramJson is empty"));
        return;
    L22:
        return;
    L21:
        b r8 = (b) com.yy.base.utils.json.a.j(r6, b.class);     // Catch: Exception -> L15
        if (r8 != null) goto L10;
    L12:
        if (r7 == null) goto L23;
        r7.callJs(BaseJsParam.errorParam(0, "anchorUid is error"));     // Catch: Exception -> L15
        return;
    L23:
        return;
    L10:
        if (r8.a() != com.yy.appbase.account.b.n()) goto L12;
        ((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class)).Vs();     // Catch: Exception -> L15
    L17:
        BaseJsParam r9 = BaseJsParam.errorParam(0, "");
        if (r7 == null) goto L24;
        r7.callJs(r9);
        return;
    L24:
        return;
    L15:
        e = move-exception;
        StringBuilder r10 = new StringBuilder();
        r10.append("e: ");
        e.printStackTrace();
        r10.append(Unit.a);
        com.yy.base.logger.m.d("CreateFansClubJsEvent", r10.toString(), new Object[0]);
        goto L17
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.q;
        Intrinsics.checkNotNullExpressionValue(r0, "createFansClubFinish");
        return r0;
    }
}
