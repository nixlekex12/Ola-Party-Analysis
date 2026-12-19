package com.pgl.ssdk.ces;

import android.content.Context;
import android.text.TextUtils;
import com.pgl.ssdk.E;
import com.pgl.ssdk.F;

/* JADX INFO: loaded from: classes4.dex */
public class d implements Runnable {
    private Context a;
    private String b;

    public d(Context r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] r0 = (byte[]) a.meta(222, this.a, this.b);     // Catch: Throwable -> L18
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.length <= 0) goto L22;
        int r1 = F.a;     // Catch: Throwable -> L18
        if (r1 == 0) goto L12;
        if (r1 == 1) goto L11;
        String r2 = "";
    L14:
        if (TextUtils.isEmpty(r2) == false) goto L16;
        return;
    L16:
        new E(this.a, null).a(1, 2, r0);     // Catch: Throwable -> L18
        return;
    L11:
        r2 = "https://ssdk-va.pangle.io/ssdk/v2/r";
        goto L14
    L12:
        r2 = "https://ssdk-sg.pangle.io/ssdk/v2/r";
        goto L14
    L22:
        return;
    }
}
