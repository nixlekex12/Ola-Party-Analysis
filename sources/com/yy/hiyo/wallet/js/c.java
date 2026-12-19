package com.yy.hiyo.wallet.js;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements JsEvent {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b {

        @SerializedName("activity")
        @NotNull
        private String a;

        @SerializedName("redDot")
        private boolean b;

        @NotNull
        public final String a() {
            return this.a;
        }

        public final boolean b() {
            return this.b;
        }
    }

    static {
        a = new a(null);
    }

    public c() {
    }

    public static /* synthetic */ void a(String r0, IJsEventCallback r1) {
        b(r0, r1);
    }

    private static final void b(String r7, IJsEventCallback r8) {
        Intrinsics.checkNotNullParameter(r7, "$json");
        b r5 = (b) com.yy.base.utils.json.a.j(r7, b.class);     // Catch: Throwable -> L13 Exception -> L14
        if (r5 != null) goto L10;
        m.d("GiftDialogRedPointJsEvent", "rechargeAsync json: %s", new Object[]{r7});
        if (r8 == null) goto L26;
        r8.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    L26:
        return;
    L10:
        if (Intrinsics.c(r5.a(), "rechargePoint") == false) goto L27;
        v.r().e(com.yy.appbase.a.e, Boolean.valueOf(r5.b()));
        return;
    L27:
        return;
    L14:
        e = move-exception;
        m.c("GiftDialogRedPointJsEvent", r7, e, new Object[0]);     // Catch: Throwable -> L13
        m.d("GiftDialogRedPointJsEvent", "rechargeAsync json: %s", new Object[]{r7});
        if (r8 == null) goto L28;
        r8.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    L28:
        return;
    L20:
        m.d("GiftDialogRedPointJsEvent", "rechargeAsync json: %s", new Object[]{r7});
        if (r8 == null) goto L29;
        r8.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull final String r5, @Nullable final IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, "json");
        m.l("GiftDialogRedPointJsEvent", "param is " + r5, new Object[0]);
        if (TextUtils.isEmpty(r5) == false) goto L7;
        if (r6 == null) goto L9;
        r6.callJs(BaseJsParam.errorParam(0, "paramJson is empty"));
        return;
    L9:
        return;
    L7:
        u.q(new com.yy.hiyo.wallet.js.b(r5, r6));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.B;
        Intrinsics.checkNotNullExpressionValue(r0, "updateRedDot");
        return r0;
    }
}
