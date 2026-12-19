package com.yy.hiyo.module.webbussiness.ui;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes8.dex */
public class y implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ IWebBusinessHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ y d;

        a(y r1, IWebBusinessHandler r2, String r3, IJsEventCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.a(this.d, this.a, this.b, this.c);
        }
    }

    class b implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ y c;

        b(y r1, d r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.b(this.c, this.a, this.b);
        }
    }

    class c extends com.yy.hiyo.login.base.l {
        final /* synthetic */ IJsEventCallback a;
        final /* synthetic */ y b;

        c(y r1, IJsEventCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.base.l, com.yy.hiyo.login.base.m
        public void onCancel() {
            super.onCancel();
            IJsEventCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.callJs(BaseJsParam.codeParam(2, "cancel"));
            return;
        }

        @Override // com.yy.hiyo.login.base.l, com.yy.hiyo.login.base.m
        public void onSuccess() {
            super.onSuccess();
            IJsEventCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.callJs(BaseJsParam.codeParam(1, "success"));
            return;
        }
    }

    private static class d {

        @SerializedName("showStyle")
        int a;

        @SerializedName("tips")
        String b;

        @SerializedName("iconUrl")
        String c;

        private d() {
        }
    }

    public y() {
    }

    static /* synthetic */ void a(y r0, IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        r0.c(r1, r2, r3);
    }

    static /* synthetic */ void b(y r0, d r1, IJsEventCallback r2) {
        r0.e(r1, r2);
    }

    private void c(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        d r5 = (d) com.yy.base.utils.json.a.j(r3, d.class);     // Catch: Exception -> L9
        if (r5 != null) goto L7;
        d(r4, 0, "paramJson is illegal");     // Catch: Exception -> L9
        return;
    L7:
        com.yy.base.taskexecutor.u.W(new b(this, r5, r4));     // Catch: Exception -> L9
        return;
    L9:
        d(r4, 0, "paramJson error");
    }

    private void d(@Nullable IJsEventCallback r1, int r2, String r3) {
        if (r1 == null) goto L5;
        r1.callJs(BaseJsParam.errorParam(r2, r3));
        return;
    }

    private void e(d r4, @Nullable IJsEventCallback r5) {
        Bundle r0 = new Bundle();
        int r1 = r4.a;
        if (r1 == (-1)) goto L5;
        r0.putInt("type_from_key", r1);
    L6:
        com.yy.hiyo.login.base.utils.a.g(r0, new c(this, r5));
        return;
    L5:
        r0.putString("login_tips", r4.b);
        r0.putString("login_icon_url", r4.c);
        goto L6
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        d(r4, 0, "paramJson is null");
        return;
    L6:
        com.yy.base.taskexecutor.u.q(new a(this, r2, r3, r4));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.q;
    }
}
