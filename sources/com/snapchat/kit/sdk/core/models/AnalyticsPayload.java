package com.snapchat.kit.sdk.core.models;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AnalyticsPayload implements Serializable {
    private final List<Map<String, Object>> mEvents;

    public AnalyticsPayload(List<Map<String, Object>> r1) {
        this.mEvents = r1;
    }
}
