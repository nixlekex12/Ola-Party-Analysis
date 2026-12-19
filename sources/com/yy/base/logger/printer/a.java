package com.yy.base.logger.printer;

import android.util.Log;
import com.yy.base.logger.p;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static void a(String r1, String r2, Throwable r3, String r4, Object... r5) {
        if (r1 != "D/:") goto L6;
        return;
    L6:
        if (r1 != "V/:") goto L9;
        return;
    L9:
        if (r1 != "I/:") goto L12;
        Log.i(r2, p.a(r4, r5), r3);
        return;
    L12:
        if (r1 != "W/:") goto L15;
        Log.w(r2, p.a(r4, r5), r3);
        return;
    L15:
        if (r1 != "E/:") goto L20;
        Log.e(r2, p.a(r4, r5), r3);
        return;
    }
}
