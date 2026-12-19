package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class f0 implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ IWebBusinessHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ f0 d;

        a(f0 r1, IWebBusinessHandler r2, String r3, IJsEventCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            f0.a(this.d, this.a, this.b, this.c);
        }
    }

    class b implements com.yy.appbase.service.callback.a0 {
        final /* synthetic */ IJsEventCallback a;
        final /* synthetic */ c b;
        final /* synthetic */ f0 c;

        class a implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ b b;

            a(b r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                b r0 = this.b;
                f0.c(r0.c, r0.b.a, this.a, r0.a);
            }
        }

        b(f0 r1, IJsEventCallback r2, c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r4, String r5, String r6) {
            f0.b(this.c, this.a, -1, "request user info error, msg: " + r5 + "; response: " + r6);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r3, List<UserInfoKS> r4) {
            if (com.yy.base.utils.r.f(r4) == false) goto L5;
            f0.b(this.c, this.a, -1, "request user info error");
            return;
        L5:
            com.yy.base.taskexecutor.u.q(new a(this, r4));
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    private static class c {

        @SerializedName("uids")
        List<Long> a;

        private c() {
        }
    }

    public f0() {
    }

    static /* synthetic */ void a(f0 r0, IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        r0.d(r1, r2, r3);
    }

    static /* synthetic */ void b(f0 r0, IJsEventCallback r1, int r2, String r3) {
        r0.f(r1, r2, r3);
    }

    static /* synthetic */ void c(f0 r0, List r1, List r2, IJsEventCallback r3) {
        r0.e(r1, r2, r3);
    }

    private void d(@NonNull IWebBusinessHandler r4, @NonNull String r5, @Nullable IJsEventCallback r6) {
        c r7 = (c) com.yy.base.utils.json.a.j(r5, c.class);     // Catch: Exception -> L12
        if (r7 != null) goto L6;
    L10:
        f(r6, 0, "paramJson is illegal");     // Catch: Exception -> L12
        return;
    L6:
        if (com.yy.base.utils.r.f(r7.a) == true) goto L10;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r7.a, new b(this, r6, r7));     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("IsUserGuestJsEvent", e);
        f(r6, 0, "paramJson is illegal, exception: " + e.getMessage());
    }

    private void e(List<Long> r12, List<UserInfoKS> r13, @Nullable IJsEventCallback r14) {
        ArrayList r0 = new ArrayList(r12);
        JSONArray r1 = new JSONArray();     // Catch: Exception -> L24
        Iterator<UserInfoKS> r15 = r13.iterator();     // Catch: Exception -> L24
    L5:
        boolean r6 = true;
        if (r15.hasNext() == false) goto L17;
        UserInfoKS r2 = r15.next();     // Catch: Exception -> L24
        if (r0.remove(Long.valueOf(r2.uid)) == false) goto L5;
        JSONObject r7 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L24
        r7.put("uid", r2.uid);     // Catch: Exception -> L24
        r7.put("result", 1);     // Catch: Exception -> L24
        r7.put("resultMsg", "success");     // Catch: Exception -> L24
        if (r2.uid != com.yy.appbase.account.b.n()) goto L13;
        r6 = com.yy.appbase.account.b.r();     // Catch: Exception -> L24
    L16:
        r7.put("isGuest", r6);     // Catch: Exception -> L24
        r1.put(r7);     // Catch: Exception -> L24
        goto L5
    L13:
        if (r2.atype == 2) goto L16;
        r6 = false;
        goto L16
    L17:
        Iterator r16 = r0.iterator();     // Catch: Exception -> L24
    L19:
        if (r16.hasNext() == false) goto L21;
        Long r3 = (Long) r16.next();     // Catch: Exception -> L24
        JSONObject r4 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L24
        r4.put("uid", r3);     // Catch: Exception -> L24
        r4.put("result", 0);     // Catch: Exception -> L24
        r4.put("resultMsg", "query user info fail!");     // Catch: Exception -> L24
        r1.put(r4);     // Catch: Exception -> L24
        goto L19
    L21:
        if (r14 == null) goto L35;
        r14.callJs(BaseJsParam.codeParam(1, r1.toString()));     // Catch: Exception -> L24
        return;
    L35:
        return;
    L24:
        e = move-exception;
        com.yy.base.logger.m.e("IsUserGuestJsEvent", e);
        f(r14, 0, "exception: " + e.getMessage());
    }

    private void f(@Nullable IJsEventCallback r1, int r2, String r3) {
        if (r1 == null) goto L5;
        r1.callJs(BaseJsParam.errorParam(r2, r3));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r5, @NonNull String r6, @Nullable IJsEventCallback r7) {
        com.yy.base.logger.m.l("IsUserGuestJsEvent", "param: %s", new Object[]{r6});
        if (TextUtils.isEmpty(r6) == false) goto L6;
        f(r7, 0, "paramJson is null");
        return;
    L6:
        com.yy.base.taskexecutor.u.q(new a(this, r5, r6, r7));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.A;
    }
}
