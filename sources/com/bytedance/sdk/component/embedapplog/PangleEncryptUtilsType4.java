package com.bytedance.sdk.component.embedapplog;

import android.util.Log;
import android.util.Pair;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class PangleEncryptUtilsType4 {
    PangleEncryptUtilsType4() {
    }

    static Pair<Integer, String> decrypt(String r2) {
        Pair<Integer, String> r3 = PglCryptUtils.getInstance().cypher4Decrypt(r2);     // Catch: Throwable -> L4
        return new Pair(Integer.valueOf(getCryptFailedReason(((Integer) r3.first).intValue())), r3.second);
    L4:
        th = move-exception;
        Log.e("pangle-encrypt", "decrypt exception " + th.getMessage());
        return new Pair(2, null);
    }

    static JSONObject encrypt(JSONObject r4, IDefaultEncrypt r5) {
        Pair<Integer, JSONObject> r1 = PglCryptUtils.getInstance().cypher4Encrypt(r4);     // Catch: Throwable -> L5
    L7:
        if (r1 != null) goto L9;
    L13:
        if (r5 == null) goto L25;
        if (r1 != null) goto L16;
        int r2 = 0;
    L20:
        return r5.encrypt(r4, r2);
    L26:
        return null;
    L16:
        r2 = getCryptFailedReason(((Integer) r1.first).intValue());
        goto L20
    L25:
        return null;
    L9:
        if (((Integer) r1.first).intValue() != 0) goto L13;
        Object r3 = r1.second;
        if (r3 == null) goto L13;
        return (JSONObject) r3;
    L5:
        th = move-exception;
        Log.e("pangle-encrypt", "encrypt exception " + th.getMessage());
        r1 = null;
        goto L7
    }

    static Pair<Integer, byte[]> encryptWithoutBase64(byte[] r4) {
        byte[] r0 = null;
        if (r4 != null) goto L23;
        return null;
    L23:
        Pair<Integer, byte[]> r5 = PglCryptUtils.getInstance().cypher4Encrypt(r4);     // Catch: Throwable -> L7
    L9:
        int r1 = 0;
        if (r5 != null) goto L12;
    L18:
        if (r5 == null) goto L22;
        r1 = getCryptFailedReason(((Integer) r5.first).intValue());
    L22:
        return new Pair(Integer.valueOf(r1), r0);
    L12:
        if (((Integer) r5.first).intValue() != 0) goto L18;
        Object r2 = r5.second;
        if (r2 == null) goto L18;
        if (((byte[]) r2).length <= 0) goto L18;
        r0 = (byte[]) r2;
    L7:
        th = move-exception;
        Log.e("pangle-encrypt", "encrypt exception " + th.getMessage());
        r5 = null;
        goto L9
    }

    private static int getCryptFailedReason(int r0) {
        switch(r0) {
            case 501: goto L8;
            case 502: goto L7;
            case 503: goto L6;
            case 504: goto L5;
            case 505: goto L4;
            case 506: goto L4;
            default: goto L3;
        };
    L3:
        return 0;
    L4:
        return 2;
    L5:
        return 3;
    L6:
        return 1;
    L7:
        return 4;
    L8:
        return 6;
    }
}
