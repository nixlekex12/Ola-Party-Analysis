package com.huawei.hms.hatool;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class z {
    public boolean a;
    public int b;

    public z() {
        this.a = false;
        this.b = 4;
    }

    public static String a() {
        return "FormalHASDK_2.2.0.313" + k1.a();
    }

    public void a(int r3) {
        Log.i("FormalHASDK", System.lineSeparator() + "======================================= " + System.lineSeparator() + a() + "" + System.lineSeparator() + "=======================================");
        this.b = r3;
        this.a = true;
    }

    public void a(int r2, String r3, String r4) {
        if (r2 != 3) goto L5;
        return;
    L5:
        if (r2 != 5) goto L7;
        Log.w(r3, r4);
        return;
    L7:
        if (r2 == 6) goto L9;
        Log.i(r3, r4);
        return;
    L9:
        Log.e(r3, r4);
    }

    public void b(int r2, String r3, String r4) {
        a(r2, "FormalHASDK", r3 + "=> " + r4);
    }

    public boolean b(int r2) {
        if (this.a == true) goto L5;
    L7:
        return false;
    L5:
        if (r2 < this.b) goto L7;
        return true;
    }
}
