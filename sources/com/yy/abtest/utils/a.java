package com.yy.abtest.utils;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static void a(String r7, Map<String, com.yy.abtest.config.a> r8) {
        JSONObject r2 = new JSONObject(r7);     // Catch: JSONException -> L14
        d.c("Experiment config, code: " + r2.getInt("code") + ", message:" + r2.getString(CrashHianalyticsData.MESSAGE));     // Catch: JSONException -> L14
        JSONObject r9 = r2.getJSONObject(RemoteMessageConst.DATA);     // Catch: JSONException -> L14
        Iterator<String> r3 = r9.keys();     // Catch: JSONException -> L14
    L5:
        if (r3.hasNext() == false) goto L29;
        String r4 = r3.next().toString();     // Catch: JSONException -> L11
        String r5 = r9.getString(r4);     // Catch: JSONException -> L10
        r8.put(r4, new com.yy.abtest.config.a(r4, r5));     // Catch: JSONException -> L16
        d.c("Experiment config, key: " + r4 + ", value:" + r5);     // Catch: JSONException -> L16
    L12:
        d.b("parse config exception!!! key:" + r4 + ", value:" + r5);     // Catch: JSONException -> L14
    L10:
        r5 = "";
    L11:
        r4 = "";
        r5 = r4;
        goto L12
    L29:
        return;
    L14:
        d.b("parse config exception!!!");
    }

    public static void b(String r7, Map<String, com.yy.abtest.config.a> r8) {
        JSONObject r1 = new JSONObject(r7);     // Catch: JSONException -> L14
        d.c("parseExptLayerConfig config, code: " + r1.getInt("code") + ", message:" + r1.getString(CrashHianalyticsData.MESSAGE));     // Catch: JSONException -> L14
        JSONObject r9 = r1.getJSONObject(RemoteMessageConst.DATA);     // Catch: JSONException -> L14
        Iterator<String> r2 = r9.keys();     // Catch: JSONException -> L14
    L5:
        if (r2.hasNext() == false) goto L29;
        String r3 = r2.next().toString();     // Catch: JSONException -> L11
        JSONObject r4 = r9.getJSONObject(r3);     // Catch: JSONException -> L10
        String r5 = r4.getString("testId");     // Catch: JSONException -> L10
        JSONObject r6 = r4.getJSONObject("val");     // Catch: JSONException -> L16
        r8.put(r3, new com.yy.abtest.config.a(r3, r5, r6));     // Catch: JSONException -> L16
        d.c("LayerExperiment config, key: " + r3 + ", value:" + r6.toString());     // Catch: JSONException -> L16
    L12:
        d.b("parse config exception!!! layerId:" + r3 + ", testId:" + r5);     // Catch: JSONException -> L14
    L10:
        r5 = "";
    L11:
        r3 = "";
        r5 = r3;
        goto L12
    L29:
        return;
    L14:
        d.b("parse config exception!!!");
    }
}
