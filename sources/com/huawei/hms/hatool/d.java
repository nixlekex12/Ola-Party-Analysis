package com.huawei.hms.hatool;

import android.util.Pair;
import com.huawei.secure.android.common.encrypt.aes.AesCbc;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    public static final Charset a = null;

    static {
        a = Charset.forName("UTF-8");
    }

    public static Pair<byte[], String> a(String r3) {
        if (r3 == null) goto L10;
        if (r3.length() < 32) goto L10;
        String r0 = r3.substring(0, 32);
        String r4 = r3.substring(32);
        return new Pair(HexUtil.hexStr2ByteArray(r0), r4);
    L10:
        return new Pair(new byte[0], r3);
    }

    public static String a(String r1, String r2) {
        Pair<byte[], String> r3 = a(r1);
        return new String(AesCbc.decrypt(HexUtil.hexStr2ByteArray((String) r3.second), HexUtil.hexStr2ByteArray(r2), (byte[]) r3.first), a);
    }

    public static String a(byte[] r4, String r5) {
        if (r4 != null) goto L5;
    L15:
        String r6 = "cbc encrypt(byte) param is not right";
    L11:
        y.b("AesCipher", r6);
        return "";
    L5:
        if (r4.length == 0) goto L15;
        if (r5 == null) goto L15;
        byte[] r7 = HexUtil.hexStr2ByteArray(r5);
        if (r7.length >= 16) goto L14;
        r6 = "key length is not right";
        goto L11
    L14:
        return HexUtil.byteArray2HexStr(AesCbc.encrypt(r4, r7));
    }

    public static String b(String r1, String r2) {
        return HexUtil.byteArray2HexStr(AesCbc.encrypt(r1.getBytes(a), HexUtil.hexStr2ByteArray(r2)));
    }
}
