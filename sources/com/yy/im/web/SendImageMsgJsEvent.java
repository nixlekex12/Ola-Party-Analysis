package com.yy.im.web;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.web.f;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.im.base.m;
import com.yy.hiyo.im.n;
import com.yy.hiyo.im.r;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes9.dex */
public class SendImageMsgJsEvent implements JsEvent {

    @DontProguardClass
    static class ImageMsgParam {

        @SerializedName("avatar")
        String avatar;

        @SerializedName("height")
        int height;

        @SerializedName("nick")
        String nick;

        @SerializedName("uid")
        long uid;

        @SerializedName(RemoteMessageConst.Notification.URL)
        String url;

        @SerializedName("width")
        int width;

        ImageMsgParam() {
        }
    }

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ SendImageMsgJsEvent c;

        a(SendImageMsgJsEvent r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            SendImageMsgJsEvent.b(this.c, this.a, this.b);
        }
    }

    public SendImageMsgJsEvent() {
    }

    public static /* synthetic */ void a(ImageMsgParam r0) {
        d(r0);
    }

    static /* synthetic */ void b(SendImageMsgJsEvent r0, String r1, IJsEventCallback r2) {
        r0.e(r1, r2);
    }

    private void c(@Nullable IJsEventCallback r1, int r2, String r3) {
        if (r1 == null) goto L5;
        r1.callJs(BaseJsParam.errorParam(r2, r3));
        return;
    }

    private static /* synthetic */ void d(ImageMsgParam r18) {
        Pair<m, ImMessageDBBean> r0 = n.a.v("", r18.url, true, "", r18.uid, r18.avatar, r18.nick, r18.width, r18.height, 0, null, 0, false, null, false);
        if (ServiceManagerProxy.d() == null) goto L6;
        ((r) ServiceManagerProxy.d().U(r.class)).wx().c((m) r0.first, (ImMessageDBBean) r0.second, null);
        return;
    }

    private void e(@NonNull String r4, @Nullable IJsEventCallback r5) {
        final ImageMsgParam r6 = (ImageMsgParam) com.yy.base.utils.json.a.j(r4, ImageMsgParam.class);     // Catch: Exception -> L5
    L6:
        if (r6 == null) goto L8;
        u.q(new c(r6));
        return;
    L8:
        c(r5, 0, "paramJson is illegal");
        return;
    L5:
        com.yy.base.logger.m.d("SendImageMsgJsEvent", "json解析异常", new Object[0]);
        r6 = null;
        goto L6
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        com.yy.base.logger.m.d("SendImageMsgJsEvent", "param is empty", new Object[0]);
        c(r5, 0, "paramJson is null");
        return;
    L6:
        u.q(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return f.d;
    }
}
