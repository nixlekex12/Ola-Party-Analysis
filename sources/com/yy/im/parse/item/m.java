package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.yy.appbase.data.ImMessageDBBean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class m extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public m(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    private void b(long r5, boolean r7) {
        com.yy.hiyo.im.base.data.f r0 = com.yy.hiyo.im.base.data.f.F();
        long r1 = System.currentTimeMillis();
        ImMessageDBBean r6 = r0.k(r7 + "").j(r1).z0(r1).y0(false).B0(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), r5)).l(10).K0(r5).E(6).g();
        com.yy.appbase.data.j r8 = ((com.yy.appbase.service.o) this.a.getServiceManager().U(com.yy.appbase.service.o.class)).Pk(ImMessageDBBean.class);
        if (r8 == null) goto L6;
        r8.u(r6);
        return;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r4) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r4);
        JSONObject r1 = (JSONObject) r0.first;
        boolean r2 = ((JSONObject) r0.second).optBoolean("isExit");
        b(r4.b(), r2);
        return null;
    }
}
