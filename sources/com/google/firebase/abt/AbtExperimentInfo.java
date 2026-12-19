package com.google.firebase.abt;

import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AbtExperimentInfo {
    private static final String[] ALL_REQUIRED_KEYS = null;

    @VisibleForTesting
    static final DateFormat protoTimestampStringParser = null;
    private final String experimentId;
    private final Date experimentStartTime;
    private final long timeToLiveInMillis;
    private final String triggerEventName;
    private final long triggerTimeoutInMillis;
    private final String variantId;

    static {
        ALL_REQUIRED_KEYS = new String[]{"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};
        protoTimestampStringParser = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
    }

    public AbtExperimentInfo(String r1, String r2, String r3, Date r4, long r5, long r7) {
        this.experimentId = r1;
        this.variantId = r2;
        this.triggerEventName = r3;
        this.experimentStartTime = r4;
        this.triggerTimeoutInMillis = r5;
        this.timeToLiveInMillis = r7;
    }

    static AbtExperimentInfo fromConditionalUserProperty(AnalyticsConnector.ConditionalUserProperty r10) {
        String r0 = r10.triggerEventName;
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        String r2 = r10.name;
        String r3 = String.valueOf(r10.value);
        return new AbtExperimentInfo(r2, r3, r0, new Date(r10.creationTimestamp), r10.triggerTimeout, r10.timeToLive);
    }

    static AbtExperimentInfo fromMap(Map<String, String> r12) throws AbtException {
        validateExperimentInfoMap(r12);
        Date r7 = protoTimestampStringParser.parse(r12.get("experimentStartTime"));     // Catch: NumberFormatException -> L9 ParseException -> L12
        long r8 = Long.parseLong(r12.get("triggerTimeoutMillis"));     // Catch: NumberFormatException -> L9 ParseException -> L12
        long r10 = Long.parseLong(r12.get("timeToLiveMillis"));     // Catch: NumberFormatException -> L9 ParseException -> L12
        String r4 = r12.get("experimentId");     // Catch: NumberFormatException -> L9 ParseException -> L12
        String r5 = r12.get("variantId");     // Catch: NumberFormatException -> L9 ParseException -> L12
        if (r12.containsKey("triggerEvent") == false) goto L6;
        String r13 = r12.get("triggerEvent");     // Catch: NumberFormatException -> L9 ParseException -> L12
    L7:
        return new AbtExperimentInfo(r4, r5, r13, r7, r8, r10);
    L6:
        r13 = "";
    L9:
        e = move-exception;
        throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e);
    L12:
        e = move-exception;
        throw new AbtException("Could not process experiment: parsing experiment start time failed.", e);
    }

    static void validateAbtExperimentInfo(AbtExperimentInfo r0) throws AbtException {
        validateExperimentInfoMap(r0.toStringMap());
    }

    private static void validateExperimentInfoMap(Map<String, String> r7) throws AbtException {
        ArrayList r0 = new ArrayList();
        String[] r1 = ALL_REQUIRED_KEYS;
        int r2 = r1.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L9;
        String r5 = r1[r4];
        if (r7.containsKey(r5) == true) goto L7;
        r0.add(r5);
    L7:
        r4 = r4 + 1;
        goto L3
    L9:
        if (r0.isEmpty() == false) goto L12;
        return;
    L12:
        throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", new Object[]{r0}));
    }

    String getExperimentId() {
        return this.experimentId;
    }

    long getStartTimeInMillisSinceEpoch() {
        return this.experimentStartTime.getTime();
    }

    long getTimeToLiveInMillis() {
        return this.timeToLiveInMillis;
    }

    String getTriggerEventName() {
        return this.triggerEventName;
    }

    long getTriggerTimeoutInMillis() {
        return this.triggerTimeoutInMillis;
    }

    String getVariantId() {
        return this.variantId;
    }

    AnalyticsConnector.ConditionalUserProperty toConditionalUserProperty(String r4) {
        AnalyticsConnector.ConditionalUserProperty r0 = new AnalyticsConnector.ConditionalUserProperty();
        r0.origin = r4;
        r0.creationTimestamp = getStartTimeInMillisSinceEpoch();
        r0.name = this.experimentId;
        r0.value = this.variantId;
        if (TextUtils.isEmpty(this.triggerEventName) == false) goto L5;
        String r5 = null;
    L6:
        r0.triggerEventName = r5;
        r0.triggerTimeout = this.triggerTimeoutInMillis;
        r0.timeToLive = this.timeToLiveInMillis;
        return r0;
    L5:
        r5 = this.triggerEventName;
        goto L6
    }

    @VisibleForTesting
    Map<String, String> toStringMap() {
        HashMap r0 = new HashMap();
        r0.put("experimentId", this.experimentId);
        r0.put("variantId", this.variantId);
        r0.put("triggerEvent", this.triggerEventName);
        r0.put("experimentStartTime", protoTimestampStringParser.format(this.experimentStartTime));
        r0.put("triggerTimeoutMillis", Long.toString(this.triggerTimeoutInMillis));
        r0.put("timeToLiveMillis", Long.toString(this.timeToLiveInMillis));
        return r0;
    }
}
