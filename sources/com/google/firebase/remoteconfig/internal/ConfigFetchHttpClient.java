package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.firebase.remoteconfig.BuildConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigFetchHttpClient {
    private static final Pattern GMP_APP_ID_PATTERN = null;
    private final String apiKey;
    private final String appId;
    private final long connectTimeoutInSeconds;
    private final Context context;
    private final String namespace;
    private final String projectNumber;
    private final long readTimeoutInSeconds;

    static {
        GMP_APP_ID_PATTERN = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");
    }

    public ConfigFetchHttpClient(Context r1, String r2, String r3, String r4, long r5, long r7) {
        this.context = r1;
        this.appId = r2;
        this.apiKey = r3;
        this.projectNumber = extractProjectNumberFromAppId(r2);
        this.namespace = r4;
        this.connectTimeoutInSeconds = r5;
        this.readTimeoutInSeconds = r7;
    }

    private boolean backendHasUpdates(JSONObject r3) {
        return !r3.get("state").equals("NO_CHANGE");
    L6:
        return true;
    }

    private JSONObject createFetchRequestBody(String r4, String r5, Map<String, String> r6) throws FirebaseRemoteConfigClientException {
        HashMap r0 = new HashMap();
        if (r4 == null) goto L11;
        r0.put("appInstanceId", r4);
        r0.put("appInstanceIdToken", r5);
        r0.put("appId", this.appId);
        Locale r7 = this.context.getResources().getConfiguration().locale;
        r0.put("countryCode", r7.getCountry());
        int r8 = Build.VERSION.SDK_INT;
        r0.put("languageCode", r7.toLanguageTag());
        r0.put("platformVersion", Integer.toString(r8));
        r0.put("timeZone", TimeZone.getDefault().getID());
        PackageInfo r9 = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0);     // Catch: PackageManager.NameNotFoundException -> L12
        if (r9 == null) goto L8;
        r0.put("appVersion", r9.versionName);     // Catch: PackageManager.NameNotFoundException -> L12
        r0.put("appBuild", Long.toString(androidx.core.content.pm.f.a(r9)));     // Catch: PackageManager.NameNotFoundException -> L12
    L8:
        r0.put("packageName", this.context.getPackageName());
        r0.put("sdkVersion", BuildConfig.VERSION_NAME);
        r0.put("analyticsUserProperties", new JSONObject(r6));
        return new JSONObject(r0);
    L11:
        throw new FirebaseRemoteConfigClientException("Fetch failed: Firebase installation id is null.");
    }

    private static ConfigContainer extractConfigs(JSONObject r2, Date r3) throws FirebaseRemoteConfigClientException {
        ConfigContainer.Builder r4 = ConfigContainer.newBuilder().withFetchTime(r3);     // Catch: JSONException -> L21
        JSONObject r0 = null;
        JSONObject r1 = r2.getJSONObject("entries");     // Catch: JSONException -> L6
    L7:
        if (r1 == null) goto L28;
        r4.replaceConfigsWith(r1);     // Catch: JSONException -> L21
    L28:
        JSONArray r5 = r2.getJSONArray("experimentDescriptions");     // Catch: JSONException -> L11
    L12:
        if (r5 == null) goto L26;
        r4.withAbtExperiments(r5);     // Catch: JSONException -> L21
    L26:
        r0 = r2.getJSONObject("personalizationMetadata");     // Catch: JSONException -> L16
    L17:
        if (r0 == null) goto L19;
        r4.withPersonalizationMetadata(r0);     // Catch: JSONException -> L21
    L19:
        return r4.build();
    L11:
        r5 = null;
    L6:
        r1 = null;
    L21:
        e = move-exception;
        throw new FirebaseRemoteConfigClientException("Fetch failed: fetch response could not be parsed.", e);
    }

    private static String extractProjectNumberFromAppId(String r1) {
        Matcher r2 = GMP_APP_ID_PATTERN.matcher(r1);
        if (r2.matches() == true) goto L7;
        return null;
    L7:
        return r2.group(1);
    }

    private JSONObject getFetchResponseBody(URLConnection r4) throws IOException, JSONException {
        BufferedReader r0 = new BufferedReader(new InputStreamReader(r4.getInputStream(), "utf-8"));
        StringBuilder r5 = new StringBuilder();
    L3:
        int r1 = r0.read();
        if (r1 == (-1)) goto L7;
        r5.append((char) r1);
        goto L3
    L7:
        return new JSONObject(r5.toString());
    }

    private String getFetchUrl(String r3, String r4) {
        return String.format("https://firebaseremoteconfig.googleapis.com/v1/projects/%s/namespaces/%s:fetch", new Object[]{r3, r4});
    }

    private String getFingerprintHashForPackage() {
        Context r2 = this.context;     // Catch: PackageManager.NameNotFoundException -> L9
        byte[] r3 = AndroidUtilsLight.getPackageCertificateHashBytes(r2, r2.getPackageName());     // Catch: PackageManager.NameNotFoundException -> L9
        if (r3 != null) goto L8;
        Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.context.getPackageName());     // Catch: PackageManager.NameNotFoundException -> L9
        return null;
    L8:
        return Hex.bytesToStringUppercase(r3, false);
    L9:
        e = move-exception;
        Log.e("FirebaseRemoteConfig", "No such package: " + this.context.getPackageName(), e);
        return null;
    }

    private void setCommonRequestHeaders(HttpURLConnection r3, String r4) {
        r3.setRequestProperty("X-Goog-Api-Key", this.apiKey);
        r3.setRequestProperty("X-Android-Package", this.context.getPackageName());
        r3.setRequestProperty("X-Android-Cert", getFingerprintHashForPackage());
        r3.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        r3.setRequestProperty("X-Goog-Firebase-Installations-Auth", r4);
        r3.setRequestProperty("Content-Type", "application/json");
        r3.setRequestProperty("Accept", "application/json");
    }

    private void setCustomRequestHeaders(HttpURLConnection r3, Map<String, String> r4) {
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry<String, String> r0 = r5.next();
        r3.setRequestProperty(r0.getKey(), r0.getValue());
        goto L4
    }

    private void setFetchRequestBody(HttpURLConnection r2, byte[] r3) throws IOException {
        r2.setFixedLengthStreamingMode(r3.length);
        BufferedOutputStream r0 = new BufferedOutputStream(r2.getOutputStream());
        r0.write(r3);
        r0.flush();
        r0.close();
    }

    private void setUpUrlConnection(HttpURLConnection r4, String r5, String r6, Map<String, String> r7) {
        r4.setDoOutput(true);
        TimeUnit r0 = TimeUnit.SECONDS;
        r4.setConnectTimeout((int) r0.toMillis(this.connectTimeoutInSeconds));
        r4.setReadTimeout((int) r0.toMillis(this.readTimeoutInSeconds));
        r4.setRequestProperty("If-None-Match", r5);
        setCommonRequestHeaders(r4, r6);
        setCustomRequestHeaders(r4, r7);
    }

    HttpURLConnection createHttpURLConnection() throws FirebaseRemoteConfigException {
        return (HttpURLConnection) new URL(getFetchUrl(this.projectNumber, this.namespace)).openConnection();
    L4:
        e = move-exception;
        throw new FirebaseRemoteConfigException(e.getMessage());
    }

    @Keep
    ConfigFetchHandler.FetchResponse fetch(HttpURLConnection r1, String r2, String r3, Map<String, String> r4, String r5, Map<String, String> r6, Date r7) throws FirebaseRemoteConfigException {
        setUpUrlConnection(r1, r5, r3, r6);
        setFetchRequestBody(r1, createFetchRequestBody(r2, r3, r4).toString().getBytes("utf-8"));     // Catch: Throwable -> L18 JSONException -> L20 Throwable -> L22
        r1.connect();     // Catch: Throwable -> L18 JSONException -> L20 Throwable -> L22
        int r8 = r1.getResponseCode();     // Catch: Throwable -> L18 JSONException -> L20 Throwable -> L22
        if (r8 != 200) goto L17;
        String r9 = r1.getHeaderField("ETag");     // Catch: Throwable -> L18 JSONException -> L20 Throwable -> L22
        JSONObject r10 = getFetchResponseBody(r1);     // Catch: Throwable -> L18 JSONException -> L20 Throwable -> L22
        r1.disconnect();
        r1.getInputStream().close();     // Catch: IOException -> L9
    L11:
        if (backendHasUpdates(r10) == true) goto L15;
        return ConfigFetchHandler.FetchResponse.forBackendHasNoUpdates(r7);
    L15:
        return ConfigFetchHandler.FetchResponse.forBackendUpdatesFetched(extractConfigs(r10, r7), r9);
    L17:
        throw new FirebaseRemoteConfigServerException(r8, r1.getResponseMessage());     // Catch: Throwable -> L18 JSONException -> L20 Throwable -> L22
    L18:
        th = move-exception;
        r1.disconnect();
        r1.getInputStream().close();     // Catch: IOException -> L28
    L27:
        throw th;
    L22:
        e = move-exception;
        throw new FirebaseRemoteConfigClientException("The client had an error while calling the backend!", e);     // Catch: Throwable -> L18
    }

    @VisibleForTesting
    public long getConnectTimeoutInSeconds() {
        return this.connectTimeoutInSeconds;
    }

    @VisibleForTesting
    public long getReadTimeoutInSeconds() {
        return this.readTimeoutInSeconds;
    }
}
