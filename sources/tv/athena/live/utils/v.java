package tv.athena.live.utils;

import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes12.dex */
public class v {
    private static final String a = "v";

    static {
    }

    public static String a() {
        String r0 = UUID.randomUUID().toString().replace("-", "").toLowerCase();     // Catch: Exception -> L6
        if (TextUtils.isEmpty(r0) == false) goto L11;
        return String.valueOf(System.currentTimeMillis());
    L11:
        return r0;
    L6:
        e = move-exception;
        a.d(a, "UUidUtil", e);
        return String.valueOf(System.currentTimeMillis());
    }
}
