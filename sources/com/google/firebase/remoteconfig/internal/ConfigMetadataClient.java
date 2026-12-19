package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigInfo;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigMetadataClient {
    static final Date LAST_FETCH_TIME_NO_FETCH_YET = null;

    @VisibleForTesting
    static final Date NO_BACKOFF_TIME = null;
    private final Object backoffMetadataLock;
    private final Object frcInfoLock;
    private final SharedPreferences frcMetadata;

    static class BackoffMetadata {
        private Date backoffEndTime;
        private int numFailedFetches;

        BackoffMetadata(int r1, Date r2) {
            this.numFailedFetches = r1;
            this.backoffEndTime = r2;
        }

        Date getBackoffEndTime() {
            return this.backoffEndTime;
        }

        int getNumFailedFetches() {
            return this.numFailedFetches;
        }
    }

    static {
        LAST_FETCH_TIME_NO_FETCH_YET = new Date(-1);
        NO_BACKOFF_TIME = new Date(-1);
    }

    public ConfigMetadataClient(SharedPreferences r1) {
        this.frcMetadata = r1;
        this.frcInfoLock = new Object();
        this.backoffMetadataLock = new Object();
    }

    @WorkerThread
    public void clear() {
        Object r0 = this.frcInfoLock;
        monitor-enter(r0);
        this.frcMetadata.edit().clear().commit();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    BackoffMetadata getBackoffMetadata() {
        Object r0 = this.backoffMetadataLock;
        monitor-enter(r0);
        BackoffMetadata r1 = new BackoffMetadata(this.frcMetadata.getInt("num_failed_fetches", 0), new Date(this.frcMetadata.getLong("backoff_end_time_in_millis", -1)));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public long getFetchTimeoutInSeconds() {
        return this.frcMetadata.getLong("fetch_timeout_in_seconds", 60);
    }

    public FirebaseRemoteConfigInfo getInfo() {
        Object r0 = this.frcInfoLock;
        monitor-enter(r0);
        long r1 = this.frcMetadata.getLong("last_fetch_time_in_millis", -1);     // Catch: Throwable -> L7
        int r3 = this.frcMetadata.getInt("last_fetch_status", 0);     // Catch: Throwable -> L7
        FirebaseRemoteConfigSettings r4 = new FirebaseRemoteConfigSettings.Builder().setFetchTimeoutInSeconds(this.frcMetadata.getLong("fetch_timeout_in_seconds", 60)).setMinimumFetchIntervalInSeconds(this.frcMetadata.getLong("minimum_fetch_interval_in_seconds", ConfigFetchHandler.DEFAULT_MINIMUM_FETCH_INTERVAL_IN_SECONDS)).build();     // Catch: Throwable -> L7
        FirebaseRemoteConfigInfoImpl r2 = FirebaseRemoteConfigInfoImpl.newBuilder().withLastFetchStatus(r3).withLastSuccessfulFetchTimeInMillis(r1).withConfigSettings(r4).build();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r2;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    String getLastFetchETag() {
        return this.frcMetadata.getString("last_fetch_etag", null);
    }

    int getLastFetchStatus() {
        return this.frcMetadata.getInt("last_fetch_status", 0);
    }

    Date getLastSuccessfulFetchTime() {
        return new Date(this.frcMetadata.getLong("last_fetch_time_in_millis", -1));
    }

    public long getMinimumFetchIntervalInSeconds() {
        return this.frcMetadata.getLong("minimum_fetch_interval_in_seconds", ConfigFetchHandler.DEFAULT_MINIMUM_FETCH_INTERVAL_IN_SECONDS);
    }

    void resetBackoff() {
        setBackoffMetadata(0, NO_BACKOFF_TIME);
    }

    void setBackoffMetadata(int r5, Date r6) {
        Object r0 = this.backoffMetadataLock;
        monitor-enter(r0);
        this.frcMetadata.edit().putInt("num_failed_fetches", r5).putLong("backoff_end_time_in_millis", r6.getTime()).apply();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @WorkerThread
    public void setConfigSettings(FirebaseRemoteConfigSettings r6) {
        Object r0 = this.frcInfoLock;
        monitor-enter(r0);
        this.frcMetadata.edit().putLong("fetch_timeout_in_seconds", r6.getFetchTimeoutInSeconds()).putLong("minimum_fetch_interval_in_seconds", r6.getMinimumFetchIntervalInSeconds()).commit();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setConfigSettingsWithoutWaitingOnDiskWrite(FirebaseRemoteConfigSettings r6) {
        Object r0 = this.frcInfoLock;
        monitor-enter(r0);
        this.frcMetadata.edit().putLong("fetch_timeout_in_seconds", r6.getFetchTimeoutInSeconds()).putLong("minimum_fetch_interval_in_seconds", r6.getMinimumFetchIntervalInSeconds()).apply();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void setLastFetchETag(String r4) {
        Object r0 = this.frcInfoLock;
        monitor-enter(r0);
        this.frcMetadata.edit().putString("last_fetch_etag", r4).apply();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void updateLastFetchAsFailed() {
        Object r0 = this.frcInfoLock;
        monitor-enter(r0);
        this.frcMetadata.edit().putInt("last_fetch_status", 1).apply();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void updateLastFetchAsSuccessfulAt(Date r6) {
        Object r0 = this.frcInfoLock;
        monitor-enter(r0);
        this.frcMetadata.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", r6.getTime()).apply();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void updateLastFetchAsThrottled() {
        Object r0 = this.frcInfoLock;
        monitor-enter(r0);
        this.frcMetadata.edit().putInt("last_fetch_status", 2).apply();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
