package com.google.firebase.remoteconfig;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.XmlRes;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.abt.AbtException;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigGetParameterHandler;
import com.google.firebase.remoteconfig.internal.ConfigMetadataClient;
import com.google.firebase.remoteconfig.internal.DefaultsXmlParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseRemoteConfig {
    public static final byte[] DEFAULT_VALUE_FOR_BYTE_ARRAY = null;
    private final ConfigCacheClient activatedConfigsCache;
    private final Context context;
    private final ConfigCacheClient defaultConfigsCache;
    private final Executor executor;
    private final ConfigFetchHandler fetchHandler;
    private final ConfigCacheClient fetchedConfigsCache;

    @Nullable
    private final FirebaseABTesting firebaseAbt;
    private final FirebaseApp firebaseApp;
    private final FirebaseInstallationsApi firebaseInstallations;
    private final ConfigMetadataClient frcMetadata;
    private final ConfigGetParameterHandler getHandler;

    static {
        DEFAULT_VALUE_FOR_BYTE_ARRAY = new byte[0];
    }

    FirebaseRemoteConfig(Context r1, FirebaseApp r2, FirebaseInstallationsApi r3, @Nullable FirebaseABTesting r4, Executor r5, ConfigCacheClient r6, ConfigCacheClient r7, ConfigCacheClient r8, ConfigFetchHandler r9, ConfigGetParameterHandler r10, ConfigMetadataClient r11) {
        this.context = r1;
        this.firebaseApp = r2;
        this.firebaseInstallations = r3;
        this.firebaseAbt = r4;
        this.executor = r5;
        this.fetchedConfigsCache = r6;
        this.activatedConfigsCache = r7;
        this.defaultConfigsCache = r8;
        this.fetchHandler = r9;
        this.getHandler = r10;
        this.frcMetadata = r11;
    }

    public static /* synthetic */ Task a(ConfigFetchHandler.FetchResponse r0) {
        return lambda$fetch$4(r0);
    }

    public static /* synthetic */ Void b(FirebaseRemoteConfig r0, FirebaseRemoteConfigSettings r1) {
        return r0.lambda$setConfigSettingsAsync$5(r1);
    }

    public static /* synthetic */ Task c(ConfigFetchHandler.FetchResponse r0) {
        return lambda$fetch$3(r0);
    }

    public static /* synthetic */ Void d(FirebaseRemoteConfig r0) {
        return r0.lambda$reset$6();
    }

    public static /* synthetic */ Task e(ConfigContainer r0) {
        return lambda$setDefaultsWithStringsMapAsync$7(r0);
    }

    public static /* synthetic */ Task f(FirebaseRemoteConfig r0, Void r1) {
        return r0.lambda$fetchAndActivate$1(r1);
    }

    public static /* synthetic */ Task g(FirebaseRemoteConfig r0, Task r1, Task r2, Task r3) {
        return r0.lambda$activate$2(r1, r2, r3);
    }

    @NonNull
    public static FirebaseRemoteConfig getInstance() {
        return getInstance(FirebaseApp.getInstance());
    }

    @NonNull
    public static FirebaseRemoteConfig getInstance(@NonNull FirebaseApp r1) {
        return ((RemoteConfigComponent) r1.get(RemoteConfigComponent.class)).getDefault();
    }

    public static /* synthetic */ FirebaseRemoteConfigInfo h(Task r0, Task r1) {
        return lambda$ensureInitialized$0(r0, r1);
    }

    public static /* synthetic */ boolean i(FirebaseRemoteConfig r0, Task r1) {
        return r0.processActivatePutTask(r1);
    }

    private static boolean isFetchedFresh(ConfigContainer r0, @Nullable ConfigContainer r1) {
        if (r1 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.getFetchTime().equals(r1.getFetchTime()) == false) goto L7;
        return false;
    }

    private /* synthetic */ Task lambda$activate$2(Task r1, Task r2, Task r3) throws Exception {
        if (r1.isSuccessful() == false) goto L16;
        if (r1.getResult() == null) goto L16;
        ConfigContainer r4 = (ConfigContainer) r1.getResult();
        if (r2.isSuccessful() == false) goto L14;
        if (isFetchedFresh(r4, (ConfigContainer) r2.getResult()) == true) goto L14;
        return Tasks.forResult(Boolean.FALSE);
    L14:
        return this.activatedConfigsCache.put(r4).continueWith(this.executor, new i(this));
    L16:
        return Tasks.forResult(Boolean.FALSE);
    }

    private static /* synthetic */ FirebaseRemoteConfigInfo lambda$ensureInitialized$0(Task r0, Task r1) throws Exception {
        return (FirebaseRemoteConfigInfo) r0.getResult();
    }

    private static /* synthetic */ Task lambda$fetch$3(ConfigFetchHandler.FetchResponse r0) throws Exception {
        return Tasks.forResult(null);
    }

    private static /* synthetic */ Task lambda$fetch$4(ConfigFetchHandler.FetchResponse r0) throws Exception {
        return Tasks.forResult(null);
    }

    private /* synthetic */ Task lambda$fetchAndActivate$1(Void r1) throws Exception {
        return activate();
    }

    private /* synthetic */ Void lambda$reset$6() throws Exception {
        this.activatedConfigsCache.clear();
        this.fetchedConfigsCache.clear();
        this.defaultConfigsCache.clear();
        this.frcMetadata.clear();
        return null;
    }

    private /* synthetic */ Void lambda$setConfigSettingsAsync$5(FirebaseRemoteConfigSettings r2) throws Exception {
        this.frcMetadata.setConfigSettings(r2);
        return null;
    }

    private static /* synthetic */ Task lambda$setDefaultsWithStringsMapAsync$7(ConfigContainer r0) throws Exception {
        return Tasks.forResult(null);
    }

    private boolean processActivatePutTask(Task<ConfigContainer> r2) {
        if (r2.isSuccessful() == false) goto L10;
        this.fetchedConfigsCache.clear();
        if (r2.getResult() == null) goto L7;
        updateAbtWithActivatedExperiments(r2.getResult().getAbtExperiments());
        return true;
    L7:
        Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
        return true;
    L10:
        return false;
    }

    private Task<Void> setDefaultsWithStringsMapAsync(Map<String, String> r3) {
        ConfigContainer r4 = ConfigContainer.newBuilder().replaceConfigsWith(r3).build();     // Catch: JSONException -> L5
        return this.defaultConfigsCache.put(r4).onSuccessTask(new a());
    L5:
        e = move-exception;
        Log.e("FirebaseRemoteConfig", "The provided defaults map could not be processed.", e);
        return Tasks.forResult(null);
    }

    @VisibleForTesting
    static List<Map<String, String>> toExperimentInfoMaps(JSONArray r7) throws JSONException {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r7.length()) goto L10;
        HashMap r2 = new HashMap();
        JSONObject r3 = r7.getJSONObject(r1);
        Iterator<String> r4 = r3.keys();
    L7:
        if (r4.hasNext() == false) goto L9;
        String r5 = r4.next();
        r2.put(r5, r3.getString(r5));
        goto L7
    L9:
        r0.add(r2);
        r1 = r1 + 1;
        goto L4
    L10:
        return r0;
    }

    @NonNull
    public Task<Boolean> activate() {
        final Task<ConfigContainer> r0 = this.fetchedConfigsCache.get();
        final Task<ConfigContainer> r1 = this.activatedConfigsCache.get();
        return Tasks.whenAllComplete(new Task[]{r0, r1}).continueWithTask(this.executor, new j(this, r0, r1));
    }

    @NonNull
    public Task<FirebaseRemoteConfigInfo> ensureInitialized() {
        Task<ConfigContainer> r0 = this.activatedConfigsCache.get();
        Task<ConfigContainer> r1 = this.defaultConfigsCache.get();
        Task<ConfigContainer> r2 = this.fetchedConfigsCache.get();
        final Task r3 = Tasks.call(this.executor, new e(this));
        return Tasks.whenAllComplete(new Task[]{r0, r1, r2, r3, this.firebaseInstallations.getId(), this.firebaseInstallations.getToken(false)}).continueWith(this.executor, new f(r3));
    }

    @NonNull
    public Task<Void> fetch() {
        return this.fetchHandler.fetch().onSuccessTask(new d());
    }

    @NonNull
    public Task<Void> fetch(long r2) {
        return this.fetchHandler.fetch(r2).onSuccessTask(new b());
    }

    @NonNull
    public Task<Boolean> fetchAndActivate() {
        return fetch().onSuccessTask(this.executor, new h(this));
    }

    @NonNull
    public Map<String, FirebaseRemoteConfigValue> getAll() {
        return this.getHandler.getAll();
    }

    public boolean getBoolean(@NonNull String r2) {
        return this.getHandler.getBoolean(r2);
    }

    public double getDouble(@NonNull String r3) {
        return this.getHandler.getDouble(r3);
    }

    @NonNull
    public FirebaseRemoteConfigInfo getInfo() {
        return this.frcMetadata.getInfo();
    }

    @NonNull
    public Set<String> getKeysByPrefix(@NonNull String r2) {
        return this.getHandler.getKeysByPrefix(r2);
    }

    public long getLong(@NonNull String r3) {
        return this.getHandler.getLong(r3);
    }

    @NonNull
    public String getString(@NonNull String r2) {
        return this.getHandler.getString(r2);
    }

    @NonNull
    public FirebaseRemoteConfigValue getValue(@NonNull String r2) {
        return this.getHandler.getValue(r2);
    }

    @NonNull
    public Task<Void> reset() {
        return Tasks.call(this.executor, new c(this));
    }

    @NonNull
    public Task<Void> setConfigSettingsAsync(@NonNull final FirebaseRemoteConfigSettings r3) {
        return Tasks.call(this.executor, new g(this, r3));
    }

    @NonNull
    public Task<Void> setDefaultsAsync(@XmlRes int r2) {
        return setDefaultsWithStringsMapAsync(DefaultsXmlParser.getDefaultsFromXml(this.context, r2));
    }

    @NonNull
    public Task<Void> setDefaultsAsync(@NonNull Map<String, Object> r5) {
        HashMap r0 = new HashMap();
        Iterator<Map.Entry<String, Object>> r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        Map.Entry<String, Object> r1 = r6.next();
        Object r2 = r1.getValue();
        boolean r3 = r2 instanceof byte[];
        String r4 = r1.getKey();
        if (r3 == true) goto L7;
        r0.put(r4, r2.toString());
        goto L4
    L7:
        r0.put(r4, new String((byte[]) r2));
        goto L4
    L10:
        return setDefaultsWithStringsMapAsync(r0);
    }

    void startLoadingConfigsFromDisk() {
        this.activatedConfigsCache.get();
        this.defaultConfigsCache.get();
        this.fetchedConfigsCache.get();
    }

    @VisibleForTesting
    void updateAbtWithActivatedExperiments(@NonNull JSONArray r3) {
        if (this.firebaseAbt != null) goto L12;
        return;
    L12:
        List<Map<String, String>> r4 = toExperimentInfoMaps(r3);     // Catch: AbtException -> L7 JSONException -> L9
        this.firebaseAbt.replaceAllExperiments(r4);     // Catch: AbtException -> L7 JSONException -> L9
    L15:
        return;
    L7:
        e = move-exception;
        Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e);
        return;
    L9:
        e = move-exception;
        Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e);
    }
}
