package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigFetchHandler {

    @VisibleForTesting
    static final int[] BACKOFF_TIME_DURATIONS_IN_MINUTES = null;
    public static final long DEFAULT_MINIMUM_FETCH_INTERVAL_IN_SECONDS = 0;
    private final Provider<AnalyticsConnector> analyticsConnector;
    private final Clock clock;
    private final Map<String, String> customHttpHeaders;
    private final Executor executor;
    private final ConfigCacheClient fetchedConfigsCache;
    private final FirebaseInstallationsApi firebaseInstallations;
    private final ConfigFetchHttpClient frcBackendApiClient;
    private final ConfigMetadataClient frcMetadata;
    private final Random randomGenerator;

    public static class FetchResponse {
        private final Date fetchTime;
        private final ConfigContainer fetchedConfigs;

        @Nullable
        private final String lastFetchETag;
        private final int status;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Status {
        }

        private FetchResponse(Date r1, int r2, ConfigContainer r3, @Nullable String r4) {
            this.fetchTime = r1;
            this.status = r2;
            this.fetchedConfigs = r3;
            this.lastFetchETag = r4;
        }

        public static FetchResponse forBackendHasNoUpdates(Date r3) {
            return new FetchResponse(r3, 1, null, null);
        }

        public static FetchResponse forBackendUpdatesFetched(ConfigContainer r3, String r4) {
            return new FetchResponse(r3.getFetchTime(), 0, r3, r4);
        }

        public static FetchResponse forLocalStorageUsed(Date r3) {
            return new FetchResponse(r3, 2, null, null);
        }

        Date getFetchTime() {
            return this.fetchTime;
        }

        public ConfigContainer getFetchedConfigs() {
            return this.fetchedConfigs;
        }

        @Nullable
        String getLastFetchETag() {
            return this.lastFetchETag;
        }

        int getStatus() {
            return this.status;
        }
    }

    static {
        DEFAULT_MINIMUM_FETCH_INTERVAL_IN_SECONDS = TimeUnit.HOURS.toSeconds(12);
        BACKOFF_TIME_DURATIONS_IN_MINUTES = new int[]{2, 4, 8, 16, 32, 64, TJ.FLAG_FORCESSE3, 256};
    }

    public ConfigFetchHandler(FirebaseInstallationsApi r1, Provider<AnalyticsConnector> r2, Executor r3, Clock r4, Random r5, ConfigCacheClient r6, ConfigFetchHttpClient r7, ConfigMetadataClient r8, Map<String, String> r9) {
        this.firebaseInstallations = r1;
        this.analyticsConnector = r2;
        this.executor = r3;
        this.clock = r4;
        this.randomGenerator = r5;
        this.fetchedConfigsCache = r6;
        this.frcBackendApiClient = r7;
        this.frcMetadata = r8;
        this.customHttpHeaders = r9;
    }

    public static /* synthetic */ Task a(ConfigFetchHandler r0, Task r1, Task r2, Date r3, Task r4) {
        return r0.lambda$fetchIfCacheExpiredAndNotThrottled$1(r1, r2, r3, r4);
    }

    private boolean areCachedFetchConfigsValid(long r5, Date r7) {
        Date r0 = this.frcMetadata.getLastSuccessfulFetchTime();
        if (r0.equals(ConfigMetadataClient.LAST_FETCH_TIME_NO_FETCH_YET) == false) goto L7;
        return false;
    L7:
        return r7.before(new Date(r0.getTime() + TimeUnit.SECONDS.toMillis(r5)));
    }

    public static /* synthetic */ Task b(ConfigFetchHandler r0, long r1, Task r3) {
        return r0.lambda$fetch$0(r1, r3);
    }

    public static /* synthetic */ Task c(ConfigFetchHandler r0, Date r1, Task r2) {
        return r0.lambda$fetchIfCacheExpiredAndNotThrottled$2(r1, r2);
    }

    private FirebaseRemoteConfigServerException createExceptionWithGenericMessage(FirebaseRemoteConfigServerException r6) throws FirebaseRemoteConfigClientException {
        int r0 = r6.getHttpStatusCode();
        if (r0 != 401) goto L5;
        String r1 = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
    L19:
        return new FirebaseRemoteConfigServerException(r6.getHttpStatusCode(), "Fetch failed: " + r1, r6);
    L5:
        if (r0 != 403) goto L7;
        r1 = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        goto L19
    L7:
        if (r0 == 429) goto L15;
        if (r0 == 500) goto L13;
        switch(r0) {
            case 502: goto L12;
            case 503: goto L12;
            case 504: goto L12;
            default: goto L11;
        };
    L11:
        r1 = "The server returned an unexpected error.";
        goto L19
    L12:
        r1 = "The server is unavailable. Please try again later.";
        goto L19
    L13:
        r1 = "There was an internal server error.";
        goto L19
    L15:
        throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
    }

    private String createThrottledMessage(long r3) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", new Object[]{DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(r3))});
    }

    public static /* synthetic */ Task d(FetchResponse r0, ConfigContainer r1) {
        return lambda$fetchFromBackendAndCacheResponse$3(r0, r1);
    }

    @WorkerThread
    private FetchResponse fetchFromBackend(String r10, String r11, Date r12) throws FirebaseRemoteConfigException {
        HttpURLConnection r2 = this.frcBackendApiClient.createHttpURLConnection();     // Catch: FirebaseRemoteConfigServerException -> L7
        FetchResponse r13 = this.frcBackendApiClient.fetch(r2, r10, r11, getUserProperties(), this.frcMetadata.getLastFetchETag(), this.customHttpHeaders, r12);     // Catch: FirebaseRemoteConfigServerException -> L7
        if (r13.getLastFetchETag() == null) goto L5;
        this.frcMetadata.setLastFetchETag(r13.getLastFetchETag());     // Catch: FirebaseRemoteConfigServerException -> L7
    L5:
        this.frcMetadata.resetBackoff();     // Catch: FirebaseRemoteConfigServerException -> L7
        return r13;
    L7:
        e = move-exception;
        ConfigMetadataClient.BackoffMetadata r14 = updateAndReturnBackoffMetadata(e.getHttpStatusCode(), r12);
        if (shouldThrottle(r14, e.getHttpStatusCode()) == false) goto L13;
        throw new FirebaseRemoteConfigFetchThrottledException(r14.getBackoffEndTime().getTime());
    L13:
        throw createExceptionWithGenericMessage(e);
    }

    private Task<FetchResponse> fetchFromBackendAndCacheResponse(String r2, String r3, Date r4) {
        final FetchResponse r5 = fetchFromBackend(r2, r3, r4);     // Catch: FirebaseRemoteConfigException -> L8
        if (r5.getStatus() == 0) goto L7;
        return Tasks.forResult(r5);
    L7:
        return this.fetchedConfigsCache.put(r5.getFetchedConfigs()).onSuccessTask(this.executor, new g(r5));
    L8:
        e = move-exception;
        return Tasks.forException(e);
    }

    private Task<FetchResponse> fetchIfCacheExpiredAndNotThrottled(Task<ConfigContainer> r6, long r7) {
        final Date r0 = new Date(this.clock.currentTimeMillis());
        if (r6.isSuccessful() == true) goto L5;
    L8:
        Date r8 = getBackoffEndTimeInMillis(r0);
        if (r8 == null) goto L11;
        Task r9 = Tasks.forException(new FirebaseRemoteConfigFetchThrottledException(createThrottledMessage(r8.getTime() - r0.getTime()), r8.getTime()));
    L13:
        return r9.continueWithTask(this.executor, new f(this, r0));
    L11:
        final Task<String> r10 = this.firebaseInstallations.getId();
        final Task<InstallationTokenResult> r11 = this.firebaseInstallations.getToken(false);
        r9 = Tasks.whenAllComplete(new Task[]{r10, r11}).continueWithTask(this.executor, new e(this, r10, r11, r0));
        goto L13
    L5:
        if (areCachedFetchConfigsValid(r7, r0) == false) goto L8;
        return Tasks.forResult(FetchResponse.forLocalStorageUsed(r0));
    }

    @Nullable
    private Date getBackoffEndTimeInMillis(Date r2) {
        Date r0 = this.frcMetadata.getBackoffMetadata().getBackoffEndTime();
        if (r2.before(r0) == false) goto L5;
        return r0;
    L5:
        return null;
    }

    private long getRandomizedBackoffDurationInMillis(int r5) {
        TimeUnit r0 = TimeUnit.MINUTES;
        int[] r1 = BACKOFF_TIME_DURATIONS_IN_MINUTES;
        long r2 = r0.toMillis(r1[Math.min(r5, r1.length) - 1]);
        return (r2 / 2) + ((long) this.randomGenerator.nextInt((int) r2));
    }

    @WorkerThread
    private Map<String, String> getUserProperties() {
        HashMap r0 = new HashMap();
        AnalyticsConnector r1 = this.analyticsConnector.get();
        if (r1 != null) goto L5;
        return r0;
    L5:
        Iterator<Map.Entry<String, Object>> r2 = r1.getUserProperties(false).entrySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        Map.Entry<String, Object> r3 = r2.next();
        r0.put(r3.getKey(), r3.getValue().toString());
        goto L7
    L9:
        return r0;
    }

    private boolean isThrottleableServerError(int r2) {
        if (r2 != 429) goto L5;
    L12:
        return true;
    L5:
        if (r2 == 502) goto L12;
        if (r2 == 503) goto L12;
        if (r2 == 504) goto L12;
        return false;
    }

    private /* synthetic */ Task lambda$fetch$0(long r1, Task r3) throws Exception {
        return fetchIfCacheExpiredAndNotThrottled(r3, r1);
    }

    private static /* synthetic */ Task lambda$fetchFromBackendAndCacheResponse$3(FetchResponse r0, ConfigContainer r1) throws Exception {
        return Tasks.forResult(r0);
    }

    private /* synthetic */ Task lambda$fetchIfCacheExpiredAndNotThrottled$1(Task r1, Task r2, Date r3, Task r4) throws Exception {
        if (r1.isSuccessful() == true) goto L7;
        return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", r1.getException()));
    L7:
        if (r2.isSuccessful() == true) goto L11;
        return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", r2.getException()));
    L11:
        return fetchFromBackendAndCacheResponse((String) r1.getResult(), ((InstallationTokenResult) r2.getResult()).getToken(), r3);
    }

    private /* synthetic */ Task lambda$fetchIfCacheExpiredAndNotThrottled$2(Date r1, Task r2) throws Exception {
        updateLastFetchStatusAndTime(r2, r1);
        return r2;
    }

    private boolean shouldThrottle(ConfigMetadataClient.BackoffMetadata r2, int r3) {
        if (r2.getNumFailedFetches() <= 1) goto L5;
        return true;
    L5:
        if (r3 == 429) goto L10;
        return false;
    L10:
        return true;
    }

    private ConfigMetadataClient.BackoffMetadata updateAndReturnBackoffMetadata(int r1, Date r2) {
        if (isThrottleableServerError(r1) == false) goto L6;
        updateBackoffMetadataWithLastFailedFetchTime(r2);
    L6:
        return this.frcMetadata.getBackoffMetadata();
    }

    private void updateBackoffMetadataWithLastFailedFetchTime(Date r7) {
        int r0 = this.frcMetadata.getBackoffMetadata().getNumFailedFetches() + 1;
        long r1 = getRandomizedBackoffDurationInMillis(r0);
        Date r3 = new Date(r7.getTime() + r1);
        this.frcMetadata.setBackoffMetadata(r0, r3);
    }

    private void updateLastFetchStatusAndTime(Task<FetchResponse> r2, Date r3) {
        if (r2.isSuccessful() == false) goto L6;
        this.frcMetadata.updateLastFetchAsSuccessfulAt(r3);
        return;
    L6:
        Exception r4 = r2.getException();
        if (r4 != null) goto L10;
        return;
    L10:
        if ((r4 instanceof FirebaseRemoteConfigFetchThrottledException) == false) goto L12;
        this.frcMetadata.updateLastFetchAsThrottled();
        return;
    L12:
        this.frcMetadata.updateLastFetchAsFailed();
    }

    public Task<FetchResponse> fetch() {
        return fetch(this.frcMetadata.getMinimumFetchIntervalInSeconds());
    }

    public Task<FetchResponse> fetch(final long r4) {
        return this.fetchedConfigsCache.get().continueWithTask(this.executor, new d(this, r4));
    }

    @VisibleForTesting
    public Provider<AnalyticsConnector> getAnalyticsConnector() {
        return this.analyticsConnector;
    }
}
