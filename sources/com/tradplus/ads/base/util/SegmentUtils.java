package com.tradplus.ads.base.util;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class SegmentUtils {
    public static Map<String, String> customMap;
    public static Map<String, Map<String, String>> customPlacementMap;
    public static String[] fieldProtection;

    static {
        fieldProtection = new String[]{"x", "ddid", "did", HiAnalyticsConstant.HaKey.BI_KEY_APPID, "m", "os", "iso", "app_ver", "app_instime", "sdkv", "device_aaid", "device_oaid", "device_osv", "device_type", "device_make", "device_model", "device_contype", "segment_id", "bucket_id"};
        customMap = new HashMap();
        customPlacementMap = new HashMap();
    }

    public SegmentUtils() {
    }

    public static void initCustomMap(Map<String, String> r1) {
        HashMap r0 = new HashMap();
        r0.putAll(r1);
        customMap.putAll(r0);
    }

    public static void initPlacementCustomMap(String r1, Map<String, String> r2) {
        HashMap r0 = new HashMap();
        r0.putAll(r2);
        customPlacementMap.put(r1, r0);
    }
}
