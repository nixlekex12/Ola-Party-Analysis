package com.huawei.hms.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NetWorkUtil {

    public static final class NetType {
        public static final int NET = -2;
        public static final int TYPE_2G = 2;
        public static final int TYPE_3G = 3;
        public static final int TYPE_4G = 4;
        public static final int TYPE_5G = 5;
        public static final int TYPE_ETHERNET = 9;
        public static final int TYPE_NEED_INIT = -1;
        public static final int TYPE_OTHER = 6;
        public static final int TYPE_UNKNOWN = 0;
        public static final int TYPE_WIFI = 1;
        public static final int WAP = -3;

        public NetType() {
        }
    }

    public NetWorkUtil() {
    }

    public static int a(NetworkInfo r3) {
        if (r3 != null) goto L5;
    L22:
        return 0;
    L5:
        if (r3.isConnected() == false) goto L22;
        if (r3.getType() != 1) goto L10;
        return 1;
    L10:
        if (r3.getType() != 0) goto L20;
        int r4 = r3.getSubtype();
        if (r4 == 20) goto L18;
        switch(r4) {
            case 1: goto L17;
            case 2: goto L17;
            case 3: goto L16;
            case 4: goto L17;
            case 5: goto L16;
            case 6: goto L16;
            case 7: goto L16;
            case 8: goto L16;
            case 9: goto L16;
            case 10: goto L16;
            case 11: goto L16;
            case 12: goto L16;
            case 13: goto L15;
            case 14: goto L15;
            case 15: goto L16;
            default: goto L14;
        };
    L14:
        return 6;
    L15:
        return 4;
    L16:
        return 3;
    L17:
        return 2;
    L18:
        return 5;
    L20:
        if (9 != r3.getType()) goto L22;
        return 9;
    }

    public static NetworkInfo a(Context r1) {
        ConnectivityManager r2 = (ConnectivityManager) r1.getSystemService("connectivity");
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.getActiveNetworkInfo();
    }

    public static int getNetworkType(Context r0) {
        return a(a(r0));
    }
}
