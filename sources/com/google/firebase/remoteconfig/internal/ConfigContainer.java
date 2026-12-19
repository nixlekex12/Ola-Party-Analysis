package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigContainer {
    private static final Date DEFAULTS_FETCH_TIME = null;
    private JSONArray abtExperiments;
    private JSONObject configsJson;
    private JSONObject containerJson;
    private Date fetchTime;
    private JSONObject personalizationMetadata;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.ConfigContainer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private JSONArray builderAbtExperiments;
        private JSONObject builderConfigsJson;
        private Date builderFetchTime;
        private JSONObject builderPersonalizationMetadata;

        private Builder() {
            this.builderConfigsJson = new JSONObject();
            this.builderFetchTime = ConfigContainer.access$000();
            this.builderAbtExperiments = new JSONArray();
            this.builderPersonalizationMetadata = new JSONObject();
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder(ConfigContainer r2) {
            this.builderConfigsJson = r2.getConfigs();
            this.builderFetchTime = r2.getFetchTime();
            this.builderAbtExperiments = r2.getAbtExperiments();
            this.builderPersonalizationMetadata = r2.getPersonalizationMetadata();
        }

        public ConfigContainer build() throws JSONException {
            return new ConfigContainer(this.builderConfigsJson, this.builderFetchTime, this.builderAbtExperiments, this.builderPersonalizationMetadata, null);
        }

        public Builder replaceConfigsWith(Map<String, String> r2) {
            this.builderConfigsJson = new JSONObject(r2);
            return this;
        }

        public Builder replaceConfigsWith(JSONObject r2) {
            this.builderConfigsJson = new JSONObject(r2.toString());     // Catch: JSONException -> L4
        L3:
            return this;
        }

        public Builder withAbtExperiments(JSONArray r2) {
            this.builderAbtExperiments = new JSONArray(r2.toString());     // Catch: JSONException -> L4
        L3:
            return this;
        }

        public Builder withFetchTime(Date r1) {
            this.builderFetchTime = r1;
            return this;
        }

        public Builder withPersonalizationMetadata(JSONObject r2) {
            this.builderPersonalizationMetadata = new JSONObject(r2.toString());     // Catch: JSONException -> L4
        L3:
            return this;
        }
    }

    static {
        DEFAULTS_FETCH_TIME = new Date(0);
    }

    private ConfigContainer(JSONObject r5, Date r6, JSONArray r7, JSONObject r8) throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("configs_key", r5);
        r0.put("fetch_time_key", r6.getTime());
        r0.put("abt_experiments_key", r7);
        r0.put("personalization_metadata_key", r8);
        this.configsJson = r5;
        this.fetchTime = r6;
        this.abtExperiments = r7;
        this.personalizationMetadata = r8;
        this.containerJson = r0;
    }

    /* synthetic */ ConfigContainer(JSONObject r1, Date r2, JSONArray r3, JSONObject r4, AnonymousClass1 r5) throws JSONException {
        this(r1, r2, r3, r4);
    }

    static /* synthetic */ Date access$000() {
        return DEFAULTS_FETCH_TIME;
    }

    static ConfigContainer copyOf(JSONObject r6) throws JSONException {
        JSONObject r0 = r6.optJSONObject("personalization_metadata_key");
        if (r0 != null) goto L6;
        r0 = new JSONObject();
    L6:
        return new ConfigContainer(r6.getJSONObject("configs_key"), new Date(r6.getLong("fetch_time_key")), r6.getJSONArray("abt_experiments_key"), r0);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(ConfigContainer r1) {
        return new Builder(r1);
    }

    public boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof ConfigContainer) == true) goto L10;
        return false;
    L10:
        return this.containerJson.toString().equals(((ConfigContainer) r2).toString());
    }

    public JSONArray getAbtExperiments() {
        return this.abtExperiments;
    }

    public JSONObject getConfigs() {
        return this.configsJson;
    }

    public Date getFetchTime() {
        return this.fetchTime;
    }

    public JSONObject getPersonalizationMetadata() {
        return this.personalizationMetadata;
    }

    public int hashCode() {
        return this.containerJson.hashCode();
    }

    public String toString() {
        return this.containerJson.toString();
    }
}
