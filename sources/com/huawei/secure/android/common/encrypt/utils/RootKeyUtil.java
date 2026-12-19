package com.huawei.secure.android.common.encrypt.utils;

import android.annotation.SuppressLint;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public class RootKeyUtil {
    private byte[] a;

    static {
    }

    private RootKeyUtil() {
        this.a = null;
    }

    private void a(String r1, String r2, String r3, String r4) {
        a(r1, r2, r3, HexUtil.hexStr2ByteArray(r4));
    }

    @SuppressLint({"NewApi"})
    private void a(String r4, String r5, String r6, byte[] r7) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        b.c("RootKeyUtil", "initRootKey: sha1");
        this.a = BaseKeyUtil.exportRootKey(r4, r5, r6, r7, false);
        return;
    L5:
        b.c("RootKeyUtil", "initRootKey: sha256");
        this.a = BaseKeyUtil.exportRootKey(r4, r5, r6, r7, true);
    }

    public static RootKeyUtil newInstance(String r1, String r2, String r3, String r4) {
        RootKeyUtil r0 = new RootKeyUtil();
        r0.a(r1, r2, r3, r4);
        return r0;
    }

    public static RootKeyUtil newInstance(String r1, String r2, String r3, byte[] r4) {
        RootKeyUtil r0 = new RootKeyUtil();
        r0.a(r1, r2, r3, r4);
        return r0;
    }

    public byte[] getRootKey() {
        return (byte[]) this.a.clone();
    }

    public String getRootKeyHex() {
        return HexUtil.byteArray2HexStr(this.a);
    }
}
