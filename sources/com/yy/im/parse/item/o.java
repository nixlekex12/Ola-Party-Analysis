package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class o extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public o(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r6) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r6);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        r3.k(r2.optString(RemoteMessageConst.MessageBody.MSG)).j(r6.l()).z0(r6.l()).y0(false).D(com.yy.base.utils.p1.P(r6.m())).B0(r6.n()).l(1).K0(r6.b()).E(7);
        this.a.c(r6, r6.g(), "", "10");
        return r3;
    }
}
