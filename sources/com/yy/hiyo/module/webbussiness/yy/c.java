package com.yy.hiyo.module.webbussiness.yy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.IJsParam;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class c implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ IWebBusinessHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ c d;

        a(c r1, IWebBusinessHandler r2, String r3, IJsEventCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.a(this.d, this.a, this.b, this.c);
        }
    }

    class b implements IJsParam {
        final /* synthetic */ String a;
        final /* synthetic */ c b;

        b(c r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.webservice.event.parqam.IJsParam
        public String toJson() {
            return this.a;
        }
    }

    public c() {
    }

    static /* synthetic */ void a(c r0, IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        r0.c(r1, r2, r3);
    }

    private String b(List<com.yy.hiyo.module.performancemonitor.perfcollect.global.h.b> r7) {
        JSONArray r0 = new JSONArray();     // Catch: Exception -> L8
        Iterator<com.yy.hiyo.module.performancemonitor.perfcollect.global.h.b> r8 = r7.iterator();     // Catch: Exception -> L8
    L4:
        if (r8.hasNext() == false) goto L6;
        com.yy.hiyo.module.performancemonitor.perfcollect.global.h.b r1 = r8.next();     // Catch: Exception -> L8
        JSONObject r2 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L8
        String r3 = com.yy.base.utils.xml.a.a("yyyy-MM-dd kk:mm:ss.SSS").format(Long.valueOf(r1.b));     // Catch: Exception -> L8
        r2.put("pageId", r1.a);     // Catch: Exception -> L8
        r2.put("actionTime", r3);     // Catch: Exception -> L8
        r0.put(r2);     // Catch: Exception -> L8
        goto L4
    L6:
        return r0.toString();
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("FTCustomerServiceBase", e);
        return "[]";
    }

    private void c(@NonNull IWebBusinessHandler r1, @NonNull String r2, @Nullable IJsEventCallback r3) {
        Object r4 = v.r().i(com.yy.hiyo.main.msg.a.U);
        if ((r4 instanceof List) == false) goto L5;
        List<com.yy.hiyo.module.performancemonitor.perfcollect.global.h.b> r5 = (List) r4;
    L7:
        if (com.yy.base.utils.r.f(r5) == true) goto L9;
        String r6 = b(r5);
    L10:
        if (r3 == null) goto L13;
        r3.callJs(new b(this, r6));
        return;
    L13:
        return;
    L9:
        r6 = "[]";
        goto L10
    L5:
        r5 = null;
        goto L7
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r4, @NonNull String r5, @Nullable IJsEventCallback r6) {
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js getUserActionLog and param: %s", new Object[]{r5});
        u.q(new a(this, r4, r5, r6));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.k.f;
    }
}
