package com.tradplus.ads.common.event;

import com.tradplus.ads.common.Preconditions;
import com.tradplus.ads.common.util.Json;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class EventDetails {
    private final Map<String, String> mEventDetailsMap;

    /* JADX INFO: renamed from: com.tradplus.ads.common.event.EventDetails$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private final Map<String, String> eventDetailsMap;

        public Builder() {
            this.eventDetailsMap = new HashMap();
        }

        public Builder adHeightPx(Integer r3) {
            if (r3 == null) goto L4;
            this.eventDetailsMap.put("ad_height_px_key", String.valueOf(r3));
        L4:
            return this;
        }

        public Builder adNetworkType(String r3) {
            if (r3 == null) goto L4;
            this.eventDetailsMap.put("ad_network_type", r3);
        L4:
            return this;
        }

        public Builder adType(String r3) {
            if (r3 == null) goto L4;
            this.eventDetailsMap.put("ad_type", r3);
        L4:
            return this;
        }

        public Builder adUnitId(String r3) {
            if (r3 == null) goto L4;
            this.eventDetailsMap.put("ad_unit_id", r3);
        L4:
            return this;
        }

        public Builder adWidthPx(Integer r3) {
            if (r3 == null) goto L4;
            this.eventDetailsMap.put("ad_width_px", String.valueOf(r3));
        L4:
            return this;
        }

        public EventDetails build() {
            return new EventDetails(this.eventDetailsMap, null);
        }

        public Builder dspCreativeId(String r3) {
            if (r3 == null) goto L4;
            this.eventDetailsMap.put("dsp_creative_id", r3);
        L4:
            return this;
        }

        public Builder geoAccuracy(Float r4) {
            if (r4 == null) goto L4;
            this.eventDetailsMap.put("geo_accuracy_key", String.valueOf(r4.floatValue()));
        L4:
            return this;
        }

        public Builder geoLatitude(Double r3) {
            if (r3 == null) goto L4;
            this.eventDetailsMap.put("geo_latitude", String.valueOf(r3));
        L4:
            return this;
        }

        public Builder geoLongitude(Double r3) {
            if (r3 == null) goto L4;
            this.eventDetailsMap.put("geo_longitude", String.valueOf(r3));
        L4:
            return this;
        }

        public Builder performanceDurationMs(Long r4) {
            if (r4 == null) goto L4;
            this.eventDetailsMap.put("performance_duration_ms", String.valueOf(r4.longValue()));
        L4:
            return this;
        }

        public Builder requestId(String r3) {
            if (r3 == null) goto L4;
            this.eventDetailsMap.put("request_id_key", r3);
        L4:
            return this;
        }

        public Builder requestStatusCode(Integer r3) {
            if (r3 == null) goto L4;
            this.eventDetailsMap.put("request_status_code", String.valueOf(r3));
        L4:
            return this;
        }

        public Builder requestUri(String r3) {
            if (r3 == null) goto L4;
            this.eventDetailsMap.put("request_uri_key", r3);
        L4:
            return this;
        }
    }

    private EventDetails(Map<String, String> r1) {
        Preconditions.checkNotNull(r1);
        this.mEventDetailsMap = r1;
    }

    /* synthetic */ EventDetails(Map r1, AnonymousClass1 r2) {
        this(r1);
    }

    private static Double getNullableDoubleValue(Map<String, String> r2, String r3) {
        String r4 = r2.get(r3);
        if (r4 != null) goto L8;
        return null;
    L8:
        return Double.valueOf(Double.parseDouble(r4));
    L7:
        return null;
    }

    private static Integer getNullableIntegerValue(Map<String, String> r0, String r1) {
        String r2 = r0.get(r1);
        if (r2 != null) goto L8;
        return null;
    L8:
        return Integer.valueOf(Integer.parseInt(r2));
    L7:
        return null;
    }

    public Double getAdHeightPx() {
        return getNullableDoubleValue(this.mEventDetailsMap, "ad_height_px_key");
    }

    public String getAdNetworkType() {
        return this.mEventDetailsMap.get("ad_network_type");
    }

    public String getAdType() {
        return this.mEventDetailsMap.get("ad_type");
    }

    public String getAdUnitId() {
        return this.mEventDetailsMap.get("ad_unit_id");
    }

    public Double getAdWidthPx() {
        return getNullableDoubleValue(this.mEventDetailsMap, "ad_width_px");
    }

    public String getDspCreativeId() {
        return this.mEventDetailsMap.get("dsp_creative_id");
    }

    public Double getGeoAccuracy() {
        return getNullableDoubleValue(this.mEventDetailsMap, "geo_accuracy_key");
    }

    public Double getGeoLatitude() {
        return getNullableDoubleValue(this.mEventDetailsMap, "geo_latitude");
    }

    public Double getGeoLongitude() {
        return getNullableDoubleValue(this.mEventDetailsMap, "geo_longitude");
    }

    public Double getPerformanceDurationMs() {
        return getNullableDoubleValue(this.mEventDetailsMap, "performance_duration_ms");
    }

    public String getRequestId() {
        return this.mEventDetailsMap.get("request_id_key");
    }

    public Integer getRequestStatusCode() {
        return getNullableIntegerValue(this.mEventDetailsMap, "request_status_code");
    }

    public String getRequestUri() {
        return this.mEventDetailsMap.get("request_uri_key");
    }

    public String toJsonString() {
        return Json.mapToJsonString(this.mEventDetailsMap);
    }

    public String toString() {
        return toJsonString();
    }
}
