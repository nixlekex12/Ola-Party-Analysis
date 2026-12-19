package com.yy.im.web;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.thirdreport.h;
import com.yy.appbase.web.f;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.im.base.m;
import com.yy.hiyo.im.n;
import com.yy.hiyo.im.r;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d implements JsEvent {
    private final com.yy.appbase.web.b a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ d c;

        a(d r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.a(this.c, this.a, this.b);
        }
    }

    class b implements a0 {
        final /* synthetic */ long a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ c c;
        final /* synthetic */ d d;

        b(d r1, long r2, IJsEventCallback r4, c r5) {
            this.d = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
        }

        public static /* synthetic */ void c(b r0, c r1, long r2, UserInfoKS r4) {
            r0.d(r1, r2, r4);
        }

        private /* synthetic */ void d(c r8, long r9, UserInfoKS r11) {
            Pair<m, ImMessageDBBean> r10 = n.a.d(r8.c, r9, r11.avatar, r11.nick, r8.b);
            ((r) d.c(this.d).getService().U(r.class)).wx().c((m) r10.first, (ImMessageDBBean) r10.second, null);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r4, String r5, String r6) {
            d.b(this.d, this.b, 0, "request user info failed with uid " + this.a + ", response: " + r6);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r8, List<UserInfoKS> r9) {
            if (com.yy.base.utils.r.f(r9) == true) goto L11;
            final UserInfoKS r6 = r9.get(0);
            if (r6 == null) goto L11;
            long r10 = r6.uid;
            final long r4 = this.a;
            if (r10 != r4) goto L11;
            final c r3 = this.c;
            u.q(new e(this, r3, r4, r6));
            h.a.f(new ThirdTrackEvent().a("send_message"));
            return;
        L11:
            d.b(this.d, this.b, 0, "request user info failed with uid " + this.a);
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    static class c {

        @SerializedName("uid")
        long a;

        @SerializedName("gameId")
        String b;

        @SerializedName(RemoteMessageConst.Notification.CONTENT)
        String c;

        c() {
        }
    }

    public d(@NonNull com.yy.appbase.web.b r1) {
        this.a = r1;
    }

    static /* synthetic */ void a(d r0, String r1, IJsEventCallback r2) {
        r0.e(r1, r2);
    }

    static /* synthetic */ void b(d r0, IJsEventCallback r1, int r2, String r3) {
        r0.d(r1, r2, r3);
    }

    static /* synthetic */ com.yy.appbase.web.b c(d r0) {
        return r0.a;
    }

    private void d(@Nullable IJsEventCallback r1, int r2, String r3) {
        if (r1 == null) goto L5;
        r1.callJs(BaseJsParam.errorParam(r2, r3));
        return;
    }

    private void e(@NonNull String r10, @Nullable IJsEventCallback r11) {
        c r5 = (c) com.yy.base.utils.json.a.j(r10, c.class);
        if (r5 == null) goto L9;
        long r6 = r5.a;
        if (r6 > 0) goto L8;
        d(r11, 0, "uid is illegal");
        return;
    L8:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r6, new b(this, r6, r11, r5));
        return;
    L9:
        d(r11, 0, "paramJson is illegal");
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        com.yy.base.logger.m.d("SendLikeJsEvent", "param is empty", new Object[0]);
        d(r5, 0, "paramJson is null");
        return;
    L6:
        u.q(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return f.b;
    }
}
