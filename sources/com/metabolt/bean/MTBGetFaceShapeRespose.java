package com.metabolt.bean;

import com.metabolt.MTBAvatarRole;
import com.metabolt.log.MetaBoltLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MTBGetFaceShapeRespose extends MTBResponse {
    public Map<MTBAvatarRole.FaceShape, Float> faceShapeFloatMap;

    public MTBGetFaceShapeRespose(String r9) {
        JSONArray r1 = new JSONArray(r9);     // Catch: JSONException -> L10
        if (r1.length() <= 0) goto L16;
        this.faceShapeFloatMap = new HashMap();     // Catch: JSONException -> L10
        int r2 = 0;
    L7:
        if (r2 >= r1.length()) goto L17;
        JSONObject r3 = (JSONObject) r1.opt(r2);     // Catch: JSONException -> L10
        this.faceShapeFloatMap.put(MTBAvatarRole.FaceShape.values()[r3.optInt("faceShape")], Float.valueOf((float) r3.optDouble("value")));     // Catch: JSONException -> L10
        r2 = r2 + 1;
        goto L7
    L17:
        return;
    L16:
        return;
    L10:
        e = move-exception;
        MetaBoltLog.error("MTBResponse", "MTBGetFaceShapeRespose data=" + r9, new Object[]{e});
    }
}
