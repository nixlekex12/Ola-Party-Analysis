package tv.athena.service.api;

import android.text.TextUtils;
import java.util.UUID;
import tv.athena.klog.api.KLog;

/* JADX INFO: loaded from: classes12.dex */
public class UUidUtil {
    private static final String TAG = "UUidUtil";

    static {
    }

    private UUidUtil() {
    }

    public static String getUUID32() {
        String r0 = UUID.randomUUID().toString().replace("-", "").toLowerCase();     // Catch: Exception -> L6
        if (TextUtils.isEmpty(r0) == false) goto L11;
        return String.valueOf(System.currentTimeMillis());
    L11:
        return r0;
    L6:
        e = move-exception;
        KLog.e(TAG, "UUidUtil", e, new Object[0]);
        return String.valueOf(System.currentTimeMillis());
    }
}
