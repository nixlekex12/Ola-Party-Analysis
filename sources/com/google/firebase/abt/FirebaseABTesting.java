package com.google.firebase.abt;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseABTesting {
    private final Provider<AnalyticsConnector> analyticsConnector;

    @Nullable
    private Integer maxUserProperties;
    private final String originService;

    @Retention(RetentionPolicy.SOURCE)
    public @interface OriginService {
    }

    public FirebaseABTesting(Context r1, Provider<AnalyticsConnector> r2, String r3) {
        this.analyticsConnector = r2;
        this.originService = r3;
    }

    private void addExperimentToAnalytics(AnalyticsConnector.ConditionalUserProperty r2) {
        this.analyticsConnector.get().setConditionalUserProperty(r2);
    }

    private void addExperiments(List<AbtExperimentInfo> r5) {
        ArrayDeque r0 = new ArrayDeque(getAllExperimentsInAnalytics());
        int r1 = getMaxUserPropertiesInAnalytics();
        Iterator<AbtExperimentInfo> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        AbtExperimentInfo r2 = r6.next();
    L7:
        if (r0.size() < r1) goto L9;
        removeExperimentFromAnalytics(((AnalyticsConnector.ConditionalUserProperty) r0.pollFirst()).name);
        goto L7
    L9:
        AnalyticsConnector.ConditionalUserProperty r3 = r2.toConditionalUserProperty(this.originService);
        addExperimentToAnalytics(r3);
        r0.offer(r3);
        goto L4
    }

    private static List<AbtExperimentInfo> convertMapsToExperimentInfos(List<Map<String, String>> r2) throws AbtException {
        ArrayList r0 = new ArrayList();
        Iterator<Map<String, String>> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.add(AbtExperimentInfo.fromMap(r3.next()));
        goto L4
    L6:
        return r0;
    }

    @WorkerThread
    private List<AnalyticsConnector.ConditionalUserProperty> getAllExperimentsInAnalytics() {
        return this.analyticsConnector.get().getConditionalUserProperties(this.originService, "");
    }

    private ArrayList<AbtExperimentInfo> getExperimentsToAdd(List<AbtExperimentInfo> r4, Set<String> r5) {
        ArrayList<AbtExperimentInfo> r0 = new ArrayList();
        Iterator<AbtExperimentInfo> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        AbtExperimentInfo r1 = r6.next();
        if (r5.contains(r1.getExperimentId()) == true) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    private ArrayList<AnalyticsConnector.ConditionalUserProperty> getExperimentsToRemove(List<AnalyticsConnector.ConditionalUserProperty> r4, Set<String> r5) {
        ArrayList<AnalyticsConnector.ConditionalUserProperty> r0 = new ArrayList();
        Iterator<AnalyticsConnector.ConditionalUserProperty> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        AnalyticsConnector.ConditionalUserProperty r1 = r6.next();
        if (r5.contains(r1.name) == true) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    @WorkerThread
    private int getMaxUserPropertiesInAnalytics() {
        if (this.maxUserProperties != null) goto L6;
        this.maxUserProperties = Integer.valueOf(this.analyticsConnector.get().getMaxUserProperties(this.originService));
    L6:
        return this.maxUserProperties.intValue();
    }

    private void removeExperimentFromAnalytics(String r3) {
        this.analyticsConnector.get().clearConditionalUserProperty(r3, null, null);
    }

    private void removeExperiments(Collection<AnalyticsConnector.ConditionalUserProperty> r2) {
        Iterator<AnalyticsConnector.ConditionalUserProperty> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        removeExperimentFromAnalytics(r3.next().name);
        goto L4
    }

    private void replaceAllExperimentsWith(List<AbtExperimentInfo> r6) throws AbtException {
        if (r6.isEmpty() == false) goto L6;
        removeAllExperiments();
        return;
    L6:
        HashSet r0 = new HashSet();
        Iterator<AbtExperimentInfo> r1 = r6.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r0.add(r1.next().getExperimentId());
        goto L8
    L10:
        List<AnalyticsConnector.ConditionalUserProperty> r2 = getAllExperimentsInAnalytics();
        HashSet r3 = new HashSet();
        Iterator<AnalyticsConnector.ConditionalUserProperty> r4 = r2.iterator();
    L12:
        if (r4.hasNext() == false) goto L14;
        r3.add(r4.next().name);
        goto L12
    L14:
        removeExperiments(getExperimentsToRemove(r2, r0));
        addExperiments(getExperimentsToAdd(r6, r3));
    }

    private void throwAbtExceptionIfAnalyticsIsNull() throws AbtException {
        if (this.analyticsConnector.get() == null) goto L6;
        return;
    L6:
        throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
    }

    @WorkerThread
    public List<AbtExperimentInfo> getAllExperiments() throws AbtException {
        throwAbtExceptionIfAnalyticsIsNull();
        List<AnalyticsConnector.ConditionalUserProperty> r0 = getAllExperimentsInAnalytics();
        ArrayList r1 = new ArrayList();
        Iterator<AnalyticsConnector.ConditionalUserProperty> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r1.add(AbtExperimentInfo.fromConditionalUserProperty(r2.next()));
        goto L4
    L6:
        return r1;
    }

    @WorkerThread
    public void removeAllExperiments() throws AbtException {
        throwAbtExceptionIfAnalyticsIsNull();
        removeExperiments(getAllExperimentsInAnalytics());
    }

    @WorkerThread
    public void replaceAllExperiments(List<Map<String, String>> r2) throws AbtException {
        throwAbtExceptionIfAnalyticsIsNull();
        if (r2 == null) goto L7;
        replaceAllExperimentsWith(convertMapsToExperimentInfos(r2));
        return;
    L7:
        throw new IllegalArgumentException("The replacementExperiments list is null.");
    }

    @WorkerThread
    public void reportActiveExperiment(AbtExperimentInfo r3) throws AbtException {
        throwAbtExceptionIfAnalyticsIsNull();
        AbtExperimentInfo.validateAbtExperimentInfo(r3);
        ArrayList r0 = new ArrayList();
        Map<String, String> r4 = r3.toStringMap();
        r4.remove("triggerEvent");
        r0.add(AbtExperimentInfo.fromMap(r4));
        addExperiments(r0);
    }

    @WorkerThread
    public void validateRunningExperiments(List<AbtExperimentInfo> r3) throws AbtException {
        throwAbtExceptionIfAnalyticsIsNull();
        HashSet r0 = new HashSet();
        Iterator<AbtExperimentInfo> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(r4.next().getExperimentId());
        goto L4
    L6:
        removeExperiments(getExperimentsToRemove(getAllExperimentsInAnalytics(), r0));
    }
}
