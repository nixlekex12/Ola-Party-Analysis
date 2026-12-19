package com.google.android.gms.internal.ads;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfwv {
    private final String zza;

    public zzfwv(String r5) {
        this.zza = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(r5);
    }

    private static String zze(String r3, String r4, @Nullable Object... r5) {
        if (r5.length <= 0) goto L9;
        r4 = String.format(Locale.US, r4, r5);     // Catch: IllegalFormatException -> L6
    L6:
        e = move-exception;
        Log.e("PlayCore", "Unable to format ".concat(String.valueOf(r4)), e);
        r4 = r4 + " [" + TextUtils.join(", ", r5) + "]";
    L9:
        return r3 + " : " + r4;
    }

    public final int zza(String r3, @Nullable Object... r4) {
        if (Log.isLoggable("PlayCore", 6) == true) goto L5;
        return 0;
    L5:
        return Log.e("PlayCore", zze(this.zza, r3, r4));
    }

    public final int zzb(Throwable r3, String r4, @Nullable Object... r5) {
        if (Log.isLoggable("PlayCore", 6) == true) goto L5;
        return 0;
    L5:
        return Log.e("PlayCore", zze(this.zza, r4, r5), r3);
    }

    public final int zzc(String r3, @Nullable Object... r4) {
        if (Log.isLoggable("PlayCore", 4) == true) goto L5;
        return 0;
    L5:
        return Log.i("PlayCore", zze(this.zza, r3, r4));
    }

    public final int zzd(String r3, @Nullable Object... r4) {
        if (Log.isLoggable("PlayCore", 5) == true) goto L5;
        return 0;
    L5:
        return Log.w("PlayCore", zze(this.zza, r3, r4));
    }
}
