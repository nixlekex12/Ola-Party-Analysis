package com.yy.hiyo.module.webbussiness.ui;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class s0 implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ s0 c;

        a(s0 r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r2 = com.yy.base.utils.json.a.f(this.a);     // Catch: JSONException -> L23
            String r3 = r2.optString(RemoteMessageConst.MessageBody.MSG, "");     // Catch: JSONException -> L23
            int r4 = r2.optInt("type", 0);     // Catch: JSONException -> L23
            String r0 = r2.optString(RemoteMessageConst.Notification.COLOR, "");     // Catch: JSONException -> L23
            Integer r5 = null;
            if (r4 != 1) goto L8;
            int r1 = x0.b(R.color.error_toast_bg);     // Catch: JSONException -> L23
        L6:
            r5 = Integer.valueOf(r1);     // Catch: JSONException -> L23
        L19:
            if (r5 != null) goto L21;
            ToastUtils.q(com.yy.base.g.b, r3, 0);     // Catch: JSONException -> L23
            return;
        L21:
            com.yy.appbase.ui.toast.h.h(r3, r5.intValue(), 0, 10);     // Catch: JSONException -> L23
            return;
        L8:
            if (r4 != 2) goto L11;
            r1 = x0.b(R.color.warn_toast_bg);     // Catch: JSONException -> L23
            goto L6
        L11:
            if (r4 != 3) goto L14;
            r1 = x0.b(R.color.normal_toast_bg);     // Catch: JSONException -> L23
            goto L6
        L14:
            if (TextUtils.isEmpty(r0) == true) goto L19;
            r5 = Integer.valueOf(Color.parseColor(r0));     // Catch: Exception -> L17
        L17:
            e = move-exception;
            com.yy.base.logger.m.e("ToastJsEvent", e);     // Catch: JSONException -> L23
        L24:
            if (this.b == null) goto L31;
            BaseJsParam r6 = BaseJsParam.errorParam(0, "paramJson is illegal");
            this.b.callJs(r6);
            return;
        }
    }

    public s0() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r1, @NonNull String r2, @Nullable IJsEventCallback r3) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        if (r3 == null) goto L9;
        r3.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L9:
        return;
    L7:
        com.yy.base.taskexecutor.u.q(new a(this, r2, r3));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.b;
    }
}
