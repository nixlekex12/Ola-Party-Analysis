package com.bytedance.sdk.component.embedapplog;

import android.util.Log;
import com.yy.hiyo.aab.aop.a;

/* JADX INFO: loaded from: classes.dex */
class PangleEncryptUtils {
    static {
        a.d("tobEmbedPagEncrypt");     // Catch: UnsatisfiedLinkError -> L4
        return;
    L4:
        e = move-exception;
        Log.e("pangle-encrypt", e.getMessage());
    }

    PangleEncryptUtils() {
    }

    static byte[] decrypt(byte[] r1, int r2) {
        return ttDecrypt(r1, r2);
    L4:
        th = move-exception;
        Log.e("pangle-encrypt", "decrypt exception " + th.getMessage());
        return null;
    }

    static byte[] encrypt(byte[] r1, int r2) {
        return ttEncrypt(r1, r2);
    L4:
        th = move-exception;
        Log.e("pangle-encrypt", "encrypt exception " + th.getMessage());
        return null;
    }

    private static native byte[] ttDecrypt(byte[] r0, int r1);

    private static native byte[] ttEncrypt(byte[] r0, int r1);
}
