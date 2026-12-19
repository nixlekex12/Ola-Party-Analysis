package com.pgl.ssdk;

import android.content.Context;
import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes4.dex */
public class V extends G {
    private Context n;

    public V(Context r1, String r2) {
        super(r1, null);
        this.n = r1;
        this.b = F.b() + b();
    }

    @Override // com.pgl.ssdk.G
    public boolean a(int r4, byte[] r5) {
        Object r6 = S.a(r5);     // Catch: Throwable -> L15
        if ((r6 instanceof Integer) == false) goto L11;
        if (((Integer) r6).intValue() != 0) goto L11;
        S.a = CrashConfig.DEFAULT_MAX_NO_OF_LINES;     // Catch: Throwable -> L15
        return true;
    L11:
        if ((r6 instanceof String) == false) goto L14;
        S.c = (String) r6;     // Catch: Throwable -> L15
        S.a = CrashConfig.DEFAULT_MAX_NO_OF_LINES;     // Catch: Throwable -> L15
        return true;
    L14:
        return false;
    }

    public String b() {
        return "?os=android&app_id=" + S.b + "&did=" + com.pgl.ssdk.ces.c.e() + "&app_ver=" + x.c(this.n) + "&platform=android&ver=6.1.0.0.overseas-rc.2&mode=1";
    }
}
