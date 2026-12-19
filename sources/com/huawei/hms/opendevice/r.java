package com.huawei.hms.opendevice;

import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HEX;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static String a(String r3, String r4) {
        byte[] r5 = r3.getBytes("UTF-8");     // Catch: UnsupportedEncodingException -> L8 NoSuchAlgorithmException -> L11
        if (TextUtils.isEmpty(r4) == false) goto L6;
        r4 = "SHA-256";
    L6:
        MessageDigest r6 = MessageDigest.getInstance(r4);     // Catch: UnsupportedEncodingException -> L8 NoSuchAlgorithmException -> L11
        r6.update(r5);     // Catch: UnsupportedEncodingException -> L8 NoSuchAlgorithmException -> L11
        return HEX.encodeHexString(r6.digest(), false);
    L8:
        String r7 = "trans failed .";
    L9:
        HMSLog.e("SHACoder", r7);
        return null;
    L11:
        r7 = "encrypt failed .";
        goto L9
    }
}
