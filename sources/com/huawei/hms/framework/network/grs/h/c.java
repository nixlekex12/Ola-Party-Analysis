package com.huawei.hms.framework.network.grs.h;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static final String a = "c";

    public static String a(String r6, Context r7) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return "";
    L5:
        InputStream r0 = null;
        ByteArrayOutputStream r2 = new ByteArrayOutputStream();
    L17:
        th = move-exception;
        IoUtils.closeSecure(r2);
        IoUtils.closeSecure(r0);
        throw th;
    L7:
        if (new File(r6).isDirectory() == false) goto L10;
    L8:
        IoUtils.closeSecure(r2);
        IoUtils.closeSecure(r0);
        return "";
    L10:
        r0 = r7.getAssets().open(r6);     // Catch: Throwable -> L17 IOException -> L19
        byte[] r8 = new byte[Segment.SIZE];     // Catch: Throwable -> L17 IOException -> L19
    L11:
        int r4 = r0.read(r8);     // Catch: Throwable -> L17 IOException -> L19
        if (r4 == (-1)) goto L14;
        r2.write(r8, 0, r4);     // Catch: Throwable -> L17 IOException -> L19
        goto L11
    L14:
        r2.flush();     // Catch: Throwable -> L17 IOException -> L19
        String r9 = new String(r2.toByteArray(), "UTF-8");     // Catch: Throwable -> L17 IOException -> L19
        IoUtils.closeSecure(r2);
        IoUtils.closeSecure(r0);
        return r9;
    L21:
        Logger.w(a, "local config file is not exist.filename is {%s}", new Object[]{r6});     // Catch: Throwable -> L17
        goto L8
    }
}
