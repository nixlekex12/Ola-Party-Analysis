package com.bytedance.sdk.component.pvs;

import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class so {
    private kj pvs;

    private so(kj r1) {
        this.pvs = r1;
    }

    static so pvs(kj r1) {
        return new so(r1);
    }

    private static void pvs(String r2) {
        if (r2.startsWith("{") == true) goto L5;
    L6:
        Mxy.pvs(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(r2)));
        return;
    L5:
        if (r2.endsWith("}") == false) goto L6;
    }

    <T> T pvs(String r3, Type r4) throws JSONException {
        pvs(r3);
        if (r4.equals(JSONObject.class) == true) goto L12;
        if ((r4 instanceof Class) == false) goto L10;
        if (JSONObject.class.isAssignableFrom((Class) r4) == true) goto L12;
    L10:
        return (T) this.pvs.pvs(r3, r4);
    L12:
        return (T) new JSONObject(r3);
    }

    <T> String pvs(T r2) {
        if (r2 != null) goto L6;
        return "{}";
    L6:
        if ((r2 instanceof JSONObject) == false) goto L8;
    L11:
        String r3 = r2.toString();
    L12:
        pvs(r3);
        return r3;
    L8:
        if ((r2 instanceof JSONArray) == true) goto L11;
        r3 = this.pvs.pvs(r2);
        goto L12
    }
}
