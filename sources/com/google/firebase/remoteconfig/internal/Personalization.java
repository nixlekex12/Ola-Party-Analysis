package com.google.firebase.remoteconfig.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Personalization {
    private final Provider<AnalyticsConnector> analyticsConnector;
    private final Map<String, String> loggedChoiceIds;

    public Personalization(Provider<AnalyticsConnector> r2) {
        this.loggedChoiceIds = Collections.synchronizedMap(new HashMap());
        this.analyticsConnector = r2;
    }

    public void logArmActive(@NonNull String r6, @NonNull ConfigContainer r7) {
        AnalyticsConnector r0 = this.analyticsConnector.get();
        if (r0 != null) goto L5;
        return;
    L5:
        JSONObject r1 = r7.getPersonalizationMetadata();
        if (r1.length() >= 1) goto L8;
        return;
    L8:
        JSONObject r8 = r7.getConfigs();
        if (r8.length() >= 1) goto L11;
        return;
    L11:
        JSONObject r2 = r1.optJSONObject(r6);
        if (r2 != null) goto L14;
        return;
    L14:
        String r3 = r2.optString("choiceId");
        if (r3.isEmpty() == false) goto L17;
        return;
    L17:
        Map<String, String> r4 = this.loggedChoiceIds;
        monitor-enter(r4);
    L27:
        th = move-exception;
        throw th;
    L20:
        if (r3.equals(this.loggedChoiceIds.get(r6)) == false) goto L23;
        monitor-exit(r4);     // Catch: Throwable -> L27
        return;
    L23:
        this.loggedChoiceIds.put(r6, r3);     // Catch: Throwable -> L27
        monitor-exit(r4);     // Catch: Throwable -> L27
        Bundle r5 = new Bundle();
        r5.putString("arm_key", r6);
        r5.putString("arm_value", r8.optString(r6));
        r5.putString("personalization_id", r2.optString("personalizationId"));
        r5.putInt("arm_index", r2.optInt("armIndex", -1));
        r5.putString("group", r2.optString("group"));
        r0.logEvent("fp", "personalization_assignment", r5);
        Bundle r9 = new Bundle();
        r9.putString("_fpid", r3);
        r0.logEvent("fp", "_fpc", r9);
    }
}
