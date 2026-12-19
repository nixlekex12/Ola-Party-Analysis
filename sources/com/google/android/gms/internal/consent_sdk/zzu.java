package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import android.util.JsonReader;
import android.util.JsonWriter;
import android.util.Log;
import android.webkit.WebSettings;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzu {
    private final Application zza;
    private final zzab zzb;
    private final Handler zzc;
    private final Executor zzd;
    private final zzap zze;
    private final zzbn zzf;
    private final zzl zzg;
    private final zzx zzh;
    private final zze zzi;

    zzu(Application r1, zzab r2, Handler r3, Executor r4, zzap r5, zzbn r6, zzl r7, zzx r8, zze r9) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
    }

    @WorkerThread
    private final zzck zzd(zzci r12) throws zzg {
        HttpURLConnection r3 = (HttpURLConnection) new URL("https://fundingchoicesmessages.google.com/a/consent").openConnection();     // Catch: IOException -> L150 SocketTimeoutException -> L153
        r3.setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent(this.zza));     // Catch: IOException -> L150 SocketTimeoutException -> L153
        r3.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: IOException -> L150 SocketTimeoutException -> L153
        r3.setReadTimeout(30000);     // Catch: IOException -> L150 SocketTimeoutException -> L153
        r3.setDoOutput(true);     // Catch: IOException -> L150 SocketTimeoutException -> L153
        r3.setRequestMethod("POST");     // Catch: IOException -> L150 SocketTimeoutException -> L153
        r3.setRequestProperty("Content-Type", "application/json");     // Catch: IOException -> L150 SocketTimeoutException -> L153
        OutputStreamWriter r5 = new OutputStreamWriter(r3.getOutputStream(), "UTF-8");     // Catch: IOException -> L150 SocketTimeoutException -> L153
        JsonWriter r6 = new JsonWriter(r5);     // Catch: Throwable -> L144
        r6.beginObject();     // Catch: Throwable -> L138
        String r7 = r12.zza;     // Catch: Throwable -> L138
        if (r7 == null) goto L8;
        r6.name("admob_app_id");     // Catch: Throwable -> L138
        r6.value(r7);     // Catch: Throwable -> L138
    L8:
        zzce r8 = r12.zzb;     // Catch: Throwable -> L138
        if (r8 == null) goto L26;
        r6.name("device_info");     // Catch: Throwable -> L138
        r6.beginObject();     // Catch: Throwable -> L138
        int r9 = r8.zzc;     // Catch: Throwable -> L138
        if (r9 == 1) goto L19;
        r6.name("os_type");     // Catch: Throwable -> L138
        int r10 = r9 - 1;     // Catch: Throwable -> L138
        if (r10 == 0) goto L18;
        if (r10 != 1) goto L19;
        String r11 = "ANDROID";
    L17:
        r6.value(r11);     // Catch: Throwable -> L138
        goto L19
    L18:
        r11 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L19:
        String r13 = r8.zza;     // Catch: Throwable -> L138
        if (r13 == null) goto L22;
        r6.name("model");     // Catch: Throwable -> L138
        r6.value(r13);     // Catch: Throwable -> L138
    L22:
        Integer r14 = r8.zzb;     // Catch: Throwable -> L138
        if (r14 == null) goto L25;
        r6.name("android_api_level");     // Catch: Throwable -> L138
        r6.value(r14);     // Catch: Throwable -> L138
    L25:
        r6.endObject();     // Catch: Throwable -> L138
    L26:
        String r15 = r12.zzc;     // Catch: Throwable -> L138
        if (r15 == null) goto L29;
        r6.name("language_code");     // Catch: Throwable -> L138
        r6.value(r15);     // Catch: Throwable -> L138
    L29:
        Boolean r16 = r12.zzd;     // Catch: Throwable -> L138
        if (r16 == null) goto L32;
        r6.name("tag_for_under_age_of_consent");     // Catch: Throwable -> L138
        r6.value(r16.booleanValue());     // Catch: Throwable -> L138
    L32:
        Map r17 = r12.zze;     // Catch: Throwable -> L138
        if (r17.isEmpty() == true) goto L39;
        r6.name("stored_infos_map");     // Catch: Throwable -> L138
        r6.beginObject();     // Catch: Throwable -> L138
        Iterator r18 = r17.entrySet().iterator();     // Catch: Throwable -> L138
    L36:
        if (r18.hasNext() == false) goto L38;
        Map.Entry r19 = (Map.Entry) r18.next();     // Catch: Throwable -> L138
        r6.name((String) r19.getKey());     // Catch: Throwable -> L138
        r6.value((String) r19.getValue());     // Catch: Throwable -> L138
        goto L36
    L38:
        r6.endObject();     // Catch: Throwable -> L138
    L39:
        zzcg r20 = r12.zzf;     // Catch: Throwable -> L138
        if (r20 == null) goto L70;
        r6.name("screen_info");     // Catch: Throwable -> L138
        r6.beginObject();     // Catch: Throwable -> L138
        Integer r21 = r20.zza;     // Catch: Throwable -> L138
        if (r21 == null) goto L44;
        r6.name("width");     // Catch: Throwable -> L138
        r6.value(r21);     // Catch: Throwable -> L138
    L44:
        Integer r22 = r20.zzb;     // Catch: Throwable -> L138
        if (r22 == null) goto L47;
        r6.name("height");     // Catch: Throwable -> L138
        r6.value(r22);     // Catch: Throwable -> L138
    L47:
        Double r23 = r20.zzc;     // Catch: Throwable -> L138
        if (r23 == null) goto L50;
        r6.name("density");     // Catch: Throwable -> L138
        r6.value(r23);     // Catch: Throwable -> L138
    L50:
        List r24 = r20.zzd;     // Catch: Throwable -> L138
        if (r24.isEmpty() == true) goto L69;
        r6.name("screen_insets");     // Catch: Throwable -> L138
        r6.beginArray();     // Catch: Throwable -> L138
        Iterator r25 = r24.iterator();     // Catch: Throwable -> L138
    L54:
        if (r25.hasNext() == false) goto L68;
        zzcf r26 = (zzcf) r25.next();     // Catch: Throwable -> L138
        r6.beginObject();     // Catch: Throwable -> L138
        Integer r27 = r26.zza;     // Catch: Throwable -> L138
        if (r27 == null) goto L58;
        r6.name("top");     // Catch: Throwable -> L138
        r6.value(r27);     // Catch: Throwable -> L138
    L58:
        Integer r28 = r26.zzb;     // Catch: Throwable -> L138
        if (r28 == null) goto L61;
        r6.name("left");     // Catch: Throwable -> L138
        r6.value(r28);     // Catch: Throwable -> L138
    L61:
        Integer r29 = r26.zzc;     // Catch: Throwable -> L138
        if (r29 == null) goto L64;
        r6.name("right");     // Catch: Throwable -> L138
        r6.value(r29);     // Catch: Throwable -> L138
    L64:
        Integer r30 = r26.zzd;     // Catch: Throwable -> L138
        if (r30 == null) goto L67;
        r6.name("bottom");     // Catch: Throwable -> L138
        r6.value(r30);     // Catch: Throwable -> L138
    L67:
        r6.endObject();     // Catch: Throwable -> L138
        goto L54
    L68:
        r6.endArray();     // Catch: Throwable -> L138
    L69:
        r6.endObject();     // Catch: Throwable -> L138
    L70:
        zzcc r31 = r12.zzg;     // Catch: Throwable -> L138
        if (r31 == null) goto L83;
        r6.name("app_info");     // Catch: Throwable -> L138
        r6.beginObject();     // Catch: Throwable -> L138
        String r32 = r31.zza;     // Catch: Throwable -> L138
        if (r32 == null) goto L76;
        r6.name("package_name");     // Catch: Throwable -> L138
        r6.value(r32);     // Catch: Throwable -> L138
    L76:
        String r33 = r31.zzb;     // Catch: Throwable -> L138
        if (r33 == null) goto L79;
        r6.name("publisher_display_name");     // Catch: Throwable -> L138
        r6.value(r33);     // Catch: Throwable -> L138
    L79:
        String r34 = r31.zzc;     // Catch: Throwable -> L138
        if (r34 == null) goto L82;
        r6.name("version");     // Catch: Throwable -> L138
        r6.value(r34);     // Catch: Throwable -> L138
    L82:
        r6.endObject();     // Catch: Throwable -> L138
    L83:
        zzch r35 = r12.zzh;     // Catch: Throwable -> L138
        if (r35 == null) goto L89;
        r6.name("sdk_info");     // Catch: Throwable -> L138
        r6.beginObject();     // Catch: Throwable -> L138
        String r36 = r35.zza;     // Catch: Throwable -> L138
        if (r36 == null) goto L88;
        r6.name("version");     // Catch: Throwable -> L138
        r6.value(r36);     // Catch: Throwable -> L138
    L88:
        r6.endObject();     // Catch: Throwable -> L138
    L89:
        List r110 = r12.zzi;     // Catch: Throwable -> L138
        if (r110.isEmpty() == true) goto L109;
        r6.name("debug_params");     // Catch: Throwable -> L138
        r6.beginArray();     // Catch: Throwable -> L138
        Iterator r111 = r110.iterator();     // Catch: Throwable -> L138
    L93:
        if (r111.hasNext() == false) goto L108;
        int r37 = ((zzcd) r111.next()).ordinal();     // Catch: Throwable -> L138
        if (r37 == 0) goto L107;
        if (r37 == 1) goto L106;
        if (r37 == 2) goto L105;
        if (r37 == 3) goto L104;
        if (r37 != 4) goto L93;
        String r38 = "PREVIEWING_DEBUG_MESSAGES";
    L103:
        r6.value(r38);     // Catch: Throwable -> L138
        goto L93
    L104:
        r38 = "GEO_OVERRIDE_NON_EEA";
        goto L103
    L105:
        r38 = "GEO_OVERRIDE_EEA";
        goto L103
    L106:
        r38 = "ALWAYS_SHOW";
        goto L103
    L107:
        r38 = "DEBUG_PARAM_UNKNOWN";
        goto L103
    L108:
        r6.endArray();     // Catch: Throwable -> L138
    L109:
        r6.endObject();     // Catch: Throwable -> L138
        r6.close();     // Catch: Throwable -> L144
        r5.close();     // Catch: IOException -> L150 SocketTimeoutException -> L153
        int r112 = r3.getResponseCode();     // Catch: IOException -> L150 SocketTimeoutException -> L153
        if (r112 != 200) goto L137;
        String r113 = r3.getHeaderField("x-ump-using-header");     // Catch: IOException -> L150 SocketTimeoutException -> L153
        if (r113 == null) goto L117;
        zzck r114 = zzck.zza(new JsonReader(new StringReader(r113)));     // Catch: IOException -> L150 SocketTimeoutException -> L153
        r114.zza = new Scanner(r3.getInputStream()).useDelimiter("\\A").next();     // Catch: IOException -> L150 SocketTimeoutException -> L153
        return r114;
    L117:
        BufferedReader r115 = new BufferedReader(new InputStreamReader(r3.getInputStream(), "UTF-8"));     // Catch: IOException -> L150 SocketTimeoutException -> L153
        r115.readLine();     // Catch: Throwable -> L130
        JsonReader r0 = new JsonReader(r115);     // Catch: Throwable -> L130
        zzck r4 = zzck.zza(r0);     // Catch: Throwable -> L124
        r0.close();     // Catch: Throwable -> L130
        r115.close();     // Catch: IOException -> L150 SocketTimeoutException -> L153
        return r4;
    L124:
        th = move-exception;
        r0.close();     // Catch: Throwable -> L127
    L129:
        throw th;     // Catch: Throwable -> L130
    L127:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L130
    L130:
        th = move-exception;
        r115.close();     // Catch: Throwable -> L133
    L135:
        throw th;     // Catch: IOException -> L150 SocketTimeoutException -> L153
    L133:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L150 SocketTimeoutException -> L153
        goto L135
    L137:
        throw new IOException("Http error code - " + r112 + ".\n" + new Scanner(r3.getErrorStream()).useDelimiter("\\A").next());     // Catch: IOException -> L150 SocketTimeoutException -> L153
    L138:
        th = move-exception;
        r6.close();     // Catch: Throwable -> L141
    L143:
        throw th;     // Catch: Throwable -> L144
    L141:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L144
    L144:
        th = move-exception;
        r5.close();     // Catch: Throwable -> L147
    L149:
        throw th;     // Catch: IOException -> L150 SocketTimeoutException -> L153
    L147:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L150 SocketTimeoutException -> L153
    L153:
        e = move-exception;
        throw new zzg(4, "The server timed out.", e);
    L150:
        e = move-exception;
        throw new zzg(2, "Error making request.", e);
    }

    final /* synthetic */ void zza(final ConsentInformation.OnConsentInfoUpdateSuccessListener r2, zzz r3) {
        Objects.requireNonNull(r2);
        Runnable r0 = new zzt(r2);
        this.zzc.post(r0);
        if (r3.zzb == ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED) goto L6;
        this.zzf.zzc();
        return;
    }

    final /* synthetic */ void zzb(Activity r4, ConsentRequestParameters r5, final ConsentInformation.OnConsentInfoUpdateSuccessListener r6, final ConsentInformation.OnConsentInfoUpdateFailureListener r7) {
        ConsentDebugSettings r0 = r5.getConsentDebugSettings();     // Catch: RuntimeException -> L9 zzg -> L12
        if (r0 != null) goto L5;
    L6:
        Log.i("UserMessagingPlatform", "Use new ConsentDebugSettings.Builder().addTestDeviceHashedId(\"" + zzcl.zza(this.zza) + "\") to set this as a debug device.");     // Catch: RuntimeException -> L9 zzg -> L12
    L7:
        final zzz r8 = new zzw(this.zzh, zzd(this.zzg.zzc(r4, r5))).zza();     // Catch: RuntimeException -> L9 zzg -> L12
        this.zze.zzg(r8.zza);     // Catch: RuntimeException -> L9 zzg -> L12
        this.zze.zzh(r8.zzb);     // Catch: RuntimeException -> L9 zzg -> L12
        this.zzf.zzd(r8.zzc);     // Catch: RuntimeException -> L9 zzg -> L12
        this.zzi.zza().execute(new zzp(this, r6, r8));     // Catch: RuntimeException -> L9 zzg -> L12
        return;
    L5:
        if (r0.isTestDevice() == true) goto L7;
    L12:
        e = move-exception;
        this.zzc.post(new zzr(r7, e));
        return;
    L9:
        e = move-exception;
        final zzg r9 = new zzg(1, "Caught exception when trying to request consent info update: ".concat(String.valueOf(Log.getStackTraceString(e))));
        this.zzc.post(new zzs(r7, r9));
    }

    final void zzc(@Nullable final Activity r8, final ConsentRequestParameters r9, final ConsentInformation.OnConsentInfoUpdateSuccessListener r10, final ConsentInformation.OnConsentInfoUpdateFailureListener r11) {
        Runnable r6 = new zzq(this, r8, r9, r10, r11);
        this.zzd.execute(r6);
    }
}
