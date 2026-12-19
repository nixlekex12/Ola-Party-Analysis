package com.google.android.gms.ads.internal.util.client;

import android.net.TrafficStats;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.common.util.ClientLibraryUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public final class zzr implements zze {

    @Nullable
    private final String zza;

    public zzr() {
        throw null;
    }

    public zzr(@Nullable String r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.internal.util.client.zze
    @WorkerThread
    public final boolean zza(String r7) {
        boolean r1 = false;
    L30:
        th = move-exception;
        if (ClientLibraryUtils.isPackageSide() == false) goto L44;
        TrafficStats.clearThreadStatsTag();
    L44:
        throw th;
    L23:
        e = e;
    L32:
        zzm.zzj("Error while pinging URL: " + r7 + ". " + e.getMessage());     // Catch: Throwable -> L30
        if (ClientLibraryUtils.isPackageSide() == true) goto L39;
    L40:
        return r1;
    L39:
        TrafficStats.clearThreadStatsTag();
    L25:
        e = move-exception;
        zzm.zzj("Error while parsing ping URL: " + r7 + ". " + e.getMessage());     // Catch: Throwable -> L30
        if (ClientLibraryUtils.isPackageSide() == false) goto L40;
    L21:
        e = e;
        goto L32
    L4:
        if (ClientLibraryUtils.isPackageSide() == false) goto L6;
        TrafficStats.setThreadStatsTag(263);     // Catch: RuntimeException -> L21 IOException -> L23 IndexOutOfBoundsException -> L25 Throwable -> L30
    L6:
        zzm.zze("Pinging URL: " + r7);     // Catch: RuntimeException -> L21 IOException -> L23 IndexOutOfBoundsException -> L25 Throwable -> L30
        HttpURLConnection r2 = (HttpURLConnection) new URL(r7).openConnection();     // Catch: RuntimeException -> L21 IOException -> L23 IndexOutOfBoundsException -> L25 Throwable -> L30
        zzay.zzb();     // Catch: Throwable -> L27
        String r3 = this.zza;     // Catch: Throwable -> L27
        r2.setConnectTimeout(60000);     // Catch: Throwable -> L27
        r2.setInstanceFollowRedirects(true);     // Catch: Throwable -> L27
        r2.setReadTimeout(60000);     // Catch: Throwable -> L27
        if (r3 == null) goto L10;
        r2.setRequestProperty("User-Agent", r3);     // Catch: Throwable -> L27
    L10:
        r2.setUseCaches(false);     // Catch: Throwable -> L27
        zzl r4 = new zzl(null);     // Catch: Throwable -> L27
        r4.zzc(r2, null);     // Catch: Throwable -> L27
        int r5 = r2.getResponseCode();     // Catch: Throwable -> L27
        r4.zze(r2, r5);     // Catch: Throwable -> L27
        if (r5 >= 200) goto L13;
    L16:
        zzm.zzj("Received non-success response code " + r5 + " from pinging URL: " + r7);     // Catch: Throwable -> L27
    L17:
        r2.disconnect();     // Catch: RuntimeException -> L21 IOException -> L23 IndexOutOfBoundsException -> L25 Throwable -> L30
        if (ClientLibraryUtils.isPackageSide() == false) goto L40;
    L13:
        if (r5 >= 300) goto L16;
        r1 = true;
    L27:
        th = move-exception;
        r2.disconnect();     // Catch: RuntimeException -> L21 IOException -> L23 IndexOutOfBoundsException -> L25 Throwable -> L30
        throw th;     // Catch: RuntimeException -> L21 IOException -> L23 IndexOutOfBoundsException -> L25 Throwable -> L30
    }
}
