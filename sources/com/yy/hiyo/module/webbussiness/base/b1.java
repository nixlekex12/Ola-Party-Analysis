package com.yy.hiyo.module.webbussiness.base;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Vibrator;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.q1;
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
public final class b1 implements JsEvent {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @SerializedName("duration")
        private long a;

        @SerializedName("amplitude")
        private int b;

        public b() {
            this.a = 200;
            this.b = -1;
        }

        public final int a() {
            return this.b;
        }

        public final long b() {
            return this.a;
        }
    }

    static {
        a = new a(null);
    }

    public b1() {
    }

    @SuppressLint({"MissingPermission"})
    public final void a(long r5, int r7, @Nullable IJsEventCallback r8) {
        Vibrator r1 = q1.p(com.yy.base.g.b);     // Catch: Exception -> L17
        if (r1 != null) goto L6;
        BaseJsParam r6 = BaseJsParam.errorParam(1, "vibrator is null");     // Catch: Exception -> L17
        if (r8 == null) goto L26;
    L13:
        r8.callJs(r6);     // Catch: Exception -> L17
        return;
    L26:
        return;
    L6:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        if (r7 >= 0) goto L9;
        r7 = -1;
    L9:
        com.yy.appbase.util.b0.a(r1, com.yy.appbase.util.a0.a(r5, r7));     // Catch: Exception -> L17
    L11:
        if (r8 == null) goto L24;
        r6 = BaseJsParam.successParam("success");     // Catch: Exception -> L17
        goto L13
    L24:
        return;
    L10:
        r1.vibrate(r5);     // Catch: Exception -> L17
    L17:
        e = move-exception;
        com.yy.base.logger.m.e("StartVibrateJsEvent", e);
        BaseJsParam r9 = BaseJsParam.errorParam(-1, "Exception");
        if (r8 == null) goto L27;
        r8.callJs(r9);
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull String r4, @Nullable IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("StartVibrateJsEvent", "jsCall param " + r4, new Object[0]);
        b r6 = (b) com.yy.base.utils.json.a.j(r4, b.class);
        if (r6 != null) goto L5;
        r6 = new b();
    L5:
        a(r6.b(), r6.a(), r5);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.X;
        Intrinsics.checkNotNullExpressionValue(r0, "vibrate");
        return r0;
    }
}
