package com.yy.im.parse;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.im.base.data.f;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class e {
    public static void a(f r2, String r3) {
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: JSONException -> L4
        r2.O(r4.optString("postid")).R(r4.optInt("posttype")).Q(r4.optLong(CrashHianalyticsData.TIME)).N(r4.optString(RemoteMessageConst.Notification.CONTENT)).P(r4.optString("image"));     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }
}
