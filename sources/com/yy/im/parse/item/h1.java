package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.yy.appbase.service.ServiceManagerProxy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class h1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public h1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @NonNull
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r11) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r11);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        if (r1 == null) goto L12;
        JSONObject r4 = r1.optJSONObject("recharge_warn");
        String r5 = null;
        r5 = com.yy.base.utils.json.a.f(r11.h()).optString("push_source");     // Catch: JSONException -> L7
    L9:
        String r6 = r4.optString("im_msg");
        String r7 = r4.optString("im_content");
        String r8 = r4.optString("notify_title");
        String r9 = r4.optString("notify_content");
        long r10 = r4.optLong("unseal_time", 0);
        r3.k(r6).d0(r10).z0(r11.l()).j(r11.l()).y0(false).D(com.yy.base.utils.p1.P(r11.m())).B0(r11.n()).l(12).K0(10).e0(r8).Y(r9).E(28).f0(r7);
        com.yy.base.utils.d1.u("key_recharge_warning", true);
        ServiceManagerProxy.c().d(com.yy.hiyo.newhome.v5.dialog.d.class, new g1());
        com.yy.im.parse.b r12 = this.a;
        if (r12 == null) goto L12;
        r12.a(r11, r5, false);
    L7:
        e = move-exception;
        e.printStackTrace();
    L12:
        return r3;
    }
}
