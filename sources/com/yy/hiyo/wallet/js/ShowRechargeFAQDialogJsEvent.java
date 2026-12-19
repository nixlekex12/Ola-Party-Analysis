package com.yy.hiyo.wallet.js;

import android.content.Context;
import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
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

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ShowRechargeFAQDialogJsEvent implements JsEvent {

    @Nullable
    private com.yy.hiyo.wallet.pay.question.c a;

    @NotNull
    private final kotlin.j b;

    @Keep
    private static final class Param {

        @NotNull
        private final String from;

        @NotNull
        private final String h5Param;

        /* JADX WARN: Multi-variable type inference failed */
        public Param() {
            Object[] r0 = 0 == true ? 1 : 0;
            this(null, r0, 3, 0 == true ? 1 : 0);
        }

        public Param(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
            Intrinsics.checkNotNullParameter(r3, "h5Param");
            this.from = r2;
            this.h5Param = r3;
        }

        public /* synthetic */ Param(String r1, String r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = "h5";
        L6:
            if ((r3 & 2) == 0) goto L8;
            r2 = "";
        L8:
            this(r1, r2);
        }

        @NotNull
        public final String getFrom() {
            return this.from;
        }

        @NotNull
        public final String getH5Param() {
            return this.h5Param;
        }
    }

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ ShowRechargeFAQDialogJsEvent b;
        final /* synthetic */ IWebBusinessHandler c;
        final /* synthetic */ IJsEventCallback d;

        public a(String r1, ShowRechargeFAQDialogJsEvent r2, IWebBusinessHandler r3, IJsEventCallback r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Param r0 = (Param) tv.athena.util.e.a(this.a, Param.class);
            if (r0 != null) goto L5;
            String r2 = null;
            Object[] r3 = 0 == true ? 1 : 0;
            r0 = new Param(r2, r3, 3, 0 == true ? 1 : 0);
        L5:
            ShowRechargeFAQDialogJsEvent r1 = this.b;
            com.yy.weight.extensions.k.w(r1, new ShowRechargeFAQDialogJsEvent$jsCall$1$1(this.c, r1, r0, this.d));
        }
    }

    public ShowRechargeFAQDialogJsEvent() {
        this.b = kotlin.k.b(new ShowRechargeFAQDialogJsEvent$webviewCallback$2(this));
    }

    public static /* synthetic */ void a(ShowRechargeFAQDialogJsEvent r0, com.yy.hiyo.wallet.base.revenue.internal.b r1) {
        g(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.pay.question.c b(ShowRechargeFAQDialogJsEvent r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c(ShowRechargeFAQDialogJsEvent r0, com.yy.hiyo.wallet.pay.question.c r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void d(ShowRechargeFAQDialogJsEvent r0, Context r1, Param r2) {
        r0.f(r1, r2);
    }

    private final ShowRechargeFAQDialogJsEvent$webviewCallback$2.a e() {
        return (ShowRechargeFAQDialogJsEvent$webviewCallback$2.a) this.b.getValue();
    }

    private final void f(Context r3, Param r4) {
        if (this.a != null) goto L5;
        this.a = new com.yy.hiyo.wallet.pay.question.c(r4.getFrom(), r4.getH5Param());
    L5:
        com.yy.hiyo.wallet.pay.question.c r5 = this.a;
        if (r5 == null) goto L9;
        r5.u(r3, new k(this));
        return;
    }

    private static final void g(ShowRechargeFAQDialogJsEvent r0, com.yy.hiyo.wallet.base.revenue.internal.b r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull String r4, @Nullable IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        if (this.a == null) goto L8;
        m.d("ShowRechargeFAQDialogJsEvent", "jsCall dialog is showing", new Object[0]);
        if (r5 == null) goto L16;
        r5.callJs(BaseJsParam.errorParam(-2, "dialog is showing"));
        return;
    L16:
        return;
    L8:
        r3.addWebViewListener(e());
        if (u.O() == false) goto L11;
        u.S(new a(r4, this, r3, r5));
        return;
    L11:
        Param r6 = (Param) tv.athena.util.e.a(r4, Param.class);
        if (r6 != null) goto L14;
        String r1 = null;
        Object[] r2 = 0 == true ? 1 : 0;
        r6 = new Param(r1, r2, 3, 0 == true ? 1 : 0);
    L14:
        com.yy.weight.extensions.k.w(this, new ShowRechargeFAQDialogJsEvent$jsCall$1$1(r3, this, r6, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.i.g;
        Intrinsics.checkNotNullExpressionValue(r0, "faqDialog");
        return r0;
    }
}
