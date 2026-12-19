package com.yy.hiyo.module.webbussiness.yy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.IJsParam;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class d implements JsEvent {

    class a implements a0 {
        final /* synthetic */ IJsEventCallback a;
        final /* synthetic */ d b;

        /* JADX INFO: renamed from: com.yy.hiyo.module.webbussiness.yy.d$a$a, reason: collision with other inner class name */
        class C2170a implements IJsParam {
            final /* synthetic */ JSONObject a;
            final /* synthetic */ a b;

            C2170a(a r1, JSONObject r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.webservice.event.parqam.IJsParam
            public String toJson() {
                com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js getUserInfo and result: %s", new Object[]{this.a.toString()});
                return this.a.toString();
            }
        }

        a(d r1, IJsEventCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r5, List<UserInfoKS> r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            if (r6.size() <= 0) goto L18;
            UserInfoKS r7 = r6.get(0);
            long r0 = r7.uid;
            String r8 = r7.nick;
            String r9 = r7.avatar;
            JSONObject r2 = com.yy.base.utils.json.a.e();
            r2.put("uid", r0);     // Catch: JSONException -> L11
            r2.put("nick", r8);     // Catch: JSONException -> L11
            r2.put("hdlogo", r9);     // Catch: JSONException -> L11
            IJsEventCallback r10 = this.a;     // Catch: JSONException -> L11
            if (r10 == null) goto L17;
            r10.callJs(new C2170a(this, r2));     // Catch: JSONException -> L11
            return;
        L17:
            return;
        L11:
            e = move-exception;
            e.printStackTrace();
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public d() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js getUserInfo and param: %s", new Object[]{r4});
        if (r5 == null) goto L6;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(com.yy.appbase.account.b.n(), new a(this, r5));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.k.d;
    }
}
