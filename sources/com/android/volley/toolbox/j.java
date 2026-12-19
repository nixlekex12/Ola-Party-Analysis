package com.android.volley.toolbox;

import androidx.annotation.Nullable;
import com.android.volley.ParseError;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j extends k<JSONObject> {
    public j(int r7, String r8, @Nullable JSONObject r9, com.android.volley.i.b<JSONObject> r10, @Nullable com.android.volley.i.a r11) {
        if (r9 == null) goto L4;
        String r12 = r9.toString();
    L5:
        super(r7, r8, r12, r10, r11);
        return;
    L4:
        r12 = null;
        goto L5
    }

    public j(String r7, com.android.volley.i.b<JSONObject> r8, @Nullable com.android.volley.i.a r9) {
        super(0, r7, null, r8, r9);
    }

    @Deprecated
    public j(String r8, @Nullable JSONObject r9, com.android.volley.i.b<JSONObject> r10, @Nullable com.android.volley.i.a r11) {
        if (r9 != null) goto L4;
        int r2 = 0;
    L5:
        if (r9 == null) goto L7;
        String r12 = r9.toString();
    L8:
        super(r2, r8, r12, r10, r11);
        return;
    L7:
        r12 = null;
        goto L8
    L4:
        r2 = 1;
        goto L5
    }

    @Override // com.android.volley.toolbox.k, com.android.volley.Request
    protected com.android.volley.i<JSONObject> parseNetworkResponse(com.android.volley.h r5) {
        return com.android.volley.i.c(new JSONObject(new String(r5.b, e.g(r5.c, "utf-8"))), e.e(r5));
    L8:
        e = move-exception;
        ParseError r0 = new ParseError(e);
    L7:
        return com.android.volley.i.a(r0);
    L4:
        e = move-exception;
        r0 = new ParseError(e);
        goto L7
    }
}
