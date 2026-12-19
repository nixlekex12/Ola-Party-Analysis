package org.chromium.base;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class ApkAssets {
    public ApkAssets() {
    }

    @CalledByNative
    public static long[] open(String r9, String r10) {
        AssetFileDescriptor r6 = null;
        Context r7 = c.d();     // Catch: Throwable -> L14 IOException -> L16
        if (TextUtils.isEmpty(r10) == false) goto L6;
    L8:
        r6 = r7.getAssets().openNonAssetFd(r9);     // Catch: Throwable -> L14 IOException -> L16
        long[] r11 = {r6.getParcelFileDescriptor().detachFd(), r6.getStartOffset(), r6.getLength()};     // Catch: Throwable -> L14 IOException -> L16
    L40:
        r6.close();     // Catch: IOException -> L11
    L13:
        return r11;
    L11:
        e = move-exception;
        Log.e("ApkAssets", "Unable to close AssetFileDescriptor", e);
        goto L13
    L6:
        if (BundleUtils.f(r7, r10) == false) goto L8;
        r7 = BundleUtils.a(r7, r10);     // Catch: Throwable -> L14 IOException -> L16
    L16:
        e = move-exception;
        if (e.getMessage().equals("") == false) goto L20;
    L22:
        long[] r12 = {-1, -1, -1};     // Catch: Throwable -> L14
        if (r6 != null) goto L42;
    L28:
        return r12;
    L42:
        r6.close();     // Catch: IOException -> L26
    L26:
        e = move-exception;
        Log.e("ApkAssets", "Unable to close AssetFileDescriptor", e);
        goto L28
    L20:
        if (e.getMessage().equals(r9) == true) goto L22;
        Log.e("ApkAssets", "Error while loading asset " + r9 + ": " + e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        if (r6 != null) goto L37;
    L34:
        throw th;
    L37:
        r6.close();     // Catch: IOException -> L32
    L32:
        e = move-exception;
        Log.e("ApkAssets", "Unable to close AssetFileDescriptor", e);
        goto L34
    }
}
