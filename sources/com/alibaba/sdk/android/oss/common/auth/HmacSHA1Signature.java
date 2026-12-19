package com.alibaba.sdk.android.oss.common.auth;

import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class HmacSHA1Signature {
    private static final Object LOCK = null;
    private static Mac macInstance;

    static {
        LOCK = new Object();
    }

    public HmacSHA1Signature() {
    }

    private byte[] sign(byte[] r4, byte[] r5) {
        if (macInstance != null) goto L25;
        Object r0 = LOCK;     // Catch: InvalidKeyException -> L19 NoSuchAlgorithmException -> L21
        monitor-enter(r0);     // Catch: InvalidKeyException -> L19 NoSuchAlgorithmException -> L21
    L11:
        th = move-exception;
        throw th;     // Catch: InvalidKeyException -> L19 NoSuchAlgorithmException -> L21
    L7:
        if (macInstance != null) goto L9;
        macInstance = Mac.getInstance(getAlgorithm());     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L25:
        Mac r1 = (Mac) macInstance.clone();     // Catch: CloneNotSupportedException -> L16 InvalidKeyException -> L19 NoSuchAlgorithmException -> L21
    L17:
        r1.init(new SecretKeySpec(r4, getAlgorithm()));     // Catch: InvalidKeyException -> L19 NoSuchAlgorithmException -> L21
        return r1.doFinal(r5);
    L16:
        r1 = Mac.getInstance(getAlgorithm());     // Catch: InvalidKeyException -> L19 NoSuchAlgorithmException -> L21
        goto L17
    L20:
        throw new RuntimeException("key must not be null");
    L22:
        throw new RuntimeException("Unsupported algorithm: HmacSHA1");
    }

    public String computeSignature(String r4, String r5) {
        OSSLog.logDebug(getAlgorithm(), false);
        OSSLog.logDebug(getVersion(), false);
        OSSLog.logDebug("sign start");     // Catch: UnsupportedEncodingException -> L5
        byte[] r6 = sign(r4.getBytes("UTF-8"), r5.getBytes("UTF-8"));     // Catch: UnsupportedEncodingException -> L5
        OSSLog.logDebug("base64 start");     // Catch: UnsupportedEncodingException -> L5
        return BinaryUtil.toBase64String(r6);
    L6:
        throw new RuntimeException("Unsupported algorithm: UTF-8");
    }

    public String getAlgorithm() {
        return "HmacSHA1";
    }

    public String getVersion() {
        return "1";
    }
}
