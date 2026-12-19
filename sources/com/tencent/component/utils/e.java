package com.tencent.component.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final Uri a = null;
    private static final HashMap<String, a> b = null;

    public static final class a {
        public final String a;
        public final int b;

        a(String r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L17:
            return false;
        L8:
            if ((r5 instanceof a) == false) goto L17;
            a r6 = (a) r5;
            if (TextUtils.equals(this.a, r6.a) == true) goto L13;
        L15:
            return false;
        L13:
            if (this.b != r6.b) goto L15;
            return true;
        }

        public int hashCode() {
            String r0 = this.a;
            if (r0 == null) goto L5;
            int r1 = r0.hashCode();
        L7:
            return ((527 + r1) * 31) + this.b;
        L5:
            r1 = 0;
            goto L7
        }

        public String toString() {
            return this.a + ":" + this.b;
        }
    }

    static {
        a = Uri.parse("content://telephony/carriers/preferapn");
        HashMap<String, a> r0 = new HashMap();
        b = r0;
        r0.put("cmwap", new a("10.0.0.172", 80));
        r0.put("3gwap", new a("10.0.0.172", 80));
        r0.put("uniwap", new a("10.0.0.172", 80));
        r0.put("ctwap", new a("10.0.0.200", 80));
    }

    public static NetworkInfo a(Context r2) {
        return ((ConnectivityManager) r2.getSystemService("connectivity")).getActiveNetworkInfo();
    L4:
        th = move-exception;
        d.c("NetworkUtil", "fail to get active network info", th);
        return null;
    }

    public static boolean b(Context r0) {
        NetworkInfo r1 = a(r0);
        if (r1 != null) goto L5;
    L7:
        return false;
    L5:
        if (r1.isConnected() == false) goto L7;
        return true;
    }
}
