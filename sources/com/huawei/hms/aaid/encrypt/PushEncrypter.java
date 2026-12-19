package com.huawei.hms.aaid.encrypt;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.opendevice.c;
import com.huawei.secure.android.common.encrypt.aes.AesCbc;

/* JADX INFO: loaded from: classes4.dex */
public class PushEncrypter {
    public PushEncrypter() {
    }

    public static String decrypter(Context r1, String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return "";
    L7:
        return AesCbc.decrypt(r2, c.b(r1));
    }

    public static String encrypter(Context r1, String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return "";
    L7:
        return AesCbc.encrypt(r2, c.b(r1));
    }

    public static String encrypterOld(Context r1, String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return "";
    L7:
        return AesCbc.encrypt(r2, c.a(r1));
    }
}
