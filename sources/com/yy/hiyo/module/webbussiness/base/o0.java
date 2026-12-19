package com.yy.hiyo.module.webbussiness.base;

import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
class o0 implements JsEvent {
    private final com.yy.appbase.web.b a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ o0 c;

        a(o0 r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0.a(this.c, this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ int b;
        final /* synthetic */ o0 c;

        b(o0 r1, long r2, int r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("OpenProfileJsEvent", "open profile window:%s", new Object[]{String.valueOf(this.a)});
            Message r0 = Message.obtain();
            ProfileReportBean r1 = new ProfileReportBean();
            r1.setUid(Long.valueOf(this.a));
            r1.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.a()));
            r1.setActId(this.b + "");
            r0.what = com.yy.hiyo.user.base.e.z;
            r0.obj = r1;
            if (this.b != 8) goto L5;
            r0.arg1 = 12;
        L6:
            o0.b(this.c).yl(r0);
            return;
        L5:
            r0.arg1 = 0;
            goto L6
        }
    }

    o0(@NonNull com.yy.appbase.web.b r1) {
        this.a = r1;
    }

    static /* synthetic */ void a(o0 r0, String r1, IJsEventCallback r2) {
        r0.c(r1, r2);
    }

    static /* synthetic */ com.yy.appbase.web.b b(o0 r0) {
        return r0.a;
    }

    private void c(@NonNull String r8, @Nullable IJsEventCallback r9) {
        JSONObject r10 = com.yy.base.utils.json.a.f(r8);     // Catch: JSONException -> L12
        long r2 = r10.optLong("uid");     // Catch: JSONException -> L12
        int r11 = r10.optInt("fromType");     // Catch: JSONException -> L12
        if (r2 > 0) goto L8;
        if (r9 == null) goto L18;
        BaseJsParam r12 = BaseJsParam.errorParam(0, "paramJson is illegal");     // Catch: JSONException -> L12
    L7:
        r9.callJs(r12);     // Catch: JSONException -> L12
        return;
    L18:
        return;
    L8:
        com.yy.base.taskexecutor.u.W(new b(this, r2, r11));     // Catch: JSONException -> L12
        if (r9 == null) goto L20;
        r12 = BaseJsParam.codeParam(1, "go to profile success");     // Catch: JSONException -> L12
        goto L7
    L20:
        return;
    L13:
        if (r9 == null) goto L21;
        r9.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("OpenProfileJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.o;
    }
}
