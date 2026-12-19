package com.yy.hiyo.module.webbussiness.yy;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.utils.VersionUtils;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.IJsParam;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class a implements JsEvent {

    /* JADX INFO: renamed from: com.yy.hiyo.module.webbussiness.yy.a$a, reason: collision with other inner class name */
    class C2168a implements IJsParam {
        final /* synthetic */ JSONObject a;
        final /* synthetic */ a b;

        C2168a(a r1, JSONObject r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.webservice.event.parqam.IJsParam
        public String toJson() {
            com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js getUserInfo and result: %s", new Object[]{this.a.toString()});
            return this.a.toString();
        }
    }

    public a() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r11, @NonNull String r12, @Nullable IJsEventCallback r13) {
        int r2 = 0;
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js deviceInfo and param: %s", new Object[]{r12});
        JSONObject r1 = com.yy.base.utils.json.a.e();
        String r3 = VersionUtils.g();     // Catch: JSONException -> L15
        String r4 = String.valueOf(VersionUtils.h());     // Catch: JSONException -> L15
        String r6 = Build.VERSION.RELEASE;     // Catch: JSONException -> L15
        String r7 = Build.MANUFACTURER + " " + Build.MODEL;     // Catch: JSONException -> L15
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
    L11:
        String r8 = com.yy.yylite.commonbase.hiido.l.a();     // Catch: JSONException -> L15
        r1.put("appVersion", r3);     // Catch: JSONException -> L15
        r1.put("appBuild", r4);     // Catch: JSONException -> L15
        r1.put("system", "Android");     // Catch: JSONException -> L15
        r1.put("systemVersion", r6);     // Catch: JSONException -> L15
        r1.put("deviceName", r7);     // Catch: JSONException -> L15
        r1.put("networkStatus", r2);     // Catch: JSONException -> L15
        r1.put("carrier", 1);     // Catch: JSONException -> L15
        r1.put("carrierName", "");     // Catch: JSONException -> L15
        r1.put("imei", r8);     // Catch: JSONException -> L15
        r1.put("imsi", "");     // Catch: JSONException -> L15
        if (r13 == null) goto L20;
        r13.callJs(new C2168a(this, r1));     // Catch: JSONException -> L15
        return;
    L20:
        return;
    L6:
        if (com.yy.base.utils.network.g.G(com.yy.base.g.b) != 1) goto L8;
        r2 = 1;
    L8:
        if (r2 == 0) goto L10;
        r2 = 1;
        goto L11
    L10:
        r2 = 2;
    L15:
        e = move-exception;
        com.yy.base.logger.m.e("FTCustomerServiceBase", e);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.l.c;
    }
}
