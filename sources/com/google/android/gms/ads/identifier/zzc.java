package com.google.android.gms.ads.identifier;

import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.ads_identifier.zzi;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public final class zzc {
    @WorkerThread
    public static final void zza(String r6) {
        zzi.zzb(263);     // Catch: Throwable -> L15 RuntimeException -> L17 IOException -> L19 IndexOutOfBoundsException -> L23
        HttpURLConnection r2 = (HttpURLConnection) new URL(r6).openConnection();     // Catch: Throwable -> L15 RuntimeException -> L17 IOException -> L19 IndexOutOfBoundsException -> L23
        int r3 = r2.getResponseCode();     // Catch: Throwable -> L12
        if (r3 >= 200) goto L7;
    L8:
        StringBuilder r5 = new StringBuilder(String.valueOf(r6).length() + 65);     // Catch: Throwable -> L12
        r5.append("Received non-success response code ");     // Catch: Throwable -> L12
        r5.append(r3);     // Catch: Throwable -> L12
        r5.append(" from pinging URL: ");     // Catch: Throwable -> L12
        r5.append(r6);     // Catch: Throwable -> L12
        Log.w("HttpUrlPinger", r5.toString());     // Catch: Throwable -> L12
    L9:
        r2.disconnect();     // Catch: Throwable -> L15 RuntimeException -> L17 IOException -> L19 IndexOutOfBoundsException -> L23
        zzi.zza();
        return;
    L7:
        if (r3 < 300) goto L9;
    L12:
        th = move-exception;
        r2.disconnect();     // Catch: Throwable -> L15 RuntimeException -> L17 IOException -> L19 IndexOutOfBoundsException -> L23
        throw th;     // Catch: Throwable -> L15 RuntimeException -> L17 IOException -> L19 IndexOutOfBoundsException -> L23
    L15:
        th = move-exception;
        zzi.zza();
        throw th;
    L19:
        e = e;
    L20:
        String r4 = e.getMessage();     // Catch: Throwable -> L15
        StringBuilder r7 = new StringBuilder((String.valueOf(r6).length() + 27) + String.valueOf(r4).length());     // Catch: Throwable -> L15
        r7.append("Error while pinging URL: ");     // Catch: Throwable -> L15
        r7.append(r6);     // Catch: Throwable -> L15
        r7.append(". ");     // Catch: Throwable -> L15
        r7.append(r4);     // Catch: Throwable -> L15
        Log.w("HttpUrlPinger", r7.toString(), e);     // Catch: Throwable -> L15
        zzi.zza();
        return;
    L23:
        e = move-exception;
        String r8 = e.getMessage();     // Catch: Throwable -> L15
        StringBuilder r9 = new StringBuilder((String.valueOf(r6).length() + 32) + String.valueOf(r8).length());     // Catch: Throwable -> L15
        r9.append("Error while parsing ping URL: ");     // Catch: Throwable -> L15
        r9.append(r6);     // Catch: Throwable -> L15
        r9.append(". ");     // Catch: Throwable -> L15
        r9.append(r8);     // Catch: Throwable -> L15
        Log.w("HttpUrlPinger", r9.toString(), e);     // Catch: Throwable -> L15
        zzi.zza();
        return;
    L17:
        e = e;
        goto L20
    }
}
