package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class T implements Runnable {
    private final U a;
    private final Context b;

    public T(Context r1, U r2) {
        this.a = r2;
        this.b = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        int r0 = F.a;
        if (r0 == 0) goto L7;
        if (r0 == 1) goto L6;
        String r1 = "";
    L24:
        byte[] r2 = (byte[]) com.pgl.ssdk.ces.a.meta(301, this.b, null);     // Catch: Throwable -> L19
        if (r2 != null) goto L12;
    L17:
        S.a = 501;     // Catch: Throwable -> L19
        return;
    L12:
        if (r2.length <= 0) goto L17;
        if (TextUtils.isEmpty(r1) == false) goto L16;
        return;
    L16:
        new V(this.b, null).a(1, 2, r2);     // Catch: Throwable -> L19
    L20:
        U r3 = this.a;
        if (r3 == null) goto L25;
        r3.a(S.a());
        return;
    L25:
        return;
    L19:
        S.a = 501;
        goto L20
    L6:
        r1 = "https://ssdk-va.pangle.io/ssdk/sd/token";
        goto L24
    L7:
        r1 = "https://ssdk-sg.pangle.io/ssdk/sd/token";
        goto L24
    }
}
