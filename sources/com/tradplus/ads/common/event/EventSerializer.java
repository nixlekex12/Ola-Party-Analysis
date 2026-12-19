package com.tradplus.ads.common.event;

import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.tradplus.ads.common.Preconditions;
import com.tradplus.ads.common.util.LogUtil;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class EventSerializer {
    public EventSerializer() {
    }

    public JSONArray serializeAsJson(List<BaseEvent> r6) {
        Preconditions.checkNotNull(r6);
        JSONArray r0 = new JSONArray();
        Iterator<BaseEvent> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L10;
        BaseEvent r1 = r7.next();
        r0.put(serializeAsJson(r1));     // Catch: JSONException -> L8
    L8:
        e = move-exception;
        LogUtil.show("Failed to serialize event \"" + r1.getName() + "\" to JSON: ", e);
        goto L4
    L10:
        return r0;
    }

    public JSONObject serializeAsJson(BaseEvent r5) {
        Preconditions.checkNotNull(r5);
        JSONObject r0 = new JSONObject();
        r0.put("_category_", r5.getScribeCategory().getCategory());
        r0.put("ts", r5.getTimestampUtcMs());
        r0.put("name", r5.getName().getName());
        r0.put("name_category", r5.getCategory().getCategory());
        BaseEvent.SdkProduct r1 = r5.getSdkProduct();
        Integer r2 = null;
        if (r1 != null) goto L5;
        Integer r3 = null;
    L6:
        r0.put("sdk_product", r3);
        r0.put(HianalyticsBaseData.SDK_VERSION, r5.getSdkVersion());
        r0.put("ad_unit_id", r5.getAdUnitId());
        r0.put("ad_creative_id", r5.getAdCreativeId());
        r0.put("ad_type", r5.getAdType());
        r0.put("ad_network_type", r5.getAdNetworkType());
        r0.put("ad_width_px", r5.getAdWidthPx());
        r0.put("ad_height_px", r5.getAdHeightPx());
        r0.put("dsp_creative_id", r5.getDspCreativeId());
        BaseEvent.AppPlatform r4 = r5.getAppPlatform();
        if (r4 == null) goto L10;
        r2 = Integer.valueOf(r4.getType());
    L10:
        r0.put("app_platform", r2);
        r0.put("app_name", r5.getAppName());
        r0.put("app_package_name", r5.getAppPackageName());
        r0.put("app_version", r5.getAppVersion());
        r0.put("client_advertising_id", r5.getObfuscatedClientAdvertisingId());
        r0.put("device_os_version", r5.getDeviceOsVersion());
        r0.put("geo_lat", r5.getGeoLat());
        r0.put("geo_lon", r5.getGeoLon());
        r0.put("geo_accuracy_radius_meters", r5.getGeoAccuracy());
        r0.put("perf_duration_ms", r5.getPerformanceDurationMs());
        r0.put("network_iso_country_code", r5.getNetworkIsoCountryCode());
        r0.put("req_id", r5.getRequestId());
        r0.put("req_status_code", r5.getRequestStatusCode());
        r0.put("req_uri", r5.getRequestUri());
        r0.put("req_retries", r5.getRequestRetries());
        r0.put("timestamp_client", r5.getTimestampUtcMs());
        if ((r5 instanceof ErrorEvent) == false) goto L13;
        ErrorEvent r6 = (ErrorEvent) r5;
        r0.put("error_exception_class_name", r6.getErrorExceptionClassName());
        r0.put("error_message", r6.getErrorMessage());
        r0.put("error_stack_trace", r6.getErrorStackTrace());
        r0.put("error_file_name", r6.getErrorFileName());
        r0.put("error_class_name", r6.getErrorClassName());
        r0.put("error_method_name", r6.getErrorMethodName());
        r0.put("error_line_number", r6.getErrorLineNumber());
    L13:
        return r0;
    L5:
        r3 = Integer.valueOf(r1.getType());
        goto L6
    }
}
