package com.google.android.play.core.splitinstall.model;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zza {
    private static final Map zza = null;
    private static final Map zzb = null;
    private static final Map zzc = null;

    static {
        HashMap r0 = new HashMap();
        zza = r0;
        HashMap r1 = new HashMap();
        zzb = r1;
        r0.put(-1, "Too many sessions are running for current app, existing sessions must be resolved first.");
        r0.put(-2, "A requested module is not available (to this user/device, for the installed apk).");
        r0.put(-3, "Request is otherwise invalid.");
        r0.put(-4, "Requested session is not found.");
        r0.put(-5, "Split Install API is not available.");
        r0.put(-6, "Network error: unable to obtain split details.");
        r0.put(-7, "Download not permitted under current device circumstances (e.g. in background).");
        r0.put(-8, "Requested session contains modules from an existing active session and also new modules.");
        r0.put(-9, "Service handling split install has died.");
        r0.put(-10, "Install failed due to insufficient storage.");
        r0.put(-11, "Signature verification error when invoking SplitCompat.");
        r0.put(-12, "Error in SplitCompat emulation.");
        r0.put(-13, "Error in copying files for SplitCompat.");
        r0.put(-14, "The Play Store app is either not installed or not the official version.");
        r0.put(-15, "The app is not owned by any user on this device. An app is \"owned\" if it has been acquired from Play.");
        r0.put(-16, "The download is too large to start over the current connection.");
        r0.put(-100, "Unknown error processing split install.");
        r1.put(-1, "ACTIVE_SESSIONS_LIMIT_EXCEEDED");
        r1.put(-2, "MODULE_UNAVAILABLE");
        r1.put(-3, "INVALID_REQUEST");
        r1.put(-4, "DOWNLOAD_NOT_FOUND");
        r1.put(-5, "API_NOT_AVAILABLE");
        r1.put(-6, "NETWORK_ERROR");
        r1.put(-7, "ACCESS_DENIED");
        r1.put(-8, "INCOMPATIBLE_WITH_EXISTING_SESSION");
        r1.put(-9, "SERVICE_DIED");
        r1.put(-10, "INSUFFICIENT_STORAGE");
        r1.put(-11, "SPLITCOMPAT_VERIFICATION_ERROR");
        r1.put(-12, "SPLITCOMPAT_EMULATION_ERROR");
        r1.put(-13, "SPLITCOMPAT_COPY_ERROR");
        r1.put(-14, "PLAY_STORE_NOT_FOUND");
        r1.put(-15, "APP_NOT_OWNED");
        r1.put(-16, "DOWNLOAD_TOO_LARGE");
        r1.put(-100, "INTERNAL_ERROR");
        zzc = new HashMap();
        Iterator r2 = r1.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        Map.Entry r3 = (Map.Entry) r2.next();
        zzc.put((String) r3.getValue(), (Integer) r3.getKey());
        goto L4
    }

    @SplitInstallErrorCode
    public static int zza(String r2) {
        Integer r0 = (Integer) zzc.get(r2);
        if (r0 == null) goto L7;
        return r0.intValue();
    L7:
        throw new IllegalArgumentException(String.valueOf(r2).concat(" is unknown error."));
    }

    public static String zzb(@SplitInstallErrorCode int r3) {
        Map r0 = zza;
        Integer r4 = Integer.valueOf(r3);
        if (r0.containsKey(r4) == false) goto L9;
        Map r1 = zzb;
        if (r1.containsKey(r4) == true) goto L8;
        return "";
    L8:
        return ((String) r0.get(r4)) + " (https://developer.android.com/reference/com/google/android/play/core/splitinstall/model/SplitInstallErrorCode.html#" + ((String) r1.get(r4)) + ")";
    L9:
        return "";
    }
}
