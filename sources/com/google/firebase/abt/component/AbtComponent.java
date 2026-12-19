package com.google.firebase.abt.component;

import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AbtComponent {

    @GuardedBy
    private final Map<String, FirebaseABTesting> abtOriginInstances;
    private final Provider<AnalyticsConnector> analyticsConnector;
    private final Context appContext;

    @VisibleForTesting
    protected AbtComponent(Context r2, Provider<AnalyticsConnector> r3) {
        this.abtOriginInstances = new HashMap();
        this.appContext = r2;
        this.analyticsConnector = r3;
    }

    @VisibleForTesting
    protected FirebaseABTesting createAbtInstance(String r4) {
        return new FirebaseABTesting(this.appContext, this.analyticsConnector, r4);
    }

    public synchronized FirebaseABTesting get(String r3) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.abtOriginInstances.containsKey(r3) == true) goto L6;
        this.abtOriginInstances.put(r3, createAbtInstance(r3));     // Catch: Throwable -> L9
    L6:
        FirebaseABTesting r4 = this.abtOriginInstances.get(r3);     // Catch: Throwable -> L9
        monitor-exit(this);
        return r4;
    }
}
