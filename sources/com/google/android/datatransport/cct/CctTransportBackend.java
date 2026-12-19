package com.google.android.datatransport.cct;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.cct.internal.AndroidClientInfo;
import com.google.android.datatransport.cct.internal.BatchedLogRequest;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.LogEvent;
import com.google.android.datatransport.cct.internal.LogRequest;
import com.google.android.datatransport.cct.internal.LogResponse;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.runtime.EncodedPayload;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.retries.Retries;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.EncodingException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
final class CctTransportBackend implements TransportBackend {
    private final Context applicationContext;
    private final ConnectivityManager connectivityManager;
    private final DataEncoder dataEncoder;
    final URL endPoint;
    private final int readTimeout;
    private final Clock uptimeClock;
    private final Clock wallTimeClock;

    static final class HttpRequest {

        @Nullable
        final String apiKey;
        final BatchedLogRequest requestBody;
        final URL url;

        HttpRequest(URL r1, BatchedLogRequest r2, @Nullable String r3) {
            this.url = r1;
            this.requestBody = r2;
            this.apiKey = r3;
        }

        HttpRequest withUrl(URL r4) {
            return new HttpRequest(r4, this.requestBody, this.apiKey);
        }
    }

    static final class HttpResponse {
        final int code;
        final long nextRequestMillis;

        @Nullable
        final URL redirectUrl;

        HttpResponse(int r1, @Nullable URL r2, long r3) {
            this.code = r1;
            this.redirectUrl = r2;
            this.nextRequestMillis = r3;
        }
    }

    CctTransportBackend(Context r2, Clock r3, Clock r4) {
        this(r2, r3, r4, 130000);
    }

    CctTransportBackend(Context r2, Clock r3, Clock r4, int r5) {
        this.dataEncoder = BatchedLogRequest.createDataEncoder();
        this.applicationContext = r2;
        this.connectivityManager = (ConnectivityManager) r2.getSystemService("connectivity");
        this.endPoint = parseUrlOrThrow(CCTDestination.DEFAULT_END_POINT);
        this.uptimeClock = r4;
        this.wallTimeClock = r3;
        this.readTimeout = r5;
    }

    public static /* synthetic */ HttpRequest a(HttpRequest r0, HttpResponse r1) {
        return lambda$send$0(r0, r1);
    }

    public static /* synthetic */ HttpResponse b(CctTransportBackend r0, HttpRequest r1) {
        return r0.doSend(r1);
    }

    private HttpResponse doSend(HttpRequest r13) throws IOException {
        Logging.i("CctTransportBackend", "Making request to: %s", r13.url);
        HttpURLConnection r0 = (HttpURLConnection) r13.url.openConnection();
        r0.setConnectTimeout(30000);
        r0.setReadTimeout(this.readTimeout);
        r0.setDoOutput(true);
        r0.setInstanceFollowRedirects(false);
        r0.setRequestMethod("POST");
        r0.setRequestProperty("User-Agent", String.format("datatransport/%s android/", new Object[]{"3.1.8"}));
        r0.setRequestProperty("Content-Encoding", "gzip");
        r0.setRequestProperty("Content-Type", "application/json");
        r0.setRequestProperty("Accept-Encoding", "gzip");
        String r3 = r13.apiKey;
        if (r3 == null) goto L84;
        r0.setRequestProperty("X-Goog-Api-Key", r3);
    L84:
        OutputStream r7 = r0.getOutputStream();     // Catch: IOException -> L60 EncodingException -> L62 UnknownHostException -> L65 ConnectException -> L67
        GZIPOutputStream r8 = new GZIPOutputStream(r7);     // Catch: Throwable -> L53
        this.dataEncoder.encode(r13.requestBody, new BufferedWriter(new OutputStreamWriter(r8)));     // Catch: Throwable -> L47
        r8.close();     // Catch: Throwable -> L53
        if (r7 == null) goto L12;
        r7.close();     // Catch: IOException -> L60 EncodingException -> L62 UnknownHostException -> L65 ConnectException -> L67
    L12:
        int r14 = r0.getResponseCode();
        Logging.i("CctTransportBackend", "Status Code: %d", Integer.valueOf(r14));
        Logging.d("CctTransportBackend", "Content-Type: %s", r0.getHeaderField("Content-Type"));
        Logging.d("CctTransportBackend", "Content-Encoding: %s", r0.getHeaderField("Content-Encoding"));
        if (r14 == 302) goto L46;
        if (r14 == 301) goto L46;
        if (r14 == 307) goto L46;
        if (r14 != 200) goto L22;
        InputStream r1 = r0.getInputStream();
        InputStream r2 = maybeUnGzip(r1, r0.getHeaderField("Content-Encoding"));     // Catch: Throwable -> L38
        HttpResponse r4 = new HttpResponse(r14, null, LogResponse.fromJson(new BufferedReader(new InputStreamReader(r2))).getNextRequestWaitMillis());     // Catch: Throwable -> L31
        if (r2 == null) goto L28;
        r2.close();     // Catch: Throwable -> L38
    L28:
        if (r1 == null) goto L30;
        r1.close();
    L30:
        return r4;
    L31:
        th = move-exception;
        if (r2 != null) goto L73;
    L37:
        throw th;     // Catch: Throwable -> L38
    L73:
        r2.close();     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        if (r1 != null) goto L70;
    L44:
        throw th;
    L70:
        r1.close();     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        th.addSuppressed(th);
        goto L44
    L22:
        return new HttpResponse(r14, null, 0);
    L46:
        return new HttpResponse(r14, new URL(r0.getHeaderField("Location")), 0);
    L47:
        th = move-exception;
        r8.close();     // Catch: Throwable -> L50
    L52:
        throw th;     // Catch: Throwable -> L53
    L50:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L53
    L53:
        th = move-exception;
        if (r7 != null) goto L77;
    L59:
        throw th;     // Catch: IOException -> L60 EncodingException -> L62 UnknownHostException -> L65 ConnectException -> L67
    L77:
        r7.close();     // Catch: Throwable -> L57
    L57:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L60 EncodingException -> L62 UnknownHostException -> L65 ConnectException -> L67
    L62:
        e = e;
    L63:
        Logging.e("CctTransportBackend", "Couldn't encode request, returning with 400", e);
        return new HttpResponse(400, null, 0);
    L67:
        e = e;
    L68:
        Logging.e("CctTransportBackend", "Couldn't open connection, returning with 500", e);
        return new HttpResponse(500, null, 0);
    L65:
        e = e;
    L60:
        e = e;
        goto L63
    }

    private static int getNetSubtypeValue(NetworkInfo r1) {
        if (r1 != null) goto L6;
        NetworkConnectionInfo.MobileSubtype r2 = NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE;
    L5:
        return r2.getValue();
    L6:
        int r3 = r1.getSubtype();
        if (r3 != (-1)) goto L10;
        r2 = NetworkConnectionInfo.MobileSubtype.COMBINED;
        goto L5
    L10:
        if (NetworkConnectionInfo.MobileSubtype.forNumber(r3) != null) goto L14;
        return 0;
    L14:
        return r3;
    }

    private static int getNetTypeValue(NetworkInfo r0) {
        if (r0 != null) goto L6;
        return NetworkConnectionInfo.NetworkType.NONE.getValue();
    L6:
        return r0.getType();
    }

    private static int getPackageVersionCode(Context r2) {
        return r2.getPackageManager().getPackageInfo(r2.getPackageName(), 0).versionCode;
    L4:
        e = move-exception;
        Logging.e("CctTransportBackend", "Unable to find version code for package", e);
        return -1;
    }

    private BatchedLogRequest getRequestBody(BackendRequest r10) {
        HashMap r0 = new HashMap();
        Iterator<EventInternal> r11 = r10.getEvents().iterator();
    L4:
        if (r11.hasNext() == false) goto L9;
        EventInternal r1 = r11.next();
        String r2 = r1.getTransportName();
        if (r0.containsKey(r2) == false) goto L7;
        ((List) r0.get(r2)).add(r1);
        goto L4
    L7:
        ArrayList r3 = new ArrayList();
        r3.add(r1);
        r0.put(r2, r3);
        goto L4
    L9:
        ArrayList r12 = new ArrayList();
        Iterator r4 = r0.entrySet().iterator();
    L11:
        if (r4.hasNext() == false) goto L32;
        Map.Entry r5 = (Map.Entry) r4.next();
        EventInternal r6 = (EventInternal) ((List) r5.getValue()).get(0);
        LogRequest.Builder r7 = LogRequest.builder().setQosTier(QosTier.DEFAULT).setRequestTimeMs(this.wallTimeClock.getTime()).setRequestUptimeMs(this.uptimeClock.getTime()).setClientInfo(ClientInfo.builder().setClientType(ClientInfo.ClientType.ANDROID_FIREBASE).setAndroidClientInfo(AndroidClientInfo.builder().setSdkVersion(Integer.valueOf(r6.getInteger("sdk-version"))).setModel(r6.get("model")).setHardware(r6.get("hardware")).setDevice(r6.get("device")).setProduct(r6.get("product")).setOsBuild(r6.get("os-uild")).setManufacturer(r6.get("manufacturer")).setFingerprint(r6.get("fingerprint")).setCountry(r6.get("country")).setLocale(r6.get("locale")).setMccMnc(r6.get("mcc_mnc")).setApplicationBuild(r6.get("application_build")).build()).build());
        r7.setSource(Integer.parseInt((String) r5.getKey()));     // Catch: NumberFormatException -> L15
    L16:
        ArrayList r8 = new ArrayList();
        Iterator r9 = ((List) r5.getValue()).iterator();
    L18:
        if (r9.hasNext() == false) goto L30;
        EventInternal r13 = (EventInternal) r9.next();
        EncodedPayload r14 = r13.getEncodedPayload();
        Encoding r15 = r14.getEncoding();
        if (r15.equals(Encoding.of("proto")) == true) goto L21;
        if (r15.equals(Encoding.of("json")) == true) goto L24;
        Logging.w("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", r15);
        goto L18
    L24:
        LogEvent.Builder r16 = LogEvent.jsonBuilder(new String(r14.getBytes(), Charset.forName("UTF-8")));
    L25:
        r16.setEventTimeMs(r13.getEventMillis()).setEventUptimeMs(r13.getUptimeMillis()).setTimezoneOffsetSeconds(r13.getLong("tz-offset")).setNetworkConnectionInfo(NetworkConnectionInfo.builder().setNetworkType(NetworkConnectionInfo.NetworkType.forNumber(r13.getInteger("net-type"))).setMobileSubtype(NetworkConnectionInfo.MobileSubtype.forNumber(r13.getInteger("mobile-subtype"))).build());
        if (r13.getCode() == null) goto L28;
        r16.setEventCode(r13.getCode());
    L28:
        r8.add(r16.build());
        goto L18
    L21:
        r16 = LogEvent.protoBuilder(r14.getBytes());
        goto L25
    L30:
        r7.setLogEvents(r8);
        r12.add(r7.build());
    L15:
        r7.setSource((String) r5.getKey());
        goto L16
    L32:
        return BatchedLogRequest.create(r12);
    }

    private static TelephonyManager getTelephonyManager(Context r1) {
        return (TelephonyManager) r1.getSystemService("phone");
    }

    @VisibleForTesting
    static long getTzOffset() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    private static /* synthetic */ HttpRequest lambda$send$0(HttpRequest r3, HttpResponse r4) {
        URL r0 = r4.redirectUrl;
        if (r0 == null) goto L6;
        Logging.d("CctTransportBackend", "Following redirect to: %s", r0);
        return r3.withUrl(r4.redirectUrl);
    L6:
        return null;
    }

    private static InputStream maybeUnGzip(InputStream r1, String r2) throws IOException {
        if ("gzip".equals(r2) == true) goto L5;
        return r1;
    L5:
        return new GZIPInputStream(r1);
    }

    private static URL parseUrlOrThrow(String r4) {
        return new URL(r4);
    L4:
        e = move-exception;
        throw new IllegalArgumentException("Invalid url: " + r4, e);
    }

    @Override // com.google.android.datatransport.runtime.backends.TransportBackend
    public EventInternal decorate(EventInternal r5) {
        NetworkInfo r0 = this.connectivityManager.getActiveNetworkInfo();
        return r5.toBuilder().addMetadata("sdk-version", Build.VERSION.SDK_INT).addMetadata("model", Build.MODEL).addMetadata("hardware", Build.HARDWARE).addMetadata("device", Build.DEVICE).addMetadata("product", Build.PRODUCT).addMetadata("os-uild", Build.ID).addMetadata("manufacturer", Build.MANUFACTURER).addMetadata("fingerprint", Build.FINGERPRINT).addMetadata("tz-offset", getTzOffset()).addMetadata("net-type", getNetTypeValue(r0)).addMetadata("mobile-subtype", getNetSubtypeValue(r0)).addMetadata("country", Locale.getDefault().getCountry()).addMetadata("locale", Locale.getDefault().getLanguage()).addMetadata("mcc_mnc", getTelephonyManager(this.applicationContext).getSimOperator()).addMetadata("application_build", Integer.toString(getPackageVersionCode(this.applicationContext))).build();
    }

    @Override // com.google.android.datatransport.runtime.backends.TransportBackend
    public BackendResponse send(BackendRequest r5) {
        BatchedLogRequest r0 = getRequestBody(r5);
        URL r1 = this.endPoint;
        String r3 = null;
        if (r5.getExtras() == null) goto L36;
        CCTDestination r6 = CCTDestination.fromByteArray(r5.getExtras());     // Catch: IllegalArgumentException -> L11
        if (r6.getAPIKey() == null) goto L8;
        r3 = r6.getAPIKey();     // Catch: IllegalArgumentException -> L11
    L8:
        if (r6.getEndPoint() == null) goto L36;
        r1 = parseUrlOrThrow(r6.getEndPoint());     // Catch: IllegalArgumentException -> L11
    L12:
        return BackendResponse.fatalError();
    L36:
        HttpResponse r7 = (HttpResponse) Retries.retry(5, new HttpRequest(r1, r0, r3), new a(this), new b());     // Catch: IOException -> L31
        int r2 = r7.code;     // Catch: IOException -> L31
        if (r2 != 200) goto L19;
        return BackendResponse.ok(r7.nextRequestMillis);
    L19:
        if (r2 >= 500) goto L30;
        if (r2 == 404) goto L30;
        if (r2 != 400) goto L28;
        return BackendResponse.invalidPayload();
    L28:
        return BackendResponse.fatalError();
    L30:
        return BackendResponse.transientError();
    L31:
        e = move-exception;
        Logging.e("CctTransportBackend", "Could not make request to the backend", e);
        return BackendResponse.transientError();
    }
}
