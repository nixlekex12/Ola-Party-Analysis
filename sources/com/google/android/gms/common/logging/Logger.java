package com.google.android.gms.common.logging;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class Logger {
    private final String zza;
    private final String zzb;
    private final GmsLogger zzc;
    private final int zzd;

    @KeepForSdk
    public Logger(@NonNull String r7, @NonNull String... r8) {
        int r0 = r8.length;
        if (r0 != 0) goto L5;
        String r9 = "";
    L12:
        this.zzb = r9;
        this.zza = r7;
        this.zzc = new GmsLogger(r7);
        int r10 = 2;
    L14:
        if (r10 > 7) goto L18;
        if (Log.isLoggable(this.zza, r10) == true) goto L18;
        r10 = r10 + 1;
    L18:
        this.zzd = r10;
        return;
    L5:
        StringBuilder r1 = new StringBuilder();
        r1.append('[');
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L11;
        String r3 = r8[r2];
        if (r1.length() <= 1) goto L10;
        r1.append(",");
    L10:
        r1.append(r3);
        r2 = r2 + 1;
        goto L6
    L11:
        r1.append("] ");
        r9 = r1.toString();
        goto L12
    }

    @KeepForSdk
    public void d(@NonNull String r1, @NonNull Object... r2) {
        isLoggable(3);
    }

    @KeepForSdk
    public void e(@NonNull String r2, @NonNull Throwable r3, @NonNull Object... r4) {
        Log.e(this.zza, format(r2, r4), r3);
    }

    @KeepForSdk
    public void e(@NonNull String r2, @NonNull Object... r3) {
        Log.e(this.zza, format(r2, r3));
    }

    @NonNull
    @KeepForSdk
    protected String format(@NonNull String r2, @NonNull Object... r3) {
        if (r3 == null) goto L7;
        if (r3.length <= 0) goto L7;
        r2 = String.format(Locale.US, r2, r3);
    L7:
        return this.zzb.concat(r2);
    }

    @NonNull
    @KeepForSdk
    public String getTag() {
        return this.zza;
    }

    @KeepForSdk
    public void i(@NonNull String r2, @NonNull Object... r3) {
        Log.i(this.zza, format(r2, r3));
    }

    @KeepForSdk
    public boolean isLoggable(int r2) {
        if (this.zzd > r2) goto L6;
        return true;
    L6:
        return false;
    }

    @KeepForSdk
    public void v(@NonNull String r1, @NonNull Throwable r2, @NonNull Object... r3) {
        isLoggable(2);
    }

    @KeepForSdk
    public void v(@NonNull String r1, @NonNull Object... r2) {
        isLoggable(2);
    }

    @KeepForSdk
    public void w(@NonNull String r2, @NonNull Object... r3) {
        Log.w(this.zza, format(r2, r3));
    }

    @KeepForSdk
    public void wtf(@NonNull String r2, @NonNull Throwable r3, @NonNull Object... r4) {
        Log.wtf(this.zza, format(r2, r4), r3);
    }

    @KeepForSdk
    public void wtf(@NonNull Throwable r2) {
        Log.wtf(this.zza, r2);
    }
}
