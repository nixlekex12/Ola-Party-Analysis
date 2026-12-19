package com.yy.im.parse.item;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class e1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public e1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r5) {
        JSONObject r1 = com.yy.base.utils.json.a.f(r5.h());     // Catch: JSONException -> L8
        String r2 = r1.optString("push_source");     // Catch: JSONException -> L8
        if (r1.has("display_front") == false) goto L6;
        boolean r0 = r1.optBoolean("display_front");     // Catch: JSONException -> L8
        this.a.a(r5, r2, r0);     // Catch: JSONException -> L8
    L12:
        return null;
    L6:
        this.a.a(r5, r2, false);     // Catch: JSONException -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("IImMsgParse", e);
        return null;
    }
}
