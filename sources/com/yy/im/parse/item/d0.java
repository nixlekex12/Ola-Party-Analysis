package com.yy.im.parse.item;

import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class d0 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public d0(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r7) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r7);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.base.logger.m.o();
        if (r1.has("RegisterNotify") == true) goto L5;
        return null;
    L5:
        if (com.yy.base.logger.m.o() == true) goto L7;
        com.yy.base.logger.m.o();
    L7:
        JSONObject r3 = r1.optJSONObject("RegisterNotify");
        String r4 = r3.optString("text");
        if (r3.has("message_record") == false) goto L13;
        long r5 = r3.optJSONObject("message_record").optLong("contact_hago_uid");
        Bundle r6 = new Bundle();
        r6.putLong("uid", r5);
        r6.putString("text", r4);
        r6.putString("push_source", "3");
        this.a.c(r7, r7.g(), "", "3");
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.A, r6));
        return null;
    L13:
        return null;
    }
}
