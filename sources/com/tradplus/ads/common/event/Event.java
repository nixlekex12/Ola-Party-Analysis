package com.tradplus.ads.common.event;

import com.tradplus.ads.common.Preconditions;
import com.tradplus.ads.common.util.LogUtil;

/* JADX INFO: loaded from: classes4.dex */
public class Event extends BaseEvent {

    /* JADX INFO: renamed from: com.tradplus.ads.common.event.Event$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder extends BaseEvent.Builder {
        public Builder(BaseEvent.Name r7, BaseEvent.Category r8, double r9) {
            super(BaseEvent.ScribeCategory.EXCHANGE_CLIENT_EVENT, r7, r8, r9);
        }

        @Override // com.tradplus.ads.common.event.BaseEvent.Builder
        public /* bridge */ /* synthetic */ BaseEvent build() {
            return build();
        }

        @Override // com.tradplus.ads.common.event.BaseEvent.Builder
        public Event build() {
            return new Event(this, null);
        }
    }

    private Event(Builder r1) {
        super(r1);
    }

    /* synthetic */ Event(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static BaseEvent createEventFromDetails(BaseEvent.Name r3, BaseEvent.Category r4, BaseEvent.SamplingRate r5, EventDetails r6) {
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotNull(r4);
        Preconditions.checkNotNull(r5);
        if (r6 != null) goto L7;
        LogUtil.show("Unable to log event due to no details present");
        return null;
    L7:
        return new Builder(r3, r4, r5.getSamplingRate()).withAdUnitId(r6.getAdUnitId()).withAdCreativeId(r6.getDspCreativeId()).withAdType(r6.getAdType()).withAdNetworkType(r6.getAdNetworkType()).withAdWidthPx(r6.getAdWidthPx()).withAdHeightPx(r6.getAdHeightPx()).withGeoLat(r6.getGeoLatitude()).withGeoLon(r6.getGeoLongitude()).withGeoAccuracy(r6.getGeoAccuracy()).withPerformanceDurationMs(r6.getPerformanceDurationMs()).withRequestId(r6.getRequestId()).withRequestStatusCode(r6.getRequestStatusCode()).withRequestUri(r6.getRequestUri()).build();
    }
}
