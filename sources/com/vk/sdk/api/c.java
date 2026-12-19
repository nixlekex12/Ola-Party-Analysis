package com.vk.sdk.api;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.vk.sdk.d {
    public Exception a;
    public c b;
    public VKRequest c;
    public int d;
    public String f;
    public String g;
    public ArrayList<Map<String, String>> h;
    public String i;
    public String j;
    public String k;

    public c(int r1) {
        this.d = r1;
    }

    public c(Map<String, String> r2) {
        this.d = -101;
        this.g = r2.get("error_reason");
        this.f = Uri.decode(r2.get("error_description"));
        if (r2.containsKey("fail") == false) goto L6;
        this.g = "Action failed";
    L6:
        if (r2.containsKey("cancel") == false) goto L9;
        this.d = -102;
        this.g = "User canceled request";
        return;
    }

    public c(JSONObject r4) throws JSONException {
        c r0 = new c(r4.getInt("error_code"));
        r0.f = r4.getString("error_msg");
        r0.h = (ArrayList) com.vk.sdk.util.a.b(r4.getJSONArray("request_params"));
        if (r0.d != 14) goto L6;
        r0.j = r4.getString("captcha_img");
        r0.i = r4.getString("captcha_sid");
    L6:
        if (r0.d != 17) goto L8;
        r0.k = r4.getString("redirect_uri");
    L8:
        this.d = -101;
        this.b = r0;
    }

    private void b(StringBuilder r6) {
        String r0 = this.g;
        if (r0 == null) goto L5;
        r6.append(String.format("; %s", new Object[]{r0}));
    L5:
        String r1 = this.f;
        if (r1 == null) goto L9;
        r6.append(String.format("; %s", new Object[]{r1}));
        return;
    }

    public void a(String r4) {
        VKParameters r0 = new VKParameters();
        r0.put("captcha_sid", this.i);
        r0.put("captcha_key", r4);
        this.c.i(r0);
        this.c.w();
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("VKError (");
        int r1 = this.d;
        switch(r1) {
            case -105: goto L11;
            case -104: goto L10;
            case -103: goto L9;
            case -102: goto L8;
            case -101: goto L5;
            default: goto L4;
        };
    L4:
        String r2 = String.format("code: %d; ", new Object[]{Integer.valueOf(r1)});
    L12:
        r0.append(r2);
    L13:
        b(r0);
        r0.append(")");
        return r0.toString();
    L5:
        r0.append("API error");
        c r3 = this.b;
        if (r3 == null) goto L13;
        r2 = r3.toString();
        goto L12
    L8:
        r2 = "Canceled";
        goto L12
    L9:
        r2 = "Request wasn't prepared";
        goto L12
    L10:
        r2 = "JSON failed";
        goto L12
    L11:
        r2 = "HTTP failed";
        goto L12
    }
}
