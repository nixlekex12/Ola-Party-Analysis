package org.chromium.base;

import android.os.StrictMode;
import java.util.TimeZone;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
@MainDex
class TimezoneUtils {
    private TimezoneUtils() {
    }

    @CalledByNative
    private static String getDefaultTimeZoneId() {
        StrictMode.ThreadPolicy r0 = StrictMode.allowThreadDiskReads();
        String r1 = TimeZone.getDefault().getID();
        StrictMode.setThreadPolicy(r0);
        return r1;
    }
}
