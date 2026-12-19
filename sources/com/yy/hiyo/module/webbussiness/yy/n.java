package com.yy.hiyo.module.webbussiness.yy;

import android.os.Bundle;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.v;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes8.dex */
public class n implements JsEvent {
    private static String a = "FTCustomerServiceBaseYYReportFeedbackJsEvent";

    class a implements Runnable {
        final /* synthetic */ IWebBusinessHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ n d;

        a(n r1, IWebBusinessHandler r2, String r3, IJsEventCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            n.a(this.d, this.a, this.b, this.c);
        }
    }

    class b implements com.yy.hiyo.wallet.base.feedback.a {
        final /* synthetic */ IJsEventCallback a;
        final /* synthetic */ n b;

        b(n r1, IJsEventCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.feedback.a
        public void onError(int r3, String r4) {
            String r5 = p1.p("report error code: %d, errorInfo: %s", new Object[]{Integer.valueOf(r3), r4});
            com.yy.base.logger.m.d(n.b(), r5, new Object[0]);
            IJsEventCallback r6 = this.a;
            if (r6 == null) goto L6;
            r6.callJs(BaseJsParam.errorParam(0, r5));
            return;
        }

        @Override // com.yy.hiyo.wallet.base.feedback.a
        public void onSuccess() {
            IJsEventCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.callJs(BaseJsParam.errorParam(1, "success"));
            return;
        }
    }

    private static class c {

        @SerializedName("feedbackType")
        int a;

        @SerializedName("imgPath")
        String b;

        @SerializedName("feedbackMsg")
        String c;

        @SerializedName("contact")
        String d;

        @SerializedName("silent")
        boolean e;

        @SerializedName("videoPath")
        String f;

        private c() {
        }
    }

    static {
    }

    public n() {
    }

    static /* synthetic */ void a(n r0, IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        r0.c(r1, r2, r3);
    }

    static /* synthetic */ String b() {
        return a;
    }

    private void c(@NonNull IWebBusinessHandler r6, @NonNull String r7, @Nullable IJsEventCallback r8) {
        com.yy.base.logger.m.l(a, "handleParam param: %s", new Object[]{r7});
        c r9 = (c) com.yy.base.utils.json.a.j(r7, c.class);     // Catch: Exception -> L11
        if (r9 != null) goto L9;
        com.yy.base.logger.m.d(a, "param is illegal", new Object[0]);     // Catch: Exception -> L11
        if (r8 == null) goto L17;
        r8.callJs(BaseJsParam.errorParam(0, "param is illegal"));     // Catch: Exception -> L11
        return;
    L17:
        return;
    L9:
        Message r0 = new Message();     // Catch: Exception -> L11
        Bundle r1 = new Bundle();     // Catch: Exception -> L11
        r1.putString("feedback_content", r9.c);     // Catch: Exception -> L11
        r1.putString("feedback_image_path", r9.b);     // Catch: Exception -> L11
        r1.putString("feedback_contact", r9.d);     // Catch: Exception -> L11
        r1.putBoolean("feedback_silent", r9.e);     // Catch: Exception -> L11
        r1.putString("feedback_video_path", r9.f);     // Catch: Exception -> L11
        r0.what = com.yy.framework.core.d.REPORT_FEEDBACK;     // Catch: Exception -> L11
        r0.arg1 = r9.a;     // Catch: Exception -> L11
        r0.setData(r1);     // Catch: Exception -> L11
        r0.obj = new b(this, r8);     // Catch: Exception -> L11
        v.r().v(r0);     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.e(a, e);
        if (r8 == null) goto L18;
        r8.callJs(BaseJsParam.errorParam(0, "param is illegal"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        if (u.O() == false) goto L5;
        u.q(new a(this, r2, r3, r4));
        return;
    L5:
        c(r2, r3, r4);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.m.i;
    }
}
