package com.google.android.gms.common.stats;

import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@Deprecated
public class StatsUtils {
    public StatsUtils() {
    }

    @NonNull
    @KeepForSdk
    public static String getEventKey(@NonNull PowerManager.WakeLock r4, @NonNull String r5) {
        String r6 = String.valueOf((Process.myPid() << 32) | ((long) System.identityHashCode(r4)));
        if (true != TextUtils.isEmpty(r5)) goto L6;
        r5 = "";
    L6:
        return String.valueOf(r6).concat(String.valueOf(r5));
    }
}
