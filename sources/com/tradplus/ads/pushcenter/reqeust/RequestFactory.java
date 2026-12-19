package com.tradplus.ads.pushcenter.reqeust;

import com.tradplus.ads.common.JSONHelper;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class RequestFactory {
    public RequestFactory() {
    }

    public static JSONObject createData(Object r1) {
        return new JSONObject(JSONHelper.obj2Json(r1));
    L4:
        e = move-exception;
        e.printStackTrace();
        return null;
    }
}
