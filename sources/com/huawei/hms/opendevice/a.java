package com.huawei.hms.opendevice;

import com.huawei.secure.android.common.encrypt.utils.HexUtil;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static String a(byte[] r0) {
        return HexUtil.byteArray2HexStr(r0);
    }

    public static byte[] a(String r0) {
        return HexUtil.hexStr2ByteArray(r0);
    }
}
