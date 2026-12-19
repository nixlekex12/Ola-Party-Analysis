package com.tradplus.ads.base.event.push;

import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.common.TPURLManager;
import com.tradplus.ads.base.db.StoreManager;
import com.tradplus.ads.base.event.TPMessageUtils;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.Json;
import com.tradplus.ads.pushcenter.event.request.SimplifyEvent;
import com.tradplus.ads.pushcenter.http.PushCenterHttpUtils;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class EventSimplifyPushUtil extends EventBasePushUtil {
    public EventSimplifyPushUtil() {
    }

    private static String getEventUrl() {
        return TPURLManager.getInstance().getTPSimplifyEventUrl();
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public Pair<String[], String[]> getEvents(int r1) {
        return StoreManager.getSimplifyEvent(r1);
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public String getLogType() {
        return "CACHETRADPLUSSIMPLIFYTYPE";
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public String getPushUrl() {
        return getEventUrl();
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public void pushEvent(int r8) {
        final Pair<String[], String[]> r9 = getEvents(r8);     // Catch: Exception -> L22
        if (r9 != null) goto L5;
        return;
    L5:
        if (r9.first != null) goto L7;
        return;
    L7:
        if (r9.second == null) goto L29;
        JSONObject r0 = putHeaderData();     // Catch: Exception -> L22
        if (r0 != null) goto L12;
        return;
    L12:
        JSONArray r1 = new JSONArray();     // Catch: Exception -> L22
        String[] r2 = (String[]) r9.second;     // Catch: Exception -> L22
        int r3 = r2.length;     // Catch: Exception -> L22
        int r4 = 0;
    L13:
        if (r4 >= r3) goto L23;
        r1.put(new JSONObject(r2[r4]));     // Catch: Exception -> L22
        r4 = r4 + 1;
        goto L13
    L23:
        r0.putOpt("cb", r1);     // Catch: JSONException -> L18 Exception -> L22
    L20:
        PushCenterHttpUtils.push(getEventUrl(), r0.toString(), new AnonymousClass1(this, r9));     // Catch: Exception -> L22
        return;
    L18:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L22
        goto L20
    L29:
        return;
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public void pushSingleEvent(final Object r5) {
        JSONObject r0 = putHeaderData();
        if (r0 != null) goto L5;
        return;
    L5:
        JSONArray r1 = new JSONArray();
        r1.put(new JSONObject(JSON.toJSONString(r5)));     // Catch: JSONException -> L8
    L16:
        r0.putOpt("cb", r1);     // Catch: JSONException -> L12
    L14:
        PushCenterHttpUtils.push(getEventUrl(), r0.toString(), new AnonymousClass2(this, r5));
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L16
    }

    public JSONObject putHeaderData() {
        TPDataManager r0 = TPDataManager.getInstance();
        HashMap r1 = new HashMap();
        r1.put("suuid", UUID.randomUUID().toString());
        r1.put("did", r0.getUuId());
        r1.put("iso", r0.getIsoCountryCode());
        r1.put(HiAnalyticsConstant.BI_KEY_APP_ID, TradPlus.getAppId());
        r1.put("package", r0.getAppPackageName());
        r1.put(HiAnalyticsConstant.BI_KEY_SDK_VER, r0.getSdkVersion());
        r1.put("os", "1");
        r1.put("app_ver", r0.getAppVersion());
        r1.put("device_oaid", r0.getOaidValue());
        String r2 = r0.getGaidValue();
        r1.put("device_gaid", r2);
        if (TextUtils.isEmpty(r2) == false) goto L5;
        r1.put("fire_adid", r0.getAmazonAdId());
    L5:
        r1.put("device_osv", r0.getDeviceOsVersion());
        return new JSONObject(Json.mapToJsonString(r1));
    L8:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public void removeEvent(String... r1) {
        TPMessageUtils.removeSimplifyEvent(r1);
        TPPushCenter.getInstance().pushSimplifyEvent();
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public void saveEvent(Object r2) {
        if ((r2 instanceof SimplifyEvent) == false) goto L6;
        TPMessageUtils.saveSimplifyEvent((SimplifyEvent) r2);
        return;
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public void setEventTime(Object r1) {
    }
}
