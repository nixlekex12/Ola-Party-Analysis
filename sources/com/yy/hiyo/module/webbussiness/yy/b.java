package com.yy.hiyo.module.webbussiness.yy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.IJsParam;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ IWebBusinessHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ b d;

        a(b r1, IWebBusinessHandler r2, String r3, IJsEventCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.a(this.d, this.a, this.b, this.c);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.webbussiness.yy.b$b, reason: collision with other inner class name */
    class C2169b implements IJsParam {
        final /* synthetic */ JSONObject a;
        final /* synthetic */ b b;

        C2169b(b r1, JSONObject r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.webservice.event.parqam.IJsParam
        public String toJson() {
            return this.a.toString();
        }
    }

    public b() {
    }

    static /* synthetic */ void a(b r0, IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        r0.b(r1, r2, r3);
    }

    private void b(@NonNull IWebBusinessHandler r5, @NonNull String r6, @Nullable IJsEventCallback r7) {
        String r8 = SystemUtils.f();
        String r9 = SystemUtils.e();
        String r0 = com.yy.appbase.account.b.w();
        String r1 = com.yy.appbase.account.b.v();
        JSONObject r2 = com.yy.base.utils.json.a.e();
        r2.put("deviceLanguage", r8);     // Catch: JSONException -> L5
        r2.put("deviceCountry", r9);     // Catch: JSONException -> L5
        r2.put("accountRegion", r0);     // Catch: JSONException -> L5
        r2.put("accountCountry", r1);     // Catch: JSONException -> L5
        r7.callJs(new C2169b(this, r2));     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("YYGetLocaleJsEvent", e);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        u.q(new a(this, r2, r3, r4));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.k.g;
    }
}
