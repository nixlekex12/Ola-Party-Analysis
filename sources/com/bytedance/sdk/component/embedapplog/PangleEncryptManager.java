package com.bytedance.sdk.component.embedapplog;

import android.util.Pair;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PangleEncryptManager {
    public PangleEncryptManager() {
    }

    public static Pair<Integer, String> decryptType4(String r0) {
        return PangleEncryptUtilsType4.decrypt(r0);
    }

    public static byte[] decryptV3(byte[] r0, int r1) {
        if (r0 != null) goto L4;
        return null;
    L4:
        if (r0.length != 0) goto L7;
        return null;
    L7:
        return PangleEncryptUtils.decrypt(r0, r0.length);
    }

    public static JSONObject encryptType4(JSONObject r0, IDefaultEncrypt r1) {
        return PangleEncryptUtilsType4.encrypt(r0, r1);
    }

    public static Pair<Integer, byte[]> encryptType4WithoutBase64(byte[] r0) {
        return PangleEncryptUtilsType4.encryptWithoutBase64(r0);
    }

    public static byte[] encryptV3(byte[] r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        if (r1.length != 0) goto L7;
        return null;
    L7:
        return PangleEncryptUtils.encrypt(r1, r1.length);
    }
}
