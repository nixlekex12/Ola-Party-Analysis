package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzchq {
    public zzchq() {
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.internal.ads.zzchd, java.lang.Object] */
    public static final zzchd zza(final Context r18, final zzcix r19, final String r20, final boolean r21, final boolean r22, @Nullable final zzaxd r23, @Nullable final zzbfs r24, final VersionInfoParcel r25, @Nullable zzbfe r26, @Nullable final com.google.android.gms.ads.internal.zzm r27, @Nullable final com.google.android.gms.ads.internal.zza r28, final zzbdm r29, @Nullable final zzfgt r30, @Nullable final zzfgw r31, @Nullable final zzegk r32, @Nullable final zzfhs r33) throws zzchp {
        zzbep.zza(r18);
        final zzbfe r10 = null;
        zzfyw r0 = new zzchm(r18, r19, r20, r21, r22, r23, r24, r25, r10, r27, r28, r29, r30, r31, r33, r32);     // Catch: Throwable -> L10
        StrictMode.ThreadPolicy r1 = StrictMode.getThreadPolicy();     // Catch: Throwable -> L10
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(r1).permitDiskReads().permitDiskWrites().build());     // Catch: Throwable -> L7
        ?? r2 = r0.zza();     // Catch: Throwable -> L7
        StrictMode.setThreadPolicy(r1);     // Catch: Throwable -> L10
        return r2;
    L7:
        th = move-exception;
        StrictMode.setThreadPolicy(r1);     // Catch: Throwable -> L10
        throw th;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw new zzchp("Webview initialization failed.", th);
    }
}
