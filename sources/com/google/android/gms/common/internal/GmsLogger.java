package com.google.android.gms.common.internal;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.FormatMethod;
import com.google.errorprone.annotations.FormatString;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class GmsLogger {
    private final String zza;

    @Nullable
    private final String zzb;

    @KeepForSdk
    public GmsLogger(@NonNull String r2) {
        this(r2, null);
    }

    @KeepForSdk
    public GmsLogger(@NonNull String r7, @Nullable String r8) {
        Preconditions.checkNotNull(r7, "log tag cannot be null");
        boolean r2 = false;
        Object[] r1 = {r7, 23};
        if (r7.length() > 23) goto L5;
        r2 = true;
    L5:
        Preconditions.checkArgument(r2, "tag \"%s\" is longer than the %d character maximum", r1);
        this.zza = r7;
        if (r8 != null) goto L8;
    L9:
        r8 = null;
    L10:
        this.zzb = r8;
        return;
    L8:
        if (r8.length() > 0) goto L10;
        goto L9
    }

    private final String zza(String r2) {
        String r0 = this.zzb;
        if (r0 != null) goto L6;
        return r2;
    L6:
        return r0.concat(r2);
    }

    @FormatMethod
    private final String zzb(String r2, Object... r3) {
        String r0 = this.zzb;
        String r4 = String.format(r2, r3);
        if (r0 != null) goto L6;
        return r4;
    L6:
        return r0.concat(r4);
    }

    @KeepForSdk
    public boolean canLog(int r2) {
        return Log.isLoggable(this.zza, r2);
    }

    @KeepForSdk
    public boolean canLogPii() {
        return false;
    }

    @KeepForSdk
    public void d(@NonNull String r1, @NonNull String r2) {
        canLog(3);
    }

    @KeepForSdk
    public void d(@NonNull String r1, @NonNull String r2, @NonNull Throwable r3) {
        canLog(3);
    }

    @KeepForSdk
    public void e(@NonNull String r2, @NonNull String r3) {
        if (canLog(6) == false) goto L6;
        Log.e(r2, zza(r3));
        return;
    }

    @KeepForSdk
    public void e(@NonNull String r2, @NonNull String r3, @NonNull Throwable r4) {
        if (canLog(6) == false) goto L6;
        Log.e(r2, zza(r3), r4);
        return;
    }

    @KeepForSdk
    @FormatMethod
    public void efmt(@NonNull String r2, @NonNull @FormatString String r3, @NonNull Object... r4) {
        if (canLog(6) == false) goto L6;
        Log.e(r2, zzb(r3, r4));
        return;
    }

    @KeepForSdk
    public void i(@NonNull String r2, @NonNull String r3) {
        if (canLog(4) == false) goto L6;
        Log.i(r2, zza(r3));
        return;
    }

    @KeepForSdk
    public void i(@NonNull String r2, @NonNull String r3, @NonNull Throwable r4) {
        if (canLog(4) == false) goto L6;
        Log.i(r2, zza(r3), r4);
        return;
    }

    @KeepForSdk
    public void pii(@NonNull String r1, @NonNull String r2) {
    }

    @KeepForSdk
    public void pii(@NonNull String r1, @NonNull String r2, @NonNull Throwable r3) {
    }

    @KeepForSdk
    public void v(@NonNull String r1, @NonNull String r2) {
        canLog(2);
    }

    @KeepForSdk
    public void v(@NonNull String r1, @NonNull String r2, @NonNull Throwable r3) {
        canLog(2);
    }

    @KeepForSdk
    public void w(@NonNull String r2, @NonNull String r3) {
        if (canLog(5) == false) goto L6;
        Log.w(r2, zza(r3));
        return;
    }

    @KeepForSdk
    public void w(@NonNull String r2, @NonNull String r3, @NonNull Throwable r4) {
        if (canLog(5) == false) goto L6;
        Log.w(r2, zza(r3), r4);
        return;
    }

    @KeepForSdk
    @FormatMethod
    public void wfmt(@NonNull String r1, @NonNull @FormatString String r2, @NonNull Object... r3) {
        if (canLog(5) == false) goto L6;
        Log.w(this.zza, zzb(r2, r3));
        return;
    }

    @KeepForSdk
    public void wtf(@NonNull String r2, @NonNull String r3, @NonNull Throwable r4) {
        if (canLog(7) == false) goto L6;
        Log.e(r2, zza(r3), r4);
        Log.wtf(r2, zza(r3), r4);
        return;
    }
}
