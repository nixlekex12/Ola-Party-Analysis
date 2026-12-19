package com.apm.insight.l;

import com.bytedance.applog.encryptor.EncryptorUtil;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public static byte[] a(byte[] r1) {
        return EncryptorUtil.encrypt(r1, r1.length);
    }
}
