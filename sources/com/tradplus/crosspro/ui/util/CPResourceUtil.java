package com.tradplus.crosspro.ui.util;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tradplus.crosspro.manager.CPResourceManager;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class CPResourceUtil {
    public CPResourceUtil() {
    }

    public static Bitmap getBitmap(String r2, int r3, int r4) {
        Bitmap r1 = null;
        if (TextUtils.isEmpty(r2) == true) goto L27;
        if (r3 <= 0) goto L27;
        if (r4 <= 0) goto L27;
        FileInputStream r5 = CPResourceManager.getInstance().getInputStream(r2);
        if (r5 == null) goto L27;
        FileDescriptor r0 = r5.getFD();     // Catch: Throwable -> L16 IOException -> L18
        if (r0 == null) goto L12;
        r1 = CPImageUtil.getBitmap(r0, r3, r4);     // Catch: Throwable -> L16 IOException -> L18
    L12:
        r5.close();     // Catch: IOException -> L14
    L18:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L16
        r5.close();     // Catch: IOException -> L14
    L14:
        e = move-exception;
        e.printStackTrace();
    L16:
        th = move-exception;
        r5.close();     // Catch: IOException -> L24
    L26:
        throw th;
    L24:
        e = move-exception;
        e.printStackTrace();
    L27:
        return r1;
    }
}
