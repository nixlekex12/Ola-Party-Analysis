package tv.athena.live.utils;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes12.dex */
public class b {
    public static final String a = null;

    static {
        a = "athlive" + File.separator + "beautyConfig";
    }

    private static String a(Context r1) {
        File r0 = r1.getExternalFilesDir(null);
        if (r0 != null) goto L7;
        return r1.getFilesDir().getAbsolutePath();
    L7:
        return r0.getAbsolutePath();
    }

    public static String b(Context r3) {
        return r3.getFilesDir().getAbsolutePath();
    L4:
        e = move-exception;
        String r4 = a(r3);
        a.d("FileStorageUtils", "getInternalFileRootDir error", e);
        return r4;
    }
}
