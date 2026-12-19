package com.huawei.hms.common.internal;

import com.huawei.hms.utils.StringUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class TransactionIdCreater {
    private static final int API_SIZE = 6;
    private static final int APPID_SIZE = 9;
    private static final char FILL_BYTE = '0';

    public TransactionIdCreater() {
    }

    public static String getId(String r3, String r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append(StringUtil.addByteForNum(r3, 9, FILL_BYTE));
        r0.append(StringUtil.addByteForNum(r4, 6, FILL_BYTE));
        Locale r5 = Locale.ENGLISH;
        r0.append(new SimpleDateFormat("yyyyMMddHHmmssSSS", r5).format(new Date()));
        r0.append(String.format(r5, "%06d", new Object[]{Integer.valueOf(new Random().nextInt(1000000))}));
        return r0.toString();
    }
}
