package com.yy.im.web;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.web.f;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes9.dex */
public class SendDressupInviteJsEvent implements JsEvent {

    @DontProguardClass
    static class DressupInviteParam {

        @SerializedName("avatar")
        String avatar;

        @SerializedName("jump_url")
        String jumpUrl;

        @SerializedName("nick")
        String nick;

        @SerializedName("title")
        String title;

        @SerializedName("uid")
        long uid;

        @SerializedName(RemoteMessageConst.Notification.URL)
        String url;

        DressupInviteParam() {
        }
    }

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ SendDressupInviteJsEvent c;

        a(SendDressupInviteJsEvent r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            SendDressupInviteJsEvent.a(this.c, this.a, this.b);
        }
    }

    public SendDressupInviteJsEvent() {
    }

    static /* synthetic */ void a(SendDressupInviteJsEvent r0, String r1, IJsEventCallback r2) {
        r0.c(r1, r2);
    }

    private void b(@Nullable IJsEventCallback r1, int r2, String r3) {
        if (r1 == null) goto L5;
        r1.callJs(BaseJsParam.errorParam(r2, r3));
        return;
    }

    private void c(@NonNull String r4, @Nullable IJsEventCallback r5) {
        DressupInviteParam r6 = (DressupInviteParam) com.yy.base.utils.json.a.j(r4, DressupInviteParam.class);     // Catch: Exception -> L5
    L6:
        if (r6 == null) goto L8;
        String r7 = "service is Offline";
    L9:
        b(r5, 0, r7);
        return;
    L8:
        r7 = "paramJson is illegal";
    L5:
        m.d("SendDressupInviteJsEvent", "json解析异常", new Object[0]);
        r6 = null;
        goto L6
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        m.d("SendDressupInviteJsEvent", "param is empty", new Object[0]);
        b(r5, 0, "paramJson is null");
        return;
    L6:
        u.q(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return f.c;
    }
}
