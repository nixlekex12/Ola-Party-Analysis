package com.google.firebase.installations.remote;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.heartbeatinfo.HeartBeatController;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.huawei.hms.android.HwBuildEx;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseInstallationServiceClient {
    private static final Pattern EXPIRATION_TIMESTAMP_PATTERN = null;
    private static final Charset UTF_8 = null;
    private final Context context;
    private final Provider<HeartBeatController> heartBeatProvider;
    private final RequestLimiter requestLimiter;
    private boolean shouldServerErrorRetry;

    static {
        EXPIRATION_TIMESTAMP_PATTERN = Pattern.compile("[0-9]+s");
        UTF_8 = Charset.forName("UTF-8");
    }

    public FirebaseInstallationServiceClient(@NonNull Context r1, @NonNull Provider<HeartBeatController> r2) {
        this.context = r1;
        this.heartBeatProvider = r2;
        this.requestLimiter = new RequestLimiter();
    }

    private static String availableFirebaseOptions(@Nullable String r2, @NonNull String r3, @NonNull String r4) {
        Object[] r0 = new Object[3];
        r0[0] = r3;
        r0[1] = r4;
        if (TextUtils.isEmpty(r2) == false) goto L5;
        String r5 = "";
    L6:
        r0[2] = r5;
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", r0);
    L5:
        r5 = ", " + r2;
        goto L6
    }

    private static JSONObject buildCreateFirebaseInstallationRequestBody(@Nullable String r2, @NonNull String r3) {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L4
        r0.put("fid", r2);     // Catch: JSONException -> L4
        r0.put("appId", r3);     // Catch: JSONException -> L4
        r0.put("authVersion", "FIS_v2");     // Catch: JSONException -> L4
        r0.put("sdkVersion", "a:17.1.3");     // Catch: JSONException -> L4
        return r0;
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    private static JSONObject buildGenerateAuthTokenRequestBody() {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L4
        r0.put("sdkVersion", "a:17.1.3");     // Catch: JSONException -> L4
        JSONObject r1 = new JSONObject();     // Catch: JSONException -> L4
        r1.put("installation", r0);     // Catch: JSONException -> L4
        return r1;
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    private String getFingerprintHashForPackage() {
        Context r2 = this.context;     // Catch: PackageManager.NameNotFoundException -> L9
        byte[] r3 = AndroidUtilsLight.getPackageCertificateHashBytes(r2, r2.getPackageName());     // Catch: PackageManager.NameNotFoundException -> L9
        if (r3 != null) goto L8;
        Log.e("ContentValues", "Could not get fingerprint hash for package: " + this.context.getPackageName());     // Catch: PackageManager.NameNotFoundException -> L9
        return null;
    L8:
        return Hex.bytesToStringUppercase(r3, false);
    L9:
        e = move-exception;
        Log.e("ContentValues", "No such package: " + this.context.getPackageName(), e);
        return null;
    }

    private URL getFullyQualifiedRequestUri(String r6) throws FirebaseInstallationsException {
        return new URL(String.format("https://%s/%s/%s", new Object[]{"firebaseinstallations.googleapis.com", "v1", r6}));
    L4:
        e = move-exception;
        throw new FirebaseInstallationsException(e.getMessage(), FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    private static byte[] getJsonBytes(JSONObject r1) throws IOException {
        return r1.toString().getBytes("UTF-8");
    }

    private static boolean isSuccessfulResponseCode(int r1) {
        if (r1 >= 200) goto L5;
    L7:
        return false;
    L5:
        if (r1 >= 300) goto L7;
        return true;
    }

    private static void logBadConfigError() {
        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
    }

    private static void logFisCommunicationError(HttpURLConnection r1, @Nullable String r2, @NonNull String r3, @NonNull String r4) {
        String r5 = readErrorResponse(r1);
        if (TextUtils.isEmpty(r5) == true) goto L6;
        Log.w("Firebase-Installations", r5);
        Log.w("Firebase-Installations", availableFirebaseOptions(r2, r3, r4));
        return;
    }

    private HttpURLConnection openHttpURLConnection(URL r5, String r6) throws FirebaseInstallationsException {
        HttpURLConnection r7 = (HttpURLConnection) r5.openConnection();     // Catch: IOException -> L14
        r7.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r7.setUseCaches(false);
        r7.setReadTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r7.addRequestProperty("Content-Type", "application/json");
        r7.addRequestProperty("Accept", "application/json");
        r7.addRequestProperty("Content-Encoding", "gzip");
        r7.addRequestProperty("Cache-Control", "no-cache");
        r7.addRequestProperty("X-Android-Package", this.context.getPackageName());
        HeartBeatController r2 = this.heartBeatProvider.get();
        if (r2 != null) goto L18;
    L12:
        r7.addRequestProperty("X-Android-Cert", getFingerprintHashForPackage());
        r7.addRequestProperty("x-goog-api-key", r6);
        return r7;
    L18:
        r7.addRequestProperty("x-firebase-client", (String) Tasks.await(r2.getHeartBeatsHeader()));     // Catch: InterruptedException -> L8 ExecutionException -> L10
    L8:
        e = e;
        Thread.currentThread().interrupt();
    L11:
        Log.w("ContentValues", "Failed to get heartbeats header", e);
    L10:
        e = e;
    L15:
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    @VisibleForTesting
    static long parseTokenExpirationTimestamp(String r2) {
        Preconditions.checkArgument(EXPIRATION_TIMESTAMP_PATTERN.matcher(r2).matches(), "Invalid Expiration Timestamp.");
        if (r2 != null) goto L5;
    L8:
        return 0;
    L5:
        if (r2.length() == 0) goto L8;
        return Long.parseLong(r2.substring(0, r2.length() - 1));
    }

    private InstallationResponse readCreateResponse(HttpURLConnection r6) throws AssertionError, IOException {
        InputStream r7 = r6.getInputStream();
        JsonReader r0 = new JsonReader(new InputStreamReader(r7, UTF_8));
        TokenResult.Builder r1 = TokenResult.builder();
        InstallationResponse.Builder r2 = InstallationResponse.builder();
        r0.beginObject();
    L4:
        if (r0.hasNext() == false) goto L28;
        String r3 = r0.nextName();
        if (r3.equals("name") == true) goto L7;
        if (r3.equals("fid") == true) goto L10;
        if (r3.equals("refreshToken") == true) goto L13;
        if (r3.equals("authToken") == true) goto L16;
        r0.skipValue();
        goto L4
    L16:
        r0.beginObject();
    L18:
        if (r0.hasNext() == false) goto L26;
        String r4 = r0.nextName();
        if (r4.equals("token") == true) goto L21;
        if (r4.equals("expiresIn") == true) goto L24;
        r0.skipValue();
        goto L18
    L24:
        r1.setTokenExpirationTimestamp(parseTokenExpirationTimestamp(r0.nextString()));
        goto L18
    L21:
        r1.setToken(r0.nextString());
        goto L18
    L26:
        r2.setAuthToken(r1.build());
        r0.endObject();
        goto L4
    L13:
        r2.setRefreshToken(r0.nextString());
        goto L4
    L10:
        r2.setFid(r0.nextString());
        goto L4
    L7:
        r2.setUri(r0.nextString());
        goto L4
    L28:
        r0.endObject();
        r0.close();
        r7.close();
        return r2.setResponseCode(InstallationResponse.ResponseCode.OK).build();
    }

    @Nullable
    private static String readErrorResponse(HttpURLConnection r7) {
        InputStream r0 = r7.getErrorStream();
        if (r0 != null) goto L5;
        return null;
    L5:
        BufferedReader r2 = new BufferedReader(new InputStreamReader(r0, UTF_8));
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L13 IOException -> L16
    L7:
        String r3 = r2.readLine();     // Catch: Throwable -> L13 IOException -> L16
        if (r3 == null) goto L10;
        r1.append(r3);     // Catch: Throwable -> L13 IOException -> L16
        r1.append('\n');     // Catch: Throwable -> L13 IOException -> L16
        goto L7
    L10:
        String r8 = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", new Object[]{Integer.valueOf(r7.getResponseCode()), r7.getResponseMessage(), r1});     // Catch: Throwable -> L13 IOException -> L16
        r2.close();     // Catch: IOException -> L18
    L12:
        return r8;
    L16:
        r2.close();     // Catch: IOException -> L20
    L13:
        th = move-exception;
        r2.close();     // Catch: IOException -> L19
    L15:
        throw th;
    L17:
        return null;
    }

    private TokenResult readGenerateAuthTokenResponse(HttpURLConnection r5) throws AssertionError, IOException {
        InputStream r6 = r5.getInputStream();
        JsonReader r0 = new JsonReader(new InputStreamReader(r6, UTF_8));
        TokenResult.Builder r1 = TokenResult.builder();
        r0.beginObject();
    L4:
        if (r0.hasNext() == false) goto L12;
        String r2 = r0.nextName();
        if (r2.equals("token") == true) goto L7;
        if (r2.equals("expiresIn") == true) goto L10;
        r0.skipValue();
        goto L4
    L10:
        r1.setTokenExpirationTimestamp(parseTokenExpirationTimestamp(r0.nextString()));
        goto L4
    L7:
        r1.setToken(r0.nextString());
        goto L4
    L12:
        r0.endObject();
        r0.close();
        r6.close();
        return r1.setResponseCode(TokenResult.ResponseCode.OK).build();
    }

    private void writeFIDCreateRequestBodyToOutputStream(HttpURLConnection r1, @Nullable String r2, @NonNull String r3) throws IOException {
        writeRequestBodyToOutputStream(r1, getJsonBytes(buildCreateFirebaseInstallationRequestBody(r2, r3)));
    }

    private void writeGenerateAuthTokenRequestBodyToOutputStream(HttpURLConnection r2) throws IOException {
        writeRequestBodyToOutputStream(r2, getJsonBytes(buildGenerateAuthTokenRequestBody()));
    }

    private static void writeRequestBodyToOutputStream(URLConnection r1, byte[] r2) throws IOException {
        OutputStream r3 = r1.getOutputStream();
        if (r3 == null) goto L12;
        GZIPOutputStream r0 = new GZIPOutputStream(r3);
        r0.write(r2);     // Catch: Throwable -> L8
        r0.close();     // Catch: IOException -> L13
        r3.close();     // Catch: IOException -> L13
        return;
    L21:
        return;
    L8:
        th = move-exception;
        r0.close();     // Catch: IOException -> L14
        r3.close();     // Catch: IOException -> L14
    L10:
        throw th;
    L12:
        throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
    }

    @NonNull
    public InstallationResponse createFirebaseInstallation(@NonNull String r9, @Nullable String r10, @NonNull String r11, @NonNull String r12, @Nullable String r13) throws FirebaseInstallationsException {
        if (this.requestLimiter.isRequestAllowed() == false) goto L32;
        int r3 = 0;
        URL r2 = getFullyQualifiedRequestUri(String.format("projects/%s/installations", new Object[]{r11}));
    L5:
        if (r3 > 1) goto L30;
        TrafficStats.setThreadStatsTag(32769);
        HttpURLConnection r4 = openHttpURLConnection(r2, r9);
        r4.setRequestMethod("POST");     // Catch: Throwable -> L25 Throwable -> L33
        r4.setDoOutput(true);     // Catch: Throwable -> L25 Throwable -> L33
        if (r13 == null) goto L10;
        r4.addRequestProperty("x-goog-fis-android-iid-migration-auth", r13);     // Catch: Throwable -> L25 Throwable -> L33
    L10:
        writeFIDCreateRequestBodyToOutputStream(r4, r10, r12);     // Catch: Throwable -> L25 Throwable -> L33
        int r5 = r4.getResponseCode();     // Catch: Throwable -> L25 Throwable -> L33
        this.requestLimiter.setNextRequestTime(r5);     // Catch: Throwable -> L25 Throwable -> L33
        if (isSuccessfulResponseCode(r5) == true) goto L12;
        logFisCommunicationError(r4, r12, r9, r11);     // Catch: Throwable -> L25 Throwable -> L33 Throwable -> L33
        if (r5 == 429) goto L24;
        if (r5 < 500) goto L22;
        if (r5 < 600) goto L28;
    L22:
        logBadConfigError();     // Catch: Throwable -> L25 Throwable -> L33 Throwable -> L33
        InstallationResponse r14 = InstallationResponse.builder().setResponseCode(InstallationResponse.ResponseCode.BAD_CONFIG).build();     // Catch: Throwable -> L25 Throwable -> L33 Throwable -> L33
    L13:
        r4.disconnect();
        TrafficStats.clearThreadStatsTag();
        return r14;
    L24:
        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);     // Catch: Throwable -> L25 Throwable -> L33 Throwable -> L33
    L12:
        r14 = readCreateResponse(r4);     // Catch: Throwable -> L25 Throwable -> L33
    L25:
        th = move-exception;
        r4.disconnect();
        TrafficStats.clearThreadStatsTag();
        throw th;
    L28:
        r4.disconnect();
        TrafficStats.clearThreadStatsTag();
        r3 = r3 + 1;
        goto L5
    L30:
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    L32:
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    @NonNull
    public void deleteFirebaseInstallation(@NonNull String r7, @NonNull String r8, @NonNull String r9, @NonNull String r10) throws FirebaseInstallationsException {
        int r1 = 0;
        URL r11 = getFullyQualifiedRequestUri(String.format("projects/%s/installations/%s", new Object[]{r9, r8}));
    L3:
        if (r1 > 1) goto L28;
        TrafficStats.setThreadStatsTag(32770);
        HttpURLConnection r0 = openHttpURLConnection(r11, r7);
        r0.setRequestMethod("DELETE");     // Catch: IOException -> L29 Throwable -> L24
        r0.addRequestProperty("Authorization", "FIS_v2 " + r10);     // Catch: IOException -> L29 Throwable -> L24
        int r3 = r0.getResponseCode();     // Catch: IOException -> L29 Throwable -> L24
        if (r3 == 200) goto L22;
        if (r3 == 401) goto L22;
        if (r3 == 404) goto L22;
        logFisCommunicationError(r0, null, r7, r9);     // Catch: IOException -> L29 Throwable -> L24
        if (r3 == 429) goto L21;
        if (r3 >= 500) goto L17;
    L19:
        logBadConfigError();     // Catch: IOException -> L29 Throwable -> L24
        throw new FirebaseInstallationsException("Bad config while trying to delete FID", FirebaseInstallationsException.Status.BAD_CONFIG);     // Catch: IOException -> L29 Throwable -> L24
        goto L21
    L17:
        if (r3 >= 600) goto L19;
    L22:
        r0.disconnect();
        TrafficStats.clearThreadStatsTag();
        return;
    L24:
        th = move-exception;
        r0.disconnect();
        TrafficStats.clearThreadStatsTag();
        throw th;
    L21:
        r1 = r1 + 1;
        r0.disconnect();
        TrafficStats.clearThreadStatsTag();
        goto L3
    L28:
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    @NonNull
    public TokenResult generateAuthToken(@NonNull String r8, @NonNull String r9, @NonNull String r10, @NonNull String r11) throws FirebaseInstallationsException {
        if (this.requestLimiter.isRequestAllowed() == false) goto L38;
        int r2 = 0;
        URL r12 = getFullyQualifiedRequestUri(String.format("projects/%s/installations/%s/authTokens:generate", new Object[]{r10, r9}));
    L5:
        if (r2 > 1) goto L36;
        TrafficStats.setThreadStatsTag(32771);
        HttpURLConnection r0 = openHttpURLConnection(r12, r8);
        r0.setRequestMethod("POST");     // Catch: Throwable -> L31 Throwable -> L39
        r0.addRequestProperty("Authorization", "FIS_v2 " + r11);     // Catch: Throwable -> L31 Throwable -> L39
        r0.setDoOutput(true);     // Catch: Throwable -> L31 Throwable -> L39
        writeGenerateAuthTokenRequestBodyToOutputStream(r0);     // Catch: Throwable -> L31 Throwable -> L39
        int r4 = r0.getResponseCode();     // Catch: Throwable -> L31 Throwable -> L39
        this.requestLimiter.setNextRequestTime(r4);     // Catch: Throwable -> L31 Throwable -> L39
        if (isSuccessfulResponseCode(r4) == true) goto L9;
        logFisCommunicationError(r0, null, r8, r10);     // Catch: Throwable -> L31 Throwable -> L39 Throwable -> L39
        if (r4 == 401) goto L29;
        if (r4 == 404) goto L29;
        if (r4 == 429) goto L28;
        if (r4 < 500) goto L25;
        if (r4 < 600) goto L34;
    L25:
        logBadConfigError();     // Catch: Throwable -> L31 Throwable -> L39 Throwable -> L39
        TokenResult.Builder r5 = TokenResult.builder().setResponseCode(TokenResult.ResponseCode.BAD_CONFIG);     // Catch: Throwable -> L31 Throwable -> L39 Throwable -> L39
    L26:
        TokenResult r13 = r5.build();     // Catch: Throwable -> L31 Throwable -> L39 Throwable -> L39
    L10:
        r0.disconnect();
        TrafficStats.clearThreadStatsTag();
        return r13;
    L28:
        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);     // Catch: Throwable -> L31 Throwable -> L39 Throwable -> L39
    L29:
        r5 = TokenResult.builder().setResponseCode(TokenResult.ResponseCode.AUTH_ERROR);     // Catch: Throwable -> L31 Throwable -> L39 Throwable -> L39
        goto L26
    L9:
        r13 = readGenerateAuthTokenResponse(r0);     // Catch: Throwable -> L31 Throwable -> L39
    L31:
        th = move-exception;
        r0.disconnect();
        TrafficStats.clearThreadStatsTag();
        throw th;
    L34:
        r0.disconnect();
        TrafficStats.clearThreadStatsTag();
        r2 = r2 + 1;
        goto L5
    L36:
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    L38:
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }
}
