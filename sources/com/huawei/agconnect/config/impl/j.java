package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes4.dex */
class j implements d {
    private final Context a;
    private final String b;

    j(Context r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    private static String a(String r3) {
        return "agc_" + Hex.encodeHexString(a(r3.getBytes("UTF-8")));
    L5:
        return "";
    }

    private static byte[] a(byte[] r1) throws NoSuchAlgorithmException {
        return MessageDigest.getInstance("SHA-256").digest(r1);
    }

    @Override // com.huawei.agconnect.config.impl.d
    public String a(String r4, String r5) {
        String r6 = a(r4);
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return r5;
    L5:
        int r7 = this.a.getResources().getIdentifier(r6, "string", this.b);
        if (r7 != 0) goto L11;
        return r5;
    L11:
        return this.a.getResources().getString(r7);
    L10:
        return r5;
    }
}
