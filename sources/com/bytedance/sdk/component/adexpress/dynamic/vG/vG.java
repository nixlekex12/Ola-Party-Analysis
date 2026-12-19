package com.bytedance.sdk.component.adexpress.dynamic.vG;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private JSONObject icD;
    private HashMap<String, Object> pvs;

    public vG(JSONObject r2) {
        this.pvs = new HashMap();
        this.icD = r2;
    }

    private void pvs(String r12, String r13, Object r14) {
        JSONObject r15 = (JSONObject) r14;
        Iterator<String> r0 = r15.keys();
    L4:
        if (r0.hasNext() == false) goto L18;
        String r1 = r0.next();
        Object r2 = r15.opt(r1);
        if ((r2 instanceof JSONArray) == false) goto L17;
        if (TextUtils.equals(r1, "product_infos") == false) goto L17;
        int r3 = 0;
    L10:
        JSONArray r5 = (JSONArray) r2;
        if (r3 >= r5.length()) goto L4;
        JSONObject r6 = r5.optJSONObject(r3);
        Iterator<String> r7 = r6.keys();
    L14:
        if (r7.hasNext() == false) goto L16;
        String r8 = r7.next();
        Object r9 = r6.opt(r8);
        this.pvs.put(r12 + "." + r13 + "." + r1 + "." + r3 + "." + r8, r9);
        goto L14
    L16:
        r3 = r3 + 1;
    L17:
        this.pvs.put(r12 + "." + r13 + "." + r1, r2);
        goto L4
    }

    public boolean icD(String r2) {
        return this.pvs.containsKey(r2);
    }

    public Object pvs(String r2) {
        if (this.pvs.containsKey(r2) == true) goto L5;
        return null;
    L5:
        return this.pvs.get(r2);
    }

    public void pvs() {
        Iterator<String> r0 = this.icD.keys();
    L4:
        if (r0.hasNext() == false) goto L61;
        String r1 = r0.next();
        Object r2 = this.icD.opt(r1);
        int r4 = 0;
        if (TextUtils.equals("image", r1) == true) goto L8;
        if (TextUtils.equals("dynamic_creative", r1) == true) goto L21;
        if ((r2 instanceof JSONObject) == true) goto L53;
        this.pvs.put(r1, r2);
        if ((r2 instanceof String) == false) goto L4;
        this.pvs.put(r1, r2);
        goto L4
    L53:
        if (r2 == null) goto L4;
        JSONObject r3 = (JSONObject) r2;
        Iterator<String> r5 = r3.keys();
    L56:
        if (r5.hasNext() == false) goto L4;
        String r6 = r5.next();
        Object r7 = r3.opt(r6);
        this.pvs.put(r1 + "." + r6, r7);
        goto L56
    L21:
        if ((r2 instanceof String) == false) goto L4;
        JSONObject r8 = new JSONObject((String) r2);     // Catch: JSONException -> L50
        Iterator<String> r9 = r8.keys();     // Catch: JSONException -> L50
    L24:
        if (r9.hasNext() == false) goto L4;
        String r10 = r9.next();     // Catch: JSONException -> L50
        Object r11 = r8.opt(r10);     // Catch: JSONException -> L50
        if ((r11 instanceof JSONArray) == false) goto L36;
        if (TextUtils.equals(r10, "short_phrase") == true) goto L36;
        if (TextUtils.equals(r10, "long_phrase") == true) goto L36;
        int r12 = 0;
    L33:
        if (r12 >= ((JSONArray) r11).length()) goto L24;
        this.pvs.put(r1 + "." + r10 + "." + r12, ((JSONArray) r11).opt(r12));     // Catch: JSONException -> L50
        r12 = r12 + 1;     // Catch: JSONException -> L50
    L36:
        if ((r11 instanceof JSONObject) == false) goto L44;
        if (TextUtils.equals(r10, "coupon") == false) goto L44;
        Iterator<String> r13 = ((JSONObject) r11).keys();     // Catch: JSONException -> L50
    L41:
        if (r13.hasNext() == false) goto L24;
        String r14 = r13.next();     // Catch: JSONException -> L50
        Object r15 = ((JSONObject) r11).opt(r14);     // Catch: JSONException -> L50
        this.pvs.put(r1 + "." + r10 + "." + r14, r15);     // Catch: JSONException -> L50
    L44:
        if ((r11 instanceof JSONObject) == false) goto L48;
        if (TextUtils.equals(r10, "live_room_data") == false) goto L48;
        pvs(r1, r10, r11);     // Catch: JSONException -> L50
    L48:
        this.pvs.put(r1 + "." + r10, r11);     // Catch: JSONException -> L50
        goto L24
    L8:
        if ((r2 instanceof JSONArray) == false) goto L4;
    L9:
        JSONArray r16 = (JSONArray) r2;
        if (r4 >= r16.length()) goto L4;
        JSONObject r17 = r16.optJSONObject(r4);
        if (r17 == null) goto L17;
        Iterator<String> r18 = r17.keys();
    L15:
        if (r18.hasNext() == false) goto L17;
        String r19 = r18.next();
        Object r20 = r17.opt(r19);
        this.pvs.put(r1 + "." + r4 + "." + r19, r20);
    L17:
        r4 = r4 + 1;
        goto L9
    }
}
