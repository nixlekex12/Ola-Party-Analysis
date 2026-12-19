package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

/* JADX INFO: loaded from: classes2.dex */
public final class FirebaseOptions {
    private final String apiKey;
    private final String applicationId;
    private final String databaseUrl;
    private final String gaTrackingId;
    private final String gcmSenderId;
    private final String projectId;
    private final String storageBucket;

    /* JADX INFO: renamed from: com.google.firebase.FirebaseOptions$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private String apiKey;
        private String applicationId;
        private String databaseUrl;
        private String gaTrackingId;
        private String gcmSenderId;
        private String projectId;
        private String storageBucket;

        public Builder() {
        }

        public Builder(@NonNull FirebaseOptions r2) {
            this.applicationId = FirebaseOptions.access$000(r2);
            this.apiKey = FirebaseOptions.access$100(r2);
            this.databaseUrl = FirebaseOptions.access$200(r2);
            this.gaTrackingId = FirebaseOptions.access$300(r2);
            this.gcmSenderId = FirebaseOptions.access$400(r2);
            this.storageBucket = FirebaseOptions.access$500(r2);
            this.projectId = FirebaseOptions.access$600(r2);
        }

        @NonNull
        public FirebaseOptions build() {
            return new FirebaseOptions(this.applicationId, this.apiKey, this.databaseUrl, this.gaTrackingId, this.gcmSenderId, this.storageBucket, this.projectId, null);
        }

        @NonNull
        public Builder setApiKey(@NonNull String r2) {
            this.apiKey = Preconditions.checkNotEmpty(r2, "ApiKey must be set.");
            return this;
        }

        @NonNull
        public Builder setApplicationId(@NonNull String r2) {
            this.applicationId = Preconditions.checkNotEmpty(r2, "ApplicationId must be set.");
            return this;
        }

        @NonNull
        public Builder setDatabaseUrl(@Nullable String r1) {
            this.databaseUrl = r1;
            return this;
        }

        @NonNull
        @KeepForSdk
        public Builder setGaTrackingId(@Nullable String r1) {
            this.gaTrackingId = r1;
            return this;
        }

        @NonNull
        public Builder setGcmSenderId(@Nullable String r1) {
            this.gcmSenderId = r1;
            return this;
        }

        @NonNull
        public Builder setProjectId(@Nullable String r1) {
            this.projectId = r1;
            return this;
        }

        @NonNull
        public Builder setStorageBucket(@Nullable String r1) {
            this.storageBucket = r1;
            return this;
        }
    }

    private FirebaseOptions(@NonNull String r3, @NonNull String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9) {
        Preconditions.checkState(!Strings.isEmptyOrWhitespace(r3), "ApplicationId must be set.");
        this.applicationId = r3;
        this.apiKey = r4;
        this.databaseUrl = r5;
        this.gaTrackingId = r6;
        this.gcmSenderId = r7;
        this.storageBucket = r8;
        this.projectId = r9;
    }

    /* synthetic */ FirebaseOptions(String r1, String r2, String r3, String r4, String r5, String r6, String r7, AnonymousClass1 r8) {
        this(r1, r2, r3, r4, r5, r6, r7);
    }

    static /* synthetic */ String access$000(FirebaseOptions r0) {
        return r0.applicationId;
    }

    static /* synthetic */ String access$100(FirebaseOptions r0) {
        return r0.apiKey;
    }

    static /* synthetic */ String access$200(FirebaseOptions r0) {
        return r0.databaseUrl;
    }

    static /* synthetic */ String access$300(FirebaseOptions r0) {
        return r0.gaTrackingId;
    }

    static /* synthetic */ String access$400(FirebaseOptions r0) {
        return r0.gcmSenderId;
    }

    static /* synthetic */ String access$500(FirebaseOptions r0) {
        return r0.storageBucket;
    }

    static /* synthetic */ String access$600(FirebaseOptions r0) {
        return r0.projectId;
    }

    @Nullable
    public static FirebaseOptions fromResource(@NonNull Context r9) {
        StringResourceValueReader r0 = new StringResourceValueReader(r9);
        String r2 = r0.getString("google_app_id");
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return null;
    L7:
        return new FirebaseOptions(r2, r0.getString("google_api_key"), r0.getString("firebase_database_url"), r0.getString("ga_trackingId"), r0.getString("gcm_defaultSenderId"), r0.getString("google_storage_bucket"), r0.getString("project_id"));
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof FirebaseOptions) == true) goto L5;
        return false;
    L5:
        FirebaseOptions r5 = (FirebaseOptions) r4;
        if (Objects.equal(this.applicationId, r5.applicationId) == true) goto L8;
        return false;
    L8:
        if (Objects.equal(this.apiKey, r5.apiKey) == true) goto L10;
        return false;
    L10:
        if (Objects.equal(this.databaseUrl, r5.databaseUrl) == true) goto L12;
        return false;
    L12:
        if (Objects.equal(this.gaTrackingId, r5.gaTrackingId) == true) goto L14;
        return false;
    L14:
        if (Objects.equal(this.gcmSenderId, r5.gcmSenderId) == true) goto L16;
        return false;
    L16:
        if (Objects.equal(this.storageBucket, r5.storageBucket) == true) goto L18;
        return false;
    L18:
        if (Objects.equal(this.projectId, r5.projectId) == false) goto L27;
        return true;
    L27:
        return false;
    }

    @NonNull
    public String getApiKey() {
        return this.apiKey;
    }

    @NonNull
    public String getApplicationId() {
        return this.applicationId;
    }

    @Nullable
    public String getDatabaseUrl() {
        return this.databaseUrl;
    }

    @Nullable
    @KeepForSdk
    public String getGaTrackingId() {
        return this.gaTrackingId;
    }

    @Nullable
    public String getGcmSenderId() {
        return this.gcmSenderId;
    }

    @Nullable
    public String getProjectId() {
        return this.projectId;
    }

    @Nullable
    public String getStorageBucket() {
        return this.storageBucket;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.applicationId, this.apiKey, this.databaseUrl, this.gaTrackingId, this.gcmSenderId, this.storageBucket, this.projectId});
    }

    public String toString() {
        return Objects.toStringHelper(this).add("applicationId", this.applicationId).add("apiKey", this.apiKey).add("databaseUrl", this.databaseUrl).add("gcmSenderId", this.gcmSenderId).add("storageBucket", this.storageBucket).add("projectId", this.projectId).toString();
    }
}
